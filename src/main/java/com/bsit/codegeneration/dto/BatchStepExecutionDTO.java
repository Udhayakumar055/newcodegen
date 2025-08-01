package com.bsit.codegeneration.dto;

import java.util.List;

public class BatchStepExecutionDTO {

    private BatchJobExecutionDTO jobExecution;

    private BatchStepExecutionContextDTO stepExecution;

    private Long version;

    private String stepName;

    private String createTime;

    private String startTime;

    private String endTime;

    private String status;

    private Long commitCount;

    private Long readCount;

    private Long filterCount;

    private Long writeCount;

    private Long readSkipCount;

    private Long writeSkipCount;

    private Long processSkipCount;

    private Long rollbackCount;

    private String exitCode;

    private String exitMessage;

    private String lastUpdated;

    private List<BatchStepExecutionContextDTO> batchStepExecutionContextList;

    public BatchJobExecutionDTO getJobExecution() {
        return jobExecution;
    }

    public void setJobExecution(BatchJobExecutionDTO jobExecution) {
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

    public String getStepName() {
        return stepName;
    }

    public void setStepName(String stepName) {
        this.stepName = stepName;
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

    public Long getCommitCount() {
        return commitCount;
    }

    public void setCommitCount(Long commitCount) {
        this.commitCount = commitCount;
    }

    public Long getReadCount() {
        return readCount;
    }

    public void setReadCount(Long readCount) {
        this.readCount = readCount;
    }

    public Long getFilterCount() {
        return filterCount;
    }

    public void setFilterCount(Long filterCount) {
        this.filterCount = filterCount;
    }

    public Long getWriteCount() {
        return writeCount;
    }

    public void setWriteCount(Long writeCount) {
        this.writeCount = writeCount;
    }

    public Long getReadSkipCount() {
        return readSkipCount;
    }

    public void setReadSkipCount(Long readSkipCount) {
        this.readSkipCount = readSkipCount;
    }

    public Long getWriteSkipCount() {
        return writeSkipCount;
    }

    public void setWriteSkipCount(Long writeSkipCount) {
        this.writeSkipCount = writeSkipCount;
    }

    public Long getProcessSkipCount() {
        return processSkipCount;
    }

    public void setProcessSkipCount(Long processSkipCount) {
        this.processSkipCount = processSkipCount;
    }

    public Long getRollbackCount() {
        return rollbackCount;
    }

    public void setRollbackCount(Long rollbackCount) {
        this.rollbackCount = rollbackCount;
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

    public List<BatchStepExecutionContextDTO> getBatchStepExecutionContextList() {
        return batchStepExecutionContextList;
    }

    public void setBatchStepExecutionContextList(List<BatchStepExecutionContextDTO> batchStepExecutionContextList) {
        this.batchStepExecutionContextList = batchStepExecutionContextList;
    }

    public static class Builder {

        private BatchStepExecutionDTO instance = new BatchStepExecutionDTO();;

        public Builder jobExecution(BatchJobExecutionDTO jobExecution) {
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

        public Builder stepName(String stepName) {
            instance.setStepName(stepName);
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

        public Builder commitCount(Long commitCount) {
            instance.setCommitCount(commitCount);
            return this;
        }

        public Builder readCount(Long readCount) {
            instance.setReadCount(readCount);
            return this;
        }

        public Builder filterCount(Long filterCount) {
            instance.setFilterCount(filterCount);
            return this;
        }

        public Builder writeCount(Long writeCount) {
            instance.setWriteCount(writeCount);
            return this;
        }

        public Builder readSkipCount(Long readSkipCount) {
            instance.setReadSkipCount(readSkipCount);
            return this;
        }

        public Builder writeSkipCount(Long writeSkipCount) {
            instance.setWriteSkipCount(writeSkipCount);
            return this;
        }

        public Builder processSkipCount(Long processSkipCount) {
            instance.setProcessSkipCount(processSkipCount);
            return this;
        }

        public Builder rollbackCount(Long rollbackCount) {
            instance.setRollbackCount(rollbackCount);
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

        public Builder batchStepExecutionContextList(List<BatchStepExecutionContextDTO> batchStepExecutionContextList) {
            instance.setBatchStepExecutionContextList(batchStepExecutionContextList);
            return this;
        }

        public BatchStepExecutionDTO build() {
            return instance;
        }
    }
}
