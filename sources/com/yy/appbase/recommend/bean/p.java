package com.yy.appbase.recommend.bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItemStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    @NotNull
    public static final a r = null;

    @NotNull
    private static final Map<String, Integer> s = null;
    private final long a;

    @NotNull
    private String b;
    private int c;
    private int d;
    private boolean e;
    private int f;
    private int g;

    @NotNull
    private List<String> h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @Nullable
    private List<String> l;

    @Nullable
    private List<String> m;
    private boolean n;

    @NotNull
    private String o;

    @NotNull
    private String p;
    private int q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Integer r4 = b().get(r2);
            if (r4 != null) goto L6;
            r4 = Integer.valueOf(r3);
        L6:
            return r4.intValue();
        }

        @NotNull
        public final Map<String, Integer> b() {
            return p.a();
        }
    }

    static {
        r = new a(null);
        s = j0.k(new Pair[]{kotlin.o.a("my_channel", 3), kotlin.o.a("recommend", 1), kotlin.o.a("game", 2), kotlin.o.a("radio", 5), kotlin.o.a("live", 5), kotlin.o.a("nearby", 6), kotlin.o.a("others", 0), kotlin.o.a("chat", 8), kotlin.o.a("ktv", 10), kotlin.o.a("pickme", 9), kotlin.o.a("gcc", 11), kotlin.o.a("multivideo", 12), kotlin.o.a("global", 13), kotlin.o.a("family", 14)});
    }

    public p(long r1) {
        this.a = r1;
        this.b = "";
        this.h = new ArrayList();
        this.i = "";
        this.j = "";
        this.k = "";
        this.o = "";
        this.p = "";
        this.q = RoomTabItemStyle.GAME_TAB_STYLE.getValue();
    }

    public static final /* synthetic */ Map a() {
        return s;
    }

    public final void A(boolean r1) {
        this.n = r1;
    }

    public final void B(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void C(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void D(@Nullable List<String> r1) {
        this.l = r1;
    }

    public final void E(int r1) {
        this.d = r1;
    }

    public final void F(int r1) {
        this.q = r1;
    }

    public final void G(int r1) {
        this.g = r1;
    }

    public final void H(int r1) {
        this.c = r1;
    }

    @NotNull
    public final String b() {
        return this.j;
    }

    @NotNull
    public final String c() {
        return this.i;
    }

    public final int d() {
        return this.f;
    }

    @NotNull
    public final String e() {
        return this.o;
    }

    public final boolean f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.p;
    }

    @Nullable
    public final List<String> h() {
        return this.m;
    }

    @NotNull
    public final List<String> i() {
        return this.h;
    }

    @NotNull
    public final String j() {
        return this.k;
    }

    public final long k() {
        return this.a;
    }

    @NotNull
    public final String l() {
        return this.b;
    }

    @Nullable
    public final List<String> m() {
        return this.l;
    }

    public final int n() {
        return this.d;
    }

    public final int o() {
        return this.q;
    }

    public final int p() {
        return this.g;
    }

    public final int q() {
        return this.c;
    }

    public final boolean r() {
        return this.n;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @NotNull
    public String toString() {
        return "Tab(id=" + this.a + ", name='" + this.b + "', type=" + this.c + ", pos=" + this.d + ", default=" + this.e + ", catId=" + this.f + ')';
    }

    public final void u(int r1) {
        this.f = r1;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void w(boolean r1) {
        this.e = r1;
    }

    public final void x(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    public final void y(@Nullable List<String> r1) {
        this.m = r1;
    }

    public final void z(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }
}
