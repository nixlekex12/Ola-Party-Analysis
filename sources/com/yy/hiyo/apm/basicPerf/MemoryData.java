package com.yy.hiyo.apm.basicPerf;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class MemoryData {
    private final long availMem;
    private final int pss;
    private final long totalMem;

    public MemoryData(int r1, long r2, long r4) {
        this.pss = r1;
        this.availMem = r2;
        this.totalMem = r4;
    }

    public static /* synthetic */ MemoryData copy$default(MemoryData r2, int r3, long r4, long r6, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r3 = r2.pss;
    L6:
        if ((r8 & 2) == 0) goto L8;
        r4 = r2.availMem;
    L8:
        long r0 = r4;
        if ((r8 & 4) == 0) goto L11;
        r6 = r2.totalMem;
    L11:
        int r5 = r3;
        return r2.copy(r5, r0, r6);
    }

    public final int component1() {
        return this.pss;
    }

    public final long component2() {
        return this.availMem;
    }

    public final long component3() {
        return this.totalMem;
    }

    @NotNull
    public final MemoryData copy(int r8, long r9, long r11) {
        return new MemoryData(r8, r9, r11);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MemoryData) == true) goto L8;
        return false;
    L8:
        MemoryData r9 = (MemoryData) r8;
        if (this.pss == r9.pss) goto L12;
        return false;
    L12:
        if (this.availMem == r9.availMem) goto L15;
        return false;
    L15:
        if (this.totalMem == r9.totalMem) goto L17;
        return false;
    L17:
        return true;
    }

    public final long getAvailMem() {
        return this.availMem;
    }

    public final int getPss() {
        return this.pss;
    }

    public final long getTotalMem() {
        return this.totalMem;
    }

    public int hashCode() {
        return (((this.pss * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.availMem)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.totalMem);
    }

    @NotNull
    public String toString() {
        return "MemoryData(pss=" + this.pss + ", availMem=" + this.availMem + ", totalMem=" + this.totalMem + ')';
    }
}
