package com.yy.hiyo.wallet.base.floatplay;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final FloatPlayType a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @Nullable
    private final String g;

    @NotNull
    private final FromSource h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;

    @NotNull
    private Map<String, Object> n;

    @Nullable
    private String o;

    public a(@NotNull FloatPlayType r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @Nullable String r8, @NotNull FromSource r9) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "playId");
        Intrinsics.checkNotNullParameter(r4, "iconUrl");
        Intrinsics.checkNotNullParameter(r5, "name");
        Intrinsics.checkNotNullParameter(r6, "roomId");
        Intrinsics.checkNotNullParameter(r7, "jump");
        Intrinsics.checkNotNullParameter(r9, "source");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = com.yy.appbase.f.f;
        this.j = 80;
        this.n = new LinkedHashMap();
        this.o = "";
    }

    public final boolean a() {
        return this.l;
    }

    @NotNull
    public final Map<String, Object> b() {
        return this.n;
    }

    @Nullable
    public final String c() {
        return this.o;
    }

    public final int d() {
        return this.j;
    }

    @NotNull
    public final String e() {
        return this.c;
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
        if (this.h == r6.h) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    public final int g() {
        return this.i;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    public int hashCode() {
        int r0 = ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        String r1 = this.g;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((r0 + r2) * 31) + this.h.hashCode();
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public final String i() {
        return this.b;
    }

    @NotNull
    public final FromSource j() {
        return this.h;
    }

    public final boolean k() {
        return this.m;
    }

    @NotNull
    public final FloatPlayType l() {
        return this.a;
    }

    @Nullable
    public final String m() {
        return this.g;
    }

    public final boolean n() {
        return this.k;
    }

    public final void o(boolean r1) {
        this.l = r1;
    }

    public final void p(@NotNull Map<String, Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void q(@Nullable String r1) {
        this.o = r1;
    }

    public final void r(int r1) {
        this.j = r1;
    }

    public final void s(int r1) {
        this.i = r1;
    }

    public final void t(boolean r1) {
        this.k = r1;
    }

    @NotNull
    public String toString() {
        return "CreatePlayHandlerParam(type=" + this.a + ", playId=" + this.b + ", iconUrl=" + this.c + ", name=" + this.d + ", roomId=" + this.e + ", jump=" + this.f + ", WHRatio=" + this.g + ", source=" + this.h + ')';
    }

    public final void u(boolean r1) {
        this.m = r1;
    }
}
