package com.yy.hiyo.wallet.ad.test;

import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f {

    public static final class a implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ l<Boolean> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super Boolean> r1) {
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
        public void n(@NotNull com.yy.socialplatformbase.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "adEntity");
            l<Boolean> r3 = this.a;
            Result.a r0 = Result.Companion;
            r3.resumeWith(Result.m826constructorimpl(Boolean.TRUE));
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r1, @Nullable String r2) {
            l<Boolean> r3 = this.a;
            Result.a r4 = Result.Companion;
            r3.resumeWith(Result.m826constructorimpl(Boolean.FALSE));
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

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ l<Boolean> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super Boolean> r1) {
            this.a = r1;
        }

        private final void o(boolean r2) {
            if (this.a.a() == false) goto L6;
            Boolean r3 = Boolean.valueOf(r2);
            this.a.resumeWith(Result.m826constructorimpl(r3));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            com.yy.socialplatformbase.callback.b.i(this);
            o(true);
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
        public void onError(int r1, @Nullable String r2) {
            o(false);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
            o(true);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
            o(true);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    @Nullable
    public static final Object a(@NotNull AdTestWindow r4, int r5, @NotNull AdvertiseType r6, @NotNull kotlin.coroutines.c<? super Boolean> r7) {
        m r8 = new m(kotlin.coroutines.intrinsics.a.c(r7), 1);
        r8.B();
        com.yy.base.logger.m.l("AdTestWindow.Service", "cacheAd ad: " + r5, new Object[0]);
        if (r6 != AdvertiseType.smallBanner) goto L5;
        Result.a r9 = Result.Companion;
        r8.resumeWith(Result.m826constructorimpl(kotlin.coroutines.jvm.internal.a.a(true)));
    L6:
        Object r10 = r8.v();
        if (r10 != kotlin.coroutines.intrinsics.a.d()) goto L9;
        kotlin.coroutines.jvm.internal.e.c(r7);
    L9:
        return r10;
    L5:
        ((h) ServiceManagerProxy.getService(h.class)).YC(r5, new a(r8));
        goto L6
    }

    public static /* synthetic */ Object b(AdTestWindow r0, int r1, AdvertiseType r2, kotlin.coroutines.c r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = AdvertiseType.none;
    L6:
        return a(r0, r1, r2, r3);
    }

    public static final void c(@NotNull AdTestWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        ((h) ServiceManagerProxy.getService(h.class)).oq(r2);
    }

    @NotNull
    public static final String d(@NotNull AdTestWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        com.yy.hiyo.wallet.ad.config.e r3 = com.yy.hiyo.wallet.ad.a.d().b(r2);
        if (r3 != null) goto L5;
        r3 = com.yy.hiyo.wallet.ad.config.b.d().b(r2);
    L5:
        String r4 = new com.google.gson.f().j().b().u(r3);
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4;
    }

    @Nullable
    public static final Object e(@NotNull AdTestWindow r2, int r3, @NotNull ViewGroup r4, @NotNull kotlin.coroutines.c<? super Boolean> r5) {
        m r6 = new m(kotlin.coroutines.intrinsics.a.c(r5), 1);
        r6.B();
        ((h) ServiceManagerProxy.getService(h.class)).s5(r3, r4, new b(r6));
        Object r7 = r6.v();
        if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r5);
    L5:
        return r7;
    }
}
