package com.yy.hiyo.record.data;

import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
public class LyricClipInfo implements Serializable {
    public long clipTotalTime;
    public int endLine;
    public int startLine;
    public long startTime;

    public LyricClipInfo() {
        this.clipTotalTime = -1;
        this.endLine = -1;
    }

    public String toString() {
        return "startTime: " + this.startTime + " clipTotalTime： " + this.clipTotalTime + " startLine:  " + this.startLine + " endLine:  " + this.endLine;
    }
}
