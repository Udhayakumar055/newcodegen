package com.bsit.codegeneration.dto;

public class BatchStepExecutionContextDTO {

    private BatchStepExecutionDTO stepExecution;

    private BatchJobExecutionDTO jobExecution;

    private String shortContext;

    private String serializedContext;

    public BatchStepExecutionDTO getStepExecution() {
        return stepExecution;
    }

    public void setStepExecution(BatchStepExecutionDTO stepExecution) {
        this.stepExecution = stepExecution;
    }

    public BatchJobExecutionDTO getJobExecution() {
        return jobExecution;
    }

    public void setJobExecution(BatchJobExecutionDTO jobExecution) {
        this.jobExecution = jobExecution;
    }

    public String getShortContext() {
        return shortContext;
    }

    public void setShortContext(String shortContext) {
        this.shortContext = shortContext;
    }

    public String getSerializedContext() {
        return serializedContext;
    }

    public void setSerializedContext(String serializedContext) {
        this.serializedContext = serializedContext;
    }

    public static class Builder {

        private BatchStepExecutionContextDTO instance = new BatchStepExecutionContextDTO();;

        public Builder stepExecution(BatchStepExecutionDTO stepExecution) {
            instance.setStepExecution(stepExecution);
            return this;
        }

        public Builder jobExecution(BatchJobExecutionDTO jobExecution) {
            instance.setJobExecution(jobExecution);
            return this;
        }

        public Builder shortContext(String shortContext) {
            instance.setShortContext(shortContext);
            return this;
        }

        public Builder serializedContext(String serializedContext) {
            instance.setSerializedContext(serializedContext);
            return this;
        }

        public BatchStepExecutionContextDTO build() {
            return instance;
        }
    }
}
