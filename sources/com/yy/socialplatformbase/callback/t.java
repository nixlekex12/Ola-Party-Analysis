package com.yy.socialplatformbase.callback;

import java.lang.ref.WeakReference;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class t<T> implements c {

    @NotNull
    private final WeakReference<T> a;

    public t(T r2) {
        this.a = new WeakReference(r2);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void a() {
        b.i(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
        b.k(this, r1);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void c(long r1, long r3) {
        b.d(this, r1, r3);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void d() {
        b.e(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void e(long r1, long r3) {
        b.f(this, r1, r3);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void f(long r1, long r3) {
        b.h(this, r1, r3);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ Map g() {
        return b.c(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void h() {
        b.n(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ String i() {
        return b.b(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void j() {
        b.o(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
        b.g(this, r1);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ int l() {
        return b.a(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void m() {
        b.m(this);
    }

    @NotNull
    public final WeakReference<T> o() {
        return this.a;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onAdClicked() {
        b.j(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onInterstitialDismissed() {
        b.l(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onRewardedVideoClosed() {
        b.p(this);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public /* synthetic */ void onRewardedVideoCompleted() {
        b.q(this);
    }
}
