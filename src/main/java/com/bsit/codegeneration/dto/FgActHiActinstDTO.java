package com.bsit.codegeneration.dto;

public class FgActHiActinstDTO {

    private String ID;

    private String parentActInstID;

    private String procDefKey;

    private String procDefID;

    private String procInstID;

    private String executionID;

    private String actID;

    private String taskID;

    private String callProcInstID;

    private String callCaseInstID;

    private String actName;

    private String actType;

    private String assignee;

    private String startTime;

    private String endTime;

    private Long duration;

    private Long actInstState;

    private Long sequenceCounter;

    private String tenantID;

    private String rootProcInstID;

    private String removalTime;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getParentActInstID() {
        return parentActInstID;
    }

    public void setParentActInstID(String parentActInstID) {
        this.parentActInstID = parentActInstID;
    }

    public String getProcDefKey() {
        return procDefKey;
    }

    public void setProcDefKey(String procDefKey) {
        this.procDefKey = procDefKey;
    }

    public String getProcDefID() {
        return procDefID;
    }

    public void setProcDefID(String procDefID) {
        this.procDefID = procDefID;
    }

    public String getProcInstID() {
        return procInstID;
    }

    public void setProcInstID(String procInstID) {
        this.procInstID = procInstID;
    }

    public String getExecutionID() {
        return executionID;
    }

    public void setExecutionID(String executionID) {
        this.executionID = executionID;
    }

    public String getActID() {
        return actID;
    }

    public void setActID(String actID) {
        this.actID = actID;
    }

    public String getTaskID() {
        return taskID;
    }

    public void setTaskID(String taskID) {
        this.taskID = taskID;
    }

    public String getCallProcInstID() {
        return callProcInstID;
    }

    public void setCallProcInstID(String callProcInstID) {
        this.callProcInstID = callProcInstID;
    }

    public String getCallCaseInstID() {
        return callCaseInstID;
    }

    public void setCallCaseInstID(String callCaseInstID) {
        this.callCaseInstID = callCaseInstID;
    }

    public String getActName() {
        return actName;
    }

    public void setActName(String actName) {
        this.actName = actName;
    }

    public String getActType() {
        return actType;
    }

    public void setActType(String actType) {
        this.actType = actType;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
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

    public Long getDuration() {
        return duration;
    }

    public void setDuration(Long duration) {
        this.duration = duration;
    }

    public Long getActInstState() {
        return actInstState;
    }

    public void setActInstState(Long actInstState) {
        this.actInstState = actInstState;
    }

    public Long getSequenceCounter() {
        return sequenceCounter;
    }

    public void setSequenceCounter(Long sequenceCounter) {
        this.sequenceCounter = sequenceCounter;
    }

    public String getTenantID() {
        return tenantID;
    }

    public void setTenantID(String tenantID) {
        this.tenantID = tenantID;
    }

    public String getRootProcInstID() {
        return rootProcInstID;
    }

    public void setRootProcInstID(String rootProcInstID) {
        this.rootProcInstID = rootProcInstID;
    }

    public String getRemovalTime() {
        return removalTime;
    }

    public void setRemovalTime(String removalTime) {
        this.removalTime = removalTime;
    }

    public static class Builder {

        private FgActHiActinstDTO instance = new FgActHiActinstDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder parentActInstID(String parentActInstID) {
            instance.setParentActInstID(parentActInstID);
            return this;
        }

        public Builder procDefKey(String procDefKey) {
            instance.setProcDefKey(procDefKey);
            return this;
        }

        public Builder procDefID(String procDefID) {
            instance.setProcDefID(procDefID);
            return this;
        }

        public Builder procInstID(String procInstID) {
            instance.setProcInstID(procInstID);
            return this;
        }

        public Builder executionID(String executionID) {
            instance.setExecutionID(executionID);
            return this;
        }

        public Builder actID(String actID) {
            instance.setActID(actID);
            return this;
        }

        public Builder taskID(String taskID) {
            instance.setTaskID(taskID);
            return this;
        }

        public Builder callProcInstID(String callProcInstID) {
            instance.setCallProcInstID(callProcInstID);
            return this;
        }

        public Builder callCaseInstID(String callCaseInstID) {
            instance.setCallCaseInstID(callCaseInstID);
            return this;
        }

        public Builder actName(String actName) {
            instance.setActName(actName);
            return this;
        }

        public Builder actType(String actType) {
            instance.setActType(actType);
            return this;
        }

        public Builder assignee(String assignee) {
            instance.setAssignee(assignee);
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

        public Builder duration(Long duration) {
            instance.setDuration(duration);
            return this;
        }

        public Builder actInstState(Long actInstState) {
            instance.setActInstState(actInstState);
            return this;
        }

        public Builder sequenceCounter(Long sequenceCounter) {
            instance.setSequenceCounter(sequenceCounter);
            return this;
        }

        public Builder tenantID(String tenantID) {
            instance.setTenantID(tenantID);
            return this;
        }

        public Builder rootProcInstID(String rootProcInstID) {
            instance.setRootProcInstID(rootProcInstID);
            return this;
        }

        public Builder removalTime(String removalTime) {
            instance.setRemovalTime(removalTime);
            return this;
        }

        public FgActHiActinstDTO build() {
            return instance;
        }
    }
}
