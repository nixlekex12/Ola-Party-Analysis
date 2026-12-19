package com.hiyo.netquality.config;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class NetworkQualityServiceConfig {

    @NotNull
    private final NetworkQualityMonitorConfig monitorConfig;

    @NotNull
    private final NetRequestMonitorConfig netRequestMonitorConfig;

    @NotNull
    private final HttpRequestMonitorConfig requestMonitorConfig;

    @NotNull
    private final NetworkTesterConfig testerConfig;

    public NetworkQualityServiceConfig() {
        this(null, null, null, null, 15, null);
    }

    public NetworkQualityServiceConfig(@NotNull NetworkQualityMonitorConfig r2, @NotNull NetworkTesterConfig r3, @NotNull NetRequestMonitorConfig r4, @NotNull HttpRequestMonitorConfig r5) {
        Intrinsics.checkNotNullParameter(r2, "monitorConfig");
        Intrinsics.checkNotNullParameter(r3, "testerConfig");
        Intrinsics.checkNotNullParameter(r4, "netRequestMonitorConfig");
        Intrinsics.checkNotNullParameter(r5, "requestMonitorConfig");
        this.monitorConfig = r2;
        this.testerConfig = r3;
        this.netRequestMonitorConfig = r4;
        this.requestMonitorConfig = r5;
    }

    public /* synthetic */ NetworkQualityServiceConfig(NetworkQualityMonitorConfig r16, NetworkTesterConfig r17, NetRequestMonitorConfig r18, HttpRequestMonitorConfig r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 1) == 0) goto L5;
        NetworkQualityMonitorConfig r0 = new NetworkQualityMonitorConfig(0, 0, false, 0, 15, null);
    L7:
        if ((r20 & 2) == 0) goto L9;
        NetworkTesterConfig r1 = new NetworkTesterConfig(false, null, 0, 0, 0, 0, 0, 127, null);
    L11:
        if ((r20 & 4) == 0) goto L13;
        NetRequestMonitorConfig r2 = new NetRequestMonitorConfig(null, 0, 3, null);
    L15:
        if ((r20 & 8) == 0) goto L17;
        HttpRequestMonitorConfig r3 = new HttpRequestMonitorConfig(0, 0, 3, null);
    L18:
        this(r0, r1, r2, r3);
        return;
    L17:
        r3 = r19;
        goto L18
    L13:
        r2 = r18;
        goto L15
    L9:
        r1 = r17;
        goto L11
    L5:
        r0 = r16;
        goto L7
    }

    public static /* synthetic */ NetworkQualityServiceConfig copy$default(NetworkQualityServiceConfig r0, NetworkQualityMonitorConfig r1, NetworkTesterConfig r2, NetRequestMonitorConfig r3, HttpRequestMonitorConfig r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.monitorConfig;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.testerConfig;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.netRequestMonitorConfig;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.requestMonitorConfig;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final NetworkQualityMonitorConfig component1() {
        return this.monitorConfig;
    }

    @NotNull
    public final NetworkTesterConfig component2() {
        return this.testerConfig;
    }

    @NotNull
    public final NetRequestMonitorConfig component3() {
        return this.netRequestMonitorConfig;
    }

    @NotNull
    public final HttpRequestMonitorConfig component4() {
        return this.requestMonitorConfig;
    }

    @NotNull
    public final NetworkQualityServiceConfig copy(@NotNull NetworkQualityMonitorConfig r2, @NotNull NetworkTesterConfig r3, @NotNull NetRequestMonitorConfig r4, @NotNull HttpRequestMonitorConfig r5) {
        Intrinsics.checkNotNullParameter(r2, "monitorConfig");
        Intrinsics.checkNotNullParameter(r3, "testerConfig");
        Intrinsics.checkNotNullParameter(r4, "netRequestMonitorConfig");
        Intrinsics.checkNotNullParameter(r5, "requestMonitorConfig");
        return new NetworkQualityServiceConfig(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetworkQualityServiceConfig) == true) goto L8;
        return false;
    L8:
        NetworkQualityServiceConfig r6 = (NetworkQualityServiceConfig) r5;
        if (Intrinsics.c(this.monitorConfig, r6.monitorConfig) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.testerConfig, r6.testerConfig) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.netRequestMonitorConfig, r6.netRequestMonitorConfig) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.requestMonitorConfig, r6.requestMonitorConfig) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final NetworkQualityMonitorConfig getMonitorConfig() {
        return this.monitorConfig;
    }

    @NotNull
    public final NetRequestMonitorConfig getNetRequestMonitorConfig() {
        return this.netRequestMonitorConfig;
    }

    @NotNull
    public final HttpRequestMonitorConfig getRequestMonitorConfig() {
        return this.requestMonitorConfig;
    }

    @NotNull
    public final NetworkTesterConfig getTesterConfig() {
        return this.testerConfig;
    }

    public int hashCode() {
        return (((((this.monitorConfig.hashCode() * 31) + this.testerConfig.hashCode()) * 31) + this.netRequestMonitorConfig.hashCode()) * 31) + this.requestMonitorConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "NetworkQualityServiceConfig(monitorConfig=" + this.monitorConfig + ", testerConfig=" + this.testerConfig + ", netRequestMonitorConfig=" + this.netRequestMonitorConfig + ", requestMonitorConfig=" + this.requestMonitorConfig + ')';
    }
}
