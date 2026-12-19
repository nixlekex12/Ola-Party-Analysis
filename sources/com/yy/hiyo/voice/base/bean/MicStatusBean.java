package com.yy.hiyo.voice.base.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class MicStatusBean {
    int index;
    int state;
    Long uid;

    public MicStatusBean(Long r2, int r3) {
        this.index = -1;
        this.uid = r2;
        this.state = r3;
    }

    public int getIndex() {
        return this.index;
    }

    public int getStatus() {
        return this.state;
    }

    public Long getUid() {
        return this.uid;
    }

    public void setIndex(int r1) {
        this.index = r1;
    }

    public void setStatus(int r1) {
        this.state = r1;
    }

    public String toString() {
        return "MicStatusBean{index=" + this.index + "uid=" + this.uid + ", state=" + this.state + '}';
    }
}
