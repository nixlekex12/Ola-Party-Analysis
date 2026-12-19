package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class AppendObjectResult extends OSSResult {
    private long nextPosition;
    private String objectCRC64;

    public AppendObjectResult() {
    }

    public long getNextPosition() {
        return this.nextPosition;
    }

    public String getObjectCRC64() {
        return this.objectCRC64;
    }

    public void setNextPosition(Long r3) {
        this.nextPosition = r3.longValue();
    }

    public void setObjectCRC64(String r1) {
        this.objectCRC64 = r1;
    }
}
