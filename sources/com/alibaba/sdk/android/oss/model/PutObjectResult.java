package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class PutObjectResult extends OSSResult {
    private String eTag;
    private String serverCallbackReturnBody;

    public PutObjectResult() {
    }

    public String getETag() {
        return this.eTag;
    }

    public String getServerCallbackReturnBody() {
        return this.serverCallbackReturnBody;
    }

    public void setETag(String r1) {
        this.eTag = r1;
    }

    public void setServerCallbackReturnBody(String r1) {
        this.serverCallbackReturnBody = r1;
    }
}
