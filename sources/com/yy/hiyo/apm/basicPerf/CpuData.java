package com.yy.hiyo.apm.basicPerf;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class CpuData {
    private final int core;

    @NotNull
    private final String cpuName;

    @NotNull
    private final String cpuTemp;
    private final float cpuUsage;

    @NotNull
    private final List<String> frequencies;
    private final long maxFreq;
    private final long minFreq;

    public CpuData(float r2, @NotNull String r3, @NotNull String r4, int r5, long r6, long r8, @NotNull List<String> r10) {
        Intrinsics.checkNotNullParameter(r3, "cpuName");
        Intrinsics.checkNotNullParameter(r4, "cpuTemp");
        Intrinsics.checkNotNullParameter(r10, "frequencies");
        this.cpuUsage = r2;
        this.cpuName = r3;
        this.cpuTemp = r4;
        this.core = r5;
        this.maxFreq = r6;
        this.minFreq = r8;
        this.frequencies = r10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CpuData copy$default(CpuData r10, float r11, String r12, String r13, int r14, long r15, long r17, List r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        float r1 = r10.cpuUsage;
    L7:
        if ((r20 & 2) == 0) goto L9;
        String r2 = r10.cpuName;
    L11:
        if ((r20 & 4) == 0) goto L13;
        String r3 = r10.cpuTemp;
    L15:
        if ((r20 & 8) == 0) goto L17;
        int r4 = r10.core;
    L19:
        if ((r20 & 16) == 0) goto L21;
        long r5 = r10.maxFreq;
    L23:
        if ((r20 & 32) == 0) goto L25;
        long r7 = r10.minFreq;
    L27:
        if ((r20 & 64) == 0) goto L29;
        List r9 = r10.frequencies;
    L31:
        return r10.copy(r1, r2, r3, r4, r5, r7, r9);
    L29:
        r9 = r19;
        goto L31
    L25:
        r7 = r17;
        goto L27
    L21:
        r5 = r15;
        goto L23
    L17:
        r4 = r14;
        goto L19
    L13:
        r3 = r13;
        goto L15
    L9:
        r2 = r12;
        goto L11
    L5:
        r1 = r11;
        goto L7
    }

    public final float component1() {
        return this.cpuUsage;
    }

    @NotNull
    public final String component2() {
        return this.cpuName;
    }

    @NotNull
    public final String component3() {
        return this.cpuTemp;
    }

    public final int component4() {
        return this.core;
    }

    public final long component5() {
        return this.maxFreq;
    }

    public final long component6() {
        return this.minFreq;
    }

    @NotNull
    public final List<String> component7() {
        return this.frequencies;
    }

    @NotNull
    public final CpuData copy(float r12, @NotNull String r13, @NotNull String r14, int r15, long r16, long r18, @NotNull List<String> r20) {
        Intrinsics.checkNotNullParameter(r13, "cpuName");
        Intrinsics.checkNotNullParameter(r14, "cpuTemp");
        Intrinsics.checkNotNullParameter(r20, "frequencies");
        return new CpuData(r12, r13, r14, r15, r16, r18, r20);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof CpuData) == true) goto L8;
        return false;
    L8:
        CpuData r9 = (CpuData) r8;
        if (Float.compare(this.cpuUsage, r9.cpuUsage) == 0) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.cpuName, r9.cpuName) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.cpuTemp, r9.cpuTemp) == true) goto L18;
        return false;
    L18:
        if (this.core == r9.core) goto L21;
        return false;
    L21:
        if (this.maxFreq == r9.maxFreq) goto L24;
        return false;
    L24:
        if (this.minFreq == r9.minFreq) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.frequencies, r9.frequencies) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final int getCore() {
        return this.core;
    }

    @NotNull
    public final String getCpuName() {
        return this.cpuName;
    }

    @NotNull
    public final String getCpuTemp() {
        return this.cpuTemp;
    }

    public final float getCpuUsage() {
        return this.cpuUsage;
    }

    @NotNull
    public final List<String> getFrequencies() {
        return this.frequencies;
    }

    public final long getMaxFreq() {
        return this.maxFreq;
    }

    public final long getMinFreq() {
        return this.minFreq;
    }

    public int hashCode() {
        return (((((((((((Float.floatToIntBits(this.cpuUsage) * 31) + this.cpuName.hashCode()) * 31) + this.cpuTemp.hashCode()) * 31) + this.core) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.maxFreq)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.minFreq)) * 31) + this.frequencies.hashCode();
    }

    @NotNull
    public String toString() {
        return "CpuData(cpuUsage=" + this.cpuUsage + ", cpuName=" + this.cpuName + ", cpuTemp=" + this.cpuTemp + ", core=" + this.core + ", maxFreq=" + this.maxFreq + ", minFreq=" + this.minFreq + ", frequencies=" + this.frequencies + ')';
    }
}
