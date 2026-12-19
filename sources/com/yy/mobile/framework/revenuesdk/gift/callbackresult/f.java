package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> a;

    @NotNull
    private final List<GiftListFrom> b;

    @NotNull
    private final List<Integer> c;
    private final int d;

    @NotNull
    private final String e;
    private final long f;
    private final int g;
    private final int h;

    @NotNull
    private final String i;
    private final int j;
    private final int k;
    private final int l;

    @NotNull
    private final String m;

    @NotNull
    private final String n;

    @NotNull
    private final String o;

    @NotNull
    private final String p;

    @NotNull
    private final String q;
    private final int r;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull com.yy.mobile.framework.revenuesdk.gift.protocol.g r2, @NotNull List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r3, @NotNull List<? extends GiftListFrom> r4, @NotNull List<Integer> r5) {
        Intrinsics.checkNotNullParameter(r2, "response");
        Intrinsics.checkNotNullParameter(r3, "propsList");
        Intrinsics.checkNotNullParameter(r4, "giftListFrom");
        Intrinsics.checkNotNullParameter(r5, "notFoundPropsIdList");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r2.b();
        this.e = r2.l();
        this.f = r2.n();
        this.g = r2.a();
        this.h = r2.k();
        this.i = r2.i();
        this.j = r2.m();
        this.k = r2.p();
        this.l = r2.g();
        this.m = r2.e();
        this.n = r2.d();
        this.o = r2.f();
        this.p = r2.o();
        this.q = r2.h();
        this.r = r2.c();
    }

    public /* synthetic */ f(com.yy.mobile.framework.revenuesdk.gift.protocol.g r1, List r2, List r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = r.m();
    L5:
        this(r1, r2, r3, r4);
    }

    public final int a() {
        return this.g;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.r;
    }

    @NotNull
    public final String d() {
        return this.n;
    }

    @NotNull
    public final String e() {
        return this.m;
    }

    @NotNull
    public final String f() {
        return this.o;
    }

    public final int g() {
        return this.l;
    }

    @NotNull
    public final String h() {
        return this.q;
    }

    @NotNull
    public final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> i() {
        return this.a;
    }

    public final int j() {
        return this.h;
    }

    @NotNull
    public final String k() {
        return this.e;
    }

    public final int l() {
        return this.j;
    }

    public final long m() {
        return this.f;
    }

    @NotNull
    public final String n() {
        return this.p;
    }

    public final int o() {
        return this.k;
    }
}
