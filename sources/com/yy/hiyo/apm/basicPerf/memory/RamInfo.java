package com.yy.hiyo.apm.basicPerf.memory;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class RamInfo {
    private long availMemKb;
    private boolean isLowMemory;
    private long lowMemThresholdKb;
    private long totalMemKb;

    public RamInfo() {
    }

    public final long getAvailMemKb() {
        return this.availMemKb;
    }

    public final long getLowMemThresholdKb() {
        return this.lowMemThresholdKb;
    }

    public final long getTotalMemKb() {
        return this.totalMemKb;
    }

    public final boolean isLowMemory() {
        return this.isLowMemory;
    }

    public final void setAvailMemKb(long r1) {
        this.availMemKb = r1;
    }

    public final void setLowMemThresholdKb(long r1) {
        this.lowMemThresholdKb = r1;
    }

    public final void setLowMemory(boolean r1) {
        this.isLowMemory = r1;
    }

    public final void setTotalMemKb(long r1) {
        this.totalMemKb = r1;
    }

    @NotNull
    public String toString() {
        return "RamMemoryInfo{availMem=" + this.availMemKb + ", totalMem=" + this.totalMemKb + ", lowMemThreshold=" + this.lowMemThresholdKb + ", isLowMemory=" + this.isLowMemory + '}';
    }
}
