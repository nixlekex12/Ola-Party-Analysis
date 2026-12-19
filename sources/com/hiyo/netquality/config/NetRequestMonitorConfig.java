package com.hiyo.netquality.config;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class NetRequestMonitorConfig {

    @NotNull
    private final List<Long> errorCodeList;
    private final int errorLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public NetRequestMonitorConfig() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public NetRequestMonitorConfig(@NotNull List<Long> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "errorCodeList");
        this.errorCodeList = r2;
        this.errorLimit = r3;
    }

    public /* synthetic */ NetRequestMonitorConfig(List r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = new ArrayList();
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 20;
    L8:
        this(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetRequestMonitorConfig copy$default(NetRequestMonitorConfig r0, List r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.errorCodeList;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.errorLimit;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final List<Long> component1() {
        return this.errorCodeList;
    }

    public final int component2() {
        return this.errorLimit;
    }

    @NotNull
    public final NetRequestMonitorConfig copy(@NotNull List<Long> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "errorCodeList");
        return new NetRequestMonitorConfig(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetRequestMonitorConfig) == true) goto L8;
        return false;
    L8:
        NetRequestMonitorConfig r6 = (NetRequestMonitorConfig) r5;
        if (Intrinsics.c(this.errorCodeList, r6.errorCodeList) == true) goto L12;
        return false;
    L12:
        if (this.errorLimit == r6.errorLimit) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final List<Long> getErrorCodeList() {
        return this.errorCodeList;
    }

    public final int getErrorLimit() {
        return this.errorLimit;
    }

    public int hashCode() {
        return (this.errorCodeList.hashCode() * 31) + this.errorLimit;
    }

    @NotNull
    public String toString() {
        return "NetRequestMonitorConfig(errorCodeList=" + this.errorCodeList + ", errorLimit=" + this.errorLimit + ')';
    }
}
