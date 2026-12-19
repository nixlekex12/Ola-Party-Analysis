package com.didichuxing.doraemonkit.kit.network.bean;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkRecord implements Serializable {
    public long endTime;
    public String mPlatform;
    public Request mRequest;
    public int mRequestId;
    public Response mResponse;
    public String mResponseBody;
    public long requestLength;
    public long responseLength;
    public long startTime;

    public NetworkRecord() {
    }

    public boolean filter(String r1) {
        return false;
    }

    public boolean isGetRecord() {
        return false;
    }

    public boolean isPostRecord() {
        return false;
    }
}
