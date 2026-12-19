package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.gift.bean.f a;

    @NotNull
    private final GiftListFrom b;
    private final int c;

    @NotNull
    private final String d;
    private final long e;
    private final int f;
    private final int g;

    @NotNull
    private final String h;
    private final int i;
    private final int j;
    private final int k;

    @NotNull
    private final String l;

    @NotNull
    private final String m;

    @NotNull
    private final String n;

    @NotNull
    private final String o;

    @NotNull
    private final String p;
    private final int q;

    public e(@NotNull com.yy.mobile.framework.revenuesdk.gift.protocol.g r2, @NotNull com.yy.mobile.framework.revenuesdk.gift.bean.f r3, @NotNull GiftListFrom r4) {
        Intrinsics.checkNotNullParameter(r2, "response");
        Intrinsics.checkNotNullParameter(r3, "prop");
        Intrinsics.checkNotNullParameter(r4, "giftListFrom");
        this.a = r3;
        this.b = r4;
        this.c = r2.b();
        this.d = r2.l();
        this.e = r2.n();
        this.f = r2.a();
        this.g = r2.k();
        this.h = r2.i();
        this.i = r2.m();
        this.j = r2.p();
        this.k = r2.g();
        this.l = r2.e();
        this.m = r2.d();
        this.n = r2.f();
        this.o = r2.o();
        this.p = r2.h();
        this.q = r2.c();
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.gift.bean.f a() {
        return this.a;
    }
}
