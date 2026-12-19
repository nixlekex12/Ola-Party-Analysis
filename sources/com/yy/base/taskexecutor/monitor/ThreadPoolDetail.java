package com.yy.base.taskexecutor.monitor;

import com.yy.base.annotation.KeepSerialize;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@KeepSerialize
public final class ThreadPoolDetail {
    private final int activeCount;
    private final long completedTaskCount;
    private final int corePoolSize;
    private final float currentLoad;
    private long duration;
    private final int largestPoolSize;
    private final int maximumPoolSize;

    @NotNull
    private final String name;
    private final boolean overload;
    private final float peakLoad;
    private final int poolSize;
    private final boolean queueFull;
    private final long rejectCount;
    private final long startTs;
    private final long taskCount;
    private final int waitTaskCount;

    @NotNull
    private String windowName;
    private long windowShowTime;

    public ThreadPoolDetail(@NotNull String r4, long r5, int r7, long r8, long r10, int r12, int r13, int r14, int r15, int r16, long r17, float r19, float r20, boolean r21, boolean r22) {
        Intrinsics.checkNotNullParameter(r4, "name");
        this.name = r4;
        this.startTs = r5;
        this.activeCount = r7;
        this.taskCount = r8;
        this.completedTaskCount = r10;
        this.waitTaskCount = r12;
        this.poolSize = r13;
        this.corePoolSize = r14;
        this.maximumPoolSize = r15;
        this.largestPoolSize = r16;
        this.rejectCount = r17;
        this.currentLoad = r19;
        this.peakLoad = r20;
        this.overload = r21;
        this.queueFull = r22;
        this.windowName = "";
    }

    public static /* synthetic */ ThreadPoolDetail b(ThreadPoolDetail r16, String r17, long r18, int r20, long r21, long r23, int r25, int r26, int r27, int r28, int r29, long r30, float r32, float r33, boolean r34, boolean r35, int r36, Object r37) {
        if ((r36 & 1) == 0) goto L5;
        String r2 = r16.name;
    L7:
        if ((r36 & 2) == 0) goto L9;
        long r3 = r16.startTs;
    L11:
        if ((r36 & 4) == 0) goto L13;
        int r5 = r16.activeCount;
    L15:
        if ((r36 & 8) == 0) goto L17;
        long r6 = r16.taskCount;
    L19:
        if ((r36 & 16) == 0) goto L21;
        long r8 = r16.completedTaskCount;
    L23:
        if ((r36 & 32) == 0) goto L25;
        int r10 = r16.waitTaskCount;
    L27:
        if ((r36 & 64) == 0) goto L29;
        int r11 = r16.poolSize;
    L31:
        if ((r36 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r12 = r16.corePoolSize;
    L35:
        if ((r36 & 256) == 0) goto L37;
        int r13 = r16.maximumPoolSize;
    L39:
        if ((r36 & 512) == 0) goto L41;
        int r14 = r16.largestPoolSize;
    L42:
        int r210 = r14;
        if ((r36 & Segment.SHARE_MINIMUM) == 0) goto L45;
        long r15 = r16.rejectCount;
    L46:
        long r31 = r15;
        if ((r36 & 2048) == 0) goto L49;
        float r19 = r16.currentLoad;
    L51:
        if ((r36 & 4096) == 0) goto L53;
        float r110 = r16.peakLoad;
    L54:
        float r38 = r110;
        if ((r36 & Segment.SIZE) == 0) goto L57;
        boolean r111 = r16.overload;
    L59:
        if ((r36 & 16384) == 0) goto L61;
        boolean r1 = r16.queueFull;
    L63:
        return r16.a(r2, r3, r5, r6, r8, r10, r11, r12, r13, r210, r31, r19, r38, r111, r1);
    L61:
        r1 = r35;
        goto L63
    L57:
        r111 = r34;
        goto L59
    L53:
        r110 = r33;
        goto L54
    L49:
        r19 = r32;
        goto L51
    L45:
        r15 = r30;
        goto L46
    L41:
        r14 = r29;
        goto L42
    L37:
        r13 = r28;
        goto L39
    L33:
        r12 = r27;
        goto L35
    L29:
        r11 = r26;
        goto L31
    L25:
        r10 = r25;
        goto L27
    L21:
        r8 = r23;
        goto L23
    L17:
        r6 = r21;
        goto L19
    L13:
        r5 = r20;
        goto L15
    L9:
        r3 = r18;
        goto L11
    L5:
        r2 = r17;
        goto L7
    }

    @NotNull
    public final ThreadPoolDetail a(@NotNull String r23, long r24, int r26, long r27, long r29, int r31, int r32, int r33, int r34, int r35, long r36, float r38, float r39, boolean r40, boolean r41) {
        Intrinsics.checkNotNullParameter(r23, "name");
        return new ThreadPoolDetail(r23, r24, r26, r27, r29, r31, r32, r33, r34, r35, r36, r38, r39, r40, r41);
    }

    public final int c() {
        return this.activeCount;
    }

    public final long d() {
        return this.completedTaskCount;
    }

    public final int e() {
        return this.corePoolSize;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ThreadPoolDetail) == true) goto L8;
        return false;
    L8:
        ThreadPoolDetail r9 = (ThreadPoolDetail) r8;
        if (Intrinsics.c(this.name, r9.name) == true) goto L12;
        return false;
    L12:
        if (this.startTs == r9.startTs) goto L15;
        return false;
    L15:
        if (this.activeCount == r9.activeCount) goto L18;
        return false;
    L18:
        if (this.taskCount == r9.taskCount) goto L21;
        return false;
    L21:
        if (this.completedTaskCount == r9.completedTaskCount) goto L24;
        return false;
    L24:
        if (this.waitTaskCount == r9.waitTaskCount) goto L27;
        return false;
    L27:
        if (this.poolSize == r9.poolSize) goto L30;
        return false;
    L30:
        if (this.corePoolSize == r9.corePoolSize) goto L33;
        return false;
    L33:
        if (this.maximumPoolSize == r9.maximumPoolSize) goto L36;
        return false;
    L36:
        if (this.largestPoolSize == r9.largestPoolSize) goto L39;
        return false;
    L39:
        if (this.rejectCount == r9.rejectCount) goto L42;
        return false;
    L42:
        if (Float.compare(this.currentLoad, r9.currentLoad) == 0) goto L45;
        return false;
    L45:
        if (Float.compare(this.peakLoad, r9.peakLoad) == 0) goto L48;
        return false;
    L48:
        if (this.overload == r9.overload) goto L51;
        return false;
    L51:
        if (this.queueFull == r9.queueFull) goto L53;
        return false;
    L53:
        return true;
    }

