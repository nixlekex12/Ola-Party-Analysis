package com.yy.hiyo.apm.basicPerf.memory;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class HeapInfo {
    private long allocatedKb;
    private long freeMemKb;
    private long maxMemKb;

    public HeapInfo() {
    }

    public final long getAllocatedKb() {
        return this.allocatedKb;
    }

    public final long getFreeMemKb() {
        return this.freeMemKb;
    }

    public final long getMaxMemKb() {
        return this.maxMemKb;
    }

    public final void setAllocatedKb(long r1) {
        this.allocatedKb = r1;
    }

    public final void setFreeMemKb(long r1) {
        this.freeMemKb = r1;
    }

    public final void setMaxMemKb(long r1) {
        this.maxMemKb = r1;
    }

    @NotNull
    public String toString() {
        return "HeapInfo{freeMemKb=" + this.freeMemKb + ", maxMemKb=" + this.maxMemKb + ", allocatedKb=" + this.allocatedKb + '}';
    }
}
