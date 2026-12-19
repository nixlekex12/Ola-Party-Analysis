package com.yy.hiyo.me.drawer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class r {
    private final boolean a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public r(boolean r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "leftIcon");
        Intrinsics.checkNotNullParameter(r4, "text");
        Intrinsics.checkNotNullParameter(r5, "jumpUri");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(r.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.me.drawer.OptionViewConfig");
        r r6 = (r) r5;
        if (this.a == r6.a) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r6.b) == true) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.c, r6.c) == true) goto L22;
        return false;
    L22:
        if (Intrinsics.c(this.d, r6.d) == true) goto L24;
        return false;
    L24:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adid.a.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "OptionViewConfig(visible=" + this.a + ", leftIcon=" + this.b + ", text=" + this.c + ", jumpUri=" + this.d + ')';
    }
}
