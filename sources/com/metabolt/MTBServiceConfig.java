package com.metabolt;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class MTBServiceConfig {
    public String AIModelPath;
    public String accessToken;
    public String appId;
    public Context context;

    public MTBServiceConfig() {
        this.appId = "";
        this.AIModelPath = "";
    }

    public String toString() {
        return "context: " + this.context + ", appId: " + this.appId + ", token: " + this.accessToken + ", model path: " + this.AIModelPath;
    }
}
