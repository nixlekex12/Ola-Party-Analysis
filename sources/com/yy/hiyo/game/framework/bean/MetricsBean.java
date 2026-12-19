package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class MetricsBean {
    int returnCode;
    long time;
    String uri;

    public MetricsBean() {
    }

    public int getReturnCode() {
        return this.returnCode;
    }

    public long getTime() {
        return this.time;
    }

    public String getUri() {
        return this.uri;
    }
}
