package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private final boolean h;

    @Nullable
    private final Long i;

    public e0(long r2, long r4, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, boolean r11, @Nullable Long r12) {
        Intrinsics.checkNotNullParameter(r6, "bgBannerUrl");
        Intrinsics.checkNotNullParameter(r7, "wipeUrl");
        Intrinsics.checkNotNullParameter(r8, "sendUserBgUrl");
        Intrinsics.checkNotNullParameter(r9, "commonEffectBgUrl");
        Intrinsics.checkNotNullParameter(r10, "image");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.e = r8;
        this.f = r9;
        this.g = r10;
        this.h = r11;
        this.i = r12;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @Nullable
    public final Long b() {
        return this.i;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e0) == true) goto L8;
        return false;
    L8:
        e0 r9 = (e0) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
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
        if (Intrinsics.c(this.i, r9.i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    public int hashCode() {
        int r0 = ((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31;
        boolean r1 = this.h;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        Long r4 = this.i;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return r3 + r5;
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "GfConfigItem(id=" + this.a + ", level=" + this.b + ", bgBannerUrl=" + this.c + ", wipeUrl=" + this.d + ", sendUserBgUrl=" + this.e + ", commonEffectBgUrl=" + this.f + ", image=" + this.g + ", isLarge=" + this.h + ", diamond=" + this.i + ')';
    }
}
