package com.yy.appbase.service.model;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes5.dex */
public class RoomUserMicStatus extends e {

    @KvoFieldAnnotation(name = "micOpen")
    private boolean micOpen;

    @KvoFieldAnnotation(name = "txQuality")
    private int txQuality;

    @KvoFieldAnnotation(name = "uid")
    private long uid;

    public RoomUserMicStatus() {
    }

    public RoomUserMicStatus(long r1, boolean r3) {
        this.uid = r1;
        this.micOpen = r3;
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isMicOpen() {
        return this.micOpen;
    }

    public void reset() {
        setUid(0);
        setMicOpen(false);
    }

    public void setMicOpen(boolean r2) {
        setValue("micOpen", Boolean.valueOf(r2));
    }

    public void setTxQuality(int r2) {
        setValue("txQuality", Integer.valueOf(r2));
    }

    public void setUid(long r1) {
        setValue("uid", Long.valueOf(r1));
    }

    public String toString() {
        return "RoomUserMicStatus{hashCode=" + hashCode() + "uid=" + this.uid + ", micOpen=" + this.micOpen + '}';
    }
}
