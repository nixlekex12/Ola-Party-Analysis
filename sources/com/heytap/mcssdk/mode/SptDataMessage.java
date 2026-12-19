package com.heytap.mcssdk.mode;

/* JADX INFO: loaded from: classes3.dex */
public class SptDataMessage extends Message {
    private String mAppID;
    private String mContent;
    private String mDescription;
    private String mGlobalID;

    public SptDataMessage() {
    }

    public String getAppID() {
        return this.mAppID;
    }

    public String getContent() {
        return this.mContent;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getGlobalID() {
        return this.mGlobalID;
    }

    @Override // com.heytap.mcssdk.mode.Message
    public int getType() {
        return 4103;
    }

    public void setAppID(String r1) {
        this.mAppID = r1;
    }

    public void setContent(String r1) {
        this.mContent = r1;
    }

    public void setDescription(String r1) {
        this.mDescription = r1;
    }

    public void setGlobalID(String r1) {
        this.mGlobalID = r1;
    }

    public String toString() {
        return "SptDataMessage{mGlobalID='" + this.mGlobalID + "', mContent='" + this.mContent + "', mDescription='" + this.mDescription + "', mAppID='" + this.mAppID + "'}";
    }
}
