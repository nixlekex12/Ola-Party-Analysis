package com.hiyo.netquality.keep;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata
public final class KeepConnectConfig {
    private long checkInterval;
    private long connectAliveTime;

    @Nullable
    private List<String> hostConfigBlackList;

    @Nullable
    private List<c> hostConfigItem;
    private boolean isEnable;
    private boolean isEnableKeepAliveInBackground;

    public KeepConnectConfig() {
        this(0, 0, false, false, null, null, 63, null);
    }

    public KeepConnectConfig(long r1, long r3, boolean r5, boolean r6, @Nullable List<c> r7, @Nullable List<String> r8) {
        this.checkInterval = r1;
        this.connectAliveTime = r3;
        this.isEnable = r5;
        this.isEnableKeepAliveInBackground = r6;
        this.hostConfigItem = r7;
        this.hostConfigBlackList = r8;
    }

    public /* synthetic */ KeepConnectConfig(long r10, long r12, boolean r14, boolean r15, List r16, List r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 1) == 0) goto L5;
        long r0 = 45000;
    L7:
        if ((r18 & 2) == 0) goto L9;
        long r2 = 240000;
    L11:
        if ((r18 & 4) == 0) goto L13;
        boolean r4 = true;
    L15:
        if ((r18 & 8) == 0) goto L17;
        boolean r5 = false;
    L18:
        List r7 = null;
        if ((r18 & 16) == 0) goto L21;
        List r6 = null;
    L23:
        if ((r18 & 32) != 0) goto L26;
        r7 = r17;
    L26:
        this(r0, r2, r4, r5, r6, r7);
        return;
    L21:
        r6 = r16;
        goto L23
    L17:
        r5 = r15;
        goto L18
    L13:
        r4 = r14;
        goto L15
    L9:
        r2 = r12;
        goto L11
    L5:
        r0 = r10;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeepConnectConfig copy$default(KeepConnectConfig r9, long r10, long r12, boolean r14, boolean r15, List r16, List r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        long r1 = r9.checkInterval;
    L7:
        if ((r18 & 2) == 0) goto L9;
        long r3 = r9.connectAliveTime;
    L11:
        if ((r18 & 4) == 0) goto L13;
        boolean r5 = r9.isEnable;
    L15:
        if ((r18 & 8) == 0) goto L17;
        boolean r6 = r9.isEnableKeepAliveInBackground;
    L19:
        if ((r18 & 16) == 0) goto L21;
        List r7 = r9.hostConfigItem;
    L23:
        if ((r18 & 32) == 0) goto L25;
        List r8 = r9.hostConfigBlackList;
    L27:
        return r9.copy(r1, r3, r5, r6, r7, r8);
    L25:
        r8 = r17;
        goto L27
    L21:
        r7 = r16;
        goto L23
    L17:
        r6 = r15;
        goto L19
    L13:
        r5 = r14;
        goto L15
    L9:
        r3 = r12;
        goto L11
    L5:
        r1 = r10;
        goto L7
    }

    public final long component1() {
        return this.checkInterval;
    }

    public final long component2() {
        return this.connectAliveTime;
    }

    public final boolean component3() {
        return this.isEnable;
    }

    public final boolean component4() {
        return this.isEnableKeepAliveInBackground;
    }

    @Nullable
    public final List<c> component5() {
        return this.hostConfigItem;
    }

    @Nullable
    public final List<String> component6() {
        return this.hostConfigBlackList;
    }

    @NotNull
    public final KeepConnectConfig copy(long r11, long r13, boolean r15, boolean r16, @Nullable List<c> r17, @Nullable List<String> r18) {
        return new KeepConnectConfig(r11, r13, r15, r16, r17, r18);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof KeepConnectConfig) == true) goto L8;
        return false;
    L8:
        KeepConnectConfig r9 = (KeepConnectConfig) r8;
        if (this.checkInterval == r9.checkInterval) goto L12;
        return false;
    L12:
        if (this.connectAliveTime == r9.connectAliveTime) goto L15;
        return false;
    L15:
        if (this.isEnable == r9.isEnable) goto L18;
        return false;
    L18:
        if (this.isEnableKeepAliveInBackground == r9.isEnableKeepAliveInBackground) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.hostConfigItem, r9.hostConfigItem) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.hostConfigBlackList, r9.hostConfigBlackList) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final long getCheckInterval() {
        return this.checkInterval;
    }

    public final long getConnectAliveTime() {
        return this.connectAliveTime;
    }

    @Nullable
    public final List<String> getHostConfigBlackList() {
        return this.hostConfigBlackList;
    }

    @Nullable
    public final List<c> getHostConfigItem() {
        return this.hostConfigItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int hashCode() {
        int r0 = ((androidx.privacysandbox.ads.adservices.adselection.b.a(this.checkInterval) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.connectAliveTime)) * 31;
        boolean r1 = this.isEnable;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.isEnableKeepAliveInBackground;
        if (r5 == true) goto L9;
        r2 = r5;
    L9:
        int r6 = (r4 + r2) * 31;
        List<c> r7 = this.hostConfigItem;
        int r8 = 0;
        if (r7 != null) goto L12;
        int r9 = 0;
    L13:
        int r10 = (r6 + r9) * 31;
        List<String> r11 = this.hostConfigBlackList;
        if (r11 == null) goto L18;
        r8 = r11.hashCode();
    L18:
        return r10 + r8;
    L12:
        r9 = r7.hashCode();
        goto L13
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isEnableKeepAliveInBackground() {
        return this.isEnableKeepAliveInBackground;
    }

    public final void setCheckInterval(long r1) {
        this.checkInterval = r1;
    }

    public final void setConnectAliveTime(long r1) {
        this.connectAliveTime = r1;
    }

    public final void setEnable(boolean r1) {
        this.isEnable = r1;
    }

    public final void setEnableKeepAliveInBackground(boolean r1) {
        this.isEnableKeepAliveInBackground = r1;
    }

    public final void setHostConfigBlackList(@Nullable List<String> r1) {
        this.hostConfigBlackList = r1;
    }

    public final void setHostConfigItem(@Nullable List<c> r1) {
        this.hostConfigItem = r1;
    }

    @NotNull
    public String toString() {
        return "KeepConnectConfig(checkInterval=" + this.checkInterval + ", connectAliveTime=" + this.connectAliveTime + ", isEnable=" + this.isEnable + ", isEnableKeepAliveInBackground=" + this.isEnableKeepAliveInBackground + ", hostConfigItem=" + this.hostConfigItem + ", hostConfigBlackList=" + this.hostConfigBlackList + ')';
    }
}
