package com.yy.hiyo.wallet.ad;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.taskexecutor.u;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class AdStatisHelper {

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetWorkType {
    }

    private static class a implements com.yy.socialplatformbase.callback.c {
        private final com.yy.socialplatformbase.callback.c a;
        private final String b;
        private final int c;
        private final com.yy.hiyo.wallet.base.bean.a d;
        private final com.yy.hiyo.wallet.ad.config.e e;
        private final com.yy.socialplatformbase.data.a f;
        private final String g;
        private final int h;
        private long i;
        private long j;
        private final int k;
        private boolean l;
        private boolean m;
        private final Runnable n;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.AdStatisHelper$a$a, reason: collision with other inner class name */
        class RunnableC2442a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2442a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.o(this.a) == null) goto L6;
                AdStatisHelper.b(a.p(this.a), a.q(this.a), a.r(this.a), "load_timeout", a.o(this.a).d(), System.currentTimeMillis() - a.s(this.a));
                return;
            }
        }

        a(int r16, com.yy.socialplatformbase.callback.c r17, int r18, com.yy.hiyo.wallet.ad.config.e r19, com.yy.hiyo.wallet.base.bean.a r20, com.yy.socialplatformbase.data.a r21) {
            this.b = "";
            RunnableC2442a r12 = new RunnableC2442a(this);
            this.n = r12;
            this.k = r16;
            this.a = r17;
            this.c = r18;
            this.e = r19;
            this.d = r20;
            this.f = r21;
            if (r20 == null) goto L6;
            this.g = r20.e();
            int r2 = r20.b();
        L5:
            this.h = r2;
            if (r21 != null) goto L12;
            AdStatisHelper.p(r18, r19, r20, "ad_request", "", 0, 0, g(), null);
            this.i = System.currentTimeMillis();
            u.r(r12, 60000);
            return;
        L12:
            return;
        L6:
            if (r21 == null) goto L8;
            this.g = r21.g();
            r2 = r21.b();
            goto L5
        L8:
            this.g = "";
            r2 = -1;
            goto L5
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.bean.a o(a r0) {
            return r0.d;
        }

        static /* synthetic */ String p(a r0) {
            return r0.g;
        }

        static /* synthetic */ int q(a r0) {
            return r0.c;
        }

        static /* synthetic */ int r(a r0) {
            return r0.h;
        }

        static /* synthetic */ long s(a r2) {
            return r2.i;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            com.yy.hiyo.wallet.base.bean.a r1 = this.d;
            if (r1 == null) goto L9;
            AdStatisHelper.b(this.g, this.c, this.h, "ad_close", r1.d(), System.currentTimeMillis() - this.j);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void c(long r10, long r12) {
            AdStatisHelper.c(this.c, this.e, this.d, "openad_cold_loading_failed", "", r10, r12);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void d() {
            AdStatisHelper.c(this.c, this.e, this.d, "openad_cold_loading_start", "", 0, 0);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void e(long r10, long r12) {
            AdStatisHelper.c(this.c, this.e, this.d, "openad_cold_loading_success", "", r10, r12);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void f(long r10, long r12) {
            AdStatisHelper.c(this.c, this.e, this.d, "ad_play_result_success", "", r10, r12);
        }

        @Override // com.yy.socialplatformbase.callback.c
        @Nullable
        public Map<String, String> g() {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            return r0.g();
        L6:
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void h() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.h();
        L6:
            if (this.h == AdvertiseType.interstitial.getValue()) goto L8;
        L9:
            this.m = true;
            AdStatisHelper.p(this.c, this.e, this.d, "ad_show", "", 0, 0, g(), this.f);
        L10:
            this.l = true;
            this.j = System.currentTimeMillis();
            com.yy.hiyo.wallet.base.bean.a r1 = this.d;
            if (r1 == null) goto L14;
            AdStatisHelper.b(this.g, this.c, this.h, "ad_show", r1.d(), 0);
            return;
        L14:
            return;
        L8:
            if (this.m == true) goto L10;
            goto L9
        }

        @Override // com.yy.socialplatformbase.callback.c
        public String i() {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.i();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void j() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.j();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void k(@Nullable com.yy.socialplatformbase.data.a r12) {
            AdStatisHelper.p(this.c, this.e, this.d, "openad_hot_show", "", 0, 0, null, r12);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public int l() {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.l();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void m() {
            com.yy.base.logger.m.o();
            if (this.m == true) goto L5;
            this.m = true;
            AdStatisHelper.p(this.c, this.e, this.d, "ad_show", "", 0, 0, g(), this.f);
        L5:
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L9;
            r0.m();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r13) {
            if (com.yy.base.logger.m.o() == true) goto L8;
            Object[] r0 = new Object[5];
            boolean r2 = false;
            r0[0] = "";
            r0[1] = Integer.valueOf(this.c);
            if (r13 != null) goto L7;
            r2 = true;
        L7:
            r0[2] = Boolean.valueOf(r2);
            r0[3] = this.g;
            r0[4] = Integer.valueOf(this.h);
            com.yy.base.logger.m.b("AdStatisHelper", "%s onAdLoadSuccess localAdId: %s, adEntity == null: %b, placementId: %s, adType: %d", r0);
        L8:
            com.yy.socialplatformbase.callback.c r1 = this.a;
            if (r1 == null) goto L12;
            r1.n(r13);
        L12:
            if (this.f != null) goto L17;
            AdStatisHelper.p(this.c, this.e, this.d, "fill_up_success", "", this.i, System.currentTimeMillis(), null, r13);
            u.Z(this.n);
            com.yy.hiyo.wallet.base.bean.a r14 = this.d;
            if (r14 == null) goto L18;
            AdStatisHelper.b(this.g, this.c, this.h, "load_success", r14.d(), System.currentTimeMillis() - this.i);
            return;
        L18:
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onAdClicked() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L5;
            r0.onAdClicked();
        L5:
            AdStatisHelper.p(this.c, this.e, this.d, "ad_click", "", 0, 0, g(), this.f);
            com.yy.hiyo.wallet.base.bean.a r1 = this.d;
            if (r1 == null) goto L9;
            AdStatisHelper.b(this.g, this.c, this.h, "ad_click", r1.d(), System.currentTimeMillis() - this.j);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r11, String r12) {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L5;
            r0.onError(r11, r12);
        L5:
            int r13 = this.k;
            if (r13 != 0) goto L11;
            AdStatisHelper.c(this.c, this.e, this.d, "fill_up_fail", String.valueOf(r11), 0, 0);
            u.Z(this.n);
            com.yy.hiyo.wallet.base.bean.a r14 = this.d;
            if (r14 == null) goto L19;
            AdStatisHelper.d(this.g, this.c, this.h, "load_fail", r14.d(), System.currentTimeMillis() - this.j, r11);
            return;
        L19:
            return;
        L11:
            if (r13 == 1) goto L13;
            return;
        L13:
            if (this.l == false) goto L16;
            AdStatisHelper.c(this.c, this.e, this.d, "ad_play_result_fail", String.valueOf(r11), 0, 0);
        L16:
            if (this.d.b() != AdvertiseType.smallBanner.getValue()) goto L22;
            AdStatisHelper.c(this.c, this.e, this.d, "fill_up_fail", String.valueOf(r11), 0, 0);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.onInterstitialDismissed();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L5;
            r0.onRewardedVideoClosed();
        L5:
            this.l = false;
            AdStatisHelper.c(this.c, this.e, this.d, "ad_play_result_success", "", 0, 0);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoCompleted() {
            com.yy.base.logger.m.o();
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.onRewardedVideoCompleted();
            return;
        }
    }

    public static /* synthetic */ void a(int r0, com.yy.hiyo.wallet.ad.config.e r1, com.yy.hiyo.wallet.base.bean.a r2, String r3, String r4, long r5, long r7, Map r9, com.yy.socialplatformbase.data.a r10) {
        i(r0, r1, r2, r3, r4, r5, r7, r9, r10);
    }

    static /* synthetic */ void b(String r0, int r1, int r2, String r3, int r4, long r5) {
        q(r0, r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void c(int r0, com.yy.hiyo.wallet.ad.config.e r1, com.yy.hiyo.wallet.base.bean.a r2, String r3, String r4, long r5, long r7) {
        o(r0, r1, r2, r3, r4, r5, r7);
    }

    static /* synthetic */ void d(String r0, int r1, int r2, String r3, int r4, long r5, int r7) {
        n(r0, r1, r2, r3, r4, r5, r7);
    }

    public static com.yy.socialplatformbase.callback.c e(com.yy.socialplatformbase.callback.c r8, int r9, @Nullable com.yy.hiyo.wallet.ad.config.e r10, com.yy.hiyo.wallet.base.bean.a r11, @Nullable com.yy.socialplatformbase.data.a r12) {
        return new a(0, r8, r9, r10, r11, r12);
    }

    public static com.yy.socialplatformbase.callback.c f(com.yy.socialplatformbase.callback.c r8, int r9, @Nullable com.yy.hiyo.wallet.ad.config.e r10, com.yy.hiyo.wallet.base.bean.a r11, @Nullable com.yy.socialplatformbase.data.a r12) {
        return new a(1, r8, r9, r10, r11, r12);
    }

    private static StatisContent g(String r3, int r4, int r5, String r6, int r7, long r8) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "advertising");
        r0.h("sfield", r6);
        r0.h("sfieldtwo", r3);
        r0.g("sfieldthree", r8);
        r0.f("ifield", r4);
        r0.f("ifieldtwo", r5);
        r0.f("ifieldthree", r7);
        return r0;
    }

    private static int h() {
        int r0 = com.yy.base.utils.network.g.G(com.yy.base.g.b);
        if (r0 != 1) goto L6;
        return 1;
    L6:
        if (r0 != 3) goto L10;
        return 2;
    L10:
        if (r0 != 4) goto L13;
        return 3;
    L13:
        if (r0 != 6) goto L16;
        return 5;
    L16:
        return 4;
    }

    private static /* synthetic */ void i(int r0, com.yy.hiyo.wallet.ad.config.e r1, com.yy.hiyo.wallet.base.bean.a r2, String r3, String r4, long r5, long r7, Map r9, com.yy.socialplatformbase.data.a r10) {
        p(r0, r1, r2, r3, r4, r5, r7, r9, r10);
    }

    public static void j(int r4, com.yy.hiyo.wallet.base.bean.a r5, com.yy.hiyo.wallet.ad.config.f r6, int r7) {
        if (r5 == null) goto L7;
        if (r6 == null) goto L8;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "advertising");
        r0.h("sfield", "change_id_when_error");
        r0.h("sfieldtwo", r5.e() + "--" + r6.b());
        r0.h("sfieldthree", r5.b() + "--" + r6.c().getValue());
        r0.h("sfieldfour", r5.c().value() + "--" + r6.d().value());
        r0.f("ifield", r4);
        r0.f("ifieldtwo", r7);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L8:
        return;
    }

    public static void k(int r7, long r8) {
        com.yy.hiyo.wallet.base.bean.a r0 = AdConfigureManager.INSTANCE.getLocalAdPlacementMap().get(Integer.valueOf(r7));
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("AdStatisHelper", "monitorLoadCacheAd can not found adConfigBean, localAdId: %s", new Object[]{Integer.valueOf(r7)});
        return;
    L6:
        q(r0.e(), r7, r0.b(), "show_cache", r0.d(), System.currentTimeMillis() - r8);
    }

    static com.yy.socialplatformbase.callback.c l(int r6, com.yy.socialplatformbase.callback.c r7) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r6);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("AdStatisHelper", "proxyCacheAd can not found ad config, localAdId: %s", new Object[]{Integer.valueOf(r6)});
        return r7;
    L6:
        com.yy.hiyo.wallet.base.bean.a r4 = AdConfigureManager.INSTANCE.getLocalAdPlacementMap().get(Integer.valueOf(r6));
        if (r4 != null) goto L11;
        com.yy.base.logger.m.d("AdStatisHelper", "proxyCacheAd can not found adConfigBean, localAdId: %s", new Object[]{Integer.valueOf(r6)});
        return r7;
    L11:
        return e(r7, r6, r0, r4, null);
    }

    static com.yy.socialplatformbase.callback.c m(int r6, com.yy.socialplatformbase.data.a r7, com.yy.socialplatformbase.callback.c r8) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r6);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("AdStatisHelper", "proxyLoadAd can not found ad config, localAdId: %s", new Object[]{Integer.valueOf(r6)});
        return r8;
    L6:
        com.yy.hiyo.wallet.base.bean.a r4 = AdConfigureManager.INSTANCE.getLocalAdPlacementMap().get(Integer.valueOf(r6));
        if (r4 != null) goto L11;
        com.yy.base.logger.m.d("AdStatisHelper", "proxyCacheAd can not found adConfigBean, localAdId: %s", new Object[]{Integer.valueOf(r6)});
        return r8;
    L11:
        return f(r8, r6, r0, r4, r7);
    }

    private static void n(String r0, int r1, int r2, String r3, int r4, long r5, int r7) {
        StatisContent r6 = g(r0, r1, r2, r3, r4, r5);
        r6.f("ifieldfour", r7);
        com.yy.yylite.commonbase.hiido.i.M(r6);
    }

    private static void o(int r11, com.yy.hiyo.wallet.ad.config.e r12, com.yy.hiyo.wallet.base.bean.a r13, String r14, String r15, long r16, long r18) {
        p(r11, r12, r13, r14, r15, r16, r18, null, null);
    }

    public static void p(final int r14, @Nullable final com.yy.hiyo.wallet.ad.config.e r15, final com.yy.hiyo.wallet.base.bean.a r16, final String r17, final String r18, final long r19, final long r21, @Nullable final Map<String, String> r23, @Nullable final com.yy.socialplatformbase.data.a r24) {
        if (r16 != null) goto L5;
        return;
    L5:
        if (r24 != null) goto L7;
    L10:
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028437").p("ad_id", r16.e()).p("ad_type", String.valueOf(r16.b())).p("ad_type_id", String.valueOf(r14)).p("function_id", r17).p("condition_id", String.valueOf(com.yy.hiyo.wallet.ad.config.a.s().r())).p("ad_source_type", String.valueOf(r16.c()));
        if (r15 == null) goto L13;
        r0.p("conf_id", String.valueOf(r15.e())).p("ad_group_id", String.valueOf(r15.c()));
    L13:
        String r2 = "ad_manager";
        if ((r16 instanceof com.yy.hiyo.wallet.ad.v3.d) == false) goto L20;
        com.yy.hiyo.wallet.ad.v3.d r3 = (com.yy.hiyo.wallet.ad.v3.d) r16;
        r0.p("ad_manager", "3").p("ad_load_setting", r3.m()).p("location_id_30", r3.l()).p("ad_group_id_30", r3.k()).p("ad_strategy_id_30", r3.n());
        if (r15 == null) goto L23;
        if (r15.l() <= 0) goto L23;
        String r1 = String.valueOf(r15.l());
        r2 = "ad_request_time";
    L21:
        r0.p(r2, r1);
    L23:
        if ("fill_up_success".equals(r17) == false) goto L25;
        r0.p(HiAnalyticsConstant.BI_KEY_NET_TYPE, String.valueOf(h()));
        r0.p("start_time", String.valueOf(r19));
        r0.p("end_time", String.valueOf(r21));
    L25:
        if (r24 == null) goto L36;
        if ("ad_show".equals(r17) == false) goto L29;
    L34:
        r0.p("ad_revenue", String.valueOf(r24.l));
        r0.p("ad_sourcename", r24.i);
        r0.p("mediation_group_name", r24.j);
        r0.p("revenue_PrecisionType", String.valueOf(r24.k));
        goto L36
    L29:
        if ("openad_hot_show".equals(r17) == true) goto L34;
        if ("fill_up_success".equals(r17) == true) goto L34;
        if ("ad_click".equals(r17) == true) goto L34;
    L36:
        if (r19 <= 0) goto L39;
        r0.p("start_time", String.valueOf(r19));
    L39:
        if (r21 <= 0) goto L42;
        r0.p("end_time", String.valueOf(r21));
    L42:
        if (TextUtils.isEmpty(r18) == true) goto L44;
        r0.p("fail_result", r18);
    L44:
        if (r23 == null) goto L46;
        r0.q(r23);
    L46:
        com.yy.yylite.commonbase.hiido.i.O(r0);
        return;
    L20:
        r1 = "2";
        goto L21
    L7:
        if (r24.i() == false) goto L10;
        r24.a(new i(r14, r15, r16, r17, r18, r19, r21, r23, r24));
    }

    private static void q(String r0, int r1, int r2, String r3, int r4, long r5) {
        com.yy.yylite.commonbase.hiido.i.M(g(r0, r1, r2, r3, r4, r5));
    }
}
