package com.yy.mobile.framework.revenuesdk.payapi.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d extends l {

    @NotNull
    private final String s;

    @NotNull
    private String t;

    public d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "chOrderId");
        Intrinsics.checkNotNullParameter(r3, "orderId");
        this.s = r2;
        this.t = r3;
    }

    public /* synthetic */ d(String r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        this(r1, r2);
    }

    @NotNull
    public final String I() {
        return this.s;
    }

    @NotNull
    public final String J() {
        return this.t;
    }

    public final void K(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.t = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (Intrinsics.c(this.s, r6.s) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.t, r6.t) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.s.hashCode() * 31) + this.t.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetChargeOrderStatusReqParams(chOrderId=" + this.s + ", orderId=" + this.t + ')';
    }
}
