package com.bsit.codegeneration.dto;

public class FgActHiCaseactinstDTO {

    private String ID;

    private String parentActInstID;

    private String caseDefID;

    private String caseInstID;

    private String caseActID;

    private String taskID;

    private String callProcInstID;

    private String callCaseInstID;

    private String caseActName;

    private String caseActType;

    private String createTime;

    private String endTime;

    private Long duration;

    private Long state;

    private Long required;

    private String tenantID;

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

    public String getCaseDefID() {
        return caseDefID;
    }

    public void setCaseDefID(String caseDefID) {
        this.caseDefID = caseDefID;
    }

    public String getCaseInstID() {
        return caseInstID;
    }

    public void setCaseInstID(String caseInstID) {
        this.caseInstID = caseInstID;
    }

    public String getCaseActID() {
        return caseActID;
    }

    public void setCaseActID(String caseActID) {
        this.caseActID = caseActID;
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

    public String getCaseActName() {
        return caseActName;
    }

    public void setCaseActName(String caseActName) {
        this.caseActName = caseActName;
    }

    public String getCaseActType() {
        return caseActType;
    }

    public void setCaseActType(String caseActType) {
        this.caseActType = caseActType;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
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

    public Long getState() {
        return state;
    }

    public void setState(Long state) {
        this.state = state;
    }

    public Long getRequired() {
        return required;
    }

    public void setRequired(Long required) {
        this.required = required;
    }

    public String getTenantID() {
        return tenantID;
    }

    public void setTenantID(String tenantID) {
        this.tenantID = tenantID;
    }

    public static class Builder {

        private FgActHiCaseactinstDTO instance = new FgActHiCaseactinstDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder parentActInstID(String parentActInstID) {
            instance.setParentActInstID(parentActInstID);
            return this;
        }

        public Builder caseDefID(String caseDefID) {
            instance.setCaseDefID(caseDefID);
            return this;
        }

        public Builder caseInstID(String caseInstID) {
            instance.setCaseInstID(caseInstID);
            return this;
        }

        public Builder caseActID(String caseActID) {
            instance.setCaseActID(caseActID);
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

        public Builder caseActName(String caseActName) {
            instance.setCaseActName(caseActName);
            return this;
        }

        public Builder caseActType(String caseActType) {
            instance.setCaseActType(caseActType);
            return this;
        }

        public Builder createTime(String createTime) {
            instance.setCreateTime(createTime);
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

        public Builder state(Long state) {
            instance.setState(state);
            return this;
        }

        public Builder required(Long required) {
            instance.setRequired(required);
            return this;
        }

        public Builder tenantID(String tenantID) {
            instance.setTenantID(tenantID);
            return this;
        }

        public FgActHiCaseactinstDTO build() {
            return instance;
        }
    }
}
