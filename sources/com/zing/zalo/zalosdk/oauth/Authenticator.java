package com.zing.zalo.zalosdk.oauth;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zing.zalo.zalosdk.ZaloOAuthResultCode;
import com.zing.zalo.zalosdk.auth.internal.j;
import com.zing.zalo.zalosdk.core.SettingsManager;
import com.zing.zalo.zalosdk.core.ZTaskExecutor;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import com.zing.zalo.zalosdk.core.type.EventType;
import com.zing.zalo.zalosdk.core.type.FromSourceType;
import com.zing.zalo.zalosdk.core.type.PlatformType;
import com.zing.zalo.zalosdk.oauth.model.ErrorResponse;
import com.zing.zalo.zalosdk.payment.direct.Utils;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class Authenticator {
    static boolean isGetZaloOAuth;
    private JSONObject appExtInfo;
    private boolean bIsZaloLoginSuccessful;
    private boolean bIsZaloOutOfDate;
    private String codeChallenge;
    private boolean isIgnoredBrowserResult;
    protected Context mContext;
    private LocalizedString mLocalizedString;
    private OauthStorage mStorage;
    public String nameActivtyCheckAuthen;
    public BroadcastReceiver receiver;
    private String state;
    private WeakReference<OAuthCompleteListener> wListener;
    private WeakReference<OAuthCompleteListener> wLoginFormListener;
    private boolean zaloPluginLogin;

    class a extends BroadcastReceiver {
        final /* synthetic */ Authenticator a;

        a(Authenticator r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if ("com.zing.zalo.action.ZALO_LOGIN_SUCCESSFUL_FOR_AUTHORIZATION_APP".equals(r4.getAction()) == false) goto L6;
            Authenticator.access$002(this.a, r4.getBooleanExtra("loginSuccessful", false));
            return;
        }
    }

    class b implements GetZaloLoginStatus {
        final /* synthetic */ Activity a;
        final /* synthetic */ Authenticator b;

        b(Authenticator r1, Activity r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.zing.zalo.zalosdk.oauth.GetZaloLoginStatus
        public void onGetZaloLoginStatusCompleted(int r2) {
            if (r2 != 1) goto L5;
            Authenticator.access$100(this.b, this.a);
            return;
        L5:
            Authenticator.access$200(this.b, this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ GetZaloLoginStatus a;
        final /* synthetic */ Authenticator b;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ c b;

            a(c r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.onGetZaloLoginStatusCompleted(this.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ c a;

            b(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.onGetZaloLoginStatusCompleted(-1);
            }
        }

        c(Authenticator r1, GetZaloLoginStatus r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j r0 = new j();
            Handler r1 = new Handler(Looper.getMainLooper());
            r1.post(new a(this, r0.a(this.b.mContext)));     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            Log.e(e);
            r1.post(new b(this));
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginVia.values().length];
            a = r0;
            r0[LoginVia.APP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[LoginVia.WEB.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[LoginVia.APP_OR_WEB.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private class e extends AuthenExtTask {
        private ValidateCallback c;
        private String d;

        protected e(Authenticator r2, Context r3, String r4, ValidateCallback r5) {
            super(r3, Authenticator.access$300(r2), null);
            this.d = r4;
            this.c = r5;
            if (r5 == null) goto L6;
            return;
        L6:
            throw new IllegalArgumentException("callback can't be null");
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        protected void customizeEventLog(Map<String, String> r1) {
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        protected void customizeParam(HttpClientRequest r3) {
            String r0 = this.d;
            if (r0 != null) goto L5;
            r0 = "";
        L5:
            r3.addParams("authorization_code", r0);
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask, android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(JSONObject r1) {
            onPostExecute2(r1);
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(JSONObject r5) {
            OauthResponse r0 = new OauthResponse();
            r0.setOauthCode(this.d);
            int r2 = r5.getInt("error");     // Catch: Exception -> L8
            if (r2 != 0) goto L6;
            JSONObject r6 = r5.getJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L8
            r0.setuId(r6.optLong("userId"));     // Catch: Exception -> L8
            r0.setZcert(r6.optInt("zcert"));     // Catch: Exception -> L8
            this.c.onValidateComplete(true, 0, r0);     // Catch: Exception -> L8
        L10:
            return;
        L6:
            this.c.onValidateComplete(false, r2, r0);     // Catch: Exception -> L8
        L8:
            this.c.onValidateComplete(false, -8000, r0);
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        protected String requestUrl() {
            return ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/mobile/validate_guest_session");
        }
    }

    private class f extends AuthenExtTask {
        private ValidateCallback c;
        private String d;

        protected f(Authenticator r2, Context r3, String r4, ValidateCallback r5) {
            super(r3, Authenticator.access$300(r2), null);
            this.d = r4;
            this.c = r5;
            if (r5 == null) goto L6;
            return;
        L6:
            throw new IllegalArgumentException("callback can't be null");
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        protected void customizeEventLog(Map<String, String> r1) {
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        protected void customizeParam(HttpClientRequest r3) {
            r3.addParams("refresh_token", this.d);
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask, android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(JSONObject r1) {
            onPostExecute2(r1);
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(JSONObject r5) {
            OauthResponse r0 = new OauthResponse();
            r0.setRefreshToken(this.d);
            int r2 = r5.getInt("error");     // Catch: Exception -> L8
            if (r2 != 0) goto L6;
            JSONObject r6 = r5.getJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L8
            r0.setuId(r6.optLong("userId"));     // Catch: Exception -> L8
            r0.setExpireTime(r6.optLong("expires_in"));     // Catch: Exception -> L8
            int r3 = r6.optInt("zcert");     // Catch: Exception -> L8
            r6.optInt("zprotect");     // Catch: Exception -> L8
            r0.setZcert(r3);     // Catch: Exception -> L8
            this.c.onValidateComplete(true, 0, r0);     // Catch: Exception -> L8
        L10:
            return;
        L6:
            this.c.onValidateComplete(false, r2, r0);     // Catch: Exception -> L8
        L8:
            this.c.onValidateComplete(false, -8000, r0);
        }

        @Override // com.zing.zalo.zalosdk.oauth.AuthenExtTask
        protected String requestUrl() {
            return ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/mobile/validate_refresh_token");
        }
    }

    static {
    }

    Authenticator(Context r3, OauthStorage r4, LocalizedString r5) {
        this.bIsZaloLoginSuccessful = false;
        this.bIsZaloOutOfDate = false;
        this.zaloPluginLogin = false;
        this.isIgnoredBrowserResult = false;
        this.nameActivtyCheckAuthen = "";
        this.receiver = new a(this);
        this.mContext = r3;
        this.mStorage = r4;
        this.mLocalizedString = r5;
        this.state = System.currentTimeMillis() + "";
    }

    static /* synthetic */ boolean access$002(Authenticator r0, boolean r1) {
        r0.bIsZaloLoginSuccessful = r1;
        return r1;
    }

    static /* synthetic */ void access$100(Authenticator r0, Activity r1) {
        r0.loginViaApp(r1);
    }

    static /* synthetic */ void access$200(Authenticator r0, Activity r1) {
        r0.loginViaWeb(r1);
    }

    static /* synthetic */ JSONObject access$300(Authenticator r0) {
        return r0.appExtInfo;
    }

    private boolean checkCookieManagerSupport() {
        CookieManager.getInstance();     // Catch: Exception -> L5
        return true;
    L5:
        return false;
    }

    private void loginViaApp(Activity r6) {
        r6.unregisterReceiver(this.receiver);     // Catch: Exception -> L5
    L7:
        r6.registerReceiver(this.receiver, new IntentFilter("com.zing.zalo.action.ZALO_LOGIN_SUCCESSFUL_FOR_AUTHORIZATION_APP"));     // Catch: Throwable -> L19
        this.state = System.currentTimeMillis() + "";     // Catch: Throwable -> L19
        Intent r1 = new Intent("com.zing.zalo.intent.action.THIRD_PARTY_APP_AUTHORIZATION");     // Catch: Throwable -> L19
        r1.putExtra("android.intent.extra.UID", AppInfo.getAppIdLong(this.mContext));     // Catch: Throwable -> L19 Throwable -> L19
        r1.putExtra(HiAnalyticsConstant.BI_KEY_APP_ID, AppInfo.getAppIdLong(this.mContext));     // Catch: Throwable -> L19 Throwable -> L19
        r1.putExtra("code_challenge", this.codeChallenge);     // Catch: Throwable -> L19 Throwable -> L19
        r1.putExtra("state", this.state);     // Catch: Throwable -> L19 Throwable -> L19
        r1.putExtra("ext_info", ZaloSDK.Instance.getBaseAppInfo().prepareExtraInfo(FromSourceType.ZALO_APP.getCode()).toString());     // Catch: Throwable -> L19 Throwable -> L19
        r6.startActivityForResult(r1, 64725);     // Catch: Throwable -> L19 Throwable -> L19
        return;
    L19:
        this.bIsZaloOutOfDate = true;
        getOAuthCompleteListener().onZaloOutOfDate(r6);
        return;
    L5:
        e = move-exception;
        Log.v(e.toString());     // Catch: Throwable -> L19
        goto L7
    }

    private void loginViaAppOrWebIfNotLogin(Activity r2) {
        getZaloLoginStatus(new b(this, r2));
    }

    private void loginViaBrowser(Activity r5) throws JSONException, UnsupportedEncodingException {
        this.state = System.currentTimeMillis() + "";
        Intent r1 = new Intent("android.intent.action.VIEW");
        r1.setData(Uri.parse(ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/permission?app_id=") + ZaloSDK.Instance.getAppID() + "&sign_key=" + URLEncoder.encode(AppInfo.getApplicationHashKey(r5), "UTF-8") + "&pkg_name=" + URLEncoder.encode(AppInfo.getPackageName(r5), "UTF-8") + "&os=" + PlatformType.ANDROID.getCode() + "&state=" + this.state + "&lang=" + Utils.getLanguage(r5) + "&ref=zsdk&ext_info=" + Utils.getExtInfo(this.appExtInfo) + "&code_challenge=" + this.codeChallenge));
        r5.startActivityForResult(r1, 64728);
    }

    private void loginViaWeb(Activity r10) {
        boolean r0 = Utilities.a(r10);
        String r2 = "";
        if (Utilities.b(r10) == true) goto L23;
        int r4 = -8001;
    L13:
        if (r4 != 0) goto L15;
        return;
    L15:
        if (TextUtils.isEmpty(r2) == false) goto L17;
        String r5 = ZaloOAuthResultCode.findErrorMessageByID(r10, r4);
    L18:
        if (r0 == false) goto L20;
        String r11 = "browser";
    L21:
        ErrorResponse r12 = new ErrorResponse(r4, r5, "", "", r11);
        getOAuthCompleteListener().onAuthenError(r12);
        return;
    L20:
        r11 = "web_view";
        goto L21
    L17:
        r5 = r2;
        goto L18
    L23:
        if (r0 == false) goto L7;
        loginViaBrowser(r10);     // Catch: Throwable -> L9 UnsupportedEncodingException -> L11
    L8:
        r4 = 0;
        goto L13
    L7:
        loginViaWebView(r10);     // Catch: Throwable -> L9 UnsupportedEncodingException -> L11
    L9:
        e = move-exception;
        r2 = e.getMessage();
        r4 = -7010;
        goto L13
    }

    private void loginViaWebView(Activity r5) throws UnsupportedEncodingException, JSONException {
        if (checkCookieManagerSupport() == true) goto L6;
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(-7010, "Webview does not support login!"));
        return;
    L6:
        this.state = System.currentTimeMillis() + "";
        r5.startActivityForResult(WebLoginActivity.a(r5, false, this.codeChallenge, Utils.getExtInfo(this.appExtInfo), this.state), 64725);
    }

    private void sendOAuthRequest(Activity r3, LoginVia r4) {
        boolean r0 = AppInfo.isPackageExists(r3, "com.zing.zalo");
        int r5 = d.a[r4.ordinal()];
        if (r5 != 1) goto L5;
        if (r0 == false) goto L16;
    L15:
        loginViaApp(r3);
        return;
    L16:
        getOAuthCompleteListener().onZaloNotInstalled(r3);
        return;
    L5:
        if (r5 != 2) goto L7;
    L13:
        loginViaWeb(r3);
        return;
    L7:
        if (r5 != 3) goto L21;
        if (r0 == false) goto L13;
        if (SettingsManager.getInstance().isUseWebViewUnLoginZalo(this.mContext) == false) goto L15;
        loginViaAppOrWebIfNotLogin(r3);
        return;
    }

    private void submitEventLoginFail(String r4) {
        HashMap r0 = new HashMap();
        r0.put("result", "0");
        r0.put("type", r4);
        com.zing.zalo.zalosdk.core.helper.Utils.addEventZingAnalytics(EventType.AUTHEN, r0);
    }

    private void submitEventLoginSuccess(String r4) {
        HashMap r0 = new HashMap();
        r0.put("result", "1");
        r0.put("type", r4);
        com.zing.zalo.zalosdk.core.helper.Utils.addEventZingAnalytics(EventType.AUTHEN, r0);
    }

    private boolean validateState(boolean r1, String r2) {
        if (r1 == false) goto L11;
        String r3 = this.state;
        if (r3 != null) goto L6;
    L8:
        return false;
    L6:
        if (r3.equals(r2) == false) goto L8;
        return true;
    L11:
        return "".equals(r2);
    }

    void authenticate(Activity r8, LoginVia r9, String r10, boolean r11, OAuthCompleteListener r12) {
        authenticate(r8, r9, r10, r11, null, r12);
    }

    void authenticate(Activity r2, LoginVia r3, String r4, boolean r5, JSONObject r6, OAuthCompleteListener r7) {
        if (r7 == null) goto L6;
        this.nameActivtyCheckAuthen = r2.getClass().getSimpleName();
        setOAuthCompleteListener(r7);
        this.zaloPluginLogin = r5;
        this.codeChallenge = r4;
        this.appExtInfo = r6;
        sendOAuthRequest(r2, r3);
        return;
    L6:
        throw new IllegalArgumentException("OAuthCompleteListener must be set.");
    }

    protected OAuthCompleteListener getLoginFormOAuthCompleteListener() {
        WeakReference<OAuthCompleteListener> r0 = this.wLoginFormListener;
        if (r0 == null) goto L9;
        if (r0.get() == null) goto L9;
        return this.wLoginFormListener.get();
    L9:
        return new OAuthCompleteListener();
    }

    public OAuthCompleteListener getOAuthCompleteListener() {
        WeakReference<OAuthCompleteListener> r0 = this.wListener;
        if (r0 == null) goto L9;
        if (r0.get() == null) goto L9;
        return this.wListener.get();
    L9:
        return new OAuthCompleteListener();
    }

    public OauthStorage getStorage() {
        return this.mStorage;
    }

    void getZaloLoginStatus(GetZaloLoginStatus r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ZTaskExecutor.queueRunnable(new c(this, r2));
    }

    boolean isAuthenticate(String r4, ValidateCallback r5) {
        if (r4 != null) goto L5;
    L11:
        if (r5 == null) goto L13;
        r5.onValidateComplete(false, -5011, new OauthResponse().setRefreshToken(r4));
    L13:
        return false;
    L5:
        if (r4.length() == 0) goto L11;
        if (r5 == null) goto L14;
        new f(this, this.mContext, r4, r5).execute(new Void[0]);
        return true;
    L14:
        return true;
    }

    boolean isGuestSessionValid(String r4, ValidateCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        if (r5 == null) goto L6;
        r5.onValidateComplete(false, -5003, new OauthResponse().setOauthCode(r4));
    L6:
        return false;
    L7:
        if (r5 == null) goto L11;
        new e(this, this.mContext, r4, r5).execute(new Void[0]);
        return true;
    L11:
        return true;
    }

    protected boolean onActivityResult(Activity r3, int r4, int r5, Intent r6) {
        if (r4 != 64725) goto L7;
        receiveOAuthDataV4(r3, r6);
        return true;
    L7:
        if (r4 != 64728) goto L16;
        if (r6 == null) goto L11;
        this.isIgnoredBrowserResult = true;
        receiveOAuthDataV4(r3, r6);
    L15:
        return true;
    L11:
        if (this.isIgnoredBrowserResult == false) goto L14;
        this.isIgnoredBrowserResult = false;
        return true;
    L14:
        receiveOAuthDataV4(r3, null);
        goto L15
    L16:
        return false;
    }

    void receiveOAuthDataV4(Activity r24, Intent r25) {
        boolean r3 = false;
        isGetZaloOAuth = false;
        r24.unregisterReceiver(this.receiver);     // Catch: Exception -> L91
    L10:
        if (this.bIsZaloOutOfDate == false) goto L14;
        submitEventLoginFail("1");
        return;
    L14:
        if (r25 != null) goto L17;
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(-7008, ZaloOAuthResultCode.findErrorMessageByID(this.mContext, -7008), "", "", "web_login"));
        submitEventLoginFail("1");
        return;
    L17:
        int r6 = r25.getIntExtra("error", 0);
        if (r6 != 203) goto L21;
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(-7007, "Không thể đăng nhập Zalo."));
        submitEventLoginFail("2");
        return;
    L21:
        if (r6 != 0) goto L64;
        long r13 = r25.getLongExtra("uid", 0);
        String r2 = r25.getStringExtra("code");
        boolean r4 = r25.getBooleanExtra("isRegister", false);
        String r7 = r25.getStringExtra(RemoteMessageConst.DATA);
        boolean r8 = r25.getBooleanExtra("isWebview", false);
        JSONObject r0 = new JSONObject(r7).getJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L39
        JSONObject r15 = r0.optJSONObject("ext_info");     // Catch: Exception -> L39
        if (r15 == null) goto L26;
        r3 = true;
    L26:
        String r16 = "2";
        String r17 = "1";
        String r5 = "viewer";
        if (r3 == false) goto L31;
        r5 = r15.optString("viewer");     // Catch: Exception -> L37
        String r1 = r0.optString("state", "");     // Catch: Exception -> L35
    L96:
    L44:
        if (validateState(r3, r1) == true) goto L52;
        Log.e("State invalid");
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(-5018, "Không thể đăng nhập Zalo."));
        if (r8 == false) goto L48;
        String r9 = r16;
    L49:
        submitEventLoginFail(r9);
        return;
    L48:
        r9 = r17;
        goto L49
    L52:
        if (this.zaloPluginLogin == true) goto L58;
        this.mStorage.setViewer(r5);
        this.mStorage.setLoginChannel(LoginChannel.ZALO.toString());
        JSONObject r10 = new JSONObject(r25.getStringExtra(RemoteMessageConst.DATA)).getJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L56
        String r11 = r10.optString("display_name", "");     // Catch: Exception -> L56
        this.mStorage.setIsProtected(r10.optInt("zprotect"));     // Catch: Exception -> L56
        this.mStorage.setZaloDisplayName(r11);     // Catch: Exception -> L56
    L56:
        e = move-exception;
        e.printStackTrace();
    L58:
        OauthResponse r12 = new OauthResponse(r13, r2, LoginChannel.ZALO);
        r12.raw = r7;
        r12.setRegister(r4);
        getOAuthCompleteListener().onGetOAuthComplete(r12);
        if (r8 == false) goto L61;
        String r14 = r16;
    L62:
        submitEventLoginSuccess(r14);
        return;
    L61:
        r14 = r17;
        goto L62
    L31:
        r5 = r0.optString("viewer");     // Catch: Exception -> L37
        r1 = r0.optString("state", null);     // Catch: Exception -> L35
    L37:
        e = e;
    L41:
        r5 = "";
    L42:
        e.printStackTrace();
        r1 = "";
    L35:
        e = e;
    L39:
        e = e;
        r17 = "1";
        r16 = "2";
        goto L41
    L64:
        if (r6 != 4) goto L70;
        if (this.bIsZaloLoginSuccessful == false) goto L68;
        authenticate(r24, LoginVia.APP, this.codeChallenge, this.zaloPluginLogin, getOAuthCompleteListener());
        return;
    L68:
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(-7008, ""));
        submitEventLoginFail("1");
        return;
    L70:
        if (r6 != 3) goto L72;
    L89:
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(ZaloOAuthResultCode.findById(r6), ZaloOAuthResultCode.findErrorMessageByID(this.mContext, r6), "", "", "app"));
        return;
    L72:
        if (r6 == 2) goto L89;
        int r18 = ZaloOAuthResultCode.findById(r6);
        String r19 = ZaloOAuthResultCode.findErrorMessageByID(this.mContext, r18);
        String r20 = r25.getStringExtra(RemoteMessageConst.DATA);     // Catch: Exception -> L82
        if (TextUtils.isEmpty(r20) == true) goto L84;
        JSONObject r21 = new JSONObject(new JSONObject(r20).optString(RemoteMessageConst.DATA));     // Catch: Exception -> L82
        String r22 = r21.optString("errorMsg");     // Catch: Exception -> L82
        if (TextUtils.isEmpty(r22) == true) goto L80;
        r19 = r19 + " " + r22;     // Catch: Exception -> L82
    L80:
        String r110 = r19;
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(r18, r110, r21.optString("error_reason"), r21.optString("error_description"), r21.optString("from_source")));     // Catch: Exception -> L82
    L84:
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(r18, r19));
        if (r25.getBooleanExtra("isWebview", false) == false) goto L87;
        String r23 = "2";
    L88:
        submitEventLoginFail(r23);
        return;
    L87:
        r23 = "1";
    L82:
        e = move-exception;
        r19 = r19 + " " + e.toString();
        Log.v(r19);
        goto L84
    }

    void registerZalo(Activity r7, OAuthCompleteListener r8) {
        if (r8 == null) goto L10;
        this.nameActivtyCheckAuthen = r7.getClass().getSimpleName();
        setOAuthCompleteListener(r8);
        this.state = System.currentTimeMillis() + "";     // Catch: Exception -> L6
        r7.startActivityForResult(WebLoginActivity.a(r7, true, this.codeChallenge, Utils.getExtInfo(this.appExtInfo), this.state), 64725);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        getOAuthCompleteListener().onAuthenError(new ErrorResponse(-8000, e.getMessage(), "", "", ""));
        return;
    L10:
        throw new IllegalArgumentException("OAuthCompleteListener must be set.");
    }

    public void resetListener() {
        this.wListener = null;
    }

    protected void setLoginFormOAuthCompleteListener(OAuthCompleteListener r2) {
        this.wLoginFormListener = new WeakReference(r2);
    }

    public void setOAuthCompleteListener(OAuthCompleteListener r2) {
        this.wListener = new WeakReference(r2);
    }

    protected void unauthenticate() {
        this.mStorage.setLoginChannel("");     // Catch: Exception -> L5
        this.mStorage.setZaloDisplayName("");     // Catch: Exception -> L5
        this.mStorage.setSocialId("");     // Catch: Exception -> L5
        return;
    }
}
