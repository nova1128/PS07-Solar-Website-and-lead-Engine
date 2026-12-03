package com.solar.leadengine.leads;

import com.solar.leadengine.domain.PipelineStage;
import jakarta.validation.constraints.NotNull;

public class StageUpdateRequest {
    @NotNull
    private PipelineStage stage;

    public PipelineStage getStage() { return stage; }
    public void setStage(PipelineStage stage) { this.stage = stage; }
}
