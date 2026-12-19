package com.yy.appbase.http;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkMonitorConfig {

    @SerializedName("stat_sampling")
    private final int statSampling;

    public NetworkMonitorConfig(int r1) {
        this.statSampling = r1;
    }

    public static /* synthetic */ NetworkMonitorConfig copy$default(NetworkMonitorConfig r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.statSampling;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.statSampling;
    }

    @NotNull
    public final NetworkMonitorConfig copy(int r2) {
        return new NetworkMonitorConfig(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof NetworkMonitorConfig) == true) goto L9;
        return false;
    L9:
        if (this.statSampling == ((NetworkMonitorConfig) r4).statSampling) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getStatSampling() {
        return this.statSampling;
    }

    public int hashCode() {
        return this.statSampling;
    }

    @NotNull
    public String toString() {
        return "NetworkMonitorConfig(statSampling=" + this.statSampling + ')';
    }
}
