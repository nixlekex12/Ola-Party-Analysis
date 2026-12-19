package com.yy.hiyo.wallet.ad;

import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class j implements com.yy.socialplatformbase.callback.c {
    public j() {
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
    public /* synthetic */ Map g() {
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

    @Override // com.yy.socialplatformbase.callback.e
    public void n(@Nullable com.yy.socialplatformbase.data.a r1) {
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onAdClicked() {
        com.yy.socialplatformbase.callback.b.j(this);
    }

    @Override // com.yy.socialplatformbase.callback.e
    public /* synthetic */ void onError(int r1, String r2) {
        com.yy.socialplatformbase.callback.d.a(this, r1, r2);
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
