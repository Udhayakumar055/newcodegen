package com.bsit.codegeneration.dto;

import java.util.List;

public class BatchJobInstanceDTO {

    private Long jobInstanceID;

    private Long version;

    private String jobName;

    private String jobKey;

    private List<BatchJobExecutionDTO> batchJobExecutionList;

    public Long getJobInstanceID() {
        return jobInstanceID;
    }

    public void setJobInstanceID(Long jobInstanceID) {
        this.jobInstanceID = jobInstanceID;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getJobKey() {
        return jobKey;
    }

    public void setJobKey(String jobKey) {
        this.jobKey = jobKey;
    }

    public List<BatchJobExecutionDTO> getBatchJobExecutionList() {
        return batchJobExecutionList;
    }

    public void setBatchJobExecutionList(List<BatchJobExecutionDTO> batchJobExecutionList) {
        this.batchJobExecutionList = batchJobExecutionList;
    }

    public static class Builder {

        private BatchJobInstanceDTO instance = new BatchJobInstanceDTO();;

        public Builder jobInstanceID(Long jobInstanceID) {
            instance.setJobInstanceID(jobInstanceID);
            return this;
        }

        public Builder version(Long version) {
            instance.setVersion(version);
            return this;
        }

        public Builder jobName(String jobName) {
            instance.setJobName(jobName);
            return this;
        }

        public Builder jobKey(String jobKey) {
            instance.setJobKey(jobKey);
            return this;
        }

        public Builder batchJobExecutionList(List<BatchJobExecutionDTO> batchJobExecutionList) {
            instance.setBatchJobExecutionList(batchJobExecutionList);
            return this;
        }

        public BatchJobInstanceDTO build() {
            return instance;
        }
    }
}
