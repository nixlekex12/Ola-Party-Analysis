package com.yy.hiyo.wallet.ad;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.data.AdShowConfigData;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.matrix.advert.api.mgr.WatchAdReportReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    public static final g a = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.bean.a a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.socialplatformbase.a c;
        final /* synthetic */ com.yy.socialplatformbase.a.b d;
        final /* synthetic */ String f;
        final /* synthetic */ com.yy.hiyo.wallet.ad.config.e g;
        final /* synthetic */ com.yy.socialplatformbase.callback.a h;

        public a(com.yy.hiyo.wallet.base.bean.a r1, int r2, com.yy.socialplatformbase.a r3, com.yy.socialplatformbase.a.b r4, String r5, com.yy.hiyo.wallet.ad.config.e r6, com.yy.socialplatformbase.callback.a r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.a(this.a.e(), this.a.b(), this.d, new b(this.b, this.a, this.f, this.g, this.h, "adCache/" + this.a.c().name() + '/' + this.a.b() + '/' + this.b, System.currentTimeMillis()));
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.a {
        private boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.wallet.base.bean.a c;
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.wallet.ad.config.e e;
        final /* synthetic */ com.yy.socialplatformbase.callback.a f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;

        static final class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (b.o(this.a) == true) goto L6;
                this.a.p();
                return;
            }
        }

        b(int r1, com.yy.hiyo.wallet.base.bean.a r2, String r3, com.yy.hiyo.wallet.ad.config.e r4, com.yy.socialplatformbase.callback.a r5, String r6, long r7) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            u.X(new a(this), g.a(g.a));
        }

        public static final /* synthetic */ boolean o(b r0) {
            return r0.a;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r8) {
            Intrinsics.checkNotNullParameter(r8, "adEntity");
            if (this.a == false) goto L6;
            d0 r0 = d0.a;
            String r1 = String.format(Locale.US, "cacheAd onAdLoadSuccess isCallbackInvoked, localAdId=%d, adConfigBean %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.b), this.c}, 2));
            Intrinsics.checkNotNullExpressionValue(r1, "format(locale, format, *args)");
            com.yy.base.logger.m.e("FTAdv.AdLoader", new Throwable(r1));
            return;
        L6:
            com.yy.base.logger.m.l("FTAdv.AdLoader", "cacheAd onAdLoadSuccess localAdId=%d, adConfigBean %s,from %s", new Object[]{Integer.valueOf(this.b), this.c, this.d});
            this.a = true;
            r8.j(this.c.b());
            r8.k(this.c.d());
            com.yy.hiyo.wallet.ad.config.e r2 = this.e;
            if (r2 == null) goto L9;
            Integer r3 = Integer.valueOf(r2.l());
        L10:
            if (r3 != null) goto L12;
        L14:
            r8.h = f.a(this.c.d());
            this.f.n(r8);
            com.yy.yylite.commonbase.hiido.i.I(this.g, System.currentTimeMillis() - this.h, "0");
            return;
        L12:
            if (r3.intValue() <= (-1)) goto L14;
            r8.m(r3.intValue());
            goto L14
        L9:
            r3 = null;
            goto L10
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r9, "error");
            if (this.a == false) goto L6;
            d0 r2 = d0.a;
            String r10 = String.format(Locale.CHINA, "cacheAd onError isCallbackInvoked, localAdId=%d, adConfigBean %s,code=%s, error=%s from=%s", Arrays.copyOf(new Object[]{Integer.valueOf(this.b), this.c, Integer.valueOf(r8), r9, this.d}, 5));
            Intrinsics.checkNotNullExpressionValue(r10, "format(locale, format, *args)");
            com.yy.base.logger.m.e("FTAdv.AdLoader", new Throwable(r10));
            return;
        L6:
            this.a = true;
            this.f.onError(r8, r9);
            if (r8 == 0) goto L9;
            String r11 = String.valueOf(r8);
        L10:
            com.yy.yylite.commonbase.hiido.i.I(this.g, System.currentTimeMillis() - this.h, r11);
            return;
        L9:
            r11 = "replaceZero";
            goto L10
        }

        public final void p() {
            com.yy.base.logger.m.l("FTAdv.AdLoader", "cacheAd onTimeOut localAdId=%d, adConfigBean %s,from %s", new Object[]{Integer.valueOf(this.b), this.c, this.d});
            this.a = true;
            this.f.onError(100000012, "request time out");
            com.yy.yylite.commonbase.hiido.i.I(this.g, System.currentTimeMillis() - this.h, "100000012");
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ AdShowConfigData b;
        final /* synthetic */ com.yy.socialplatformbase.a c;
        final /* synthetic */ com.yy.hiyo.wallet.ad.config.e d;
        final /* synthetic */ com.yy.hiyo.wallet.base.bean.a f;
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.socialplatformbase.callback.c h;
        final /* synthetic */ Integer i;
        final /* synthetic */ com.yy.socialplatformbase.data.a j;
        final /* synthetic */ ViewGroup k;
        final /* synthetic */ Integer l;
        final /* synthetic */ String m;

        public c(int r1, AdShowConfigData r2, com.yy.socialplatformbase.a r3, com.yy.hiyo.wallet.ad.config.e r4, com.yy.hiyo.wallet.base.bean.a r5, String r6, com.yy.socialplatformbase.callback.c r7, Integer r8, com.yy.socialplatformbase.data.a r9, ViewGroup r10, Integer r11, String r12) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
            this.j = r9;
            this.k = r10;
            this.l = r11;
            this.m = r12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int r1 = this.a;
            if (r1 != 2) goto L5;
            int r9 = 1;
        L12:
            Intrinsics.checkNotNullExpressionValue(this.c, "platformAdapter");
            com.yy.socialplatformbase.a.b r10 = new com.yy.socialplatformbase.a.b(this.c);
            com.yy.hiyo.wallet.ad.config.e r2 = this.d;
            String r3 = null;
            if (r2 == null) goto L15;
            String r4 = r2.f();
        L16:
            r10.a = r4;
            AdShowConfigData r5 = this.b;
            if (r5 == null) goto L19;
            r10.b = r5.getUrls();
        L19:
            com.yy.hiyo.wallet.base.bean.a r6 = this.f;
            if (r6 == null) goto L22;
            r3 = r6.f();
        L22:
            r10.e = r3;
            g.b(g.a, r10, this.g, this.d, this.h, this.a, this.i.intValue());
            com.yy.socialplatformbase.a r7 = this.c;
            String r8 = this.g;
            com.yy.socialplatformbase.data.a r11 = this.j;
            int r12 = this.i.intValue();
            ViewGroup r13 = this.k;
            com.yy.socialplatformbase.callback.c r14 = this.h;
            if (r14 != null) goto L26;
            r14 = new j();
        L26:
            r7.o(r8, r11, r12, r13, new d(this.i, this.l, this.d, this.a, this.f, this.m, r14), r9, r10);
            return;
        L15:
            r4 = null;
            goto L16
        L5:
            if (r1 == 3) goto L10;
            AdShowConfigData r15 = this.b;
            if (r15 == null) goto L9;
            r9 = r15.getBannerType();
            goto L12
        L9:
            r9 = 0;
            goto L12
        L10:
            r9 = 2;
            goto L12
        }
    }

    public static final class d extends n {
        final /* synthetic */ Integer b;
        final /* synthetic */ Integer c;
        final /* synthetic */ com.yy.hiyo.wallet.ad.config.e d;
        final /* synthetic */ int e;
        final /* synthetic */ com.yy.hiyo.wallet.base.bean.a f;
        final /* synthetic */ String g;

        d(Integer r1, Integer r2, com.yy.hiyo.wallet.ad.config.e r3, int r4, com.yy.hiyo.wallet.base.bean.a r5, String r6, com.yy.socialplatformbase.callback.c r7) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
            this.g = r6;
            super(r7);
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r4) {
            if (r4 == null) goto L12;
            r4.j(this.b.intValue());
            r4.k(this.c.intValue());
            com.yy.hiyo.wallet.ad.config.e r0 = this.d;
            if (r0 == null) goto L6;
            Integer r1 = Integer.valueOf(r0.l());
        L7:
            if (r1 != null) goto L9;
        L11:
            r4.h = f.a(this.c.intValue());
            goto L12
        L9:
            if (r1.intValue() <= 0) goto L11;
            r4.m(r1.intValue());
            goto L11
        L6:
            r1 = null;
        L12:
            com.yy.base.logger.m.l("FTAdv.AdLoader", "loadAd success localAdId=%d, adConfigBean %s,from %s", new Object[]{Integer.valueOf(this.e), this.f, this.g});
            super.n(r4);
        }
    }

    static {
        a = new g();
    }

    private g() {
    }

    public static final /* synthetic */ int a(g r0) {
        return r0.d();
    }

    public static final /* synthetic */ void b(g r0, com.yy.socialplatformbase.a.b r1, String r2, com.yy.hiyo.wallet.ad.config.e r3, com.yy.socialplatformbase.callback.c r4, int r5, int r6) {
        r0.f(r1, r2, r3, r4, r5, r6);
    }

    @JvmStatic
    public static final void c(int r16, @NotNull com.yy.hiyo.wallet.base.bean.a r17, @Nullable com.yy.hiyo.wallet.ad.config.e r18, @NotNull com.yy.socialplatformbase.callback.a r19, @NotNull String r20) {
        Intrinsics.checkNotNullParameter(r17, "adConfig");
        Intrinsics.checkNotNullParameter(r19, "callback");
        Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.FROM);
        com.yy.hiyo.wallet.base.bean.a r3 = com.yy.hiyo.wallet.base.bean.a.a(r17);
        if (p1.E(r3.e()) == true) goto L18;
        com.yy.base.logger.m.l("FTAdv.AdLoader", "cacheAd localAdId=%d, adConfigBean %s;from;%s", new Object[]{Integer.valueOf(r16), r3, r20});
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, "localAdId=" + r16 + ',' + r3.c().name(), 0);
    L7:
        com.yy.socialplatformbase.a r12 = com.yy.socialplatformbase.c.c().d(r3.d());
        if (r12 == null) goto L18;
        com.yy.socialplatformbase.a.b r13 = new com.yy.socialplatformbase.a.b(r12);
        if (r18 == null) goto L12;
        String r0 = r18.f();
    L13:
        r13.a = r0;
        if (u.O() == false) goto L16;
        r12.a(r3.e(), r3.b(), r13, new b(r16, r3, r20, r18, r19, "adCache/" + r3.c().name() + '/' + r3.b() + '/' + r16, System.currentTimeMillis()));
    L17:
        boolean r11 = true;
    L19:
        if (r11 == true) goto L22;
        r19.onError(99999991, "not handled from:" + r20);
        return;
    L22:
        return;
    L16:
        u.W(new a(r3, r16, r12, r13, r20, r18, r19));
        goto L17
    L12:
        r0 = null;
    L18:
        r11 = false;
        goto L19
    }

    private final int d() {
        com.yy.appbase.unifyconfig.config.g r0 = (com.yy.appbase.unifyconfig.config.g) UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
        if (r0 == null) goto L12;
        com.yy.appbase.unifyconfig.config.h r1 = r0.b();
        if (r1 != null) goto L7;
        return 15000;
    L7:
        if (com.yy.base.utils.network.g.Q(com.yy.base.g.b) == false) goto L11;
        com.yy.base.logger.m.l("FTAdv.AdLoader", "getAdTimeoutLength wifi %s", new Object[]{Integer.valueOf(r1.h())});
        int r2 = r1.h();
    L10:
        return r2 * 1000;
    L11:
        com.yy.base.logger.m.l("FTAdv.AdLoader", "getAdTimeoutLength no wifi %s", new Object[]{Integer.valueOf(r1.e())});
        r2 = r1.e();
        goto L10
    L12:
        return 15000;
    }

    @JvmStatic
    public static final void e(int r24, @Nullable com.yy.hiyo.wallet.base.bean.a r25, @Nullable ViewGroup r26, @Nullable com.yy.socialplatformbase.data.a r27, @Nullable AdShowConfigData r28, @Nullable com.yy.socialplatformbase.callback.c r29, @Nullable com.yy.hiyo.wallet.ad.config.e r30, @NotNull String r31) {
        Intrinsics.checkNotNullParameter(r31, RemoteMessageConst.FROM);
        String r10 = "FTAdv.AdLoader";
        com.yy.base.logger.m.l("FTAdv.AdLoader", "loadPlatformAd localAdId=%d from:" + r31, new Object[]{Integer.valueOf(r24)});
        String r0 = null;
        if (r25 == null) goto L8;
        String r1 = r25.e();
        if (r1 == null) goto L8;
    L7:
        String r9 = r1;
    L11:
        if (r25 == null) goto L14;
        int r2 = r25.d();
    L13:
        Integer r8 = Integer.valueOf(r2);
    L17:
        if (r25 == null) goto L20;
        int r3 = r25.b();
    L19:
        Integer r7 = Integer.valueOf(r3);
    L23:
        if (r9 != null) goto L25;
    L28:
        boolean r4 = true;
    L29:
        if (r4 == true) goto L59;
        if (r8 == null) goto L59;
        if (r7 == null) goto L59;
        com.yy.socialplatformbase.a r6 = com.yy.socialplatformbase.c.c().d(r8.intValue());
        com.yy.base.logger.m.l("FTAdv.AdLoader", "loadPlatformAd adPlatformId=%s, adId=%s, placementId=%s, adapter=%s,from=%s", new Object[]{r8, Integer.valueOf(r24), r9, r6, r31});
        if (r6 == null) goto L59;
        if (u.O() == false) goto L57;
        if (r24 == 2) goto L42;
        if (r24 == 3) goto L41;
        if (r28 == null) goto L40;
        int r16 = r28.getBannerType();
    L43:
        com.yy.socialplatformbase.a.b r5 = new com.yy.socialplatformbase.a.b(r6);
        if (r30 == null) goto L46;
        String r11 = r30.f();
    L47:
        r5.a = r11;
        if (r28 == null) goto L50;
        r5.b = r28.getUrls();
    L50:
        if (r25 == null) goto L52;
        r0 = r25.f();
    L52:
        r5.e = r0;
        b(a, r5, r9, r30, r29, r24, r7.intValue());
        int r17 = r7.intValue();
        if (r29 != null) goto L55;
        com.yy.socialplatformbase.callback.c r20 = new j();
    L56:
        Integer r22 = r7;
        r6.o(r9, r27, r17, r26, new d(r7, r8, r30, r24, r25, r31, r20), r16, r5);
        Integer r210 = r8;
    L58:
        boolean r12 = true;
    L60:
        if (r12 == true) goto L65;
        com.yy.base.logger.m.d(r10, "AdId" + r24 + " not handled," + r9 + ';' + r22 + ';' + r210 + ";from:" + r31, new Object[0]);
        if (r29 == null) goto L66;
        r29.onError(99999991, "cannot handled");
        return;
    L66:
        return;
    L65:
        return;
    L55:
        r20 = r29;
        goto L56
    L46:
        r11 = null;
        goto L47
    L40:
        r16 = 0;
        goto L43
    L41:
        r16 = 2;
        goto L43
    L42:
        r16 = 1;
        goto L43
    L57:
        r22 = r7;
        r210 = r8;
        u.W(new c(r24, r28, r6, r30, r25, r9, r29, r22, r27, r26, r210, r31));
    L59:
        r22 = r7;
        r210 = r8;
        r9 = r9;
        r10 = "FTAdv.AdLoader";
        r12 = false;
        goto L60
    L25:
        if (r9.length() == 0) goto L28;
        r4 = false;
        goto L29
    L20:
        if (r27 == null) goto L22;
        r3 = r27.b();
        goto L19
    L22:
        r7 = null;
        goto L23
    L14:
        if (r27 == null) goto L16;
        r2 = r27.c();
        goto L13
    L16:
        r8 = null;
    L8:
        if (r27 == null) goto L10;
        r1 = r27.g();
        goto L7
    L10:
        r9 = null;
        goto L11
    }

    private final void f(com.yy.socialplatformbase.a.b r6, String r7, com.yy.hiyo.wallet.ad.config.e r8, com.yy.socialplatformbase.callback.c r9, int r10, int r11) {
        AdCustomerData r0 = new AdCustomerData();
        r0.setAd_id(r7);
        if (r8 == null) goto L5;
        int r1 = r8.e();
    L6:
        r0.setConf_id(r1);
        long r2 = 0;
        if (r8 == null) goto L9;
        long r3 = r8.m();
    L10:
        r0.setStrategy_id(r3);
        r0.setShow_type(r11);
        if (r9 == null) goto L13;
        String r4 = r9.i();
        Intrinsics.checkNotNullExpressionValue(r4, "callback.customData");
        r0.setCus_param(r4);
        r0.setAct_id(r9.l());
        com.yy.base.logger.m.l("FTAdv.AdLoader", "ac:" + r9.l() + "cus:" + r9.i(), new Object[0]);
    L14:
        r0.setAd_loc_id(r10);
        if (r8 == null) goto L17;
        r2 = r8.c();
    L17:
        r0.setGroup_id(r2);
        String r12 = com.yy.base.utils.json.a.o(r0);     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r12, "toJson(data)");     // Catch: Exception -> L20
    L22:
        r6.c = r12;
        r6.d = new WatchAdReportReq.Builder().location_id(Long.valueOf(r10)).group_id(Long.valueOf(r0.getGroup_id())).strategy_id(Long.valueOf(r0.getStrategy_id())).ad_id(r0.getAd_id()).act_id(Long.valueOf(r0.getAct_id())).seq_id(r0.getSeq_id()).pc_id(r0.getPcid()).show_type(Integer.valueOf(r0.getShow_type())).cus_param(r0.getCus_param()).build();
        return;
    L20:
        e = move-exception;
        com.yy.base.logger.m.d("FTAdv.AdLoader", "JsonParser.toJson Exception" + e, new Object[0]);
        r12 = "";
        goto L22
    L13:
        com.yy.base.logger.m.l("FTAdv.AdLoader", "callback == null", new Object[0]);
        goto L14
    L9:
        r3 = 0;
        goto L10
    L5:
        r1 = 0;
        goto L6
    }
}
