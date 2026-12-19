package com.yy.hiyo.apm.basicPerf.memory;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class DiffRamInfo extends RamInfo {
    private long consumeMemKb;

    public DiffRamInfo() {
    }

    public final long getConsumeMemKb() {
        return this.consumeMemKb;
    }

    public final void setConsumeMemKb(long r1) {
        this.consumeMemKb = r1;
    }

    @Override // com.yy.hiyo.apm.basicPerf.memory.RamInfo
    @NotNull
    public String toString() {
        return "DiffRamInfo{consumeMemKb=" + this.consumeMemKb + ", totalMemKb=" + getTotalMemKb() + ", lowMemThresholdKb=" + getLowMemThresholdKb() + ", isLowMemory=" + isLowMemory() + '}';
    }
}
