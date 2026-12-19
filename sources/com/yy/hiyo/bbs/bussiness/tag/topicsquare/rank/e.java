package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final a i = null;

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final List<String> e;
    private final long f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public e(@NotNull String r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull List<String> r6, long r7, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r4, "title");
        Intrinsics.checkNotNullParameter(r5, "subTitle");
        Intrinsics.checkNotNullParameter(r6, "covers");
        Intrinsics.checkNotNullParameter(r9, "creatorAvatar");
        Intrinsics.checkNotNullParameter(r10, "creatorName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r9;
        this.h = r10;
    }

    public /* synthetic */ e(String r14, int r15, String r16, String r17, List r18, long r19, String r21, String r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 32) == 0) goto L5;
        long r9 = 0;
    L7:
        if ((r23 & 64) == 0) goto L9;
        String r11 = "";
    L11:
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        String r12 = "";
    L14:
        this(r14, r15, r16, r17, r18, r9, r11, r12);
        return;
    L13:
        r12 = r22;
        goto L14
    L9:
        r11 = r21;
        goto L11
    L5:
        r9 = r19;
        goto L7
    }

    @NotNull
    public final List<String> a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.h;
    }

    public final long d() {
        return this.f;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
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
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        return this.c;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @NotNull
    public String toString() {
        return "TagRankItem(id=" + this.a + ", rank=" + this.b + ", title=" + this.c + ", subTitle=" + this.d + ", covers=" + this.e + ", creatorUid=" + this.f + ", creatorAvatar=" + this.g + ", creatorName=" + this.h + ')';
    }
}
