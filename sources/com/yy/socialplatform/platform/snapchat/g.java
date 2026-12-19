package com.yy.socialplatform.platform.snapchat;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.google.android.gms.location.LocationRequest;
import com.snapchat.kit.sdk.SnapLogin;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.networking.RefreshAccessTokenResult;
import com.snapchat.kit.sdk.core.networking.RefreshAccessTokenResultError;
import com.snapchat.kit.sdk.login.models.MeData;
import com.snapchat.kit.sdk.login.models.UserDataResponse;
import com.snapchat.kit.sdk.login.networking.FetchUserDataCallback;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.LoginErrorResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    @NotNull
    public static final a d = null;

    @NotNull
    private final Context a;

    @Nullable
    private MeData b;

    @Nullable
    private LoginStateController.OnLoginStateChangedListener c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements FetchUserDataCallback {
        final /* synthetic */ g a;
        final /* synthetic */ s b;

        b(g r1, s r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.snapchat.kit.sdk.login.networking.FetchUserDataCallback, com.snapchat.kit.sdk.login.networking.SnapLoginClientCallback
        public void onFailure(boolean r4, int r5) {
            m.d("SnapchatLoginManager", "fetchUserData error isNetError: " + r4 + ", statusCode: " + r5, new Object[0]);
            g r0 = this.a;
            s r1 = this.b;
            if (r4 == false) goto L5;
            String r6 = "network is error";
        L6:
            g.j(r0, r1, 108, r6);
            return;
        L5:
            r6 = "response error: " + r5;
            goto L6
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.snapchat.kit.sdk.login.networking.FetchUserDataCallback
        public void onSuccess(@Nullable UserDataResponse r4) {
            if (r4 != null) goto L4;
        L6:
            g.j(this.a, this.b, 101, "response is null");
            return;
        L4:
            if (r4.getData().getMe() == null) goto L6;
            g r0 = this.a;
            s r1 = this.b;
            MeData r5 = r4.getData().getMe();
            Intrinsics.checkNotNullExpressionValue(r5, "response.data.me");
            g.k(r0, r1, r5);
        }

        @Override // com.snapchat.kit.sdk.login.networking.SnapLoginClientCallback
        public /* bridge */ /* synthetic */ void onSuccess(UserDataResponse r1) {
            onSuccess(r1);
        }
    }

    public static final class c implements RefreshAccessTokenResult {
        final /* synthetic */ g a;
        final /* synthetic */ com.yy.socialplatformbase.callback.i b;
        final /* synthetic */ com.yy.socialplatformbase.data.c c;

        c(g r1, com.yy.socialplatformbase.callback.i r2, com.yy.socialplatformbase.data.c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(com.yy.socialplatformbase.callback.i r0, com.yy.socialplatformbase.data.c r1) {
            b(r0, r1);
        }

        private static final void b(com.yy.socialplatformbase.callback.i r1, com.yy.socialplatformbase.data.c r2) {
            Intrinsics.checkNotNullParameter(r1, "$loginCallBack");
            Intrinsics.checkNotNullParameter(r2, "$loginSuccessResult");
            r1.b(r2);
        }

        @Override // com.snapchat.kit.sdk.core.networking.RefreshAccessTokenResult
        public void onRefreshAccessTokenFailure(@Nullable RefreshAccessTokenResultError r6) {
            g r0 = this.a;
            com.yy.socialplatformbase.callback.i r1 = this.b;
            String r2 = com.yy.socialplatformbase.data.d.a("501");
            Intrinsics.checkNotNullExpressionValue(r2, "getSelfCode(MetricCode.S…_AUTHORIZATION_EXCEPTION)");
            StringBuilder r3 = new StringBuilder();
            r3.append("refresh token fail: ");
            if (r6 == null) goto L5;
            String r7 = r6.name();
        L6:
            r3.append(r7);
            g.h(r0, r1, 101, r2, r3.toString());
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // com.snapchat.kit.sdk.core.networking.RefreshAccessTokenResult
        public void onRefreshAccessTokenSuccess(@Nullable String r5) {
            if (r5 != null) goto L4;
        L7:
            boolean r0 = true;
        L8:
            if (r0 == false) goto L10;
            g r6 = this.a;
            com.yy.socialplatformbase.callback.i r1 = this.b;
            String r2 = com.yy.socialplatformbase.data.d.a("500");
            Intrinsics.checkNotNullExpressionValue(r2, "getSelfCode(MetricCode.SNAPCHAT_INVALID_TOKEN)");
            g.h(r6, r1, 101, r2, "token is null");
            return;
        L10:
            final com.yy.socialplatformbase.data.c r3 = this.c;
            r3.a.b = r5;
            final com.yy.socialplatformbase.callback.i r7 = this.b;
            u.W(new h(r7, r3));
            return;
        L4:
            if (r5.length() == 0) goto L7;
            r0 = false;
            goto L8
        }
    }

    public static final class d implements LoginStateController.OnLoginStateChangedListener {
        final /* synthetic */ g a;
        final /* synthetic */ com.yy.socialplatformbase.callback.i b;

        public static final class a implements FetchUserDataCallback {
            final /* synthetic */ g a;
            final /* synthetic */ com.yy.socialplatformbase.callback.i b;

            a(g r1, com.yy.socialplatformbase.callback.i r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.snapchat.kit.sdk.login.networking.FetchUserDataCallback, com.snapchat.kit.sdk.login.networking.SnapLoginClientCallback
            public void onFailure(boolean r5, int r6) {
                m.d("SnapchatLoginManager", "SnapLogin fetchUserData fail: " + r5 + ", code: " + r6, new Object[0]);
                g r0 = this.a;
                com.yy.socialplatformbase.callback.i r1 = this.b;
                String r2 = com.yy.socialplatformbase.data.d.b(String.valueOf(r6));
                Intrinsics.checkNotNullExpressionValue(r2, "getServiceCode(statusCode.toString())");
                if (r5 == false) goto L5;
                String r7 = "network is error";
            L6:
                g.h(r0, r1, 108, r2, r7);
                return;
            L5:
                r7 = "response error: " + r6;
                goto L6
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.snapchat.kit.sdk.login.networking.FetchUserDataCallback
            public void onSuccess(@Nullable UserDataResponse r5) {
                if (r5 != null) goto L6;
                g r6 = this.a;
                com.yy.socialplatformbase.callback.i r3 = this.b;
                String r1 = com.yy.socialplatformbase.data.d.a("502");
                Intrinsics.checkNotNullExpressionValue(r1, "getSelfCode(MetricCode.SNAPCHAT_FETCH_USER_FAIL)");
                String r0 = "response is null";
            L5:
                g.h(r6, r3, 108, r1, r0);
                return;
            L6:
                MeData r7 = r5.getData().getMe();
                if (r7 != null) goto L9;
                r6 = this.a;
                r3 = this.b;
                r1 = com.yy.socialplatformbase.data.d.a("502");
                Intrinsics.checkNotNullExpressionValue(r1, "getSelfCode(MetricCode.SNAPCHAT_FETCH_USER_FAIL)");
                r0 = "MeData is null";
                goto L5
            L9:
                g.m(this.a, r7);
                com.yy.socialplatformbase.data.c r2 = new com.yy.socialplatformbase.data.c();
                com.yy.socialplatformbase.data.b r4 = r2.a;
                r4.b = SnapLogin.getAuthTokenManager(this.a.o()).getAccessToken();
                com.yy.socialplatformbase.data.b r8 = r2.a;
                r8.a = r7.getExternalId();
                com.yy.socialplatformbase.data.b r9 = r2.a;
                r9.c = g.g(this.a);
                g.i(this.a, this.b, r2);
            }

            @Override // com.snapchat.kit.sdk.login.networking.SnapLoginClientCallback
            public /* bridge */ /* synthetic */ void onSuccess(UserDataResponse r1) {
                onSuccess(r1);
            }
        }

        d(g r1, com.yy.socialplatformbase.callback.i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLoginFailed() {
            m.d("SnapchatLoginManager", "SnapLogin onLoginFailed", new Object[0]);
            g r0 = this.a;
            com.yy.socialplatformbase.callback.i r1 = this.b;
            String r2 = com.yy.socialplatformbase.data.d.a("501");
            Intrinsics.checkNotNullExpressionValue(r2, "getSelfCode(MetricCode.S…_AUTHORIZATION_EXCEPTION)");
            g.h(r0, r1, LocationRequest.PRIORITY_LOW_POWER, r2, "login failed");
            g.l(this.a, this);
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLoginSucceeded() {
            m.l("SnapchatLoginManager", "SnapLogin onLoginSucceeded", new Object[0]);
            SnapLogin.fetchUserData(this.a.o(), "{me{bitmoji{avatar},displayName,externalId}}", null, new a(this.a, this.b));
            g.l(this.a, this);
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLogout() {
            m.l("SnapchatLoginManager", "SnapLogin onLogout", new Object[0]);
            g.l(this.a, this);
        }
    }

    public static final class e implements LoginStateController.OnLoginStateChangedListener {
        final /* synthetic */ g a;

        e(g r1) {
            this.a = r1;
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLoginFailed() {
            m.d("SnapchatLoginManager", "SnapLogin onLoginFailed", new Object[0]);
            g.l(this.a, this);
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLoginSucceeded() {
            m.l("SnapchatLoginManager", "SnapLogin onLoginSucceeded", new Object[0]);
            g.l(this.a, this);
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLogout() {
            m.l("SnapchatLoginManager", "SnapLogin onLogout", new Object[0]);
            g.l(this.a, this);
        }
    }

    static {
        d = new a(null);
    }

    public g(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
    }

    private final void B(final LoginStateController.OnLoginStateChangedListener r2) {
        u.W(new com.yy.socialplatform.platform.snapchat.b(this, r2));
    }

    private static final void C(g r1, LoginStateController.OnLoginStateChangedListener r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$listener");
        SnapLogin.getLoginStateController(r1.a).removeOnLoginStateChangedListener(r2);
        if (r1.c != r2) goto L6;
        r1.c = null;
        return;
    }

    public static /* synthetic */ void a(com.yy.socialplatformbase.callback.i r0, int r1, String r2, String r3) {
        r(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(s r0, int r1, String r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void c(s r0, com.yy.socialplatformbase.d r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void d(g r0) {
        z(r0);
    }

    public static /* synthetic */ void e(com.yy.socialplatformbase.callback.i r0, com.yy.socialplatformbase.data.c r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void f(g r0, LoginStateController.OnLoginStateChangedListener r1) {
        C(r0, r1);
    }

    public static final /* synthetic */ String g(g r0) {
        return r0.n();
    }

    public static final /* synthetic */ void h(g r0, com.yy.socialplatformbase.callback.i r1, int r2, String r3, String r4) {
        r0.q(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void i(g r0, com.yy.socialplatformbase.callback.i r1, com.yy.socialplatformbase.data.c r2) {
        r0.s(r1, r2);
    }

    public static final /* synthetic */ void j(g r0, s r1, int r2, String r3) {
        r0.u(r1, r2, r3);
    }

    public static final /* synthetic */ void k(g r0, s r1, MeData r2) {
        r0.w(r1, r2);
    }

    public static final /* synthetic */ void l(g r0, LoginStateController.OnLoginStateChangedListener r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void m(g r0, MeData r1) {
        r0.b = r1;
    }

    private final String n() {
        ApplicationInfo r0 = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), TJ.FLAG_FORCESSE3);
        Intrinsics.checkNotNullExpressionValue(r0, "mContext.packageManager.…ageManager.GET_META_DATA)");
        String r1 = r0.metaData.getString("com.snapchat.kit.sdk.clientId");
        if (r1 != null) goto L6;
        return "e9c9c986-cdcf-42ca-8c76-fe78aef5ca9c";
    L6:
        return r1;
    }

    private final void q(final com.yy.socialplatformbase.callback.i r4, final int r5, final String r6, final String r7) {
        m.d("SnapchatLoginManager", "handleLoginFailed error: " + r5 + ", desc: " + r7, new Object[0]);
        u.W(new com.yy.socialplatform.platform.snapchat.e(r4, r5, r7, r6));
    }

    private static final void r(com.yy.socialplatformbase.callback.i r1, int r2, String r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "$loginCallBack");
        Intrinsics.checkNotNullParameter(r3, "$description");
        Intrinsics.checkNotNullParameter(r4, "$metricCode");
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = r2;
        r0.c = r3;
        r0.d = r4;
        r0.b = new Exception(r3);
        r1.a(r0);
    }

    private final void s(final com.yy.socialplatformbase.callback.i r3, final com.yy.socialplatformbase.data.c r4) {
        String r0 = r4.a.b;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        SnapLogin.getAuthTokenManager(this.a).refreshAccessToken(new c(this, r3, r4));
        return;
    L11:
        u.W(new f(r3, r4));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private static final void t(com.yy.socialplatformbase.callback.i r1, com.yy.socialplatformbase.data.c r2) {
        Intrinsics.checkNotNullParameter(r1, "$loginCallBack");
        Intrinsics.checkNotNullParameter(r2, "$loginSuccessResult");
        r1.b(r2);
    }

    private final void u(final s r4, final int r5, final String r6) {
        m.d("SnapchatLoginManager", "handleUserFailed error: " + r5 + ", desc: " + r6, new Object[0]);
        u.W(new com.yy.socialplatform.platform.snapchat.c(r4, r5, r6));
    }

    private static final void v(s r1, int r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "$userCallback");
        Intrinsics.checkNotNullParameter(r3, "$description");
        r1.a(r2, new Exception(r3));
    }

    private final void w(final s r9, MeData r10) {
        final com.yy.socialplatformbase.d r7 = new com.yy.socialplatformbase.d(r10.getExternalId(), r10.getDisplayName(), r10.getBitmojiData().getAvatar(), "", "", "");
        u.W(new com.yy.socialplatform.platform.snapchat.a(r9, r7));
    }

    private static final void x(s r1, com.yy.socialplatformbase.d r2) {
        Intrinsics.checkNotNullParameter(r1, "$userCallback");
        Intrinsics.checkNotNullParameter(r2, "$userDetailInfo");
        r1.b(r2);
    }

    private static final void z(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SnapLogin.getAuthTokenManager(r1.a).startTokenGrant();
    }

    public final void A() {
        e r0 = new e(this);
        this.c = r0;
        SnapLogin.getLoginStateController(this.a).addOnLoginStateChangedListener(r0);
        SnapLogin.getAuthTokenManager(this.a).clearToken();
    }

    @NotNull
    public final Context o() {
        return this.a;
    }

    public final void p(@NotNull s r4) {
        Intrinsics.checkNotNullParameter(r4, "userCallback");
        MeData r0 = this.b;
        if (r0 == null) goto L5;
        w(r4, r0);
        return;
    L5:
        SnapLogin.fetchUserData(this.a, "{me{bitmoji{avatar},displayName,externalId}}", null, new b(this, r4));
    }

    public final void y(@NotNull com.yy.socialplatformbase.callback.i r2) {
        Intrinsics.checkNotNullParameter(r2, "loginCallBack");
        d r0 = new d(this, r2);
        this.c = r0;
        SnapLogin.getLoginStateController(this.a).addOnLoginStateChangedListener(r0);
        u.q(new com.yy.socialplatform.platform.snapchat.d(this));
    }
}
