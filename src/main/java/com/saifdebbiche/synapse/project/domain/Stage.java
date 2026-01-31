package com.saifdebbiche.synapse.project.domain;

import org.jmolecules.ddd.types.Identifier;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class Stage {
    private StageId id;
    private StageTitle title;
    private boolean isFinal;

    private boolean isStart;
    private Long MaxAllowedTasks;

    private Long currentTasksNumber;

    private Set<Task.TaskId> currentTasks;


    private Set<StageId> allowedNextStages;

    private StageId nextStageInWorkFlow;








    







    public record StageTitle(String title) {
        public StageTitle {
            Objects.requireNonNull(title, "Stage title is required");

            String trimmed = title.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("Stage title cannot be empty");
            }
            if (trimmed.length() > 100) {
                throw new IllegalArgumentException("Stage title too long");
            }
        }
    }

    public record StageId(UUID id) implements Identifier {
    }
}
