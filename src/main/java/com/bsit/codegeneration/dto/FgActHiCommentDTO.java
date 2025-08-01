package com.bsit.codegeneration.dto;

public class FgActHiCommentDTO {

    private String ID;

    private String type;

    private String time;

    private String userID;

    private String taskID;

    private String procInstID;

    private String action;

    private String message;

    private String fullMsg;

    private String tenantID;

    private String rootProcInstID;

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

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getTaskID() {
        return taskID;
    }

    public void setTaskID(String taskID) {
        this.taskID = taskID;
    }

    public String getProcInstID() {
        return procInstID;
    }

    public void setProcInstID(String procInstID) {
        this.procInstID = procInstID;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getFullMsg() {
        return fullMsg;
    }

    public void setFullMsg(String fullMsg) {
        this.fullMsg = fullMsg;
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

        private FgActHiCommentDTO instance = new FgActHiCommentDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder type(String type) {
            instance.setType(type);
            return this;
        }

        public Builder time(String time) {
            instance.setTime(time);
            return this;
        }

        public Builder userID(String userID) {
            instance.setUserID(userID);
            return this;
        }

        public Builder taskID(String taskID) {
            instance.setTaskID(taskID);
            return this;
        }

        public Builder procInstID(String procInstID) {
            instance.setProcInstID(procInstID);
            return this;
        }

        public Builder action(String action) {
            instance.setAction(action);
            return this;
        }

        public Builder message(String message) {
            instance.setMessage(message);
            return this;
        }

        public Builder fullMsg(String fullMsg) {
            instance.setFullMsg(fullMsg);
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

        public FgActHiCommentDTO build() {
            return instance;
        }
    }
}
