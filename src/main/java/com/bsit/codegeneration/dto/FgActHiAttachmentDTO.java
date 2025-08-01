package com.bsit.codegeneration.dto;

public class FgActHiAttachmentDTO {

    private String ID;

    private Long rev;

    private String userID;

    private String name;

    private String description;

    private String type;

    private String taskID;

    private String procInstID;

    private String URL;

    private String contentID;

    private String tenantID;

    private String createTime;

    private String rootProcInstID;

    private String removalTime;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Long getRev() {
        return rev;
    }

    public void setRev(Long rev) {
        this.rev = rev;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getURL() {
        return URL;
    }

    public void setURL(String URL) {
        this.URL = URL;
    }

    public String getContentID() {
        return contentID;
    }

    public void setContentID(String contentID) {
        this.contentID = contentID;
    }

    public String getTenantID() {
        return tenantID;
    }

    public void setTenantID(String tenantID) {
        this.tenantID = tenantID;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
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

        private FgActHiAttachmentDTO instance = new FgActHiAttachmentDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder rev(Long rev) {
            instance.setRev(rev);
            return this;
        }

        public Builder userID(String userID) {
            instance.setUserID(userID);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder type(String type) {
            instance.setType(type);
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

        public Builder URL(String URL) {
            instance.setURL(URL);
            return this;
        }

        public Builder contentID(String contentID) {
            instance.setContentID(contentID);
            return this;
        }

        public Builder tenantID(String tenantID) {
            instance.setTenantID(tenantID);
            return this;
        }

        public Builder createTime(String createTime) {
            instance.setCreateTime(createTime);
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

        public FgActHiAttachmentDTO build() {
            return instance;
        }
    }
}
