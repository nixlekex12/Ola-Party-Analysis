package com.yy.hiyo.app.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.appsflyer.AppsflyerLinkData;
import com.yy.appbase.deeplink.DeepLinkReportManager;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.DeeplinkSource;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.HiidoSDK;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f extends com.yy.framework.core.k implements n {
    private static final Object l = null;
    private static final Pattern m = null;
    private r a;
    private final CampaignDpHandler b;
    private final GoogleDeeplinkFetcher c;
    private final LinkedHashMap<DeeplinkSource, DeepLinkBundle> d;
    private DeepLinkBundle f;
    private volatile boolean g;
    private volatile boolean h;
    private long i;
    private final List<DeeplinkSource> j;
    private int k;

    class a implements Runnable {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.vO(this.a) == false) goto L5;
            f.xO(this.a, 5);
            f.EO(this.a, SystemClock.uptimeMillis());
            f.FO(this.a, new r(f.GO(this.a), this.a));
            f.HO(this.a);
            f.IO(this.a);
            f.JO(this.a);
        L6:
            AppsflyerLinkData r0 = com.yy.appbase.thirdreport.h.a.c();
            if (r0 == null) goto L10;
            com.yy.base.event.kvo.a.c(r0, this.a);
            return;
        L10:
            return;
        L5:
            f.xO(this.a, 1);
            f.KO(this.a);
            goto L6
        }
    }

    class b implements Runnable {
        final /* synthetic */ Uri a;
        final /* synthetic */ DeepLinkBundle b;
        final /* synthetic */ f c;

        b(f r1, Uri r2, DeepLinkBundle r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((i0) this.c.getServiceManager().U(i0.class)).Wb(this.a, this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ f a;

        class a implements Runnable {
            final /* synthetic */ DeepLinkBundle a;
            final /* synthetic */ c b;

            a(c r1, DeepLinkBundle r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.yO(this.b.a, this.a, false);
            }
        }

        c(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d1.g("key_dp_cache_switch", true) == true) goto L6;
            com.yy.base.logger.m.w("DeferredDeepLinkManager", "fetchCacheDpBundle ignore, switch is not enable", new Object[0]);
            return;
        L6:
            Object r0 = f.LO();
            monitor-enter(r0);
            String r3 = f.wO(this.a);     // Catch: Throwable -> L22 Exception -> L24
            if (w1.l0(r3) == false) goto L20;
            String r1 = p1.a(w1.q0(r3));     // Catch: Throwable -> L22 Exception -> L24
            JSONObject r4 = new JSONObject(r1);     // Catch: Throwable -> L22 Exception -> L24
            if ((r4.optLong("cache_begin", SystemClock.uptimeMillis()) + (d1.n("key_dp_cache_expire", 86400) * 1000)) > SystemClock.uptimeMillis()) goto L15;
            com.yy.base.logger.m.w("DeferredDeepLinkManager", "cache dp is expired", new Object[0]);     // Catch: Throwable -> L22 Exception -> L24
            w1.C(new File(r3));     // Catch: Throwable -> L22 Exception -> L24
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L15:
            String r5 = r4.optString(RemoteMessageConst.FROM);     // Catch: Throwable -> L22 Exception -> L24
            String r6 = r4.optString("media_source", "");     // Catch: Throwable -> L22 Exception -> L24
            String r7 = r4.optString("uri");     // Catch: Throwable -> L22 Exception -> L24
            String r8 = r4.optString(UserInfoKS.kvo_scene, "");     // Catch: Throwable -> L22 Exception -> L24
            String r9 = r4.optString("dpId", "");     // Catch: Throwable -> L22 Exception -> L24
            String r10 = r4.optString("campaign", "");     // Catch: Throwable -> L22 Exception -> L24
            com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetchCacheDpBundle result: " + r1, new Object[0]);     // Catch: Throwable -> L22 Exception -> L24
            DeeplinkSource r2 = DeeplinkSource.ofOrNull(r5);     // Catch: Throwable -> L22 Exception -> L24
            if (r2 != null) goto L18;
        L26:
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L18:
            if (p1.G(r7) == false) goto L26;
            DeepLinkBundle r11 = new DeepLinkBundle(r2, Uri.parse(r7), r6);     // Catch: Throwable -> L22 Exception -> L24
            r11.setScene(r8);     // Catch: Throwable -> L22 Exception -> L24
            r11.setCampaign(r10);     // Catch: Throwable -> L22 Exception -> L24
            r11.setDpId(r9);     // Catch: Throwable -> L22 Exception -> L24
            u.W(new a(this, r11));     // Catch: Throwable -> L22 Exception -> L24
            goto L26
        L20:
            com.yy.base.logger.m.d("DeferredDeepLinkManager", "fetchUnresolvedBundle but path is not exist : %s", new Object[]{r3});     // Catch: Throwable -> L22 Exception -> L24
        L24:
            e = move-exception;
            com.yy.base.logger.m.c("DeferredDeepLinkManager", "fetchUnresolvedBundle", e, new Object[0]);     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            throw th;
        }
    }

    class d implements Runnable {
        final /* synthetic */ DeepLinkBundle a;
        final /* synthetic */ f b;

        d(f r1, DeepLinkBundle r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = f.LO();     // Catch: Exception -> L13
            monitor-enter(r0);     // Catch: Exception -> L13
        L10:
            th = move-exception;
            throw th;     // Catch: Exception -> L13
        L5:
            if (this.a != null) goto L7;
            w1.C(new File(f.wO(this.b)));     // Catch: Throwable -> L10
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L10
        L20:
            return;
        L7:
            JSONObject r1 = new JSONObject();     // Catch: Throwable -> L10
            r1.put(RemoteMessageConst.FROM, this.a.getFrom().toString());     // Catch: Throwable -> L10
            r1.put("media_source", this.a.getMediaSource());     // Catch: Throwable -> L10
            r1.put("uri", this.a.getUri().toString());     // Catch: Throwable -> L10
            r1.put("cache_begin", SystemClock.uptimeMillis());     // Catch: Throwable -> L10
            r1.put("campaign", this.a.getCampaign());     // Catch: Throwable -> L10
            r1.put(UserInfoKS.kvo_scene, this.a.getScene());     // Catch: Throwable -> L10
            r1.put("dpId", this.a.getDpId());     // Catch: Throwable -> L10
            String r2 = r1.toString();     // Catch: Throwable -> L10
            com.yy.base.logger.m.l("DeferredDeepLinkManager", "save cache bundle: " + r2, new Object[0]);     // Catch: Throwable -> L10
            w1.R0(w1.z(f.wO(this.b), false), r2.getBytes(), false);     // Catch: Throwable -> L10
        L13:
            e = move-exception;
            com.yy.base.logger.m.e("DeferredDeepLinkManager", e);
        }
    }

    class e implements Runnable {
        final /* synthetic */ f a;

        class a implements com.yy.hiyo.app.deeplink.g {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ e c;

            a(e r1, String r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.yy.hiyo.app.deeplink.g
            public void a(@Nullable Uri r8, @NonNull String r9) {
                com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch package channel deeplink end channelId: %s, deeplink: %s, scene: %s", new Object[]{this.a, r8, r9});
                if (r8 == null) goto L5;
                com.yy.appbase.deeplink.f.c(r8.toString(), "5", String.valueOf(SystemClock.uptimeMillis() - this.b));
                DeepLinkBundle r0 = new DeepLinkBundle(DeeplinkSource.APK_CHANNEL, r8, this.a);
                r0.setScene(r9);
                r0.setDpId(this.a);
                f.yO(this.c.a, r0, false);
            L5:
                f.AO(this.c.a, DeeplinkSource.APK_CHANNEL);
            }
        }

        e(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = SystemClock.uptimeMillis();
            com.yy.appbase.deeplink.f.h("5");
            String r2 = com.yy.base.utils.a.d(f.zO(this.a));
            com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch package channel deeplink channelId: " + r2, new Object[0]);
            f.BO(this.a).h(r2, new a(this, r2, r0));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.deeplink.f$f, reason: collision with other inner class name */
    class C1033f implements kotlin.jvm.functions.n<String, Uri, String, Unit> {
        final /* synthetic */ f a;

        C1033f(f r1) {
            this.a = r1;
        }

        public Unit a(@NonNull String r5, @Nullable Uri r6, @NonNull String r7) {
            com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch s2s deeplink end", new Object[0]);
            if (r6 == null) goto L5;
            DeepLinkBundle r1 = new DeepLinkBundle(DeeplinkSource.GOOGLE_S2S, r6, "googleadwords_int");
            r1.setDpId(r5);
            r1.setCampaign(r7);
            f.yO(this.a, r1, false);
        L5:
            f.AO(this.a, DeeplinkSource.GOOGLE_S2S);
            return null;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(@NonNull String r1, @Nullable Uri r2, @NonNull String r3) {
            return a(r1, r2, r3);
        }
    }

    class g implements com.yy.socialplatformbase.data.g.a {
        final /* synthetic */ long a;
        final /* synthetic */ f b;

        g(f r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.data.g.a
        public void a(com.yy.socialplatformbase.data.g r12) {
            StringBuilder r0 = new StringBuilder();
            r0.append("fetch fb deeplink end: ");
            String r1 = null;
            if (r12 != null) goto L5;
            Uri r2 = null;
        L6:
            r0.append(r2);
            com.yy.base.logger.m.l("DeferredDeepLinkManager", r0.toString(), new Object[0]);
            if (r12 == null) goto L19;
            Uri r13 = r12.a;
            String r3 = String.valueOf(SystemClock.uptimeMillis() - this.a);
            Pair[] r4 = new Pair[3];
            r4[0] = new Pair("deeplink", com.yy.appbase.deeplink.f.a(r13));
            r4[1] = new Pair("is_arrive_homepage", String.valueOf(f.CO(this.b)));
            if (r13 != null) goto L11;
            Object r8 = "1";
        L12:
            r4[2] = new Pair("is_null", r8);
            com.yy.appbase.deeplink.f.j("1", "Facebook Ads", r3, com.yy.yylite.commonbase.hiido.a.n(r4));
            if (r13 == null) goto L16;
            r1 = r13.toString();
        L16:
            if (f.DO(this.b, r1) == true) goto L18;
            return;
        L18:
            Uri r14 = Uri.parse(r1 + ContainerUtils.FIELD_DELIMITER + "is_first_launch" + ContainerUtils.KEY_VALUE_DELIMITER + "true");
            com.yy.yylite.commonbase.hiido.i.I("fetch_dp/fb/", SystemClock.uptimeMillis() - this.a, "0");
            f.yO(this.b, new DeepLinkBundle(DeeplinkSource.FACEBOOK, r14, "Facebook Ads"), false);
            d1.y("facebook_deeplink", r1);
            goto L19
        L11:
            r8 = "0";
        L19:
            f.AO(this.b, DeeplinkSource.FACEBOOK);
            return;
        L5:
            r2 = r12.a;
            goto L6
        }
    }

    class h implements Runnable {
        final /* synthetic */ Message a;
        final /* synthetic */ f b;

        h(f r1, Message r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.socialplatformbase.c.c().d(5).k(this.a);
        }
    }

    class i implements Runnable {
        final /* synthetic */ Map a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ f g;

        i(f r1, Map r2, String r3, String r4, String r5, String r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026513").p("function_id", "show").p("act_id", String.valueOf(com.yy.appbase.account.b.n())).p("first_login", "1"));
            HashMap r0 = new HashMap();
            r0.put("af_status", (String) this.a.get("af_status"));
            r0.put("media_source", this.b);
            r0.put("af_siteid", (String) this.a.get("af_siteid"));
            r0.put("campaign_id", (String) this.a.get("campaign_id"));
            r0.put("hdid", (String) this.a.get("hdid"));
            String r1 = this.b;
            String r2 = (String) this.a.get("consuming_time");
            Pair[] r3 = new Pair[5];
            r3[0] = new Pair("deeplink", com.yy.appbase.deeplink.f.b(this.c));
            String r5 = this.d;
            if (r5 != null) goto L5;
            r5 = "";
        L5:
            r3[1] = new Pair("campaign", r5);
            r3[2] = new Pair("campaign_code", this.f);
            r3[3] = new Pair("is_arrive_homepage", String.valueOf(f.CO(this.g)));
            r3[4] = new Pair("af_orginal_data", com.yy.base.utils.json.a.o(r0));
            com.yy.appbase.deeplink.f.j("2", r1, r2, com.yy.yylite.commonbase.hiido.a.n(r3));
            HiidoSDK.o().t(com.yy.base.utils.json.a.o(this.a));
        }
    }

    static {
        l = new Object();
        m = Pattern.compile("\\$\\{[0-9]*\\}");
    }

    public f(com.yy.framework.core.m r3) {
        super(r3);
        CampaignDpHandler r4 = new CampaignDpHandler();
        this.b = r4;
        this.c = new GoogleDeeplinkFetcher(r4);
        this.d = new LinkedHashMap();
        this.f = null;
        this.g = false;
        this.h = false;
        this.i = 0;
        this.j = new ArrayList(5);
        this.k = 0;
        u.X(new a(this), 100);
    }

    static /* synthetic */ void AO(f r0, DeeplinkSource r1) {
        r0.bP(r1);
    }

    static /* synthetic */ CampaignDpHandler BO(f r0) {
        return r0.b;
    }

    static /* synthetic */ boolean CO(f r0) {
        return r0.g;
    }

    static /* synthetic */ boolean DO(f r0, String r1) {
        return r0.YO(r1);
    }

    static /* synthetic */ long EO(f r0, long r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ r FO(f r0, r r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ Context GO(f r0) {
        return r0.mContext;
    }

    static /* synthetic */ void HO(f r0) {
        r0.QO();
    }

    static /* synthetic */ void IO(f r0) {
        r0.RO();
    }

    static /* synthetic */ void JO(f r0) {
        r0.PO();
    }

    static /* synthetic */ void KO(f r0) {
        r0.OO();
    }

    static /* synthetic */ Object LO() {
        return l;
    }

    private Uri MO(Uri r3) {
        if (TextUtils.isEmpty(r3.getQueryParameter("fromBuy")) == true) goto L5;
        return r3;
    L5:
        return r3.buildUpon().appendQueryParameter("fromBuy", "true").build();
    }

    private void NO(DeepLinkBundle r4) {
        this.h = true;
        dP(null);
        Uri r0 = MO(r4.getUri());
        if (u.O() == false) goto L5;
        ((i0) getServiceManager().U(i0.class)).Wb(r0, r4);
    L6:
        com.yy.appbase.deeplink.f.d(r0, r4);
        return;
    L5:
        u.W(new b(this, r0, r4));
        goto L6
    }

    private void OO() {
        if (this.f != null) goto L6;
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetchCacheDpBundle", new Object[0]);
        u.q(new c(this));
        return;
    }

    private void PO() {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch package channel deeplink", new Object[0]);
        u.q(new e(this));
    }

    private void QO() {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch fb deeplink", new Object[0]);
        long r0 = SystemClock.uptimeMillis();
        com.yy.appbase.deeplink.f.i("1");
        Message r2 = Message.obtain();
        r2.what = com.yy.socialplatformbase.b.i;
        r2.obj = new g(this, r0);
        h r1 = new h(this, r2);
        if (com.yy.base.g.e != 1) goto L5;
        u.X(r1, 2000);
        return;
    L5:
        r1.run();
    }

    private void RO() {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch s2s deeplink", new Object[0]);
        this.c.j(new C1033f(this));
    }

    private DeepLinkBundle SO() {
        DeepLinkBundle r0 = this.d.get(DeeplinkSource.APP_FLYER);
        if (r0 == null) goto L14;
        String r1 = r0.getMediaSource();
        if (p1.k(r1, "Facebook Ads") == false) goto L9;
        LinkedHashMap<DeeplinkSource, DeepLinkBundle> r2 = this.d;
        DeeplinkSource r3 = DeeplinkSource.FACEBOOK;
    L7:
        r0 = r2.get(r3);
        goto L14
    L9:
        if (p1.k(r1, "googleadwords_int") == false) goto L12;
        r2 = this.d;
        r3 = DeeplinkSource.GOOGLE_S2S;
        goto L7
    L12:
        if (p1.k(r1, "googleadwords_int") == false) goto L14;
        r2 = this.d;
        r3 = DeeplinkSource.GOOGLE_PLAY;
    L14:
        if (r0 == null) goto L16;
        return r0;
    L16:
        if (this.d.isEmpty() == true) goto L22;
        Iterator<Map.Entry<DeeplinkSource, DeepLinkBundle>> r4 = this.d.entrySet().iterator();
        if (r4.hasNext() == true) goto L20;
        return r0;
    L20:
        return r4.next().getValue();
    L22:
        return r0;
    }

    private String TO(String r4) {
        if (p1.E(r4) == false) goto L12;
        return "";
    L12:
        Matcher r5 = m.matcher(r4);     // Catch: Exception -> L9
        if (r5.find() == false) goto L14;
        return r5.group().substring(2, r5.group().length() - 1);
    L14:
        return "";
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("DeferredDeepLinkManager", e);
        return "";
    }

    private String UO() {
        return com.yy.base.utils.filestorage.b.l().h() + "/deeplink/last_unconsumed_bundle";
    }

    private void VO(DeepLinkBundle r5, boolean r6) {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "handleDeeplink, bundle: %s, isLogin: %b, isConsume: %b", new Object[]{r5, Boolean.valueOf(this.g), Boolean.valueOf(this.h)});
        com.yy.appbase.service.userguide.a r0 = (com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class);
        if (r0 == null) goto L5;
        r0.wJ(r5);
    L5:
        if (r5 == null) goto L16;
        cP(r5);
        String r1 = r5.getUri().toString();
        DeepLinkService.a.F(r5);
        eP(r5.getFrom(), r5.getUri());
        com.yy.appbase.useractionstat.b.g(r1);
        com.yy.appbase.deeplink.f.f(r5);
        if (this.g == true) goto L9;
        return;
    L9:
        boolean r2 = r5.getUri().getBooleanQueryParameter("run_anytime", true);
        if (r6 == true) goto L13;
        if (r2 == true) goto L13;
        return;
    L13:
        if (this.h == true) goto L18;
        NO(r5);
        return;
    L18:
        return;
    }

    private void WO() {
        DeepLinkBundle r0 = this.f;
        if (r0 == null) goto L5;
        VO(r0, true);
        return;
    L5:
        com.yy.base.logger.m.w("DeferredDeepLinkManager", "handleDpAfterLogin fail, target bundle is null", new Object[0]);
    }

    private boolean XO() {
        return com.yy.base.env.l.K();
    }

    private boolean YO(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (com.yy.base.env.a.b(r3) == false) goto L8;
    L15:
        return true;
    L8:
        if (r3.startsWith("http") == true) goto L15;
        if (r3.startsWith("https") == true) goto L15;
        if (r3.startsWith("yylitemobile") == true) goto L15;
        if (r3.startsWith(x0.k(R.string.fb_login_protocol_scheme)) == true) goto L15;
        return false;
    }

    private /* synthetic */ void ZO(long r4, String r6, String r7, String r8, String r9, Uri r10, String r11) {
        if (r10 != null) goto L4;
        String r0 = null;
    L5:
        com.yy.appbase.deeplink.f.c(r0, "2", String.valueOf(SystemClock.uptimeMillis() - r4));
        if (r10 != null) goto L8;
        return;
    L8:
        if (p1.G(r6) == false) goto L10;
        Uri.Builder r5 = r10.buildUpon();
        r5.appendQueryParameter("media_source", r6);
        r10 = r5.build();
    L10:
        DeeplinkSource r12 = DeeplinkSource.APP_FLYER;
        if (r6 != null) goto L13;
        r6 = "";
    L13:
        DeepLinkBundle r13 = new DeepLinkBundle(r12, r10, r6);
        r13.setDpId(r7);
        r13.setScene(r11);
        if (r8 != null) goto L16;
        r8 = "";
    L16:
        r13.setCampaign(r8);
        if (r9 != null) goto L19;
        r9 = "";
    L19:
        r13.setAdgroup(r9);
        VO(r13, false);
        return;
    L4:
        r0 = r10.toString();
        goto L5
    }

    private /* synthetic */ void aP(long r4, String r6, String r7, String r8, Uri r9, String r10) {
        if (r9 != null) goto L4;
        String r0 = null;
    L5:
        com.yy.appbase.deeplink.f.c(r0, "4", String.valueOf(SystemClock.uptimeMillis() - r4));
        if (r9 == null) goto L9;
        DeepLinkBundle r5 = new DeepLinkBundle(DeeplinkSource.GOOGLE_PLAY, r9, r6);
        r5.setScene(r10);
        r5.setDpId(r7);
        r5.setCampaign(r8);
        VO(r5, false);
        return;
    L9:
        return;
    L4:
        r0 = r9.toString();
        goto L5
    }

    private void bP(DeeplinkSource r5) {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "notifyDeeplinkFrom from: " + r5, new Object[0]);
        if (this.j.contains(r5) == true) goto L6;
        this.j.add(r5);
    L6:
        if (this.j.size() < this.k) goto L9;
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "notify deeplink collect finish", new Object[0]);
        z.i().l(y.a(a0.y));
        return;
    }

    private void cP(DeepLinkBundle r3) {
        this.d.put(r3.getFrom(), r3);
        DeepLinkBundle r4 = SO();
        dP(r4);
        if (r4 == null) goto L6;
        d1.y("key_deep_link", r4.getUri().toString());
        d1.y("key_dp_media_source", r4.getMediaSource());
        return;
    }

    private void dP(DeepLinkBundle r5) {
        if (this.f == r5) goto L14;
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "setTargetBundle: " + r5, new Object[0]);
        if (r5 == null) goto L9;
        DeepLinkBundle r0 = this.f;
        if (r0 == null) goto L9;
        r0.setTarget(false);
    L9:
        this.f = r5;
        if (r5 == null) goto L12;
        r5.setTarget(true);
    L12:
        u.q(new d(this, this.f));
        return;
    }

    private void eP(DeeplinkSource r4, Uri r5) {
        if (com.yy.base.g.f == false) goto L9;
        if (r5 != null) goto L6;
        String r6 = "empty";
    L7:
        ToastUtils.q(com.yy.base.g.b, "fetch link by source : " + r4 + "-->" + r6, 0);
        return;
    L6:
        r6 = r5.toString();
        goto L7
    }

    public static /* synthetic */ void tO(f r0, long r1, String r3, String r4, String r5, Uri r6, String r7) {
        r0.aP(r1, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ void uO(f r0, long r1, String r3, String r4, String r5, String r6, Uri r7, String r8) {
        r0.ZO(r1, r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ boolean vO(f r0) {
        return r0.XO();
    }

    static /* synthetic */ String wO(f r0) {
        return r0.UO();
    }

    static /* synthetic */ int xO(f r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void yO(f r0, DeepLinkBundle r1, boolean r2) {
        r0.VO(r1, r2);
    }

    static /* synthetic */ Context zO(f r0) {
        return r0.mContext;
    }

    @Override // com.yy.hiyo.app.deeplink.n
    public void Kc(@NonNull o r15) {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "onInstallReferrer: " + r15, new Object[0]);
        Uri r1 = r15.e();     // Catch: Exception -> L37
        String r3 = "-1";
        String r5 = null;
        if (r1 == null) goto L6;
        r5 = r1.getQueryParameter("pid");     // Catch: Exception -> L37
        String r6 = r1.getQueryParameter("af_dp");     // Catch: Exception -> L37
        final String r11 = r1.getQueryParameter("c");     // Catch: Exception -> L37
    L8:
        if (p1.G(r11) == false) goto L10;
        r3 = TO(r11);     // Catch: Exception -> L37
        DeepLinkService.a.J(r11);     // Catch: Exception -> L37
    L10:
        String r2 = "";
        if (r5 != null) goto L13;
        final String r9 = "";
    L15:
        if (r15.f() == null) goto L17;
        String r7 = r15.f();     // Catch: Exception -> L37
    L18:
        String r8 = String.valueOf(SystemClock.uptimeMillis() - this.i);     // Catch: Exception -> L37
        Pair[] r10 = new Pair[8];     // Catch: Exception -> L37
        r10[0] = new Pair("referrer", r7);     // Catch: Exception -> L37
        if (r11 == null) goto L22;
        r2 = r11;
    L22:
        r10[1] = new Pair("campaign", r2);     // Catch: Exception -> L37
        r10[2] = new Pair("campaign_code", r3);     // Catch: Exception -> L37
        r10[3] = new Pair("app_install_time", String.valueOf(r15.b()));     // Catch: Exception -> L37
        r10[4] = new Pair("referer_click_time", String.valueOf(r15.a()));     // Catch: Exception -> L37
        r10[5] = new Pair("deeplink", com.yy.appbase.deeplink.f.b(r6));     // Catch: Exception -> L37
        r10[6] = new Pair("is_arrive_homepage", String.valueOf(this.g));     // Catch: Exception -> L37
        if (r15.c() != null) goto L25;
        String r16 = "1";
    L26:
        r10[7] = new Pair("is_null", r16);     // Catch: Exception -> L37
        com.yy.appbase.deeplink.f.j("4", r9, r8, com.yy.yylite.commonbase.hiido.a.n(r10));     // Catch: Exception -> L37
        if (p1.G(r6) == false) goto L32;
        if (d1.g("key_dp_google_play_use", false) == false) goto L32;
        DeepLinkBundle r17 = new DeepLinkBundle(DeeplinkSource.GOOGLE_PLAY, Uri.parse(r6), r9);     // Catch: Exception -> L37
        r17.setCampaign(r11);     // Catch: Exception -> L37
        VO(r17, false);     // Catch: Exception -> L37
    L39:
        bP(DeeplinkSource.GOOGLE_PLAY);
        return;
    L32:
        if (p1.G(r11) == false) goto L39;
        if (p1.G(r3) == false) goto L39;
        final long r12 = SystemClock.uptimeMillis();     // Catch: Exception -> L37
        com.yy.appbase.deeplink.f.h("4");     // Catch: Exception -> L37
        final String r13 = r3;
        this.b.j(r3, new com.yy.hiyo.app.deeplink.e(this, r12, r9, r13, r11));     // Catch: Exception -> L37
        goto L39
    L25:
        r16 = "0";
        goto L26
    L17:
        r7 = "";
        goto L18
    L13:
        r9 = r5;
        goto L15
    L6:
        r6 = null;
        r11 = null;
    L37:
        e = move-exception;
        com.yy.base.logger.m.e("DeferredDeepLinkManager", e);
        goto L39
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        int r3 = r2.a;
        if (r3 != a0.w) goto L5;
    L6:
        this.g = true;
        WO();
        return;
    L5:
        if (r3 == com.yy.framework.core.e.q) goto L6;
    }

    @KvoMethodAnnotation(name = "linkDataChanged", sourceClass = AppsflyerLinkData.class, thread = 1)
    public void onAppsFlyerDpReceive(com.yy.base.event.kvo.b r17) {
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "fetch appsflyer deeplink end", new Object[0]);
        if (r17 == null) goto L54;
        Map<String, String> r9 = ((AppsflyerLinkData) r17.t()).getLinkData();
        final String r10 = r9.get("campaign");
        com.yy.base.logger.m.l("DeferredDeepLinkManager", "campaign = " + r10, new Object[0]);
        final String r11 = r9.get("media_source");
        final String r7 = r9.get("af_adset");
        DeepLinkReportManager.a.k(r11, r10);
        bP(DeeplinkSource.APP_FLYER);
        com.yy.base.featurelog.d.b("FTUriHandleDeepLink", "onAppsFlyerDpReceive map = %s", new Object[]{r9});
        if (com.yy.base.utils.r.g(r9) == true) goto L55;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("media_source", r11));
        DeepLinkService.a.J(r10);
        if (p1.k(r9.get("is_first_launch"), "true") == false) goto L56;
        String r12 = r9.get("af_dp");
        if (p1.G(r12) == false) goto L38;
        Uri.Builder r2 = Uri.parse(r12).buildUpon();
        Iterator<Map.Entry<String, String>> r6 = r9.entrySet().iterator();
    L12:
        if (r6.hasNext() == false) goto L26;
        Map.Entry<String, String> r13 = r6.next();
        if (p1.k(r13.getKey(), "is_first_launch") == true) goto L19;
        if (p1.k(r13.getKey(), "af_dp") == true) goto L19;
        com.yy.base.featurelog.d.b("FTUriHandleDeepLink", "%s = %s", new Object[]{r13.getKey(), r13.getValue()});
    L19:
        if (p1.k(r13.getKey(), "host") == true) goto L12;
        if (p1.k(r13.getKey(), "path") == true) goto L12;
        if (p1.k(r13.getKey(), "af_dp") == true) goto L12;
        r2.appendQueryParameter(r13.getKey(), r13.getValue());
        goto L12
    L26:
        Uri r1 = r2.build();
        DeeplinkSource r3 = DeeplinkSource.APP_FLYER;
        if (r11 != null) goto L29;
        String r5 = "";
    L30:
        DeepLinkBundle r4 = new DeepLinkBundle(r3, r1, r5);
        if (r10 != null) goto L33;
        String r8 = "";
    L34:
        r4.setCampaign(r8);
        if (r7 != null) goto L37;
        r7 = "";
    L37:
        r4.setAdgroup(r7);
        VO(r4, false);
        String r14 = "-1";
    L43:
        u.q(new i(this, r9, r11, r12, r10, r14));
        return;
    L33:
        r8 = r10;
        goto L34
    L29:
        r5 = r11;
        goto L30
    L38:
        final String r15 = TO(r10);
        if (p1.G(r15) == false) goto L41;
        final long r16 = SystemClock.uptimeMillis();
        com.yy.appbase.deeplink.f.h("2");
        this.b.j(r15, new com.yy.hiyo.app.deeplink.d(this, r16, r11, r15, r10, r7));
    L42:
        r14 = r15;
        goto L43
    L41:
        com.yy.base.logger.m.d("DeferredDeepLinkManager", "af_dp and dpId is null, deeplink is invalid, map %s", new Object[]{r9});
        goto L42
    L56:
        return;
    L55:
        return;
    }
}
