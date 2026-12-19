package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class y1 {

    @SerializedName("blue")
    @NotNull
    private final List<Long> a;

    @SerializedName("red")
    @NotNull
    private final List<Long> b;

    public y1(@NotNull List<Long> r2, @NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r2, "blue");
        Intrinsics.checkNotNullParameter(r3, "red");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<Long> a() {
        return this.a;
    }

    @NotNull
    public final List<Long> b() {
        return this.b;
    }

    public final boolean c() {
        if (this.a.contains(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.b.contains(Long.valueOf(com.yy.appbase.account.b.n())) == true) goto L8;
        return false;
    }

    public final boolean d() {
        if ((!this.a.isEmpty()) == false) goto L5;
        return true;
    L5:
        if ((!this.b.isEmpty()) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(y1.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.Team");
        y1 r6 = (y1) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r6.b) == true) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Team(blue=" + this.a + ", red=" + this.b + ')';
    }
}
