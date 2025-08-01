package com.bsit.codegeneration.dto;

public class FgActHiCaseinstDTO {

    private String ID;

    private String caseInstID;

    private String businessKey;

    private String caseDefID;

    private String createTime;

    private String closeTime;

    private Long duration;

    private Long state;

    private String createUserID;

    private String superCaseInstanceID;

    private String superProcessInstanceID;

    private String tenantID;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCaseInstID() {
        return caseInstID;
    }

    public void setCaseInstID(String caseInstID) {
        this.caseInstID = caseInstID;
    }

    public String getBusinessKey() {
        return businessKey;
    }

    public void setBusinessKey(String businessKey) {
        this.businessKey = businessKey;
    }

    public String getCaseDefID() {
        return caseDefID;
    }

    public void setCaseDefID(String caseDefID) {
        this.caseDefID = caseDefID;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(String closeTime) {
        this.closeTime = closeTime;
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

    public String getCreateUserID() {
        return createUserID;
    }

    public void setCreateUserID(String createUserID) {
        this.createUserID = createUserID;
    }

    public String getSuperCaseInstanceID() {
        return superCaseInstanceID;
    }

    public void setSuperCaseInstanceID(String superCaseInstanceID) {
        this.superCaseInstanceID = superCaseInstanceID;
    }

    public String getSuperProcessInstanceID() {
        return superProcessInstanceID;
    }

    public void setSuperProcessInstanceID(String superProcessInstanceID) {
        this.superProcessInstanceID = superProcessInstanceID;
    }

    public String getTenantID() {
        return tenantID;
    }

    public void setTenantID(String tenantID) {
        this.tenantID = tenantID;
    }

    public static class Builder {

        private FgActHiCaseinstDTO instance = new FgActHiCaseinstDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder caseInstID(String caseInstID) {
            instance.setCaseInstID(caseInstID);
            return this;
        }

        public Builder businessKey(String businessKey) {
            instance.setBusinessKey(businessKey);
            return this;
        }

        public Builder caseDefID(String caseDefID) {
            instance.setCaseDefID(caseDefID);
            return this;
        }

        public Builder createTime(String createTime) {
            instance.setCreateTime(createTime);
            return this;
        }

        public Builder closeTime(String closeTime) {
            instance.setCloseTime(closeTime);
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

        public Builder createUserID(String createUserID) {
            instance.setCreateUserID(createUserID);
            return this;
        }

        public Builder superCaseInstanceID(String superCaseInstanceID) {
            instance.setSuperCaseInstanceID(superCaseInstanceID);
            return this;
        }

        public Builder superProcessInstanceID(String superProcessInstanceID) {
            instance.setSuperProcessInstanceID(superProcessInstanceID);
            return this;
        }

        public Builder tenantID(String tenantID) {
            instance.setTenantID(tenantID);
            return this;
        }

        public FgActHiCaseinstDTO build() {
            return instance;
        }
    }
}
