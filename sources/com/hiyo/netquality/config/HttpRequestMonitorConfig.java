package com.hiyo.netquality.config;

import androidx.annotation.Keep;
import androidx.privacysandbox.ads.adservices.adselection.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class HttpRequestMonitorConfig {
    private final int errorTime;
    private final long triggerTime;

    public HttpRequestMonitorConfig() {
        this(0, 0, 3, null);
    }

    public HttpRequestMonitorConfig(long r1, int r3) {
        this.triggerTime = r1;
        this.errorTime = r3;
    }

    public /* synthetic */ HttpRequestMonitorConfig(long r1, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = 60000;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = 5;
    L8:
        this(r1, r3);
    }

    public static /* synthetic */ HttpRequestMonitorConfig copy$default(HttpRequestMonitorConfig r0, long r1, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.triggerTime;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = r0.errorTime;
    L9:
        return r0.copy(r1, r3);
    }

    public final long component1() {
        return this.triggerTime;
    }

    public final int component2() {
        return this.errorTime;
    }

    @NotNull
    public final HttpRequestMonitorConfig copy(long r2, int r4) {
        return new HttpRequestMonitorConfig(r2, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HttpRequestMonitorConfig) == true) goto L8;
        return false;
    L8:
        HttpRequestMonitorConfig r9 = (HttpRequestMonitorConfig) r8;
        if (this.triggerTime == r9.triggerTime) goto L12;
        return false;
    L12:
        if (this.errorTime == r9.errorTime) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getErrorTime() {
        return this.errorTime;
    }

    public final long getTriggerTime() {
        return this.triggerTime;
    }

    public int hashCode() {
        return (b.a(this.triggerTime) * 31) + this.errorTime;
    }

    @NotNull
    public String toString() {
        return "HttpRequestMonitorConfig(triggerTime=" + this.triggerTime + ", errorTime=" + this.errorTime + ')';
    }
}
