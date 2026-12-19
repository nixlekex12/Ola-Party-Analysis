package com.yy.hiyo.channel.base.bean;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 {

    @NotNull
    private final List<a> a;

    @NotNull
    private final List<a> b;

    @NotNull
    private final List<a> c;

    @NotNull
    private final List<a> d;

    @NotNull
    private final List<a> e;

    @NotNull
    private final List<a> f;

    @NotNull
    private final Map<Integer, List<a>> g;

    @NotNull
    private final List<Integer> h;

    @NotNull
    private final String i;

    @NotNull
    private final List<a> j;

    @NotNull
    private final List<a> k;

    @NotNull
    private final List<a> l;

    public static final class a {
        private final int a;
        private final int b;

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

        @NotNull
        private final String h;

        public a(int r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r4, "iconUrl");
            Intrinsics.checkNotNullParameter(r5, "bgUrl");
            Intrinsics.checkNotNullParameter(r6, "jumpUrl");
            Intrinsics.checkNotNullParameter(r7, "subType");
            Intrinsics.checkNotNullParameter(r8, "name");
            Intrinsics.checkNotNullParameter(r9, "textColor");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
        }

        @NotNull
        public final String a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.e;
        }

        public final int d() {
            return this.a;
        }

        @NotNull
        public final String e() {
            return this.g;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r6.e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r6.f) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.g, r6.g) == true) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.h, r6.h) == true) goto L32;
            return false;
        L32:
            return true;
        }

        @NotNull
        public final String f() {
            return this.f;
        }

        public final int g() {
            return this.b;
        }

        @NotNull
        public final String h() {
            return this.h;
        }

        public int hashCode() {
            return (((((((((((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserTagItemConfig(level=" + this.a + ", tagStyle=" + this.b + ", iconUrl=" + this.c + ", bgUrl=" + this.d + ", jumpUrl=" + this.e + ", subType=" + this.f + ", name=" + this.g + ", textColor=" + this.h + ')';
        }
    }

    public d2(@NotNull List<a> r2, @NotNull List<a> r3, @NotNull List<a> r4, @NotNull List<a> r5, @NotNull List<a> r6, @NotNull List<a> r7, @NotNull Map<Integer, List<a>> r8, @NotNull List<Integer> r9, @NotNull String r10, @NotNull List<a> r11, @NotNull List<a> r12, @NotNull List<a> r13) {
        Intrinsics.checkNotNullParameter(r2, "payLevelConf");
        Intrinsics.checkNotNullParameter(r3, "rechargeConf");
        Intrinsics.checkNotNullParameter(r4, "familyConf");
        Intrinsics.checkNotNullParameter(r5, "nobleConf");
        Intrinsics.checkNotNullParameter(r6, "vidConf");
        Intrinsics.checkNotNullParameter(r7, "userLevelConf");
        Intrinsics.checkNotNullParameter(r8, "extraConf");
        Intrinsics.checkNotNullParameter(r9, "ignoreMedalIds");
        Intrinsics.checkNotNullParameter(r10, "version");
        Intrinsics.checkNotNullParameter(r11, "familyMemberConf");
        Intrinsics.checkNotNullParameter(r12, "vipShading");
        Intrinsics.checkNotNullParameter(r13, "customMedalConf");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
    }

    @NotNull
    public final List<a> a() {
        return this.l;
    }

    @NotNull
    public final Map<Integer, List<a>> b() {
        return this.g;
    }

    @NotNull
    public final List<a> c() {
        return this.c;
    }

    @NotNull
    public final List<a> d() {
        return this.j;
    }

    @NotNull
    public final List<Integer> e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d2) == true) goto L8;
        return false;
    L8:
        d2 r6 = (d2) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r6.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r6.k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r6.l) == true) goto L44;
        return false;
    L44:
        return true;
    }

    @NotNull
    public final List<a> f() {
        return this.d;
    }

    @NotNull
    public final List<a> g() {
        return this.a;
    }

    @NotNull
    public final List<a> h() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    @NotNull
    public final List<a> i() {
        return this.f;
    }

    @NotNull
    public final String j() {
        return this.i;
    }

    @NotNull
    public final List<a> k() {
        return this.e;
    }

    @NotNull
    public final List<a> l() {
        return this.k;
    }

    @NotNull
    public String toString() {
        return "UserTagConfigs(payLevelConf=" + this.a + ", rechargeConf=" + this.b + ", familyConf=" + this.c + ", nobleConf=" + this.d + ", vidConf=" + this.e + ", userLevelConf=" + this.f + ", extraConf=" + this.g + ", ignoreMedalIds=" + this.h + ", version=" + this.i + ", familyMemberConf=" + this.j + ", vipShading=" + this.k + ", customMedalConf=" + this.l + ')';
    }
}
