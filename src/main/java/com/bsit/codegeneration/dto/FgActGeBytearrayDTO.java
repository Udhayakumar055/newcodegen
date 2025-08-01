package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActGeBytearrayDTO {

    private FgActReDeploymentDTO deployment;

    private FgActRuExtTaskDTO errorDetails;

    private FgActRuJobDTO exceptionStack;

    private FgActRuVariableDTO bytearray;

    private String ID;

    private Long rev;

    private String name;

    private String bytes;

    private Long generated;

    private String tenantID;

    private Long type;

    private String createTime;

    private String rootProcInstID;

    private String removalTime;

    private List<FgActRuExtTaskDTO> fgActRuExtTaskList;

    private List<FgActRuJobDTO> fgActRuJobList;

    private List<FgActRuVariableDTO> fgActRuVariableList;

    public FgActReDeploymentDTO getDeployment() {
        return deployment;
    }

    public void setDeployment(FgActReDeploymentDTO deployment) {
        this.deployment = deployment;
    }

    public FgActRuExtTaskDTO getErrorDetails() {
        return errorDetails;
    }

    public void setErrorDetails(FgActRuExtTaskDTO errorDetails) {
        this.errorDetails = errorDetails;
    }

    public FgActRuJobDTO getExceptionStack() {
        return exceptionStack;
    }

    public void setExceptionStack(FgActRuJobDTO exceptionStack) {
        this.exceptionStack = exceptionStack;
    }

    public FgActRuVariableDTO getBytearray() {
        return bytearray;
    }

    public void setBytearray(FgActRuVariableDTO bytearray) {
        this.bytearray = bytearray;
    }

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBytes() {
        return bytes;
    }

    public void setBytes(String bytes) {
        this.bytes = bytes;
    }

    public Long getGenerated() {
        return generated;
    }

    public void setGenerated(Long generated) {
        this.generated = generated;
    }

    public String getTenantID() {
        return tenantID;
    }

    public void setTenantID(String tenantID) {
        this.tenantID = tenantID;
    }

    public Long getType() {
        return type;
    }

    public void setType(Long type) {
        this.type = type;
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

    public List<FgActRuExtTaskDTO> getFgActRuExtTaskList() {
        return fgActRuExtTaskList;
    }

    public void setFgActRuExtTaskList(List<FgActRuExtTaskDTO> fgActRuExtTaskList) {
        this.fgActRuExtTaskList = fgActRuExtTaskList;
    }

    public List<FgActRuJobDTO> getFgActRuJobList() {
        return fgActRuJobList;
    }

    public void setFgActRuJobList(List<FgActRuJobDTO> fgActRuJobList) {
        this.fgActRuJobList = fgActRuJobList;
    }

    public List<FgActRuVariableDTO> getFgActRuVariableList() {
        return fgActRuVariableList;
    }

    public void setFgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
        this.fgActRuVariableList = fgActRuVariableList;
    }

    public static class Builder {

        private FgActGeBytearrayDTO instance = new FgActGeBytearrayDTO();;

        public Builder deployment(FgActReDeploymentDTO deployment) {
            instance.setDeployment(deployment);
            return this;
        }

        public Builder errorDetails(FgActRuExtTaskDTO errorDetails) {
            instance.setErrorDetails(errorDetails);
            return this;
        }

        public Builder exceptionStack(FgActRuJobDTO exceptionStack) {
            instance.setExceptionStack(exceptionStack);
            return this;
        }

        public Builder bytearray(FgActRuVariableDTO bytearray) {
            instance.setBytearray(bytearray);
            return this;
        }

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder rev(Long rev) {
            instance.setRev(rev);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder bytes(String bytes) {
            instance.setBytes(bytes);
            return this;
        }

        public Builder generated(Long generated) {
            instance.setGenerated(generated);
            return this;
        }

        public Builder tenantID(String tenantID) {
            instance.setTenantID(tenantID);
            return this;
        }

        public Builder type(Long type) {
            instance.setType(type);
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

        public Builder fgActRuExtTaskList(List<FgActRuExtTaskDTO> fgActRuExtTaskList) {
            instance.setFgActRuExtTaskList(fgActRuExtTaskList);
            return this;
        }

        public Builder fgActRuJobList(List<FgActRuJobDTO> fgActRuJobList) {
            instance.setFgActRuJobList(fgActRuJobList);
            return this;
        }

        public Builder fgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
            instance.setFgActRuVariableList(fgActRuVariableList);
            return this;
        }

        public FgActGeBytearrayDTO build() {
            return instance;
        }
    }
}
