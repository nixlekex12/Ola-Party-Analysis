package com.yy.hiyo.newchannellist;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {
    private final long a;

    @NotNull
    private final Map<String, String> b;

    @NotNull
    private final String c;

    @NotNull
    private final Map<String, String> d;

    @NotNull
    private final String e;

    @NotNull
    private final Map<String, String> f;

    @NotNull
    private final String g;
    private final boolean h;
    private final int i;

    @NotNull
    private final String j;
    private final int k;

    public c0(long r2, @NotNull Map<String, String> r4, @NotNull String r5, @NotNull Map<String, String> r6, @NotNull String r7, @NotNull Map<String, String> r8, @NotNull String r9, boolean r10, int r11, @NotNull String r12, int r13) {
        Intrinsics.checkNotNullParameter(r4, "name");
        Intrinsics.checkNotNullParameter(r5, "iconUrl");
        Intrinsics.checkNotNullParameter(r6, "iconMsg");
        Intrinsics.checkNotNullParameter(r7, "cover");
        Intrinsics.checkNotNullParameter(r8, "description");
        Intrinsics.checkNotNullParameter(r9, "coverBorder");
        Intrinsics.checkNotNullParameter(r12, "descriptionColor");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.j;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final long e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c0) == true) goto L8;
        return false;
    L8:
        c0 r9 = (c0) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L41;
        return false;
    L41:
        return true;
    }

    public final boolean f() {
        return this.h;
    }

    public final int g() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    public int hashCode() {
        int r0 = ((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31;
        boolean r1 = this.h;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((((((r0 + r2) * 31) + this.i) * 31) + this.j.hashCode()) * 31) + this.k;
    }

    @NotNull
    public String toString() {
        return "RecomTagConfig(id=" + this.a + ", name=" + this.b + ", iconUrl=" + this.c + ", iconMsg=" + this.d + ", cover=" + this.e + ", description=" + this.f + ", coverBorder=" + this.g + ", showLightSweep=" + this.h + ", style=" + this.i + ", descriptionColor=" + this.j + ", tagType=" + this.k + ')';
    }
}
