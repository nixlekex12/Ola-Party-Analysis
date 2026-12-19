package com.heytap.mcssdk.mode;

/* JADX INFO: loaded from: classes3.dex */
public class SubscribeResult {
    private String mContent;
    private String mSubscribeId;

    public SubscribeResult() {
    }

    public String getContent() {
        return this.mContent;
    }

    public String getSubscribeId() {
        return this.mSubscribeId;
    }

    public void setContent(String r1) {
        this.mContent = r1;
    }

    public void setSubscribeId(String r1) {
        this.mSubscribeId = r1;
    }

    public String toString() {
        return "SubscribeResult{mSubscribeId='" + this.mSubscribeId + "', mContent='" + this.mContent + "'}";
    }
}
