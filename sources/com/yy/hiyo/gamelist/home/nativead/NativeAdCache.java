package com.yy.hiyo.gamelist.home.nativead;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.h;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NativeAdCache {

    @NotNull
    public static final NativeAdCache a = null;

    @NotNull
    private static final ConcurrentHashMap<com.yy.hiyo.gamelist.home.nativead.b, com.yy.hiyo.gamelist.home.nativead.a> b = null;

    @NotNull
    private static final ConcurrentHashMap<com.yy.hiyo.gamelist.home.nativead.b, com.yy.socialplatformbase.callback.c> c = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ com.yy.hiyo.gamelist.home.nativead.a b;

        public a(com.yy.socialplatformbase.callback.c r1, com.yy.hiyo.gamelist.home.nativead.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.n(this.b.b());
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ com.yy.hiyo.gamelist.home.nativead.b a;

        b(com.yy.hiyo.gamelist.home.nativead.b r1) {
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
        public void n(@NotNull com.yy.socialplatformbase.data.a r6) {
            Intrinsics.checkNotNullParameter(r6, "adEntity");
            m.l("HomeGameTab.NativeAdCache", "cacheAd, " + this.a + ", onAdLoadSuccess " + r6, new Object[0]);
            NativeAdCache.a().put(this.a, new com.yy.hiyo.gamelist.home.nativead.a(r6, System.currentTimeMillis()));
            com.yy.socialplatformbase.callback.c r0 = (com.yy.socialplatformbase.callback.c) NativeAdCache.b().get(this.a);
            if (r0 == null) goto L5;
            r0.n(r6);
        L5:
            NativeAdCache.b().remove(this.a);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r4, @Nullable String r5) {
            m.d("HomeGameTab.NativeAdCache", "cacheAd, " + this.a + ", onError " + r4 + ", " + r5, new Object[0]);
            com.yy.hiyo.gamelist.home.nativead.a r0 = (com.yy.hiyo.gamelist.home.nativead.a) NativeAdCache.a().get(this.a);
            if (r0 != null) goto L5;
        L9:
            com.yy.socialplatformbase.callback.c r1 = (com.yy.socialplatformbase.callback.c) NativeAdCache.b().get(this.a);
            if (r1 == null) goto L12;
            r1.onError(r4, r5);
        L12:
            NativeAdCache.b().remove(this.a);
            return;
        L5:
            if (((h) ServiceManagerProxy.getService(h.class)).z6(this.a.a()) == false) goto L9;
            com.yy.socialplatformbase.callback.c r6 = (com.yy.socialplatformbase.callback.c) NativeAdCache.b().get(this.a);
            if (r6 == null) goto L12;
            r6.n(r0.b());
            goto L12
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

    public static final class c implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ com.yy.hiyo.gamelist.home.nativead.b a;

        c(com.yy.hiyo.gamelist.home.nativead.b r1) {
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
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            m.l("HomeGameTab.NativeAdCache", "preloadAd, " + this.a + ", onAdLoadSuccess", new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            m.l("HomeGameTab.NativeAdCache", "preloadAd, " + this.a + ", onError, code: " + r3 + ", error: " + r4, new Object[0]);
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

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(h.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        a = new NativeAdCache();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    private NativeAdCache() {
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return b;
    }

    public static final /* synthetic */ ConcurrentHashMap b() {
        return c;
    }

    private final void f(final com.yy.hiyo.gamelist.home.nativead.b r4, final com.yy.socialplatformbase.callback.c r5) {
        m.l("HomeGameTab.NativeAdCache", "requestAd, " + r4, new Object[0]);
        ServiceManagerProxy.b(new d(new NativeAdCache$requestAd$1(r4, r5)));
    }

    public final void c(@NotNull com.yy.hiyo.gamelist.home.nativead.b r7, @NotNull com.yy.socialplatformbase.callback.c r8) {
        Intrinsics.checkNotNullParameter(r7, "key");
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l("HomeGameTab.NativeAdCache", "cacheAd, " + r7, new Object[0]);
        com.yy.hiyo.gamelist.home.nativead.a r0 = b.get(r7);
        if (r0 != null) goto L5;
    L10:
        ConcurrentHashMap<com.yy.hiyo.gamelist.home.nativead.b, com.yy.socialplatformbase.callback.c> r1 = c;
        boolean r3 = r1.containsKey(r7);
        r1.put(r7, r8);
        if (r3 == false) goto L14;
        m.w("HomeGameTab.NativeAdCache", "cacheAd, " + r7 + ", isRequesting, not requestAd", new Object[0]);
        return;
    L14:
        f(r7, new b(r7));
        return;
    L5:
        if (com.yy.hiyo.gamelist.home.nativead.c.a(r0) == false) goto L10;
        if (((h) ServiceManagerProxy.getService(h.class)).z6(r7.a()) == false) goto L10;
        m.l("HomeGameTab.NativeAdCache", "cacheAd, " + r7 + ", adCacheMap containsKey", new Object[0]);
        u.X(new a(r8, r0), 0);
    }

    public final void d(@NotNull com.yy.hiyo.gamelist.home.nativead.b r4) {
        Intrinsics.checkNotNullParameter(r4, "key");
        m.w("HomeGameTab.NativeAdCache", "onAdClickClose, " + r4, new Object[0]);
        b.remove(r4);
        ((h) ServiceManagerProxy.getService(h.class)).zx(r4.a());
    }

    public final void e(@NotNull com.yy.hiyo.gamelist.home.nativead.b r4) {
        Intrinsics.checkNotNullParameter(r4, "key");
        m.l("HomeGameTab.NativeAdCache", "preloadAd, " + r4, new Object[0]);
        c(r4, new c(r4));
    }
}
