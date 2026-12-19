package com.hiyo.netquality.config;

import androidx.annotation.Keep;
import androidx.privacysandbox.ads.adservices.adselection.b;
import com.inmobi.commons.core.configs.CrashConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class NetworkQualityMonitorConfig {
    private final int avgHttpRttValue;
    private final int avgTcpRttValue;
    private final long checkInterval;
    private final boolean isMonitorEnable;

    public NetworkQualityMonitorConfig() {
        this(0, 0, false, 0, 15, null);
    }

    public NetworkQualityMonitorConfig(int r1, int r2, boolean r3, long r4) {
        this.avgHttpRttValue = r1;
        this.avgTcpRttValue = r2;
        this.isMonitorEnable = r3;
        this.checkInterval = r4;
    }

    public /* synthetic */ NetworkQualityMonitorConfig(int r3, int r4, boolean r5, long r6, int r8, DefaultConstructorMarker r9) {
        int r10 = r8 & 1;
        int r0 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        if (r10 == 0) goto L5;
        int r11 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L7:
        if ((r8 & 2) != 0) goto L11;
        r0 = r4;
    L11:
        if ((r8 & 4) == 0) goto L13;
        boolean r1 = true;
    L15:
        if ((r8 & 8) == 0) goto L17;
        r6 = 20000;
    L17:
        long r7 = r6;
        this(r11, r0, r1, r7);
        return;
    L13:
        r1 = r5;
        goto L15
    L5:
        r11 = r3;
        goto L7
    }

    public static /* synthetic */ NetworkQualityMonitorConfig copy$default(NetworkQualityMonitorConfig r3, int r4, int r5, boolean r6, long r7, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.avgHttpRttValue;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.avgTcpRttValue;
    L8:
        int r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.isMonitorEnable;
    L11:
        boolean r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.checkInterval;
    L14:
        int r8 = r4;
        return r3.copy(r8, r11, r0, r7);
    }

    public final int component1() {
        return this.avgHttpRttValue;
    }

    public final int component2() {
        return this.avgTcpRttValue;
    }

    public final boolean component3() {
        return this.isMonitorEnable;
    }

    public final long component4() {
        return this.checkInterval;
    }

    @NotNull
    public final NetworkQualityMonitorConfig copy(int r8, int r9, boolean r10, long r11) {
        return new NetworkQualityMonitorConfig(r8, r9, r10, r11);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof NetworkQualityMonitorConfig) == true) goto L8;
        return false;
    L8:
        NetworkQualityMonitorConfig r9 = (NetworkQualityMonitorConfig) r8;
        if (this.avgHttpRttValue == r9.avgHttpRttValue) goto L12;
        return false;
    L12:
        if (this.avgTcpRttValue == r9.avgTcpRttValue) goto L15;
        return false;
    L15:
        if (this.isMonitorEnable == r9.isMonitorEnable) goto L18;
        return false;
    L18:
        if (this.checkInterval == r9.checkInterval) goto L20;
        return false;
    L20:
        return true;
    }

    public final int getAvgHttpRttValue() {
        return this.avgHttpRttValue;
    }

    public final int getAvgTcpRttValue() {
        return this.avgTcpRttValue;
    }

    public final long getCheckInterval() {
        return this.checkInterval;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        int r0 = ((this.avgHttpRttValue * 31) + this.avgTcpRttValue) * 31;
        boolean r1 = this.isMonitorEnable;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + b.a(this.checkInterval);
    }

    public final boolean isMonitorEnable() {
        return this.isMonitorEnable;
    }

    @NotNull
    public String toString() {
        return "NetworkQualityMonitorConfig(avgHttpRttValue=" + this.avgHttpRttValue + ", avgTcpRttValue=" + this.avgTcpRttValue + ", isMonitorEnable=" + this.isMonitorEnable + ", checkInterval=" + this.checkInterval + ')';
    }
}
