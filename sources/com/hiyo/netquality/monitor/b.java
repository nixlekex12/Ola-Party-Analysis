package com.hiyo.netquality.monitor;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b {

    @NotNull
    private final String a;
    private final long b;
    private final int c;

    public b() {
        this(null, 0, 0, 7, null);
    }

    public b(@NotNull String r2, long r3, int r5) {
        Intrinsics.checkNotNullParameter(r2, "host");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    public /* synthetic */ b(String r1, long r2, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = 60000;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = 5;
    L11:
        this(r1, r2, r4);
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "HttpRequestMonitorConfig(host=" + this.a + ", triggerTime=" + this.b + ", errorTime=" + this.c + ')';
    }
}
