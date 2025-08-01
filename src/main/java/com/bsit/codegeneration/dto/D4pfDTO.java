package com.bsit.codegeneration.dto;

public class D4pfDTO {

    private String d4branch;

    private String d4brr;

    private String d4dflg;

    private Long d4dteh;

    private Long d4dte;

    private Long d4brar;

    private Long d4dlm;

    private String mntInBo;

    public String getD4branch() {
        return d4branch;
    }

    public void setD4branch(String d4branch) {
        this.d4branch = d4branch;
    }

    public String getD4brr() {
        return d4brr;
    }

    public void setD4brr(String d4brr) {
        this.d4brr = d4brr;
    }

    public String getD4dflg() {
        return d4dflg;
    }

    public void setD4dflg(String d4dflg) {
        this.d4dflg = d4dflg;
    }

    public Long getD4dteh() {
        return d4dteh;
    }

    public void setD4dteh(Long d4dteh) {
        this.d4dteh = d4dteh;
    }

    public Long getD4dte() {
        return d4dte;
    }

    public void setD4dte(Long d4dte) {
        this.d4dte = d4dte;
    }

    public Long getD4brar() {
        return d4brar;
    }

    public void setD4brar(Long d4brar) {
        this.d4brar = d4brar;
    }

    public Long getD4dlm() {
        return d4dlm;
    }

    public void setD4dlm(Long d4dlm) {
        this.d4dlm = d4dlm;
    }

    public String getMntInBo() {
        return mntInBo;
    }

    public void setMntInBo(String mntInBo) {
        this.mntInBo = mntInBo;
    }

    public static class Builder {

        private D4pfDTO instance = new D4pfDTO();;

        public Builder d4branch(String d4branch) {
            instance.setD4branch(d4branch);
            return this;
        }

        public Builder d4brr(String d4brr) {
            instance.setD4brr(d4brr);
            return this;
        }

        public Builder d4dflg(String d4dflg) {
            instance.setD4dflg(d4dflg);
            return this;
        }

        public Builder d4dteh(Long d4dteh) {
            instance.setD4dteh(d4dteh);
            return this;
        }

        public Builder d4dte(Long d4dte) {
            instance.setD4dte(d4dte);
            return this;
        }

        public Builder d4brar(Long d4brar) {
            instance.setD4brar(d4brar);
            return this;
        }

        public Builder d4dlm(Long d4dlm) {
            instance.setD4dlm(d4dlm);
            return this;
        }

        public Builder mntInBo(String mntInBo) {
            instance.setMntInBo(mntInBo);
            return this;
        }

        public D4pfDTO build() {
            return instance;
        }
    }
}
