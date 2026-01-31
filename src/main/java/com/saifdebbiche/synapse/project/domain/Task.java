package com.saifdebbiche.synapse.project.domain;

import org.jmolecules.ddd.types.Identifier;

import java.util.Set;
import java.util.UUID;

public class Task {
    private TaskId id;

    private Set<Stage.StageId> workFlow;



    public record TaskId(UUID id) implements Identifier {
    }

}
