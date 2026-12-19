package com.heytap.mcssdk.mode;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Message {
    private String mAppPackage;
    private int mMessageID;
    private String mTaskID;

    public Message() {
        this.mTaskID = "";
    }

    public String getAppPackage() {
        return this.mAppPackage;
    }

    public int getMessageID() {
        return this.mMessageID;
    }

    public String getTaskID() {
        return this.mTaskID;
    }

    public abstract int getType();

    public void setAppPackage(String r1) {
        this.mAppPackage = r1;
    }

    public void setMessageID(int r1) {
        this.mMessageID = r1;
    }

    public void setTaskID(int r1) {
        this.mTaskID = String.valueOf(r1);
    }

    public void setTaskID(String r1) {
        this.mTaskID = r1;
    }
}
