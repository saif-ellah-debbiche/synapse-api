package com.saifdebbiche.synapse.project.domain;


import org.jmolecules.ddd.types.Identifier;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

public class Project {

    private ProjectId id;
    private ProjectTitle title;
    private String description;

    private MemberEmail ownerEmail;
    private LocalDate createdAt;

    private Set<MemberEmail> membersEmails;

    private Set<Workflow.WorkFlowId> workFlowIds;


    public Project( ProjectTitle title, MemberEmail ownerEmail,Set<MemberEmail> membersEmails,String description) {
        this.id = new ProjectId(UUID.randomUUID());
        this.createdAt = LocalDate.now();
        this.title = title;
        this.ownerEmail = ownerEmail;
        this.membersEmails = membersEmails;
        this.description=description;
    }

    public void changeTitle(ProjectTitle newTitle) {
        this.title = newTitle;
    }

    public record ProjectId(UUID id) implements Identifier {
    }



    public record ProjectTitle(String title) {
        public ProjectTitle {
            Objects.requireNonNull(title, "Project title is required");

            String trimmed = title.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("Project title cannot be empty");
            }
            if (trimmed.length() > 100) {
                throw new IllegalArgumentException("Project title too long");
            }
        }
    }
}
