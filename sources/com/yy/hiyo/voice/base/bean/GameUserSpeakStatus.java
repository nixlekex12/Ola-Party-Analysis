package com.yy.hiyo.voice.base.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class GameUserSpeakStatus {
    int index;
    public int state;
    public long uid;

    public GameUserSpeakStatus(long r2, int r4) {
        this.index = -1;
        this.uid = r2;
        this.state = r4;
    }

    public int getIndex() {
        return this.index;
    }

    public int getStatus() {
        return this.state;
    }

    public long getUid() {
        return this.uid;
    }

    public void setIndex(int r1) {
        this.index = r1;
    }

    public void setStatus(int r1) {
        this.state = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public String toString() {
        return "GameUserSpeakStatus{uid=" + this.uid + ", state=" + this.state + ", index=" + this.index + '}';
    }
}
