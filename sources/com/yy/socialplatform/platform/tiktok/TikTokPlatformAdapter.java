package com.yy.socialplatform.platform.tiktok;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.bytedance.sdk.open.tiktok.TikTokOpenApiFactory;
import com.bytedance.sdk.open.tiktok.TikTokOpenConfig;
import com.bytedance.sdk.open.tiktok.api.TikTokOpenApi;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.r1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.TikTikUserInfo;
import com.yy.appbase.service.TikTokData;
import com.yy.appbase.service.e0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.socialplatform.platform.tiktok.ad.PangleAdManager;
import com.yy.socialplatform.platform.tiktok.ad.f;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.s;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class TikTokPlatformAdapter extends com.yy.socialplatformbase.a {

    @NotNull
    public static final a h = null;

    @NotNull
    private final Activity d;

    @Nullable
    private i e;
    private boolean f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a() {
            TikTokOpenApiFactory.init(new TikTokOpenConfig(com.yy.socialplatform.platform.tiktok.b.a()));
        }
    }

    public static final class b implements h<String> {
        final /* synthetic */ TikTokPlatformAdapter a;
        final /* synthetic */ Function2<String, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(TikTokPlatformAdapter r1, Function2<? super String, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<String> r1, @Nullable Throwable r2) {
            this.b.invoke("", "");
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<String> r3, @Nullable r1<String> r4) {
            if (r4 == null) goto L6;
            String r5 = r4.c();
            if (r5 == null) goto L6;
        L7:
            JSONObject r6 = new JSONObject(r5).optJSONObject(RemoteMessageConst.DATA);
            m.l("FTLoginTikTok.TikTokPlatformAdapter", "refreshToken onResponse data " + r6, new Object[0]);
            if (r6 != null) goto L14;
        L11:
            this.b.invoke("", "");
            return;
        L14:
            Pair r7 = TikTokPlatformAdapter.H(this.a, r6);     // Catch: Exception -> L13
            this.b.invoke((String) r7.component1(), (String) r7.component2());     // Catch: Exception -> L13
            return;
        L6:
            r5 = "{}";
            goto L7
        }
    }

    public static final class c implements h<String> {
        final /* synthetic */ TikTokPlatformAdapter a;
        final /* synthetic */ n<String, String, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        c(TikTokPlatformAdapter r1, n<? super String, ? super String, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<String> r3, @Nullable Throwable r4) {
            m.c("FTLoginTikTok.TikTokPlatformAdapter", "requestAccessToken onFailure", r4, new Object[0]);
            this.b.invoke("", "", "e: " + r4);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<String> r4, @Nullable r1<String> r5) {
        L16:
            e = move-exception;
            this.b.invoke("", "", "json exception " + e);
            return;
        L4:
            if (r5 == null) goto L7;
            String r6 = r5.c();     // Catch: Exception -> L16
            if (r6 == null) goto L7;
        L8:
            JSONObject r7 = new JSONObject(r6).optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L16
            m.l("FTLoginTikTok.TikTokPlatformAdapter", "requestAccessToken onResponse data " + r7, new Object[0]);     // Catch: Exception -> L16
            if (r7 != null) goto L20;
            this.b.invoke("", "", "data empty");     // Catch: Exception -> L16
            return;
        L20:
            Pair r0 = TikTokPlatformAdapter.H(this.a, r7);     // Catch: Exception -> L12
            this.b.invoke((String) r0.component1(), (String) r0.component2(), "");     // Catch: Exception -> L12
        L23:
            return;
        L12:
            e = move-exception;
            this.b.invoke("", "", r7 + ", e: " + e);     // Catch: Exception -> L16
            return;
        L7:
            r6 = "{}";
            goto L8
        }
    }

    public static final class d implements h<String> {
        final /* synthetic */ Function2<String, String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super String, ? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<String> r3, @Nullable Throwable r4) {
            m.c("FTLoginTikTok.TikTokPlatformAdapter", "requestUserInfo onFailure", r4, new Object[0]);
            this.a.invoke("", "");
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<String> r4, @Nullable r1<String> r5) {
        L20:
            e = move-exception;
            m.e("FTLoginTikTok.TikTokPlatformAdapter", e);
            this.a.invoke("", "");
            return;
        L4:
            if (r5 == null) goto L7;
            String r6 = r5.c();     // Catch: Exception -> L20
            if (r6 == null) goto L7;
        L8:
            JSONObject r1 = new JSONObject(r6);     // Catch: Exception -> L20
            m.l("FTLoginTikTok.TikTokPlatformAdapter", "requestUserInfo onResponse " + r1, new Object[0]);     // Catch: Exception -> L20
            JSONObject r7 = r1.optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L20
            String r2 = null;
            if (r7 == null) goto L11;
            String r3 = r7.optString("avatar");     // Catch: Exception -> L20
        L12:
            if (r3 != null) goto L14;
            r3 = "";
        L14:
            if (r7 == null) goto L16;
            r2 = r7.optString("display_name");     // Catch: Exception -> L20
        L16:
            if (r2 != null) goto L18;
            r2 = "";
        L18:
            this.a.invoke(r2, r3);     // Catch: Exception -> L20
            return;
        L11:
            r3 = null;
        L7:
            r6 = "{}";
            goto L8
        }
    }

    static {
        h = new a(null);
    }

    public TikTokPlatformAdapter(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, 31);
        this.d = r3;
        this.g = k.b(new TikTokPlatformAdapter$mAdManager$2(this));
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "TikTokPlatformAdapter init", new Object[0]);
        f r4 = f.a;
        Context r0 = this.b;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        r4.g(r0);
    }

    public static /* synthetic */ void B(TikTokOpenApi r0, Authorization.Request r1) {
        J(r0, r1);
    }

    public static final /* synthetic */ void C(TikTokPlatformAdapter r0) {
        r0.K();
    }

    public static final /* synthetic */ Context D(TikTokPlatformAdapter r0) {
        return r0.b;
    }

    public static final /* synthetic */ void E(TikTokPlatformAdapter r0, String r1, Function2 r2) {
        r0.N(r1, r2);
    }

    public static final /* synthetic */ void F(TikTokPlatformAdapter r0, String r1, n r2) {
        r0.O(r1, r2);
    }

    public static final /* synthetic */ void G(TikTokPlatformAdapter r0, String r1, String r2, Function2 r3) {
        r0.P(r1, r2, r3);
    }

    public static final /* synthetic */ Pair H(TikTokPlatformAdapter r0, JSONObject r1) {
        return r0.Q(r1);
    }

    private final void I(Activity r2, i r3) {
        this.e = r3;
        final TikTokOpenApi r4 = TikTokOpenApiFactory.create(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "create(context)");
        final Authorization.Request r5 = new Authorization.Request();
        r5.scope = "user.info.basic";
        r5.state = "login_request";
        r5.callerLocalEntry = "com.yy.hiyo.MainActivity";
        u.q(new com.yy.socialplatform.platform.tiktok.a(r4, r5));
    }

    private static final void J(TikTokOpenApi r1, Authorization.Request r2) {
        Intrinsics.checkNotNullParameter(r1, "$tiktokOpenApi");
        Intrinsics.checkNotNullParameter(r2, "$request");
        r1.authorize(r2);
    }

    private final void K() {
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "clearAuthorizeCallback " + this.e, new Object[0]);
        this.e = null;
    }

    private final PangleAdManager L() {
        return (PangleAdManager) this.g.getValue();
    }

    private final void M(Activity r4, Intent r5, i r6) {
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "handleIntent " + r5, new Object[0]);
        TikTokOpenApiFactory.create(r4).handleIntent(r5, new TikTokPlatformAdapter$handleIntent$1(this, r6));
    }

    private final void N(String r6, Function2<? super String, ? super String, Unit> r7) {
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "refreshToken " + r6, new Object[0]);
        com.yy.base.okhttp.g.r().S(com.yy.base.okhttp.g.P("https://open-api.tiktok.com/oauth/refresh_token/", j0.k(new Pair[]{o.a("client_key", com.yy.socialplatform.platform.tiktok.b.a()), o.a("grant_type", "refresh_token"), o.a("refresh_token", r6)}), j0.h()).build()).enqueue(new b(this, r7));
    }

    private final void O(String r6, n<? super String, ? super String, ? super String, Unit> r7) {
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "requestAccessToken authCode " + r6, new Object[0]);
        com.yy.base.okhttp.g.r().S(com.yy.base.okhttp.g.P("https://open-api.tiktok.com/oauth/access_token/", j0.k(new Pair[]{o.a("client_key", com.yy.socialplatform.platform.tiktok.b.a()), o.a("client_secret", com.yy.socialplatform.platform.tiktok.b.b()), o.a("code", r6), o.a("grant_type", "authorization_code")}), j0.e(o.a("Content-Type", "application/json"))).build()).enqueue(new c(this, r7));
    }

    private final void P(String r4, String r5, Function2<? super String, ? super String, Unit> r6) {
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "requestUserInfo openId " + r4 + ", accessToken " + r5, new Object[0]);
        com.yy.base.okhttp.g.r().S(com.yy.base.okhttp.g.P("https://open-api.tiktok.com/oauth/userinfo/?open_id=" + r4 + "&access_token=" + r5 + "&fields=[\"open_id\", \"avatar_url\", \"display_name\"]", j0.h(), j0.e(o.a("Content-Type", "application/json"))).build()).enqueue(new d(r6));
    }

    private final Pair<String, String> Q(JSONObject r11) {
        String r0 = r11.optString("open_id");
        String r7 = r11.optString("access_token");
        TikTokData r8 = ((e0) ServiceManagerProxy.getService(e0.class)).M();
        Intrinsics.checkNotNullExpressionValue(r0, "openId");
        Intrinsics.checkNotNullExpressionValue(r7, "accessToken");
        String r4 = r11.optString("refresh_token", "");
        Intrinsics.checkNotNullExpressionValue(r4, "json.optString(\"refresh_token\", \"\")");
        r8.setUser(new TikTikUserInfo(r0, r7, r4, r11.optLong("refresh_expires_in", 0)));
        return new Pair(r0, r7);
    }

    @Override // com.yy.socialplatformbase.a
    public void a(@Nullable String r2, int r3, @NotNull com.yy.socialplatformbase.a.b r4, @Nullable com.yy.socialplatformbase.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, "comAdBean");
        L().h(r2, r3, r5);
    }

    @Override // com.yy.socialplatformbase.a
    public void c(@Nullable String r2) {
        L().k(r2);
    }

    @Override // com.yy.socialplatformbase.a
    @NotNull
    public String g() {
        return "com.ss.android.ugc.trill";
    }

    @Override // com.yy.socialplatformbase.a
    public void j(@Nullable final s r5) {
        final TikTikUserInfo r0 = ((e0) ServiceManagerProxy.getService(e0.class)).M().getUser();
        P(r0.getOpenId(), r0.getAccessToken(), new TikTokPlatformAdapter$getUserInfo$1$1(r5, r0, this));
    }

    @Override // com.yy.socialplatformbase.a
    public void l() {
        super.l();
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "initSdk", new Object[0]);
    }

    @Override // com.yy.socialplatformbase.a
    public boolean n(@Nullable com.yy.socialplatformbase.data.a r2) {
        return L().l(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void o(@Nullable String r9, @Nullable com.yy.socialplatformbase.data.a r10, int r11, @Nullable ViewGroup r12, @Nullable com.yy.socialplatformbase.callback.c r13, int r14, @NotNull com.yy.socialplatformbase.a.b r15) {
        Intrinsics.checkNotNullParameter(r15, "comAdBean");
        L().m(r9, r10, r11, r12, r13, r14);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(@Nullable i r2) {
        this.f = true;
        I(this.d, r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
    }

    @Override // com.yy.socialplatformbase.a
    public void u(@Nullable Intent r3) {
        super.u(r3);
        if (this.f == false) goto L6;
        this.f = false;
        M(this.d, r3, this.e);
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void x(@Nullable String r2) {
        L().o(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void y(@Nullable String r2) {
        L().p(r2);
    }
}
