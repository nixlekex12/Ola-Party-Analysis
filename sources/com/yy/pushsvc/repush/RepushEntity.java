package com.yy.pushsvc.repush;

import android.content.Intent;

/* JADX INFO: loaded from: classes10.dex */
public class RepushEntity {
    public Intent intent;
    public long msgId;
    public String payload;
    public long pushId;
    public long receiveTime;

    public RepushEntity(long r1, String r3, long r4, long r6, Intent r8) {
        this.receiveTime = r1;
        this.payload = r3;
        this.pushId = r4;
        this.msgId = r6;
        this.intent = r8;
    }
}
