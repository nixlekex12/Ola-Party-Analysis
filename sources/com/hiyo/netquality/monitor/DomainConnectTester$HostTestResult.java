package com.hiyo.netquality.monitor;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class DomainConnectTester$HostTestResult {
    private final long avgRttTime;
    private final long dnsTime;

    @Nullable
    private final String host;
    private final boolean isConnect;

    @NotNull
    private final long[] rttTime;

    public DomainConnectTester$HostTestResult(@Nullable String r2, boolean r3, @NotNull long[] r4, long r5, long r7) {
        Intrinsics.checkNotNullParameter(r4, "rttTime");
        this.host = r2;
        this.isConnect = r3;
        this.rttTime = r4;
        this.avgRttTime = r5;
        this.dnsTime = r7;
    }

    public final long getAvgRttTime() {
        return this.avgRttTime;
    }

    public final long getDnsTime() {
        return this.dnsTime;
    }

    @Nullable
    public final String getHost() {
        return this.host;
    }

    @NotNull
    public final long[] getRttTime() {
        return this.rttTime;
    }

    public final boolean isConnect() {
        return this.isConnect;
    }
}
