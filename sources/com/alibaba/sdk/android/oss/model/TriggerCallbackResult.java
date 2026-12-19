package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class TriggerCallbackResult extends OSSResult {
    private String mServerCallbackReturnBody;

    public TriggerCallbackResult() {
    }

    public String getServerCallbackReturnBody() {
        return this.mServerCallbackReturnBody;
    }

    public void setServerCallbackReturnBody(String r1) {
        this.mServerCallbackReturnBody = r1;
    }
}
