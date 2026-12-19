package com.yy.hiyo.voice.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class UserSpeakStatus extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "state")
    private int state;
    private long uid;

    public UserSpeakStatus(long r1, int r3) {
        this.uid = r1;
        this.state = r3;
    }

    public int getStatus() {
        return this.state;
    }

    public long getUid() {
        return this.uid;
    }

    public void setStatus(int r2) {
        setValue("state", Integer.valueOf(r2));
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
