package com.yy.appbase.http;

import com.google.gson.annotations.SerializedName;
import com.hiyo.netquality.config.NetworkQualityServiceConfig;
import com.hiyo.netquality.keep.KeepConnectConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkConfigWrapper {

    @SerializedName("disable_retry_group")
    @Nullable
    private final List<Integer> disableRetryGroup;

    @SerializedName("keep_connect_config")
    @Nullable
    private final KeepConnectConfig keepConnectConfig;

    @SerializedName("neq_quality_config")
    @Nullable
    private final NetworkQualityServiceConfig netQualityConfig;

    @SerializedName("network_monitor_config")
    @Nullable
    private final NetworkMonitorConfig networkMonitorConfig;

    public NetworkConfigWrapper(@Nullable List<Integer> r1, @Nullable NetworkMonitorConfig r2, @Nullable NetworkQualityServiceConfig r3, @Nullable KeepConnectConfig r4) {
        this.disableRetryGroup = r1;
        this.networkMonitorConfig = r2;
        this.netQualityConfig = r3;
        this.keepConnectConfig = r4;
    }

    public /* synthetic */ NetworkConfigWrapper(List r2, NetworkMonitorConfig r3, NetworkQualityServiceConfig r4, KeepConnectConfig r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r6 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3, r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkConfigWrapper copy$default(NetworkConfigWrapper r0, List r1, NetworkMonitorConfig r2, NetworkQualityServiceConfig r3, KeepConnectConfig r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.disableRetryGroup;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.networkMonitorConfig;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.netQualityConfig;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.keepConnectConfig;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.disableRetryGroup;
    }

    @Nullable
    public final NetworkMonitorConfig component2() {
        return this.networkMonitorConfig;
    }

    @Nullable
    public final NetworkQualityServiceConfig component3() {
        return this.netQualityConfig;
    }

    @Nullable
    public final KeepConnectConfig component4() {
        return this.keepConnectConfig;
    }

    @NotNull
    public final NetworkConfigWrapper copy(@Nullable List<Integer> r2, @Nullable NetworkMonitorConfig r3, @Nullable NetworkQualityServiceConfig r4, @Nullable KeepConnectConfig r5) {
        return new NetworkConfigWrapper(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetworkConfigWrapper) == true) goto L8;
        return false;
    L8:
        NetworkConfigWrapper r6 = (NetworkConfigWrapper) r5;
        if (Intrinsics.c(this.disableRetryGroup, r6.disableRetryGroup) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.networkMonitorConfig, r6.networkMonitorConfig) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.netQualityConfig, r6.netQualityConfig) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.keepConnectConfig, r6.keepConnectConfig) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final List<Integer> getDisableRetryGroup() {
        return this.disableRetryGroup;
    }

    @Nullable
    public final KeepConnectConfig getKeepConnectConfig() {
        return this.keepConnectConfig;
    }

    @Nullable
    public final NetworkQualityServiceConfig getNetQualityConfig() {
        return this.netQualityConfig;
    }

    @Nullable
    public final NetworkMonitorConfig getNetworkMonitorConfig() {
        return this.networkMonitorConfig;
    }

    public int hashCode() {
        List<Integer> r0 = this.disableRetryGroup;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        NetworkMonitorConfig r4 = this.networkMonitorConfig;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        NetworkQualityServiceConfig r7 = this.netQualityConfig;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        KeepConnectConfig r10 = this.keepConnectConfig;
        if (r10 == null) goto L19;
        r1 = r10.hashCode();
    L19:
        return r9 + r1;
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "NetworkConfigWrapper(disableRetryGroup=" + this.disableRetryGroup + ", networkMonitorConfig=" + this.networkMonitorConfig + ", netQualityConfig=" + this.netQualityConfig + ", keepConnectConfig=" + this.keepConnectConfig + ')';
    }
}
