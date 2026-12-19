package com.duowan.hiyo.soloshow.base;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    @NotNull
    private final SoloShowType a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private SoloShowEntrance d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;

    @NotNull
    private AvatarPoint i;
    private boolean j;

    @NotNull
    private String k;
    private boolean l;
    private boolean m;

    @Nullable
    private c n;
    private long o;
    private long p;

    @Nullable
    private Map<String, Object> q;

    @Nullable
    private Map<String, Object> r;

    public g(@NotNull SoloShowType r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r5, "sessionId");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = SoloShowEntrance.Unspecified;
        this.i = new AvatarPoint(0.0f, 0.0f);
        this.j = true;
        this.k = "";
        this.o = -1;
        this.p = -1;
    }

    public final void A(boolean r1) {
        this.h = r1;
    }

    public final void B(boolean r1) {
        this.f = r1;
    }

    @Nullable
    public final Map<String, Object> a() {
        return this.r;
    }

    @NotNull
    public final SoloShowEntrance b() {
        return this.d;
    }

    @Nullable
    public final c c() {
        return this.n;
    }

    @NotNull
    public final String d() {
        return this.k;
    }

    public final long e() {
        return this.o;
    }

    public final boolean f() {
        return this.e;
    }

    @Nullable
    public final Map<String, Object> g() {
        return this.q;
    }

    @NotNull
    public final AvatarPoint h() {
        return this.i;
    }

    @NotNull
    public final String i() {
        return this.c;
    }

    public final boolean j() {
        return this.l;
    }

    public final boolean k() {
        return this.m;
    }

    public final boolean l() {
        return this.j;
    }

    @NotNull
    public final SoloShowType m() {
        return this.a;
    }

    public final long n() {
        return this.b;
    }

    public final boolean o() {
        return this.f;
    }

    public final boolean p() {
        return this.g;
    }

    public final boolean q() {
        return this.h;
    }

    public final void r(@Nullable Map<String, Object> r1) {
        this.r = r1;
    }

    public final void s(@NotNull SoloShowEntrance r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void t(@Nullable c r1) {
        this.n = r1;
    }

    @NotNull
    public String toString() {
        return "type:" + this.a + " sessionId:" + this.c + " uid:" + this.b + " isTrain:" + this.e;
    }

    public final void u(long r1) {
        this.o = r1;
    }

    public final void v(boolean r1) {
        this.e = r1;
    }

    public final void w(@Nullable Map<String, Object> r1) {
        this.q = r1;
    }

    public final void x(boolean r1) {
        this.l = r1;
    }

    public final void y(boolean r1) {
        this.m = r1;
    }

    public final void z(boolean r1) {
        this.j = r1;
    }
}
