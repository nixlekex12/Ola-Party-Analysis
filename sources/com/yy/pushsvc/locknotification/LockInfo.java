package com.yy.pushsvc.locknotification;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class LockInfo implements Serializable {
    public String channelType;
    public String extra;
    public long msgId;
    public String payload;
    public long pushId;

    public LockInfo(long r1, long r3, String r5, String r6, String r7) {
        this.msgId = r1;
        this.pushId = r3;
        this.payload = r5;
        this.channelType = r6;
        this.extra = r7;
    }

    public String toString() {
        return "LockInfo{msgId=" + this.msgId + ", pushId=" + this.pushId + ", payload='" + this.payload + "', channelType='" + this.channelType + "', extra='" + this.extra + "'}";
    }
}
