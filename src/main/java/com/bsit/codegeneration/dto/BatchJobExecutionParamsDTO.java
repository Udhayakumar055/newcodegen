package com.bsit.codegeneration.dto;

public class BatchJobExecutionParamsDTO {

    private BatchJobExecutionDTO jobExecution;

    private String parameterName;

    private String parameterType;

    private String parameterValue;

    private String identifying;

    private Long doubleVal;

    private Long longVal;

    private String dateVal;

    private String keyName;

    private String stringVal;

    private String typeCd;

    public BatchJobExecutionDTO getJobExecution() {
        return jobExecution;
    }

    public void setJobExecution(BatchJobExecutionDTO jobExecution) {
        this.jobExecution = jobExecution;
    }

    public String getParameterName() {
        return parameterName;
    }

    public void setParameterName(String parameterName) {
        this.parameterName = parameterName;
    }

    public String getParameterType() {
        return parameterType;
    }

    public void setParameterType(String parameterType) {
        this.parameterType = parameterType;
    }

    public String getParameterValue() {
        return parameterValue;
    }

    public void setParameterValue(String parameterValue) {
        this.parameterValue = parameterValue;
    }

    public String getIdentifying() {
        return identifying;
    }

    public void setIdentifying(String identifying) {
        this.identifying = identifying;
    }

    public Long getDoubleVal() {
        return doubleVal;
    }

    public void setDoubleVal(Long doubleVal) {
        this.doubleVal = doubleVal;
    }

    public Long getLongVal() {
        return longVal;
    }

    public void setLongVal(Long longVal) {
        this.longVal = longVal;
    }

    public String getDateVal() {
        return dateVal;
    }

    public void setDateVal(String dateVal) {
        this.dateVal = dateVal;
    }

    public String getKeyName() {
        return keyName;
    }

    public void setKeyName(String keyName) {
        this.keyName = keyName;
    }

    public String getStringVal() {
        return stringVal;
    }

    public void setStringVal(String stringVal) {
        this.stringVal = stringVal;
    }

    public String getTypeCd() {
        return typeCd;
    }

    public void setTypeCd(String typeCd) {
        this.typeCd = typeCd;
    }

    public static class Builder {

        private BatchJobExecutionParamsDTO instance = new BatchJobExecutionParamsDTO();;

        public Builder jobExecution(BatchJobExecutionDTO jobExecution) {
            instance.setJobExecution(jobExecution);
            return this;
        }

        public Builder parameterName(String parameterName) {
            instance.setParameterName(parameterName);
            return this;
        }

        public Builder parameterType(String parameterType) {
            instance.setParameterType(parameterType);
            return this;
        }

        public Builder parameterValue(String parameterValue) {
            instance.setParameterValue(parameterValue);
            return this;
        }

        public Builder identifying(String identifying) {
            instance.setIdentifying(identifying);
            return this;
        }

        public Builder doubleVal(Long doubleVal) {
            instance.setDoubleVal(doubleVal);
            return this;
        }

        public Builder longVal(Long longVal) {
            instance.setLongVal(longVal);
            return this;
        }

        public Builder dateVal(String dateVal) {
            instance.setDateVal(dateVal);
            return this;
        }

        public Builder keyName(String keyName) {
            instance.setKeyName(keyName);
            return this;
        }

        public Builder stringVal(String stringVal) {
            instance.setStringVal(stringVal);
            return this;
        }

        public Builder typeCd(String typeCd) {
            instance.setTypeCd(typeCd);
            return this;
        }

        public BatchJobExecutionParamsDTO build() {
            return instance;
        }
    }
}
