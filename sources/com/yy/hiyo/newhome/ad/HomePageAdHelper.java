package com.yy.hiyo.newhome.ad;

import android.text.TextUtils;
import android.util.SparseArray;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.bottomad.BottomAdData;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.appbase.unifyconfig.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.callback.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomePageAdHelper {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final SparseArray<BottomAdData.BottomItem> e = null;
    private static int f;

    @NotNull
    private static final j<h> g = null;

    @NotNull
    private static final j<HashMap<HomeNaviType, Integer>> h = null;
    private int a;
    private long b;
    private long c;

    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.ad.HomePageAdHelper$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2189a implements Runnable {
            public RunnableC2189a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a r0 = HomePageAdHelper.d;
                h r1 = a.b(r0);
                if (r1 == null) goto L6;
                r1.YC(a.c(r0), new b());
                return;
            }
        }

        public static final class b implements com.yy.socialplatformbase.callback.c {
            b() {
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
                StringBuilder r0 = new StringBuilder();
                r0.append("onAdLoadSuccess ad:");
                if (r3 == null) goto L5;
                String r4 = r3.g();
            L6:
                r0.append(r4);
                m.b("HomePageAdHelper", r0.toString(), new Object[0]);
                return;
            L5:
                r4 = null;
                goto L6
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onAdClicked() {
                com.yy.socialplatformbase.callback.b.j(this);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r1, @Nullable String r2) {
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

        @SourceDebugExtension
        public static final class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                UnifyConfig.INSTANCE.getConfigData(BssCode.BOTTOM_TAB_CLICK_AD, new d());
            }
        }

        @SourceDebugExtension
        public static final class d implements e<com.yy.appbase.unifyconfig.config.bottomad.a> {
            d() {
            }

            public void a(@Nullable com.yy.appbase.unifyconfig.config.bottomad.a r4) {
                UnifyConfig.INSTANCE.unregisterListener(BssCode.BOTTOM_TAB_CLICK_AD, this);
                if (r4 == null) goto L12;
                BottomAdData r5 = r4.a;
                if (r5 == null) goto L12;
                a r0 = HomePageAdHelper.d;
                HomePageAdHelper.e(r5.clickCount);
                List<BottomAdData.BottomItem> r6 = r5.items;
                if (r6 == null) goto L12;
                Intrinsics.checkNotNullExpressionValue(r6, "items");
                Iterator<T> r7 = r6.iterator();
            L10:
                if (r7.hasNext() == false) goto L12;
                BottomAdData.BottomItem r1 = (BottomAdData.BottomItem) r7.next();
                HomePageAdHelper.b().put(r1.tabId, r1);
            L12:
                a.a(HomePageAdHelper.d);
            }

            @Override // com.yy.appbase.unifyconfig.e
            public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
                a((com.yy.appbase.unifyconfig.config.bottomad.a) r1);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.e();
        }

        public static final /* synthetic */ h b(a r0) {
            return r0.f();
        }

        public static final /* synthetic */ int c(a r0) {
            return r0.h();
        }

        public static final /* synthetic */ HashMap d(a r0) {
            return r0.i();
        }

        private final void e() {
            if (u.O() == false) goto L5;
            u.S(new RunnableC2189a());
            return;
        L5:
            a r0 = HomePageAdHelper.d;
            h r1 = b(r0);
            if (r1 == null) goto L10;
            r1.YC(c(r0), new b());
            return;
        }

        private final h f() {
            return (h) HomePageAdHelper.a().getValue();
        }

        private final void g() {
            if (u.O() == false) goto L5;
            u.S(new c());
            return;
        L5:
            UnifyConfig.INSTANCE.getConfigData(BssCode.BOTTOM_TAB_CLICK_AD, new d());
        }

        private final int h() {
            return zc.c.c();
        }

        private final HashMap<HomeNaviType, Integer> i() {
            return (HashMap) HomePageAdHelper.c().getValue();
        }

        public final void j() {
            g();
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ HomePageAdHelper b;
        final /* synthetic */ Function0<Unit> c;

        b(Ref$BooleanRef r1, HomePageAdHelper r2, Function0<Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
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
        public void onError(int r2, @Nullable String r3) {
            d.a(this, r2, r3);
            if (this.a.element == true) goto L5;
            HomePageAdHelper.d(this.b, this.c, Boolean.FALSE);
        L5:
            this.a.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
            if (this.a.element == true) goto L5;
            HomePageAdHelper.l(this.b, this.c, null, 2, null);
        L5:
            this.a.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
            if (this.a.element == true) goto L5;
            HomePageAdHelper.l(this.b, this.c, null, 2, null);
        L5:
            this.a.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ int b;

        public c(long r1, int r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = "key_bottom_tab_click_" + this.a;
            StringBuilder r1 = new StringBuilder();
            r1.append(System.currentTimeMillis());
            r1.append('_');
            r1.append(this.b);
            d1.y(r0, r1.toString());
        }
    }

    static {
        d = new a(null);
        e = new SparseArray();
        g = k.b(HomePageAdHelper$Companion$adService$2.INSTANCE);
        h = k.b(HomePageAdHelper$Companion$typeIndexMap$2.INSTANCE);
    }

    public HomePageAdHelper() {
    }

    public static final /* synthetic */ j a() {
        return g;
    }

    public static final /* synthetic */ SparseArray b() {
        return e;
    }

    public static final /* synthetic */ j c() {
        return h;
    }

    public static final /* synthetic */ void d(HomePageAdHelper r0, Function0 r1, Boolean r2) {
        r0.k(r1, r2);
    }

    public static final /* synthetic */ void e(int r0) {
        f = r0;
    }

    private final boolean g(HomeNaviType r4) {
        SparseArray<BottomAdData.BottomItem> r0 = e;
        if (r0.size() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        return false;
    L8:
        Integer r5 = (Integer) a.d(d).get(r4);
        if (r5 == null) goto L14;
        BottomAdData.BottomItem r6 = r0.get(r5.intValue());
        if (r6 != null) goto L13;
        return false;
    L13:
        return r6.showAd;
    L14:
        return false;
    L5:
        r1 = false;
        goto L6
    }

    private final int h() {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 > 0) goto L6;
        m.d("HomePageAdHelper", "uid illegal return", new Object[0]);
        return 0;
    L6:
        String r5 = d1.o("key_bottom_tab_click_" + r0);
        if (TextUtils.isEmpty(r5) == false) goto L9;
        return 0;
    L9:
        Intrinsics.checkNotNullExpressionValue(r5, "clickString");
        List r1 = kotlin.text.h.J0(r5, new String[]{"_"}, false, 0, 6, null);
        if (s1.r(p1.Q((String) r.k0(r1, 0), 0), System.currentTimeMillis()) == true) goto L13;
        return 0;
    L13:
        return p1.O((String) r.k0(r1, 1), 0);
    }

    private final boolean i() {
        a r0 = d;
        h r1 = a.b(r0);
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if (r1.z6(a.c(r0)) != true) goto L7;
        return true;
    }

    private final void j(Function0<Unit> r6) {
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        a r1 = d;
        h r2 = a.b(r1);
        if (r2 == null) goto L6;
        r2.x9(a.c(r1), null, new b(r0, this, r6));
        return;
    }

    private final void k(final Function0<Unit> r2, Boolean r3) {
        com.yy.weight.extensions.k.w(this, new HomePageAdHelper$onAdClose$1(r2));
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L6;
        a.a(d);
        return;
    }

    static /* synthetic */ void l(HomePageAdHelper r0, Function0 r1, Boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = Boolean.TRUE;
    L5:
        r0.k(r1, r2);
    }

    private final void m(int r6) {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 > 0) goto L7;
        m.d("HomePageAdHelper", "uid illegal return", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.S(new c(r0, r6));
        return;
    L9:
        StringBuilder r1 = new StringBuilder();
        r1.append(System.currentTimeMillis());
        r1.append('_');
        r1.append(r6);
        d1.y("key_bottom_tab_click_" + r0, r1.toString());
    }

    public final void f(@NotNull HomeNaviType r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "onContinue");
        if (g(r5) == true) goto L7;
        r6.invoke();
        return;
    L7:
        if (this.b == com.yy.appbase.account.b.n()) goto L9;
    L10:
        this.c = System.currentTimeMillis();
        this.a = h();
    L11:
        this.b = com.yy.appbase.account.b.n();
        int r7 = this.a + 1;
        this.a = r7;
        m(r7);
        if (this.a >= f) goto L16;
        r6.invoke();
        return;
    L16:
        if (i() == true) goto L19;
        r6.invoke();
        a.a(d);
        return;
    L19:
        j(r6);
        return;
    L9:
        if (s1.r(System.currentTimeMillis(), this.c) == true) goto L11;
        goto L10
    }
}
