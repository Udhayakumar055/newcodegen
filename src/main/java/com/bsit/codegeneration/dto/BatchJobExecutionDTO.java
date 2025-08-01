package com.bsit.codegeneration.dto;

import java.util.List;

public class BatchJobExecutionDTO {

    private BatchJobInstanceDTO jobInstance;

    private BatchJobExecutionContextDTO jobExecution;

    private BatchStepExecutionContextDTO stepExecution;

    private Long version;

    private String createTime;

    private String startTime;

    private String endTime;

    private String status;

    private String exitCode;

    private String exitMessage;

    private String lastUpdated;

    private String jobConfigurationLocation;

    private List<BatchJobExecutionContextDTO> batchJobExecutionContextList;

    private List<BatchJobExecutionParamsDTO> batchJobExecutionParamsList;

    private List<BatchStepExecutionDTO> batchStepExecutionList;

    public BatchJobInstanceDTO getJobInstance() {
        return jobInstance;
    }

    public void setJobInstance(BatchJobInstanceDTO jobInstance) {
        this.jobInstance = jobInstance;
    }

    public BatchJobExecutionContextDTO getJobExecution() {
        return jobExecution;
    }

    public void setJobExecution(BatchJobExecutionContextDTO jobExecution) {
        this.jobExecution = jobExecution;
    }

    public BatchStepExecutionContextDTO getStepExecution() {
        return stepExecution;
    }

    public void setStepExecution(BatchStepExecutionContextDTO stepExecution) {
        this.stepExecution = stepExecution;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getExitCode() {
        return exitCode;
    }

    public void setExitCode(String exitCode) {
        this.exitCode = exitCode;
    }

    public String getExitMessage() {
        return exitMessage;
    }

    public void setExitMessage(String exitMessage) {
        this.exitMessage = exitMessage;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getJobConfigurationLocation() {
        return jobConfigurationLocation;
    }

    public void setJobConfigurationLocation(String jobConfigurationLocation) {
        this.jobConfigurationLocation = jobConfigurationLocation;
    }

    public List<BatchJobExecutionContextDTO> getBatchJobExecutionContextList() {
        return batchJobExecutionContextList;
    }

    public void setBatchJobExecutionContextList(List<BatchJobExecutionContextDTO> batchJobExecutionContextList) {
        this.batchJobExecutionContextList = batchJobExecutionContextList;
    }

    public List<BatchJobExecutionParamsDTO> getBatchJobExecutionParamsList() {
        return batchJobExecutionParamsList;
    }

    public void setBatchJobExecutionParamsList(List<BatchJobExecutionParamsDTO> batchJobExecutionParamsList) {
        this.batchJobExecutionParamsList = batchJobExecutionParamsList;
    }

    public List<BatchStepExecutionDTO> getBatchStepExecutionList() {
        return batchStepExecutionList;
    }

    public void setBatchStepExecutionList(List<BatchStepExecutionDTO> batchStepExecutionList) {
        this.batchStepExecutionList = batchStepExecutionList;
    }

    public static class Builder {

        private BatchJobExecutionDTO instance = new BatchJobExecutionDTO();;

        public Builder jobInstance(BatchJobInstanceDTO jobInstance) {
            instance.setJobInstance(jobInstance);
            return this;
        }

        public Builder jobExecution(BatchJobExecutionContextDTO jobExecution) {
            instance.setJobExecution(jobExecution);
            return this;
        }

        public Builder stepExecution(BatchStepExecutionContextDTO stepExecution) {
            instance.setStepExecution(stepExecution);
            return this;
        }

        public Builder version(Long version) {
            instance.setVersion(version);
            return this;
        }

        public Builder createTime(String createTime) {
            instance.setCreateTime(createTime);
            return this;
        }

        public Builder startTime(String startTime) {
            instance.setStartTime(startTime);
            return this;
        }

        public Builder endTime(String endTime) {
            instance.setEndTime(endTime);
            return this;
        }

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder exitCode(String exitCode) {
            instance.setExitCode(exitCode);
            return this;
        }

        public Builder exitMessage(String exitMessage) {
            instance.setExitMessage(exitMessage);
            return this;
        }

        public Builder lastUpdated(String lastUpdated) {
            instance.setLastUpdated(lastUpdated);
            return this;
        }

        public Builder jobConfigurationLocation(String jobConfigurationLocation) {
            instance.setJobConfigurationLocation(jobConfigurationLocation);
            return this;
        }

        public Builder batchJobExecutionContextList(List<BatchJobExecutionContextDTO> batchJobExecutionContextList) {
            instance.setBatchJobExecutionContextList(batchJobExecutionContextList);
            return this;
        }

        public Builder batchJobExecutionParamsList(List<BatchJobExecutionParamsDTO> batchJobExecutionParamsList) {
            instance.setBatchJobExecutionParamsList(batchJobExecutionParamsList);
            return this;
        }

        public Builder batchStepExecutionList(List<BatchStepExecutionDTO> batchStepExecutionList) {
            instance.setBatchStepExecutionList(batchStepExecutionList);
            return this;
        }

        public BatchJobExecutionDTO build() {
            return instance;
        }
    }
}
