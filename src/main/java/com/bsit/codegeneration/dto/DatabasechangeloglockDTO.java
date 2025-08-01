package com.bsit.codegeneration.dto;

public class DatabasechangeloglockDTO {

    private Long ID;

    private Long locked;

    private String lockgranted;

    private String lockedby;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public Long getLocked() {
        return locked;
    }

    public void setLocked(Long locked) {
        this.locked = locked;
    }

    public String getLockgranted() {
        return lockgranted;
    }

    public void setLockgranted(String lockgranted) {
        this.lockgranted = lockgranted;
    }

    public String getLockedby() {
        return lockedby;
    }

    public void setLockedby(String lockedby) {
        this.lockedby = lockedby;
    }

    public static class Builder {

        private DatabasechangeloglockDTO instance = new DatabasechangeloglockDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder locked(Long locked) {
            instance.setLocked(locked);
            return this;
        }

        public Builder lockgranted(String lockgranted) {
            instance.setLockgranted(lockgranted);
            return this;
        }

        public Builder lockedby(String lockedby) {
            instance.setLockedby(lockedby);
            return this;
        }

        public DatabasechangeloglockDTO build() {
            return instance;
        }
    }
}
