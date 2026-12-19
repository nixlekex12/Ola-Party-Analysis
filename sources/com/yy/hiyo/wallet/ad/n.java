package com.yy.hiyo.wallet.ad;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class n implements com.yy.socialplatformbase.callback.c {

    @Nullable
    private final com.yy.socialplatformbase.callback.c a;

    public n(@Nullable com.yy.socialplatformbase.callback.c r1) {
        this.a = r1;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void a() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void b(@NotNull com.yy.socialplatformbase.data.a r2) {
        Intrinsics.checkNotNullParameter(r2, "adEntity");
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void c(long r2, long r4) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.c(r2, r4);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void d() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void e(long r2, long r4) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.e(r2, r4);
        return;
    }

    public boolean equals(@Nullable Object r2) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.equals(r2);
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void f(long r2, long r4) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2, r4);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    @Nullable
    public Map<String, String> g() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.g();
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void h() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    public int hashCode() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    @Override // com.yy.socialplatformbase.callback.c
    @NotNull
    public String i() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L5;
        String r1 = r0.i();
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void j() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void k(@Nullable com.yy.socialplatformbase.data.a r2) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public int l() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.l();
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void m() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.m();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.e
    public void n(@Nullable com.yy.socialplatformbase.data.a r2) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.n(r2);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void onAdClicked() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.e
    public void onError(int r2, @Nullable String r3) {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.onError(r2, r3);
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void onInterstitialDismissed() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.onInterstitialDismissed();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void onRewardedVideoClosed() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.onRewardedVideoClosed();
        return;
    }

    @Override // com.yy.socialplatformbase.callback.c
    public void onRewardedVideoCompleted() {
        com.yy.socialplatformbase.callback.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.onRewardedVideoCompleted();
        return;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.a);
    }
}
