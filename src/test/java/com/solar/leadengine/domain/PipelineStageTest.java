package com.solar.leadengine.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PipelineStageTest {

    @Test
    void shouldContainAllPipelineStages() {
        assertEquals(6, PipelineStage.values().length);
    }

    @Test
    void shouldContainExpectedStages() {
        assertNotNull(PipelineStage.valueOf("NEW"));
        assertNotNull(PipelineStage.valueOf("WON"));
        assertNotNull(PipelineStage.valueOf("LOST"));
    }
}