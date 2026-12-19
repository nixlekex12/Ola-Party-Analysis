package com.bykv.vk.openvk.preload.geckox.model;

import android.webkit.WebResourceResponse;

/* JADX INFO: loaded from: classes.dex */
public class WebResourceResponseModel {
    int errorType;
    WebResourceResponse webResourceResponse;

    public WebResourceResponseModel(int r1, WebResourceResponse r2) {
        this.errorType = r1;
        this.webResourceResponse = r2;
    }

    public int getMsg() {
        return this.errorType;
    }

    public WebResourceResponse getWebResourceResponse() {
        return this.webResourceResponse;
    }

    public void setMsg(int r1) {
        this.errorType = r1;
    }

    public void setWebResourceResponse(WebResourceResponse r1) {
        this.webResourceResponse = r1;
    }
}
