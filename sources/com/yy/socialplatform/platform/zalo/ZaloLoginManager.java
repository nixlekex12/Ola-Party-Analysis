package com.yy.socialplatform.platform.zalo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.zing.zalo.zalosdk.oauth.LoginVia;
import com.zing.zalo.zalosdk.oauth.OAuthCompleteListener;
import com.zing.zalo.zalosdk.oauth.OauthResponse;
import com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback;
import com.zing.zalo.zalosdk.oauth.ZaloSDK;
import com.zing.zalo.zalosdk.oauth.model.ErrorResponse;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloLoginManager {
    private Activity a;
    private boolean b;
    private final ArrayList<i> c;

    @Keep
    private final ArrayList<ZaloOpenAPICallback> keepOpenApiCallback;

    @Keep
    private final d mOAuthCompleteListener;

    class a implements ZaloOpenAPICallback {
        final /* synthetic */ ZaloLoginManager a;

        a(ZaloLoginManager r1) {
            this.a = r1;
            ZaloLoginManager.b(r1).add(this);
        }

        @Override // com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback
        public void onResult(JSONObject r7) {
            m.l("ZaloLoginManager", "refreshToken onResult " + r7, new Object[0]);
            ZaloLoginManager.b(this.a).remove(this);
            if (r7 == null) goto L6;
            String r0 = r7.optString("refresh_token", "");
            String r1 = r7.optString("access_token", "");
            d1.y("hg_zalo_refresh_token", r0);
            d1.y("hg_zalo_access_token", r1);
            d1.x("hg_zalo_access_token_expire_at", System.currentTimeMillis() + (r7.optLong("expires_in") * 1000));
            return;
        }
    }

    class b extends d {
        final /* synthetic */ ZaloLoginManager e;

        b(ZaloLoginManager r1) {
            this.e = r1;
            super(null);
        }

        @Override // com.zing.zalo.zalosdk.oauth.OAuthCompleteListener
        public void onAuthenError(ErrorResponse r5) {
            super.onAuthenError(r5);
            m.l("ZaloLoginManager", "onAuthenError errorCode=%d, message=%s", new Object[]{Integer.valueOf(r5.getErrorCode()), r5.getErrorMsg()});
            ZaloLoginManager.c(this.e, false);
            ZaloLoginManager.d(this.e, r5.getErrorCode(), r5.getErrorMsg());
            ZaloLoginManager.e(this.e, r5);
        }

        @Override // com.zing.zalo.zalosdk.oauth.OAuthCompleteListener
        public void onGetOAuthComplete(OauthResponse r5) {
            super.onGetOAuthComplete(r5);
            m.l("ZaloLoginManager", "onGetOAuthComplete uId=%s", new Object[]{Long.valueOf(r5.getuId())});
            ZaloLoginManager.c(this.e, false);
            ZaloLoginManager.f(this.e, r5);
        }
    }

    class c implements ZaloOpenAPICallback {
        final /* synthetic */ com.yy.socialplatformbase.data.c a;
        final /* synthetic */ com.yy.base.callback.a b;
        final /* synthetic */ ZaloLoginManager c;

        c(ZaloLoginManager r1, com.yy.socialplatformbase.data.c r2, com.yy.base.callback.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
            ZaloLoginManager.b(r1).add(this);
        }

        @Override // com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback
        public void onResult(JSONObject r8) {
            ZaloLoginManager.b(this.c).remove(this);
            String r0 = r8.optString("access_token", "");
            com.yy.socialplatformbase.data.b r2 = this.a.a;
            r2.b = r0;
            r2.i = "";
            d1.y("hg_zalo_access_token", r0);
            d1.y("hg_zalo_refresh_token", r8.optString("refresh_token"));
            d1.x("hg_zalo_access_token_expire_at", System.currentTimeMillis() + (r8.optLong("expires_in") * 1000));
            m.l("ZaloLoginManager", "getAccessTokenNew onResult " + r8 + ", accessToken " + r0, new Object[0]);
            this.b.onResponse(Boolean.valueOf(r.e(r0) ^ true));
        }
    }

    private static class d extends OAuthCompleteListener {
        String d;

        private d() {
            this.d = "";
        }

        /* synthetic */ d(a r1) {
            this();
        }
    }

    public ZaloLoginManager(Activity r3) {
        this.c = new ArrayList(3);
        this.keepOpenApiCallback = new ArrayList();
        this.mOAuthCompleteListener = new b(this);
        this.a = r3;
        p(r3);
    }

    public static /* synthetic */ void a(ZaloLoginManager r0, com.yy.socialplatformbase.data.c r1, Boolean r2) {
        r0.l(r1, r2);
    }

    static /* synthetic */ ArrayList b(ZaloLoginManager r0) {
        return r0.keepOpenApiCallback;
    }

    static /* synthetic */ boolean c(ZaloLoginManager r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void d(ZaloLoginManager r0, int r1, String r2) {
        r0.i(r1, r2);
    }

    static /* synthetic */ void e(ZaloLoginManager r0, ErrorResponse r1) {
        r0.q(r1);
    }

    static /* synthetic */ void f(ZaloLoginManager r0, OauthResponse r1) {
        r0.j(r1);
    }

    private void h(com.yy.socialplatformbase.data.c r6, com.yy.base.callback.a<Boolean> r7) {
        com.yy.socialplatformbase.data.b r1 = r6.a;
        m.l("ZaloLoginManager", "getAccessTokenNew start, %s", new Object[]{r1.b, r1.i});
        Context r0 = g.b;
        com.yy.socialplatformbase.data.b r2 = r6.a;
        ZaloSDK.Instance.getAccessTokenByOAuthCode(r0, r2.b, r2.i, new c(this, r6, r7));
    }

    private void i(int r3, String r4) {
        if (this.c.size() > 0) goto L5;
        return;
    L5:
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 108;
        r0.d = com.yy.socialplatformbase.data.d.b(String.valueOf(r3));
        r0.b = new RuntimeException(r4);
        Iterator<i> r5 = this.c.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        i r6 = r5.next();
        if (r6 == null) goto L7;
        r6.a(r0);
        goto L7
    L11:
        this.c.clear();
    }

    private void j(OauthResponse r5) {
        if (this.c.size() > 0) goto L5;
        return;
    L5:
        final com.yy.socialplatformbase.data.c r0 = new com.yy.socialplatformbase.data.c();
        com.yy.socialplatformbase.data.b r1 = r0.a;
        r1.a = String.valueOf(r5.getuId());
        com.yy.socialplatformbase.data.b r2 = r0.a;
        r2.b = r5.getOauthCode();
        com.yy.socialplatformbase.data.b r6 = r0.a;
        r6.c = x0.k(R.string.com_zalo_sdk_appId);
        com.yy.socialplatformbase.data.b r7 = r0.a;
        r7.i = this.mOAuthCompleteListener.d;
        h(r0, new com.yy.socialplatform.platform.zalo.d(this, r0));
    }

    private /* synthetic */ void l(com.yy.socialplatformbase.data.c r2, Boolean r3) {
        if (r3.booleanValue() == false) goto L11;
        Iterator<i> r4 = this.c.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        i r0 = r4.next();
        if (r0 == null) goto L6;
        r0.b(r2);
        goto L6
    L10:
        this.c.clear();
        return;
    L11:
        i(-1, "get Zalo access token error");
    }

    private void p(Activity r5) {
        String r0 = d1.o("hg_zalo_refresh_token");
        m.l("ZaloLoginManager", "refreshToken " + r0, new Object[0]);
        if (r.e(r0) == false) goto L6;
        return;
    L6:
        if (com.yy.socialplatform.platform.zalo.b.a.d() == false) goto L9;
        ZaloSDK.Instance.getAccessTokenByRefreshToken(r5, r0, new a(this));
        return;
    }

    private void q(ErrorResponse r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "zalo_login_error");
        r0.f("ifield", r4.getErrorCode());
        r0.f("ifieldtwo", r4.getExtCode());
        r0.h("sfield", r4.getErrorDescription());
        r0.h("sfieldtwo", r4.getErrorReason());
        r0.h("sfieldthree", r4.getErrorMsg());
        r0.h("sfieldfour", r4.getFromSource());
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    public void g() {
        if (k() == true) goto L6;
        n();
        return;
    }

    public boolean k() {
        String r0 = com.yy.socialplatform.platform.zalo.b.e();
        long r1 = d1.n("hg_zalo_access_token_expire_at", 0);
        m.l("ZaloLoginManager", "isTokenValid " + r0, new Object[0]);
        if (r.e(r0) == false) goto L5;
    L8:
        return false;
    L5:
        if (r1 <= System.currentTimeMillis()) goto L8;
        return true;
    }

    public void m(i r9) {
        m.l("ZaloLoginManager", "login mIsLogining %s", new Object[]{Boolean.valueOf(this.b)});
        if (this.b == true) goto L9;
        this.b = true;
        ZaloSDK.Instance.unauthenticate();     // Catch: Exception -> L7
        com.yy.socialplatform.platform.zalo.a r1 = com.yy.socialplatform.platform.zalo.b.a.c();     // Catch: Exception -> L7
        this.mOAuthCompleteListener.d = r1.b();     // Catch: Exception -> L7
        ZaloSDK.Instance.authenticateZaloWithAuthenType(this.a, LoginVia.APP_OR_WEB, r1.a(), this.mOAuthCompleteListener);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        m.l("ZaloLoginManager", "login e=%s", new Object[]{e});
    L9:
        if (r9 != null) goto L11;
        return;
    L11:
        if (this.c.contains(r9) == true) goto L17;
        this.c.add(r9);
        return;
    }

    public void n() {
        ZaloSDK.Instance.unauthenticate();
    }

    protected void o(int r3, int r4, Intent r5) {
        ZaloSDK.Instance.onActivityResult(this.a, r3, r4, r5);
    }
}
