package com.yy.hiyo.app.deeplink;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.squareup.wire.ProtoAdapter;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.t1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.google.api.conversion.AppReq;
import net.ihago.google.api.conversion.AppResp;
import net.ihago.google.api.conversion.GoogleConversionResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GoogleDeeplinkFetcher implements t {

    @NotNull
    public static final a c = null;

    @NotNull
    private final CampaignDpHandler a;

    @NotNull
    private AtomicBoolean b;

    @Keep
    private static final class ResData {

        @SerializedName("code")
        private final int code;

        @SerializedName(CrashHianalyticsData.MESSAGE)
        @NotNull
        private final String message;

        @SerializedName("messageData")
        @Nullable
        private Object messageData;

        @SerializedName("resultData")
        @Nullable
        private final Result resultData;

        public ResData() {
            this.message = "";
        }

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final Object getMessageData() {
            return this.messageData;
        }

        @Nullable
        public final Result getResultData() {
            return this.resultData;
        }

        public final void setMessageData(@Nullable Object r1) {
            this.messageData = r1;
        }
    }

    @Keep
    private static final class Result {

        @SerializedName("code")
        @Nullable
        private String code;

        @SerializedName("deeplink")
        @Nullable
        private String deeplink;

        @SerializedName("network_type")
        @Nullable
        private String type;

        public Result() {
        }

        public Result(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
            this.code = r1;
            this.deeplink = r2;
            this.type = r3;
        }

        @Nullable
        public final String getCode() {
            return this.code;
        }

        @Nullable
        public final String getDeeplink() {
            return this.deeplink;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setCode(@Nullable String r1) {
            this.code = r1;
        }

        public final void setDeeplink(@Nullable String r1) {
            this.deeplink = r1;
        }

        public final void setType(@Nullable String r1) {
            this.type = r1;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return "69872e3850ad0e9b1e9ee53c1075e953";
        }
    }

    public static final class b implements m {
        final /* synthetic */ GoogleDeeplinkFetcher a;
        final /* synthetic */ kotlin.jvm.functions.n<String, Uri, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(GoogleDeeplinkFetcher r1, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.app.deeplink.m
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            this.a.n(this.b);
            return;
        L4:
            this.a.k(this.b);
        }
    }

    public static final class c extends Request.a<s1> {
        c() {
        }
    }

    public static final class d implements com.hiyo.grace.h<s1> {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.hiyo.proto.rpc.a<AppReq, AppResp> b;
        final /* synthetic */ GoogleDeeplinkFetcher c;
        final /* synthetic */ kotlin.jvm.functions.n<String, Uri, String, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        d(long r1, com.yy.hiyo.proto.rpc.a<AppReq, AppResp> r3, GoogleDeeplinkFetcher r4, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r5) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<s1> r10, @Nullable Throwable r11) {
            com.yy.base.logger.m.c("GoogleDeeplinkFetcher", "fetchDeeplinkOpt onError", r11, new Object[0]);
            com.yy.yylite.commonbase.hiido.i.I("fetch_dp/google/", SystemClock.uptimeMillis() - this.a, String.valueOf(com.yy.base.utils.network.g.s(r11)));
            GoogleDeeplinkFetcher.v(this.c, null, this.d, null, null, 12, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<s1> r18, @Nullable r1<s1> r19) {
            StringBuilder r1 = new StringBuilder();
            r1.append("fetchDeeplinkOpt onResponse: ");
            Object r2 = null;
            if (r19 == null) goto L5;
            Integer r3 = Integer.valueOf(r19.e());
        L6:
            r1.append(r3);
            com.yy.base.logger.m.l("GoogleDeeplinkFetcher", r1.toString(), new Object[0]);
            long r13 = SystemClock.uptimeMillis() - this.a;
            boolean r4 = true;
            if (r19 != null) goto L9;
        L11:
            r4 = false;
        L13:
            if (r4 == false) goto L34;
            com.yy.yylite.commonbase.hiido.i.I("fetch_dp/google/", r13, "0");
            ProtoAdapter<RES> r5 = this.b.a();
            s1 r6 = r19.c();
            if (r6 == null) goto L17;
            byte[] r7 = r6.b();
        L18:
            AppResp r8 = (AppResp) com.yy.hiyo.proto.t.k(r5, r7);
            com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "fetchDeeplinkOpt appResp: " + r8, new Object[0]);
            GoogleDeeplinkFetcher r10 = this.c;
            if (r8 == null) goto L23;
            GoogleConversionResp r9 = r8.gresp;
            if (r9 == null) goto L23;
            String r11 = r9.code;
        L24:
            if (r8 == null) goto L28;
            GoogleConversionResp r12 = r8.gresp;
            if (r12 == null) goto L28;
            String r14 = r12.deeplink;
        L29:
            if (r8 == null) goto L33;
            GoogleConversionResp r15 = r8.gresp;
            if (r15 == null) goto L33;
            r2 = r15.campaign_name;
        L33:
            GoogleDeeplinkFetcher.g(r10, r11, r14, r13, r2, this.d);
            return;
        L28:
            r14 = null;
        L23:
            r11 = null;
            goto L24
        L17:
            r7 = null;
            goto L18
        L34:
            if (r19 == null) goto L36;
            r2 = Integer.valueOf(r19.e());
        L36:
            com.yy.yylite.commonbase.hiido.i.I("fetch_dp/google/", r13, String.valueOf(r2));
            return;
        L9:
            if (r19.h() != true) goto L11;
        L5:
            r3 = null;
            goto L6
        }
    }

    public static final class e implements g {
        final /* synthetic */ GoogleDeeplinkFetcher a;
        final /* synthetic */ kotlin.jvm.functions.n<String, Uri, String, Unit> b;
        final /* synthetic */ String c;

        /* JADX WARN: Multi-variable type inference failed */
        e(GoogleDeeplinkFetcher r1, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.app.deeplink.g
        public void a(@Nullable Uri r10, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, UserInfoKS.kvo_scene);
            com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "handleResultDataForCampaign onCallback uri: %s, scene: %s", new Object[]{r10, r11});
            GoogleDeeplinkFetcher.v(this.a, r10, this.b, this.c, null, 8, null);
        }
    }

    public static final class f implements g {
        final /* synthetic */ GoogleDeeplinkFetcher a;
        final /* synthetic */ kotlin.jvm.functions.n<String, Uri, String, Unit> b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        /* JADX WARN: Multi-variable type inference failed */
        f(GoogleDeeplinkFetcher r1, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r2, String r3, String r4, long r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.app.deeplink.g
        public void a(@Nullable Uri r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, UserInfoKS.kvo_scene);
            com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "parseRes onCallback uri: %s, scene: %s", new Object[]{r5, r6});
            GoogleDeeplinkFetcher r7 = this.a;
            kotlin.jvm.functions.n<String, Uri, String, Unit> r0 = this.b;
            String r1 = this.c;
            String r2 = this.d;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            GoogleDeeplinkFetcher.i(r7, r5, r0, r1, r2);
            if (r5 == null) goto L8;
            String r8 = r5.toString();
        L9:
            com.yy.appbase.deeplink.f.c(r8, "3", String.valueOf(SystemClock.uptimeMillis() - this.e));
            return;
        L8:
            r8 = null;
            goto L9
        }
    }

    static {
        c = new a(null);
    }

    public GoogleDeeplinkFetcher(@NotNull CampaignDpHandler r2) {
        Intrinsics.checkNotNullParameter(r2, "campaignDpHandler");
        this.a = r2;
        this.b = new AtomicBoolean(false);
        z.i().p(a0.w, this);
    }

    public static /* synthetic */ void a(GoogleDeeplinkFetcher r0, kotlin.jvm.functions.n r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void b(GoogleDeeplinkFetcher r0, kotlin.jvm.functions.n r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(GoogleDeeplinkFetcher r0, kotlin.jvm.functions.n r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void d(GoogleDeeplinkFetcher r0, kotlin.jvm.functions.n r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void e(String r0, GoogleDeeplinkFetcher r1, Function1 r2) {
        t(r0, r1, r2);
    }

    public static final /* synthetic */ void f(GoogleDeeplinkFetcher r0, Result r1, long r2, kotlin.jvm.functions.n r4) {
        r0.q(r1, r2, r4);
    }

    public static final /* synthetic */ void g(GoogleDeeplinkFetcher r0, String r1, String r2, long r3, String r5, kotlin.jvm.functions.n r6) {
        r0.r(r1, r2, r3, r5, r6);
    }

    public static final /* synthetic */ void h(GoogleDeeplinkFetcher r0, String r1, Function1 r2) {
        r0.s(r1, r2);
    }

    public static final /* synthetic */ void i(GoogleDeeplinkFetcher r0, Uri r1, kotlin.jvm.functions.n r2, String r3, String r4) {
        r0.u(r1, r2, r3, r4);
    }

    private static final void l(final GoogleDeeplinkFetcher r6, final kotlin.jvm.functions.n r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$callback");
        String r0 = com.yy.appbase.ad.c.a.b();
        if (TextUtils.isEmpty(r0) == false) goto L6;
        u.X(new j(r6, r7), 5000);
        return;
    L6:
        String r1 = UriProvider.j0();
        String r2 = com.yy.appbase.data.f.e().f("secret", c.a()).f("app_event_type", "first_open").f("id_type", "advertisingid").f("lat", 0L).f("app_version", CommonHttpHeader.getHagoAppVer()).f(HianalyticsBaseData.SDK_VERSION, CommonHttpHeader.getHagoAppVer()).f("os_version", CommonHttpHeader.getOsVer()).f("hdid", com.yy.yylite.commonbase.hiido.l.a()).f("rdid", r0).a();
        com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "fetchDeeplinkOld url: %s, params: %s", new Object[]{r1, r2});
        final long r3 = SystemClock.uptimeMillis();
        HttpUtil.httpReqPostForJson(r1, r2, null, new GoogleDeeplinkFetcher$fetchDeeplinkOld$1$2(r3, r6, r7));
        com.yy.appbase.deeplink.f.i("3");
    }

    private static final void m(GoogleDeeplinkFetcher r10, kotlin.jvm.functions.n r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$callback");
        com.yy.base.logger.m.d("GoogleDeeplinkFetcher", "requestAsync AdvertisingId is null, maybe GooglePlayServicesNotAvailableException or NameNotFoundException: com.android.vending", new Object[0]);
        v(r10, null, r11, null, null, 12, null);
    }

    private static final void o(final GoogleDeeplinkFetcher r13, final kotlin.jvm.functions.n r14) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        Intrinsics.checkNotNullParameter(r14, "$callback");
        String r0 = com.yy.appbase.ad.c.a.b();
        if (TextUtils.isEmpty(r0) == false) goto L6;
        u.X(new k(r13, r14), 5000);
        return;
    L6:
        AppReq.Builder r1 = new AppReq.Builder().secret(c.a()).app_event_type("first_open").id_type("advertisingid").lat(0L).app_version(CommonHttpHeader.getHagoAppVer()).sdk_version(CommonHttpHeader.getHagoAppVer()).os_version(CommonHttpHeader.getOsVer()).hdid(com.yy.yylite.commonbase.hiido.l.a()).rdid(r0);
        long r2 = SystemClock.uptimeMillis();
        AppReq r3 = r1.build();
        com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "fetchDeeplinkOpt req: " + r3, new Object[0]);
        com.yy.hiyo.proto.rpc.a r4 = new com.yy.hiyo.proto.rpc.a("net.ihago.google.api.conversion", "Conversion", "App", AppReq.class, AppResp.class, 21000);
        HashMap r5 = new HashMap();
        r5.put("X-Ymicro-Api-Service-Name", t1.t(r4.a));
        r5.put("X-Ymicro-Api-Method-Name", t1.t(r4.b()));
        com.yy.base.okhttp.g.r().S(new c().url(UriProvider.k0()).group(BizScenc.HTTP_RPC).addHeader(r5).post(com.hiyo.grace.d.a.e(com.hiyo.grace.d.a, k0.e.a("application/proto"), r3.encode(), 0, 0, 12, null)).build()).enqueue(new d(r2, r4, r13, r14));
        com.yy.appbase.deeplink.f.i("3");
    }

    private static final void p(GoogleDeeplinkFetcher r10, kotlin.jvm.functions.n r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$callback");
        com.yy.base.logger.m.d("GoogleDeeplinkFetcher", "requestAsync AdvertisingId is null, maybe GooglePlayServicesNotAvailableException or NameNotFoundException: com.android.vending", new Object[0]);
        v(r10, null, r11, null, null, 12, null);
    }

    private final void q(Result r10, long r11, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r13) {
        String r12 = null;
        if (r10 == null) goto L5;
        String r14 = r10.getCode();
    L6:
        if (r10 == null) goto L8;
        r12 = r10.getDeeplink();
    L8:
        boolean r0 = false;
        com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "handleResultDataForCampaign dpId: " + r14 + ", dpString: " + r12, new Object[0]);
        if (r12 != null) goto L11;
    L14:
        boolean r1 = true;
    L15:
        if (r1 == true) goto L20;
        Uri r3 = Uri.parse(r12);
        if (r14 != null) goto L19;
        r14 = "";
    L19:
        v(this, r3, r13, r14, null, 8, null);
        return;
    L20:
        if (r14 != null) goto L22;
    L23:
        r0 = true;
    L24:
        if (r0 == true) goto L26;
        this.a.j(r14, new e(this, r13, r14));
        return;
    L26:
        v(this, null, r13, null, null, 12, null);
        return;
    L22:
        if (r14.length() != 0) goto L24;
    L11:
        if (r12.length() == 0) goto L14;
        r1 = false;
        goto L15
    L5:
        r14 = null;
        goto L6
    }

    private final void r(String r10, String r11, long r12, String r14, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r15) {
        boolean r1 = false;
        com.yy.base.logger.m.l("GoogleDeeplinkFetcher", "handleResultDataForGoogleS2s dpId: " + r10 + ", dpString: " + r11, new Object[0]);
        String r13 = String.valueOf(r12);
        Pair[] r16 = new Pair[3];
        if (r10 != null) goto L5;
        String r3 = "";
    L6:
        r16[0] = new Pair("campaign_code", r3);
        r16[1] = new Pair("is_arrive_homepage", String.valueOf(this.b.get()));
        if (TextUtils.isEmpty(r10) == false) goto L9;
        String r5 = "1";
    L10:
        r16[2] = new Pair("is_null", r5);
        com.yy.appbase.deeplink.f.j("3", "googleadwords_int", r13, com.yy.yylite.commonbase.hiido.a.n(r16));
        if (r11 != null) goto L13;
    L16:
        boolean r17 = true;
    L17:
        if (r17 == true) goto L24;
        Uri r18 = Uri.parse(r11);
        if (r10 != null) goto L21;
        r10 = "";
    L21:
        if (r14 != null) goto L23;
        r14 = "";
    L23:
        u(r18, r15, r10, r14);
        return;
    L24:
        if (r10 != null) goto L26;
    L27:
        r1 = true;
    L28:
        if (r1 == true) goto L30;
        long r7 = SystemClock.uptimeMillis();
        com.yy.appbase.deeplink.f.h("3");
        this.a.j(r10, new f(this, r15, r10, r14, r7));
        return;
    L30:
        v(this, null, r15, null, null, 12, null);
        return;
    L26:
        if (r10.length() != 0) goto L28;
    L13:
        if (r11.length() == 0) goto L16;
        r17 = false;
        goto L17
    L9:
        r5 = "0";
        goto L10
    L5:
        r3 = r10;
        goto L6
    }

    private final void s(final String r2, final Function1<? super Result, Unit> r3) {
        u.q(new l(r2, this, r3));
    }

    private static final void t(String r1, GoogleDeeplinkFetcher r2, final Function1 r3) {
        Intrinsics.checkNotNullParameter(r1, "$res");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        final ResData r4 = (ResData) com.yy.base.utils.json.a.j(r1, ResData.class);
        com.yy.weight.extensions.k.w(r2, new GoogleDeeplinkFetcher$parseServerRes$1$1(r3, r4));
    }

    private final void u(final Uri r2, final kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r3, final String r4, final String r5) {
        com.yy.weight.extensions.k.w(this, new GoogleDeeplinkFetcher$responseDeeplinkResult$1(r3, r4, r2, r5));
    }

    static /* synthetic */ void v(GoogleDeeplinkFetcher r1, Uri r2, kotlin.jvm.functions.n r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = "";
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = "";
    L8:
        r1.u(r2, r3, r4, r5);
    }

    public final void j(@NotNull kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a.e(new b(this, r3));
    }

    public final void k(@NotNull final kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        u.q(new i(this, r2));
    }

    public final void n(@NotNull final kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        u.q(new h(this, r2));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        boolean r1 = false;
        if (r4 != null) goto L5;
    L7:
        if (r1 == false) goto L10;
        this.b.set(true);
        return;
    L10:
        return;
    L5:
        if (r4.a != a0.w) goto L7;
        r1 = true;
        goto L7
    }
}
