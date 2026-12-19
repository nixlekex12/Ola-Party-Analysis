package com.zing.zalo.devicetrackingsdk.model;

import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class SDKIDInfo {
    private String privateKey;
    private String sdkId;

    public SDKIDInfo() {
    }

    public String getPrivateKey() {
        return this.privateKey;
    }

    public String getSdkId() {
        return this.sdkId;
    }

    public void setPrivateKey(String r1) {
        this.privateKey = r1;
    }

    public void setSdkId(String r1) {
        this.sdkId = r1;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "sdkid: %s, privateKey: %s", new Object[]{this.sdkId, this.privateKey});
    }
}
