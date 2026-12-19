package com.yy.framework.core.ui.svga;

import com.google.gson.annotations.SerializedName;
import com.yy.base.annotation.KeepSerialize;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@KeepSerialize
public final class SvgaLoaderConfig {

    @SerializedName("enable_perv_dup_file")
    private boolean enableFilePrevDuplicate;

    @SerializedName("memory_cache")
    private boolean enableMemoryCache;

    @SerializedName("enable_perv_dup")
    private boolean enablePrevDuplicate;

    @SerializedName("file_monitor_switch")
    private boolean fileMonitorSwitch;

    @SerializedName("oversize_support")
    private boolean oversizeSupport;

    @SerializedName("task_cache_time")
    private long taskCacheTime;

    @SerializedName("task_file_timeout")
    private long taskFileTimeout;

    @SerializedName("task_network_timeout")
    private long taskNetworkTimeout;

    public SvgaLoaderConfig() {
        this(false, false, false, false, false, 0, 0, 0, 255, null);
    }

    public SvgaLoaderConfig(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, long r6, long r8, long r10) {
        this.enableMemoryCache = r1;
        this.enablePrevDuplicate = r2;
        this.enableFilePrevDuplicate = r3;
        this.oversizeSupport = r4;
        this.fileMonitorSwitch = r5;
        this.taskCacheTime = r6;
        this.taskFileTimeout = r8;
        this.taskNetworkTimeout = r10;
    }

    public /* synthetic */ SvgaLoaderConfig(boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, long r18, long r20, long r22, int r24, DefaultConstructorMarker r25) {
        boolean r2 = true;
        if ((r24 & 1) == 0) goto L5;
        boolean r1 = true;
    L7:
        if ((r24 & 2) == 0) goto L9;
        boolean r3 = true;
    L11:
        if ((r24 & 4) == 0) goto L13;
        boolean r4 = true;
    L15:
        if ((r24 & 8) == 0) goto L17;
        boolean r5 = true;
    L19:
        if ((r24 & 16) != 0) goto L23;
        r2 = r17;
    L23:
        if ((r24 & 32) == 0) goto L25;
        long r6 = 0;
    L27:
        if ((r24 & 64) == 0) goto L29;
        long r8 = 3000;
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        long r10 = 15000;
    L34:
        this(r1, r3, r4, r5, r2, r6, r8, r10);
        return;
    L33:
        r10 = r22;
        goto L34
    L29:
        r8 = r20;
        goto L31
    L25:
        r6 = r18;
        goto L27
    L17:
        r5 = r16;
        goto L19
    L13:
        r4 = r15;
        goto L15
    L9:
        r3 = r14;
        goto L11
    L5:
        r1 = r13;
        goto L7
    }

    public final boolean a() {
        return this.enableFilePrevDuplicate;
    }

    public final boolean b() {
        return this.enableMemoryCache;
    }

    public final boolean c() {
        return this.enablePrevDuplicate;
    }

    public final boolean d() {
        return this.fileMonitorSwitch;
    }

    public final boolean e() {
        return this.oversizeSupport;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SvgaLoaderConfig) == true) goto L8;
        return false;
    L8:
        SvgaLoaderConfig r9 = (SvgaLoaderConfig) r8;
        if (this.enableMemoryCache == r9.enableMemoryCache) goto L12;
        return false;
    L12:
        if (this.enablePrevDuplicate == r9.enablePrevDuplicate) goto L15;
        return false;
    L15:
        if (this.enableFilePrevDuplicate == r9.enableFilePrevDuplicate) goto L18;
        return false;
    L18:
        if (this.oversizeSupport == r9.oversizeSupport) goto L21;
        return false;
    L21:
        if (this.fileMonitorSwitch == r9.fileMonitorSwitch) goto L24;
        return false;
    L24:
        if (this.taskCacheTime == r9.taskCacheTime) goto L27;
        return false;
    L27:
        if (this.taskFileTimeout == r9.taskFileTimeout) goto L30;
        return false;
    L30:
        if (this.taskNetworkTimeout == r9.taskNetworkTimeout) goto L32;
        return false;
    L32:
        return true;
    }

    public final long f() {
        return this.taskCacheTime;
    }

    public final long g() {
        return this.taskFileTimeout;
    }

    public final void h(boolean r1) {
        this.enableMemoryCache = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean r0 = this.enableMemoryCache;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.enablePrevDuplicate;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.enableFilePrevDuplicate;
        ?? r8 = r7;
        if (r7 == false) goto L11;
        r8 = 1;
    L11:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.oversizeSupport;
        ?? r11 = r10;
        if (r10 == false) goto L14;
        r11 = 1;
    L14:
        int r12 = (r9 + r11) * 31;
        boolean r13 = this.fileMonitorSwitch;
        if (r13 == true) goto L19;
        r1 = r13;
    L19:
        return ((((((r12 + r1) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.taskCacheTime)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.taskFileTimeout)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.taskNetworkTimeout);
    }

    @NotNull
    public String toString() {
        return "SvgaLoaderConfig(enableMemoryCache=" + this.enableMemoryCache + ", enablePrevDuplicate=" + this.enablePrevDuplicate + ", enableFilePrevDuplicate=" + this.enableFilePrevDuplicate + ", oversizeSupport=" + this.oversizeSupport + ", fileMonitorSwitch=" + this.fileMonitorSwitch + ", taskCacheTime=" + this.taskCacheTime + ", taskFileTimeout=" + this.taskFileTimeout + ", taskNetworkTimeout=" + this.taskNetworkTimeout + ')';
    }
}
