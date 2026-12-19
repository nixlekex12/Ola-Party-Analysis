package com.yy.hiyo.game.framework.module.ads;

import com.yy.hiyo.game.service.bean.j;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements com.yy.socialplatformbase.callback.c {

    @Nullable
    private final j a;

    public a(@Nullable j r1) {
        this.a = r1;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void a() {
        com.yy.socialplatformbase.callback.b.i(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
        com.yy.socialplatformbase.callback.b.k(this, r1);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void c(long r1, long r3) {
        com.yy.socialplatformbase.callback.b.d(this, r1, r3);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void d() {
        com.yy.socialplatformbase.callback.b.e(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void e(long r1, long r3) {
        com.yy.socialplatformbase.callback.b.f(this, r1, r3);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void f(long r1, long r3) {
        com.yy.socialplatformbase.callback.b.h(this, r1, r3);
    }

    @Override // com.yy.socialplatformbase.callback.c
    @Nullable
    public Map<String, String> g() {
        j r0 = this.a;
        if (r0 == null) goto L5;
        Map<String, String> r1 = j0.A(com.yy.hiyo.game.service.bean.b.a(r0));
        Object r2 = this.a.getExtendValue("session_id", 0L);
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Long");
        long r6 = ((Long) r2).longValue();
        if (r6 <= 0) goto L9;
        r1.putAll(j0.e(o.a("session_id", String.valueOf(r6))));
    L9:
        Map<? extends String, ? extends String> r3 = com.yy.socialplatformbase.callback.b.c(this);
        if (r3 != null) goto L12;
        r3 = j0.h();
    L12:
        r1.putAll(r3);
        return r1;
    L5:
        return com.yy.socialplatformbase.callback.b.c(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void h() {
        com.yy.socialplatformbase.callback.b.n(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ String i() {
        return com.yy.socialplatformbase.callback.b.b(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void j() {
        com.yy.socialplatformbase.callback.b.o(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
        com.yy.socialplatformbase.callback.b.g(this, r1);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ int l() {
        return com.yy.socialplatformbase.callback.b.a(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void m() {
        com.yy.socialplatformbase.callback.b.m(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onAdClicked() {
        com.yy.socialplatformbase.callback.b.j(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onInterstitialDismissed() {
        com.yy.socialplatformbase.callback.b.l(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onRewardedVideoClosed() {
        com.yy.socialplatformbase.callback.b.p(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onRewardedVideoCompleted() {
        com.yy.socialplatformbase.callback.b.q(this);
    }
}
