package com.yy.hiyo.channel.base.bean;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k1 {
    private final long a;

    @NotNull
    private final String b;

    @Nullable
    private final Map<String, String> c;

    @NotNull
    private final String d;

    @Nullable
    private final Map<String, String> e;

    @NotNull
    private final String f;
    private final boolean g;
    private final int h;

    @NotNull
    private final String i;

    public k1(long r2, @NotNull String r4, @Nullable Map<String, String> r5, @NotNull String r6, @Nullable Map<String, String> r7, @NotNull String r8, boolean r9, int r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r4, "iconUrl");
        Intrinsics.checkNotNullParameter(r6, "coverUrl");
        Intrinsics.checkNotNullParameter(r8, "coverBorder");
        Intrinsics.checkNotNullParameter(r11, "descriptionColor");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.i;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @Nullable
    public final Map<String, String> e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof k1) == true) goto L8;
        return false;
    L8:
        k1 r9 = (k1) r8;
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
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public final boolean f() {
        return this.g;
    }

    public final int g() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    public int hashCode() {
        int r0 = ((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31;
        Map<String, String> r1 = this.c;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((r0 + r3) * 31) + this.d.hashCode()) * 31;
        Map<String, String> r5 = this.e;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        int r6 = (((r4 + r2) * 31) + this.f.hashCode()) * 31;
        boolean r7 = this.g;
        ?? r8 = r7;
        if (r7 == false) goto L14;
        r8 = 1;
    L14:
        return ((((r6 + r8) * 31) + this.h) * 31) + this.i.hashCode();
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "RrecTagMeta(id=" + this.a + ", iconUrl=" + this.b + ", msgContent=" + this.c + ", coverUrl=" + this.d + ", description=" + this.e + ", coverBorder=" + this.f + ", showLightSweep=" + this.g + ", style=" + this.h + ", descriptionColor=" + this.i + ')';
    }
}
