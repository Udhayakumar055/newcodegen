package com.bsit.codegeneration.dto;

public class FgActHiBatchDTO {

    private String ID;

    private String type;

    private Long totalJobs;

    private Long jobsPerSeed;

    private Long invocationsPerJob;

    private String seedJobDefID;

    private String monitorJobDefID;

    private String batchJobDefID;

    private String tenantID;

    private String startTime;

    private String endTime;

    private String createUserID;

    private String removalTime;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(Long totalJobs) {
        this.totalJobs = totalJobs;
    }

    public Long getJobsPerSeed() {
        return jobsPerSeed;
    }

    public void setJobsPerSeed(Long jobsPerSeed) {
        this.jobsPerSeed = jobsPerSeed;
    }

    public Long getInvocationsPerJob() {
        return invocationsPerJob;
    }

    public void setInvocationsPerJob(Long invocationsPerJob) {
        this.invocationsPerJob = invocationsPerJob;
    }

    public String getSeedJobDefID() {
        return seedJobDefID;
    }

    public void setSeedJobDefID(String seedJobDefID) {
        this.seedJobDefID = seedJobDefID;
    }

    public String getMonitorJobDefID() {
        return monitorJobDefID;
    }

    public void setMonitorJobDefID(String monitorJobDefID) {
        this.monitorJobDefID = monitorJobDefID;
    }

    public String getBatchJobDefID() {
        return batchJobDefID;
    }

    public void setBatchJobDefID(String batchJobDefID) {
        this.batchJobDefID = batchJobDefID;
    }

    public String getTenantID() {
        return tenantID;
    }

    public void setTenantID(String tenantID) {
        this.tenantID = tenantID;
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

    public String getCreateUserID() {
        return createUserID;
    }

    public void setCreateUserID(String createUserID) {
        this.createUserID = createUserID;
    }

    public String getRemovalTime() {
        return removalTime;
    }

    public void setRemovalTime(String removalTime) {
        this.removalTime = removalTime;
    }

    public static class Builder {

        private FgActHiBatchDTO instance = new FgActHiBatchDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder type(String type) {
            instance.setType(type);
            return this;
        }

        public Builder totalJobs(Long totalJobs) {
            instance.setTotalJobs(totalJobs);
            return this;
        }

        public Builder jobsPerSeed(Long jobsPerSeed) {
            instance.setJobsPerSeed(jobsPerSeed);
            return this;
        }

        public Builder invocationsPerJob(Long invocationsPerJob) {
            instance.setInvocationsPerJob(invocationsPerJob);
            return this;
        }

        public Builder seedJobDefID(String seedJobDefID) {
            instance.setSeedJobDefID(seedJobDefID);
            return this;
        }

        public Builder monitorJobDefID(String monitorJobDefID) {
            instance.setMonitorJobDefID(monitorJobDefID);
            return this;
        }

        public Builder batchJobDefID(String batchJobDefID) {
            instance.setBatchJobDefID(batchJobDefID);
            return this;
        }

        public Builder tenantID(String tenantID) {
            instance.setTenantID(tenantID);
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

        public Builder createUserID(String createUserID) {
            instance.setCreateUserID(createUserID);
            return this;
        }

        public Builder removalTime(String removalTime) {
            instance.setRemovalTime(removalTime);
            return this;
        }

        public FgActHiBatchDTO build() {
            return instance;
        }
    }
}
