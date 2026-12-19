package com.yy.hiyo.wallet.ad.v3;

import android.view.ViewGroup;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.hiyo.wallet.ad.AdCachePool;
import com.yy.hiyo.wallet.ad.AdStatisHelper;
import com.yy.hiyo.wallet.ad.n;
import com.yy.socialplatformbase.data.AdShowConfigData;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.matrix.advert.api.admin.CacheTimingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AdManagerV3 implements AdCachePool.a {

    @NotNull
    private final String a;
    private boolean b;

    @NotNull
    private final AdConfigProviderV3 c;

    @NotNull
    private final AdLimiter d;

    @NotNull
    private final ConcurrentHashMap<Integer, com.yy.hiyo.wallet.base.bean.a> e;

    @NotNull
    private final ConcurrentHashMap<Integer, AtomicInteger> f;

    @NotNull
    private final ConcurrentHashMap<Integer, Integer> g;

    @NotNull
    private final ConcurrentHashMap<String, Long> h;

    @NotNull
    private final ConcurrentHashMap<Integer, AdCacheTask> i;

    public static final class a implements com.yy.socialplatformbase.callback.a {
        final /* synthetic */ AdManagerV3 a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.wallet.ad.config.e c;
        final /* synthetic */ com.yy.hiyo.wallet.ad.v3.d d;
        final /* synthetic */ com.yy.socialplatformbase.callback.c e;
        final /* synthetic */ com.yy.socialplatformbase.callback.a f;

        a(AdManagerV3 r1, int r2, com.yy.hiyo.wallet.ad.config.e r3, com.yy.hiyo.wallet.ad.v3.d r4, com.yy.socialplatformbase.callback.c r5, com.yy.socialplatformbase.callback.a r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            if (r3 == null) goto L8;
            AdCachePool.a.k(this.b, r3);
            com.yy.hiyo.wallet.ad.config.e r0 = this.c;
            if (r0 == null) goto L6;
            int r1 = r0.l();
        L7:
            r3.m(r1);
            goto L8
        L6:
            r1 = -1;
        L8:
            AdManagerV3.k(this.a).remove(this.d.e());
            this.e.n(r3);
            com.yy.socialplatformbase.callback.a r2 = this.f;
            if (r2 == null) goto L12;
            r2.n(r3);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            AdManagerV3.k(this.a).remove(this.d.e());
            this.e.onError(r3, r4);
            com.yy.socialplatformbase.callback.a r0 = this.f;
            if (r0 == null) goto L6;
            r0.onError(r3, r4);
            return;
        }
    }

    public static final class b implements AdConfigProviderV3.a {
        final /* synthetic */ AdManagerV3 a;

        b(AdManagerV3 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.ad.v3.AdConfigProviderV3.a
        public void a() {
            if (AdManagerV3.n(this.a) == true) goto L5;
            return;
        L5:
            AdManagerV3.q(this.a, false);
            this.a.F(CacheTimingType.CacheTimingTypeOpenApp);
        }
    }

    @SourceDebugExtension
    public static final class c extends n {
        final /* synthetic */ com.yy.hiyo.wallet.base.bean.a b;
        final /* synthetic */ AdManagerV3 c;
        final /* synthetic */ int d;
        final /* synthetic */ com.yy.socialplatformbase.data.a e;

        c(com.yy.socialplatformbase.callback.c r1, com.yy.hiyo.wallet.base.bean.a r2, AdManagerV3 r3, int r4, com.yy.socialplatformbase.data.a r5) {
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            super(r1);
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.c
        public void a() {
            super.a();
            AdManagerV3.l(this.c).remove(Integer.valueOf(this.d));
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.c
        public void h() {
            com.yy.hiyo.wallet.base.bean.a r0 = this.b;
            if (r0 == null) goto L5;
            AdManagerV3 r1 = this.c;
            Integer r2 = Integer.valueOf(this.d);
            AdManagerV3.l(r1).put(r2, r0);
        L5:
            super.h();
            AdManagerV3.g(this.c).q(this.d);
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.e
        public void onError(int r4, @Nullable String r5) {
            super.onError(r4, r5);
            if (g.f == false) goto L14;
            com.yy.socialplatformbase.data.a r6 = this.e;
            if (r6 == null) goto L8;
            String r7 = r6.g();
            if (r7 == null) goto L8;
        L12:
            ToastUtils.q(g.b, "获取广告失败,localAdId=" + this.d + ",error=" + r5 + ",placeId:" + r7, 0);
            return;
        L8:
            com.yy.hiyo.wallet.base.bean.a r8 = this.b;
            if (r8 == null) goto L11;
            r7 = r8.e();
            goto L12
        L11:
            r7 = null;
            goto L12
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            super.onInterstitialDismissed();
            AdManagerV3.l(this.c).remove(Integer.valueOf(this.d));
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            super.onRewardedVideoClosed();
            AdManagerV3.l(this.c).remove(Integer.valueOf(this.d));
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ AdManagerV3 a;
        final /* synthetic */ CacheTimingType b;

        public d(AdManagerV3 r1, CacheTimingType r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Set<com.yy.hiyo.wallet.ad.v3.a> r0 = AdManagerV3.i(this.a).q(this.b);
            if (r0 == null) goto L8;
            Iterator<T> r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L10;
            com.yy.hiyo.wallet.ad.v3.a r2 = (com.yy.hiyo.wallet.ad.v3.a) r1.next();
            m.l(AdManagerV3.m(this.a), "start cacheAd scene:" + this.b + " localAdId" + r2.i(), new Object[0]);
            this.a.r(r2.i(), r2.a(), false, false, null);
            goto L6
        L10:
            return;
        }
    }

    public AdManagerV3() {
        this.a = "FTAdv.AdManagerV3";
        this.b = true;
        AdConfigProviderV3 r0 = new AdConfigProviderV3(new b(this));
        this.c = r0;
        this.d = new AdLimiter(r0);
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
    }

    private final void C(int r12, ViewGroup r13, com.yy.socialplatformbase.callback.c r14, boolean r15, AdShowConfigData r16, boolean r17) {
        kotlinx.coroutines.g.d(com.yy.base.coroutine.c.a.a(), null, null, new AdManagerV3$loadAd$1(this, r12, r14, r15, r13, r16, r17, null), 3, null);
    }

    private final void E(int r13, int r14, com.yy.hiyo.wallet.base.bean.a r15, ViewGroup r16, com.yy.socialplatformbase.data.a r17, AdShowConfigData r18, com.yy.hiyo.wallet.ad.config.e r19, com.yy.socialplatformbase.callback.c r20) {
        if (r17 != null) goto L23;
        if (r15 != null) goto L6;
    L8:
        boolean r2 = false;
    L10:
        if (r2 == false) goto L14;
        if (r15.b() != AdvertiseType.motivation.getValue()) goto L14;
    L19:
        if (r14 != AdvertiseType.nativeAd.type) goto L23;
        if (r20 == null) goto L33;
        f.a(r20, 99999991, "Ad Entity null");
        return;
    L33:
        return;
    L14:
        if (r14 == AdvertiseType.AppOpen.type) goto L19;
        if (r20 == null) goto L32;
        f.a(r20, 99999991, "Invalid Ad id");
        return;
    L32:
        return;
    L6:
        if (r15.d() != 102) goto L8;
        r2 = true;
    L23:
        com.yy.socialplatformbase.callback.c r5 = AdStatisHelper.f(new c(r20, r15, this, r13, r17), r13, r19, r15, r17);
        if (g.f == false) goto L30;
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("start load adId:");
        r1.append(r13);
        r1.append(" placementId:");
        if (r15 == null) goto L28;
        String r3 = r15.e();
    L29:
        r1.append(r3);
        m.l(r0, r1.toString(), new Object[0]);
        goto L30
    L28:
        r3 = null;
    L30:
        com.yy.hiyo.wallet.ad.g.e(r13, r15, r16, r17, r18, r5, r19, "V3");
    }

    private final int G(int r3) {
        AtomicInteger r0 = this.f.get(Integer.valueOf(r3));
        if (r0 != null) goto L6;
        r0 = new AtomicInteger(0);
        Integer r4 = Integer.valueOf(r3);
        this.f.put(r4, r0);
    L6:
        return r0.incrementAndGet();
    }

    public static final /* synthetic */ void c(AdManagerV3 r0, int r1, com.yy.socialplatformbase.callback.c r2, boolean r3, boolean r4, int r5) {
        r0.s(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void d(AdManagerV3 r0, int r1, com.yy.socialplatformbase.callback.a r2, com.yy.hiyo.wallet.ad.v3.d r3, com.yy.hiyo.wallet.ad.config.e r4) {
        r0.t(r1, r2, r3, r4);
    }

    public static final /* synthetic */ boolean e(AdManagerV3 r0, com.yy.hiyo.wallet.ad.v3.a r1) {
        return r0.u(r1);
    }

    public static final /* synthetic */ ConcurrentHashMap f(AdManagerV3 r0) {
        return r0.g;
    }

    public static final /* synthetic */ AdLimiter g(AdManagerV3 r0) {
        return r0.d;
    }

    public static final /* synthetic */ ConcurrentHashMap h(AdManagerV3 r0) {
        return r0.f;
    }

    public static final /* synthetic */ AdConfigProviderV3 i(AdManagerV3 r0) {
        return r0.c;
    }

    public static final /* synthetic */ ConcurrentHashMap j(AdManagerV3 r0) {
        return r0.i;
    }

    public static final /* synthetic */ ConcurrentHashMap k(AdManagerV3 r0) {
        return r0.h;
    }

    public static final /* synthetic */ ConcurrentHashMap l(AdManagerV3 r0) {
        return r0.e;
    }

    public static final /* synthetic */ String m(AdManagerV3 r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean n(AdManagerV3 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void o(AdManagerV3 r0, int r1, int r2, com.yy.hiyo.wallet.base.bean.a r3, ViewGroup r4, com.yy.socialplatformbase.data.a r5, AdShowConfigData r6, com.yy.hiyo.wallet.ad.config.e r7, com.yy.socialplatformbase.callback.c r8) {
        r0.E(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static final /* synthetic */ int p(AdManagerV3 r0, int r1) {
        return r0.G(r1);
    }

    public static final /* synthetic */ void q(AdManagerV3 r0, boolean r1) {
        r0.b = r1;
    }

    private final void s(int r11, com.yy.socialplatformbase.callback.c r12, boolean r13, boolean r14, int r15) {
        kotlinx.coroutines.g.d(com.yy.base.coroutine.c.a.a(), null, null, new AdManagerV3$cacheAd$1(this, r11, r12, r14, r13, r15, null), 3, null);
    }

    private final void t(int r10, com.yy.socialplatformbase.callback.a r11, com.yy.hiyo.wallet.ad.v3.d r12, com.yy.hiyo.wallet.ad.config.e r13) {
        Long r0 = this.h.get(r12.e());
        if (r0 != null) goto L5;
    L10:
        com.yy.socialplatformbase.callback.c r7 = AdStatisHelper.e(null, r10, r13, r12, null);
        ConcurrentHashMap<String, Long> r1 = this.h;
        String r2 = r12.e();
        Intrinsics.checkNotNullExpressionValue(r2, "adConfigItem.placementId");
        r1.put(r2, Long.valueOf(s1.k()));
        if (g.f == false) goto L13;
        m.l(this.a, "start cache adId:" + r10 + " placementId:" + r12.e(), new Object[0]);
    L13:
        com.yy.hiyo.wallet.ad.g.c(r10, r12, r13, new a(this, r10, r13, r12, r7, r11), "V3");
        return;
    L5:
        if ((s1.k() - r0.longValue()) >= 4000) goto L10;
        m.d(this.a, "request interval short " + r10 + ';' + r12.e(), new Object[0]);
        if (r11 == null) goto L15;
        r11.onError(99999998, "error_type_request_interval_short");
        return;
    }

    private final boolean u(com.yy.hiyo.wallet.ad.v3.a r3) {
        if (r3.a() != AdvertiseType.smallBanner.getValue()) goto L5;
    L7:
        return false;
    L5:
        if (r3.a() == AdvertiseType.bigBanner.getValue()) goto L7;
        return true;
    }

    private final boolean v(int r5) {
        int r0 = com.yy.appbase.unifyconfig.config.g.c.c();
        Integer r1 = this.g.get(Integer.valueOf(r5));
        if (r1 != null) goto L5;
        r1 = 0;
    L5:
        int r2 = r1.intValue();
        AtomicInteger r6 = this.f.get(Integer.valueOf(r5));
        if (r6 == null) goto L8;
        int r7 = r6.get();
    L10:
        if ((r7 - r2) >= r0) goto L13;
        return true;
    L13:
        return false;
    L8:
        r7 = 0;
        goto L10
    }

    public void A() {
        this.c.u();
    }

    public void B(int r8, @Nullable ViewGroup r9, int r10, @Nullable com.yy.socialplatformbase.callback.c r11, boolean r12, boolean r13, @Nullable AdShowConfigData r14) {
        C(r8, r9, r11, r12, r14, false);
    }

    public void D(int r8, @Nullable ViewGroup r9, int r10, @Nullable com.yy.socialplatformbase.callback.c r11, @Nullable AdShowConfigData r12) {
        C(r8, r9, r11, false, r12, true);
    }

    public final void F(@NotNull CacheTimingType r5) {
        Intrinsics.checkNotNullParameter(r5, "cacheTimingType");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.wallet.ad.AdCachePool.a
    public void a(@NotNull LinkedList<com.yy.socialplatformbase.data.a> r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "list");
        if (r7.size() > 1) goto L5;
        return;
    L5:
        com.yy.hiyo.wallet.ad.v3.a r9 = this.c.m(r8);
        if (r9 == null) goto L33;
        List<com.yy.hiyo.wallet.ad.v3.d> r10 = r9.c();
        if (r10 == null) goto L34;
        LinkedList r0 = new LinkedList();
        Iterator<T> r11 = r10.iterator();
    L12:
        if (r11.hasNext() == false) goto L23;
        com.yy.hiyo.wallet.ad.v3.d r1 = (com.yy.hiyo.wallet.ad.v3.d) r11.next();
        Iterator r2 = r7.iterator();
    L15:
        if (r2.hasNext() == false) goto L19;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.socialplatformbase.data.a) r3).g(), r1.e()) == false) goto L15;
    L20:
        com.yy.socialplatformbase.data.a r4 = (com.yy.socialplatformbase.data.a) r3;
        if (r4 == null) goto L12;
        r0.addLast(r4);
        goto L12
    L19:
        r3 = null;
        goto L20
    L23:
        r7.clear();
        r7.addAll(r0);
        return;
    L34:
        return;
    }

    @Override // com.yy.hiyo.wallet.ad.AdCachePool.a
    public void b(@NotNull List<? extends com.yy.socialplatformbase.data.a> r15) {
        Intrinsics.checkNotNullParameter(r15, "adEntity");
        m.l(this.a, "onCache Expired , reCache cnt:" + r15.size(), new Object[0]);
        Iterator<T> r16 = r15.iterator();
    L4:
        if (r16.hasNext() == false) goto L18;
        com.yy.socialplatformbase.data.a r13 = (com.yy.socialplatformbase.data.a) r16.next();
        int r0 = r13.r;
        com.yy.hiyo.wallet.ad.v3.a r1 = this.c.m(r0);
        if (r1 == null) goto L4;
        m.l(this.a, "reCache " + r0, new Object[0]);
        Iterator<T> r3 = r1.c().iterator();
    L9:
        if (r3.hasNext() == false) goto L13;
        Object r4 = r3.next();
        if (Intrinsics.c(((com.yy.hiyo.wallet.ad.v3.d) r4).e(), r13.g()) == false) goto L9;
    L14:
        AdStatisHelper.p(r0, com.yy.hiyo.wallet.ad.v3.b.a(r1, Integer.valueOf(r13.h())), (com.yy.hiyo.wallet.ad.v3.d) r4, "ad_expired", null, -1, -1, null, r13);
        if (v(r0) == true) goto L16;
        m.l(this.a, "onCache Expired,but no need cache again " + r0, new Object[0]);
        goto L4
    L16:
        m.l(this.a, "onCache Expired,start cache " + r0, new Object[0]);
        s(r0, null, true, false, 0);
        goto L4
    L13:
        r4 = null;
        goto L14
    }

    public void r(int r7, int r8, boolean r9, boolean r10, @Nullable com.yy.socialplatformbase.callback.c r11) {
        s(r7, r11, false, false, 0);
    }

    public void w() {
        this.c.k();
    }

    @Nullable
    public com.yy.hiyo.wallet.base.bean.a x(int r2) {
        return this.e.get(Integer.valueOf(r2));
    }

    @Nullable
    public final Integer y(int r2) {
        com.yy.hiyo.wallet.ad.v3.a r3 = this.c.m(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r3.k());
    }

    public final long z(int r3) {
        return this.d.o(r3);
    }
}
