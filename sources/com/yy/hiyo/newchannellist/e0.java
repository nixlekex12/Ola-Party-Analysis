package com.yy.hiyo.newchannellist;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {
    private final long a;

    @NotNull
    private String b;

    public e0() {
        this(0, 1, null);
    }

    public e0(long r1) {
        this.a = r1;
        this.b = "";
    }

    public /* synthetic */ e0(long r1, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e0) == true) goto L9;
        return false;
    L9:
        if (this.a == ((e0) r8).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.a);
    }

    @NotNull
    public String toString() {
        return "SeatUserData(uid=" + this.a + ')';
    }
}
