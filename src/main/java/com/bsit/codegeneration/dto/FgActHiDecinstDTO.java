package com.bsit.codegeneration.dto;

public class FgActHiDecinstDTO {

    private String ID;

    private String decDefID;

    private String decDefKey;

    private String decDefName;

    private String procDefKey;

    private String procDefID;

    private String procInstID;

    private String caseDefKey;

    private String caseDefID;

    private String caseInstID;

    private String actInstID;

    private String actID;

    private String evalTime;

    private Long collectValue;

    private String userID;

    private String rootDecInstID;

    private String decReqID;

    private String decReqKey;

    private String tenantID;

    private String rootProcInstID;

    private String removalTime;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getDecDefID() {
        return decDefID;
    }

    public void setDecDefID(String decDefID) {
        this.decDefID = decDefID;
    }

    public String getDecDefKey() {
        return decDefKey;
    }

    public void setDecDefKey(String decDefKey) {
        this.decDefKey = decDefKey;
    }

    public String getDecDefName() {
        return decDefName;
    }

    public void setDecDefName(String decDefName) {
        this.decDefName = decDefName;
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

    public String getCaseDefKey() {
        return caseDefKey;
    }

    public void setCaseDefKey(String caseDefKey) {
        this.caseDefKey = caseDefKey;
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

    public String getActInstID() {
        return actInstID;
    }

    public void setActInstID(String actInstID) {
        this.actInstID = actInstID;
    }

    public String getActID() {
        return actID;
    }

    public void setActID(String actID) {
        this.actID = actID;
    }

    public String getEvalTime() {
        return evalTime;
    }

    public void setEvalTime(String evalTime) {
        this.evalTime = evalTime;
    }

    public Long getCollectValue() {
        return collectValue;
    }

    public void setCollectValue(Long collectValue) {
        this.collectValue = collectValue;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getRootDecInstID() {
        return rootDecInstID;
    }

    public void setRootDecInstID(String rootDecInstID) {
        this.rootDecInstID = rootDecInstID;
    }

    public String getDecReqID() {
        return decReqID;
    }

    public void setDecReqID(String decReqID) {
        this.decReqID = decReqID;
    }

    public String getDecReqKey() {
        return decReqKey;
    }

    public void setDecReqKey(String decReqKey) {
        this.decReqKey = decReqKey;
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

        private FgActHiDecinstDTO instance = new FgActHiDecinstDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder decDefID(String decDefID) {
            instance.setDecDefID(decDefID);
            return this;
        }

        public Builder decDefKey(String decDefKey) {
            instance.setDecDefKey(decDefKey);
            return this;
        }

        public Builder decDefName(String decDefName) {
            instance.setDecDefName(decDefName);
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

        public Builder caseDefKey(String caseDefKey) {
            instance.setCaseDefKey(caseDefKey);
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

        public Builder actInstID(String actInstID) {
            instance.setActInstID(actInstID);
            return this;
        }

        public Builder actID(String actID) {
            instance.setActID(actID);
            return this;
        }

        public Builder evalTime(String evalTime) {
            instance.setEvalTime(evalTime);
            return this;
        }

        public Builder collectValue(Long collectValue) {
            instance.setCollectValue(collectValue);
            return this;
        }

        public Builder userID(String userID) {
            instance.setUserID(userID);
            return this;
        }

        public Builder rootDecInstID(String rootDecInstID) {
            instance.setRootDecInstID(rootDecInstID);
            return this;
        }

        public Builder decReqID(String decReqID) {
            instance.setDecReqID(decReqID);
            return this;
        }

        public Builder decReqKey(String decReqKey) {
            instance.setDecReqKey(decReqKey);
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

        public FgActHiDecinstDTO build() {
            return instance;
        }
    }
}
