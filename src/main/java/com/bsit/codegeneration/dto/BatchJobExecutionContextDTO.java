package com.bsit.codegeneration.dto;

public class BatchJobExecutionContextDTO {

    private BatchJobExecutionDTO jobExecution;

    private String shortContext;

    private String serializedContext;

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

        private BatchJobExecutionContextDTO instance = new BatchJobExecutionContextDTO();;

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

        public BatchJobExecutionContextDTO build() {
            return instance;
        }
    }
}
