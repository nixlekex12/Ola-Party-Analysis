package com.yy.hiyo.wallet.revenuesdk;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespByteArrayCallback;
import com.yy.appbase.risk.RiskSdk;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.p;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.mobile.framework.revenuesdk.baseapi.data.RevenueDataParser;
import com.yy.mobile.framework.revenuesdk.baseapi.data.j;
import com.yy.mobile.framework.revenuesdk.gift.IGiftService;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.i;
import com.yy.mobile.framework.revenuesdk.gift.o;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class RevenueSdkProxy implements com.yy.mobile.framework.revenuesdk.baseapi.data.c {
    private com.yy.mobile.framework.revenuesdk.d a;
    private IGiftService b;
    private com.yy.mobile.framework.revenuesdk.b c;

    @Nullable
    @Keep
    private t debugNotify;

    class a implements Runnable {
        final /* synthetic */ RevenueSdkProxy a;

        a(RevenueSdkProxy r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RevenueSdkProxy.a(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ Map c;
        final /* synthetic */ byte[] d;
        final /* synthetic */ RevenueSdkProxy f;

        b(RevenueSdkProxy r1, int r2, String r3, Map r4, byte[] r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            RevenueSdkProxy.b(this.f, this.a, this.b, this.c, this.d);
        }
    }

    class c implements INetOriginRespByteArrayCallback {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ RevenueSdkProxy e;

        c(RevenueSdkProxy r1, String r2, int r3, String r4, int r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public static /* synthetic */ void a(c r0, String r1, BaseResponseBean r2) {
            r0.b(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private /* synthetic */ void b(String r2, BaseResponseBean r3) {
            RevenueSdkProxy.c(this.e, r2, (byte[]) r3.data);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r5, Exception r6, int r7) {
            m.c("FTGiftRevenueSdkProxy", "sendDataAsync onError", r6, new Object[0]);
            int r8 = com.yy.base.utils.network.g.s(r6);
            String r9 = r6.getMessage();
            if (r9 != null) goto L5;
            String r0 = "";
        L6:
            j r10 = new j(r8, r0);
            r10.d(this.a);
            RevenueDataParser.INSTANCE.onRequestError(this.b, this.c, this.d, r10);
            e.c(this.c, r8, r9);
            return;
        L5:
            r0 = r9;
            goto L6
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, final BaseResponseBean<byte[]> r3, int r4) {
            if (l.E() == false) goto L9;
            StringBuilder r5 = new StringBuilder();
            r5.append("sendDataAsync onResponse size = ");
            byte[] r0 = r3.data;
            if (r0 != null) goto L7;
            int r1 = -1;
        L8:
            r5.append(r1);
            r5.append("  response = ");
            r5.append(r2);
            m.l("FTGiftRevenueSdkProxy", r5.toString(), new Object[0]);
            goto L9
        L7:
            r1 = r0.length;
        L9:
            final String r6 = this.c;
            u.q(new g(this, r6, r3));
            e.d(this.c);
        }
    }

    private static final class d {
        public static final RevenueSdkProxy a = null;

        static {
            a = new RevenueSdkProxy(null);
        }
    }

    private RevenueSdkProxy() {
        if (com.yy.base.g.q == false) goto L5;
        long r0 = 0;
    L6:
        u.r(new a(this), r0);
        return;
    L5:
        r0 = 5000;
        goto L6
    }

    /* synthetic */ RevenueSdkProxy(a r1) {
        this();
    }

    static /* synthetic */ void a(RevenueSdkProxy r0) {
        r0.d();
    }

    static /* synthetic */ void b(RevenueSdkProxy r0, int r1, String r2, Map r3, byte[] r4) {
        r0.r(r1, r2, r3, r4);
    }

    static /* synthetic */ void c(RevenueSdkProxy r0, String r1, byte[] r2) {
        r0.l(r1, r2);
    }

    private void d() {
        if (this.b == null) goto L5;
        return;
    L5:
        monitor-enter(com.yy.hiyo.wallet.prop.sdk.j.class);
    L24:
        th = move-exception;
        throw th;
    L7:
        if (this.b != null) goto L22;
        m.l("FTGiftRevenueSdkProxy", "init gift sdk start", new Object[0]);     // Catch: Throwable -> L24
        String r1 = com.yy.base.g.m;     // Catch: Throwable -> L24
        com.yy.mobile.framework.revenuesdk.d.b r2 = com.yy.mobile.framework.revenuesdk.d.b.a();     // Catch: Throwable -> L24
        r2.q(com.yy.appbase.account.b.n());     // Catch: Throwable -> L24
        r2.k(com.yy.yylite.commonbase.hiido.l.a());     // Catch: Throwable -> L24
        r2.d(com.yy.base.g.b);     // Catch: Throwable -> L24
        r2.e(com.yy.appbase.account.b.v());     // Catch: Throwable -> L24
        r2.f(1805);     // Catch: Throwable -> L24
        r2.r(GiftChannel.VOICE_ROOM_USED_CHANNEL.getChannel());     // Catch: Throwable -> L24
        r2.g(this);     // Catch: Throwable -> L24
        r2.c(VersionUtils.g());     // Catch: Throwable -> L24
        r2.o(new com.yy.hiyo.wallet.revenuesdk.b("1802", r1));     // Catch: Throwable -> L24
        r2.n(new p(5, "revenuesdk"));     // Catch: Throwable -> L24
        final RiskSdk r3 = RiskSdk.a;     // Catch: Throwable -> L24
        Objects.requireNonNull(r3);     // Catch: Throwable -> L24
        r2.p(new f(r3));     // Catch: Throwable -> L24
        r2.j(new com.yy.mobile.framework.revenuesdk.baseapi.config.a(new File(com.yy.base.g.b.getFilesDir(), "filecache"), 0));     // Catch: Throwable -> L24
        r2.m(m());     // Catch: Throwable -> L24
        boolean r4 = true;
        boolean r5 = d1.g("key_payment_failure_retries", true);     // Catch: Throwable -> L24
        if (com.yy.base.utils.g.e() == false) goto L17;
        int r6 = d1.k("revenue_sdk_payment_failure_retries");     // Catch: Throwable -> L24
        if (r6 != 1) goto L13;
        r5 = true;
        goto L17
    L13:
        if (r6 != 2) goto L17;
        r5 = false;
    L17:
        r2.i(r5);     // Catch: Throwable -> L24
        r2.h(d1.g("key_revenue_sdk_order_report_filter", true));     // Catch: Throwable -> L24
        boolean r7 = d1.g("key_revenue_sdk_setProfileId", false);     // Catch: Throwable -> L24
        if (com.yy.base.utils.g.e() == true) goto L21;
        r4 = r7;
    L21:
        r2.l(r4);     // Catch: Throwable -> L24
        com.yy.mobile.framework.revenuesdk.d r8 = r2.b();     // Catch: Throwable -> L24
        this.a = r8;     // Catch: Throwable -> L24
        com.yy.mobile.framework.revenuesdk.f.c(1802, r8);     // Catch: Throwable -> L24
        com.yy.mobile.framework.revenuesdk.f.a(new com.yy.hiyo.wallet.revenuesdk.c());     // Catch: Throwable -> L24
        com.yy.mobile.framework.revenuesdk.b r9 = com.yy.mobile.framework.revenuesdk.f.b(1802);     // Catch: Throwable -> L24
        this.c = r9;     // Catch: Throwable -> L24
        this.b = r9.c();     // Catch: Throwable -> L24
        m.l("FTGiftRevenueSdkProxy", "init gift sdk finish", new Object[0]);     // Catch: Throwable -> L24
    L22:
        monitor-exit(com.yy.hiyo.wallet.prop.sdk.j.class);     // Catch: Throwable -> L24
    }

    public static RevenueSdkProxy h() {
        return d.a;
    }

    private void l(String r2, byte[] r3) {
        RevenueDataParser.INSTANCE.parserRevenueResponseData(r2, r3);
    }

    private static String m() {
        String r0 = SystemUtils.f();
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return "unknown";
    L7:
        return r0.toLowerCase(Locale.US);
    }

    private void r(int r12, String r13, Map<String, String> r14, byte[] r15) {
        String r16 = p1.a(r15);
        int r2 = -1;
        JSONObject r3 = com.yy.base.utils.json.a.f(r16);     // Catch: JSONException -> L8
        r2 = r3.optInt("cmd");     // Catch: JSONException -> L8
        String r4 = r3.optString("jsonMsg", "");     // Catch: JSONException -> L8
        if (TextUtils.isEmpty(r4) == true) goto L6;
        r3.put("jsonMsg", com.yy.base.utils.json.a.f(r4));     // Catch: JSONException -> L8
    L6:
        r16 = r3.toString();     // Catch: JSONException -> L8
    L10:
        int r7 = r2;
        if (r7 > 0) goto L14;
        m.d("FTGiftRevenueSdkProxy", "sendDataAsync had no cmd dataStr: %s", new Object[]{r16});
        return;
    L14:
        String r5 = n0.i("turnover" + r16);
        HashMap r8 = new HashMap(2);
        r8.put("sign", r5);
        r8.put(RemoteMessageConst.DATA, r16);
        String r17 = com.yy.hiyo.wallet.base.revenue.proto.a.d("api", r7);
        Map<String, String> r10 = CommonHttpHeader.getRevenueHeaderMap();
        if (r14 == null) goto L20;
        if (r14.isEmpty() == true) goto L20;
        r10.putAll(r14);
    L20:
        if (com.yy.base.g.f == false) goto L22;
        m.o();
        m.o();
    L23:
        e.b(r13, r7);
        HttpUtil.httpReq(r17, r8, 2, new c(this, r17, r12, r13, r7), r10);
        return;
    L22:
        m.l("FTGiftRevenueSdkProxy", "sendDataAsync seq: %s, url: %s", new Object[]{r13, r17});
    L8:
        e = move-exception;
        m.e("FTGiftRevenueSdkProxy", e);
        e.printStackTrace();
        goto L10
    }

    private static boolean s() {
        boolean r0 = d1.g("key_revenue_sdk_visible_hot_props_only", true);
        if (com.yy.base.utils.g.e() == true) goto L5;
        return r0;
    L5:
        return d1.g("revenue_sdk_visibleHotPropsOnly", r0);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.c
    public void e(int r7, String r8, ArrayList<Integer> r9, Map<String, String> r10, byte[] r11) {
        if (r11 != null) goto L5;
        m.d("FTGiftRevenueSdkProxy", "sendData data is null", new Object[0]);
        return;
    L5:
        d();
        if (u.O() == false) goto L8;
        u.q(new b(this, r7, r8, r10, r11));
        return;
    L8:
        r(r7, r8, r10, r11);
    }

    public void f(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.a r2, o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> r3) {
        d();
        this.b.getClientChannelMapping(r2, r3);
    }

    public com.yy.mobile.framework.revenuesdk.d g() {
        return this.a;
    }

    public void i(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.l r2, @NonNull o<i> r3) {
        d();
        this.b.getPropsDynamicResource(r2, r3);
    }

    public void j(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.c r2, @NonNull o<GetPropsPartsResult> r3) {
        d();
        this.b.getPropsParts(r2, r3);
    }

    public com.yy.mobile.framework.revenuesdk.b k() {
        d();
        return this.c;
    }

    public void n(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.g r2, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r3, boolean r4) {
        d();
        r2.r = s();
        this.b.loadAllGift(r2, r3, r4);
    }

    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.d o(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.e r2) {
        d();
        return this.b.loadAllGiftFromCache(r2);
    }

    public void p(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.f r2, @NonNull o<String> r3, boolean r4) {
        d();
        this.b.loadAllGiftJsonData(r2, r3, r4);
    }

    public void q(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.i r2, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r3) {
        d();
        this.b.loadGiftFromIdList(r2, r3);
    }
}