    public final float f() {
        return this.currentLoad;
    }

    public final long g() {
        return this.duration;
    }

    public final int h() {
        return this.largestPoolSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((((((((((((((((((((((this.name.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.startTs)) * 31) + this.activeCount) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.taskCount)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.completedTaskCount)) * 31) + this.waitTaskCount) * 31) + this.poolSize) * 31) + this.corePoolSize) * 31) + this.maximumPoolSize) * 31) + this.largestPoolSize) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.rejectCount)) * 31) + Float.floatToIntBits(this.currentLoad)) * 31) + Float.floatToIntBits(this.peakLoad)) * 31;
        boolean r1 = this.overload;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.queueFull;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return r4 + r2;
    }

    public final int i() {
        return this.maximumPoolSize;
    }

    @NotNull
    public final String j() {
        return this.name;
    }

    public final boolean k() {
        return this.overload;
    }

    public final float l() {
        return this.peakLoad;
    }

    public final int m() {
        return this.poolSize;
    }

    public final boolean n() {
        return this.queueFull;
    }

    public final long o() {
        return this.rejectCount;
    }

    public final long p() {
        return this.startTs;
    }

    public final long q() {
        return this.taskCount;
    }

    public final int r() {
        return this.waitTaskCount;
    }

    public final void s(long r1) {
        this.duration = r1;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.windowName = r2;
    }

    @NotNull
    public String toString() {
        return "ThreadPoolDetail(name=" + this.name + ", startTs=" + this.startTs + ", activeCount=" + this.activeCount + ", taskCount=" + this.taskCount + ", completedTaskCount=" + this.completedTaskCount + ", waitTaskCount=" + this.waitTaskCount + ", poolSize=" + this.poolSize + ", corePoolSize=" + this.corePoolSize + ", maximumPoolSize=" + this.maximumPoolSize + ", largestPoolSize=" + this.largestPoolSize + ", rejectCount=" + this.rejectCount + ", currentLoad=" + this.currentLoad + ", peakLoad=" + this.peakLoad + ", overload=" + this.overload + ", queueFull=" + this.queueFull + ')';
    }

    public final void u(long r1) {
        this.windowShowTime = r1;
    }
}
