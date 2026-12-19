package com.yy.hiyo.apm.basicPerf.cpu;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CpuSnapshot implements Serializable {
    public long app;
    public long idle;
    public long ioWait;
    public long system;
    public long total;
    public long user;

    public CpuSnapshot() {
    }

    public CpuSnapshot(long r1, long r3, long r5, long r7, long r9, long r11) {
        this.user = r1;
        this.system = r3;
        this.idle = r5;
        this.ioWait = r7;
        this.total = r9;
        this.app = r11;
    }
}
