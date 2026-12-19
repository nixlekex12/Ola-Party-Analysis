package com.yy.hiyo.voice.base.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class MicStatusMsg {
    private boolean mute;
    private long uid;

    public MicStatusMsg() {
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isMute() {
        return this.mute;
    }

    public void setMute(boolean r1) {
        this.mute = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
