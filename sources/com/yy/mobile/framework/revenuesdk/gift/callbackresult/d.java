package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.gift.protocol.g a;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> b;

    @NotNull
    private final GiftListFrom c;
    private final int d;

    @NotNull
    private final String e;
    private final long f;
    private final int g;
    private int h;

    @NotNull
    private String i;
    private int j;
    private int k;
    private int l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    @NotNull
    private String q;
    private int r;

    public d(@NotNull com.yy.mobile.framework.revenuesdk.gift.protocol.g r2, @NotNull List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r3, @NotNull GiftListFrom r4) {
        Intrinsics.checkNotNullParameter(r2, "response");
        Intrinsics.checkNotNullParameter(r3, "propsList");
        Intrinsics.checkNotNullParameter(r4, "giftListFrom");
        this.a = r2;
        this.b = r3;
        this.c = r4;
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
    public final GiftListFrom f() {
        return this.c;
    }

    @NotNull
    public final String g() {
        return this.o;
    }

    public final int h() {
        return this.l;
    }

    @NotNull
    public final String i() {
        return this.q;
    }

    @NotNull
    public final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> j() {
        return this.b;
    }

    public final int k() {
        return this.h;
    }

    @NotNull
    public final String l() {
        return this.e;
    }

    public final int m() {
        return this.j;
    }

    public final long n() {
        return this.f;
    }

    @NotNull
    public final String o() {
        return this.p;
    }

    public final int p() {
        return this.k;
    }
}
