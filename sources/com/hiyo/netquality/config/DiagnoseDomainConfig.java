package com.hiyo.netquality.config;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final class DiagnoseDomainConfig {
    private int connectTime;

    @NotNull
    private List<String> domainList;

    public DiagnoseDomainConfig(@NotNull List<String> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "domainList");
        this.domainList = r2;
        this.connectTime = r3;
    }

    public /* synthetic */ DiagnoseDomainConfig(List r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 5;
    L5:
        this(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiagnoseDomainConfig copy$default(DiagnoseDomainConfig r0, List r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.domainList;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.connectTime;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final List<String> component1() {
        return this.domainList;
    }

    public final int component2() {
        return this.connectTime;
    }

    @NotNull
    public final DiagnoseDomainConfig copy(@NotNull List<String> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "domainList");
        return new DiagnoseDomainConfig(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DiagnoseDomainConfig) == true) goto L8;
        return false;
    L8:
        DiagnoseDomainConfig r6 = (DiagnoseDomainConfig) r5;
        if (Intrinsics.c(this.domainList, r6.domainList) == true) goto L12;
        return false;
    L12:
        if (this.connectTime == r6.connectTime) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getConnectTime() {
        return this.connectTime;
    }

    @NotNull
    public final List<String> getDomainList() {
        return this.domainList;
    }

    public int hashCode() {
        return (this.domainList.hashCode() * 31) + this.connectTime;
    }

    public final void setConnectTime(int r1) {
        this.connectTime = r1;
    }

    public final void setDomainList(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.domainList = r2;
    }

    @NotNull
    public String toString() {
        return "DiagnoseDomainConfig(domainList=" + this.domainList + ", connectTime=" + this.connectTime + ')';
    }
}
