package com.yy.hiyo.cactivity.create;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class e0 {

    @SerializedName("award")
    @NotNull
    private final x a;

    @SerializedName("limit")
    private final int b;

    /* JADX WARN: Multi-variable type inference failed */
    public e0() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public e0(@NotNull x r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "award");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ e0(x r8, int r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r8 = new x(0, null, 0, null, 15, null);
    L6:
        if ((r10 & 2) == 0) goto L8;
        r9 = 1;
    L8:
        this(r8, r9);
    }

    @NotNull
    public final x a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e0) == true) goto L8;
        return false;
    L8:
        e0 r6 = (e0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public String toString() {
        return "SelectedAward(award=" + this.a + ", limit=" + this.b + ')';
    }
}
