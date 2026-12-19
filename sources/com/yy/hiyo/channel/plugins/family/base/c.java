package com.yy.hiyo.channel.plugins.family.base;

import biz.CInfo;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final CInfo a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private long e;
    private long f;
    private long g;

    @NotNull
    private String h;
    private long i;

    @NotNull
    private String j;
    private long k;
    private long l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;

    @NotNull
    private List<k> p;

    @NotNull
    private List<String> q;
    private boolean r;
    private boolean s;

    public c(@NotNull CInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "cInfo");
        this.a = r3;
        String r0 = r3.cid;
        Intrinsics.checkNotNullExpressionValue(r0, "cInfo.cid");
        this.b = r0;
        String r1 = r3.name;
        Intrinsics.checkNotNullExpressionValue(r1, "cInfo.name");
        this.c = r1;
        String r2 = r3.avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "cInfo.avatar");
        this.d = r2;
        Long r4 = r3.role_limit.member;
        Intrinsics.checkNotNullExpressionValue(r4, "cInfo.role_limit.member");
        this.f = r4.longValue();
        this.h = "";
        this.j = "";
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = r.m();
        this.q = r.m();
        this.s = true;
    }

    public final void A(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void B(long r1) {
        this.e = r1;
    }

    public final void C(boolean r1) {
        this.s = r1;
    }

    public final void D(long r1) {
        this.l = r1;
    }

    public final void E(long r1) {
        this.g = r1;
    }

    public final void F(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void G(long r1) {
        this.k = r1;
    }

    @NotNull
    public final CInfo a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final List<k> d() {
        return this.p;
    }

    public final long e() {
        return this.i;
    }

    @NotNull
    public final String f() {
        return this.j;
    }

    public final long g() {
        return this.f;
    }

    @NotNull
    public final String h() {
        return this.m;
    }

    @NotNull
    public final String i() {
        return this.o;
    }

    @NotNull
    public final String j() {
        return this.n;
    }

    public final long k() {
        return this.e;
    }

    @NotNull
    public final String l() {
        return this.c;
    }

    public final boolean m() {
        return this.s;
    }

    public final long n() {
        return this.l;
    }

    public final long o() {
        return this.g;
    }

    @NotNull
    public final String p() {
        return this.h;
    }

    public final long q() {
        return this.k;
    }

    public final boolean r() {
        return this.r;
    }

    public final void s(@NotNull List<k> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    public final void t(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void u(long r1) {
        this.i = r1;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void w(long r1) {
        this.f = r1;
    }

    public final void x(boolean r1) {
        this.r = r1;
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }
}
