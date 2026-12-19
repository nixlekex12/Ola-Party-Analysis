package com.hiyo.netquality.config;

import androidx.annotation.Keep;
import androidx.privacysandbox.ads.adservices.adselection.b;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class NetworkTesterConfig {
    private final boolean enable;
    private final long errorOutOfLimitInterval;
    private final int minDnsTime;
    private final int minRttTime;
    private final long netCheckGoodInterval;
    private final long netCheckPoorInterval;

    @Nullable
    private final List<String> pingHostList;

    public NetworkTesterConfig() {
        this(false, null, 0, 0, 0, 0, 0, 127, null);
    }

    public NetworkTesterConfig(boolean r1, @Nullable List<String> r2, int r3, int r4, long r5, long r7, long r9) {
        this.enable = r1;
        this.pingHostList = r2;
        this.minRttTime = r3;
        this.minDnsTime = r4;
        this.netCheckPoorInterval = r5;
        this.netCheckGoodInterval = r7;
        this.errorOutOfLimitInterval = r9;
    }

    public /* synthetic */ NetworkTesterConfig(boolean r12, List r13, int r14, int r15, long r16, long r18, long r20, int r22, DefaultConstructorMarker r23) {
        if ((r22 & 1) == 0) goto L5;
        boolean r0 = true;
    L7:
        if ((r22 & 2) == 0) goto L9;
        List r1 = null;
    L11:
        if ((r22 & 4) == 0) goto L13;
        int r2 = 1000;
    L15:
        if ((r22 & 8) == 0) goto L17;
        int r3 = 600;
    L19:
        if ((r22 & 16) == 0) goto L21;
        long r4 = 100000;
    L22:
        int r6 = r22 & 32;
        long r7 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        if (r6 == 0) goto L25;
        long r9 = 30000;
    L27:
        if ((r22 & 64) != 0) goto L30;
        r7 = r20;
    L30:
        this(r0, r1, r2, r3, r4, r9, r7);
        return;
    L25:
        r9 = r18;
        goto L27
    L21:
        r4 = r16;
        goto L22
    L17:
        r3 = r15;
        goto L19
    L13:
        r2 = r14;
        goto L15
    L9:
        r1 = r13;
        goto L11
    L5:
        r0 = r12;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkTesterConfig copy$default(NetworkTesterConfig r11, boolean r12, List r13, int r14, int r15, long r16, long r18, long r20, int r22, Object r23) {
        if ((r22 & 1) == 0) goto L5;
        boolean r1 = r11.enable;
    L7:
        if ((r22 & 2) == 0) goto L9;
        List r2 = r11.pingHostList;
    L11:
        if ((r22 & 4) == 0) goto L13;
        int r3 = r11.minRttTime;
    L15:
        if ((r22 & 8) == 0) goto L17;
        int r4 = r11.minDnsTime;
    L19:
        if ((r22 & 16) == 0) goto L21;
        long r5 = r11.netCheckPoorInterval;
    L23:
        if ((r22 & 32) == 0) goto L25;
        long r7 = r11.netCheckGoodInterval;
    L27:
        if ((r22 & 64) == 0) goto L29;
        long r9 = r11.errorOutOfLimitInterval;
    L31:
        return r11.copy(r1, r2, r3, r4, r5, r7, r9);
    L29:
        r9 = r20;
        goto L31
    L25:
        r7 = r18;
        goto L27
    L21:
        r5 = r16;
        goto L23
    L17:
        r4 = r15;
        goto L19
    L13:
        r3 = r14;
        goto L15
    L9:
        r2 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L7
    }

    public final boolean component1() {
        return this.enable;
    }

    @Nullable
    public final List<String> component2() {
        return this.pingHostList;
    }

    public final int component3() {
        return this.minRttTime;
    }

    public final int component4() {
        return this.minDnsTime;
    }

    public final long component5() {
        return this.netCheckPoorInterval;
    }

    public final long component6() {
        return this.netCheckGoodInterval;
    }

    public final long component7() {
        return this.errorOutOfLimitInterval;
    }

    @NotNull
    public final NetworkTesterConfig copy(boolean r13, @Nullable List<String> r14, int r15, int r16, long r17, long r19, long r21) {
        return new NetworkTesterConfig(r13, r14, r15, r16, r17, r19, r21);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof NetworkTesterConfig) == true) goto L8;
        return false;
    L8:
        NetworkTesterConfig r9 = (NetworkTesterConfig) r8;
        if (this.enable == r9.enable) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.pingHostList, r9.pingHostList) == true) goto L15;
        return false;
    L15:
        if (this.minRttTime == r9.minRttTime) goto L18;
        return false;
    L18:
        if (this.minDnsTime == r9.minDnsTime) goto L21;
        return false;
    L21:
        if (this.netCheckPoorInterval == r9.netCheckPoorInterval) goto L24;
        return false;
    L24:
        if (this.netCheckGoodInterval == r9.netCheckGoodInterval) goto L27;
        return false;
    L27:
        if (this.errorOutOfLimitInterval == r9.errorOutOfLimitInterval) goto L29;
        return false;
    L29:
        return true;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getErrorOutOfLimitInterval() {
        return this.errorOutOfLimitInterval;
    }

    public final int getMinDnsTime() {
        return this.minDnsTime;
    }

    public final int getMinRttTime() {
        return this.minRttTime;
    }

    public final long getNetCheckGoodInterval() {
        return this.netCheckGoodInterval;
    }

    public final long getNetCheckPoorInterval() {
        return this.netCheckPoorInterval;
    }

    @Nullable
    public final List<String> getPingHostList() {
        return this.pingHostList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean r0 = this.enable;
        ?? r1 = r0;
        if (r0 == false) goto L5;
        r1 = 1;
    L5:
        int r2 = r1 * 31;
        List<String> r3 = this.pingHostList;
        if (r3 != null) goto L8;
        int r4 = 0;
    L10:
        return ((((((((((r2 + r4) * 31) + this.minRttTime) * 31) + this.minDnsTime) * 31) + b.a(this.netCheckPoorInterval)) * 31) + b.a(this.netCheckGoodInterval)) * 31) + b.a(this.errorOutOfLimitInterval);
    L8:
        r4 = r3.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "NetworkTesterConfig(enable=" + this.enable + ", pingHostList=" + this.pingHostList + ", minRttTime=" + this.minRttTime + ", minDnsTime=" + this.minDnsTime + ", netCheckPoorInterval=" + this.netCheckPoorInterval + ", netCheckGoodInterval=" + this.netCheckGoodInterval + ", errorOutOfLimitInterval=" + this.errorOutOfLimitInterval + ')';
    }
}
