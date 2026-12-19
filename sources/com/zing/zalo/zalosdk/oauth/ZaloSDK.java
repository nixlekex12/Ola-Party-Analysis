package com.zing.zalo.zalosdk.oauth;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.zing.zalo.devicetrackingsdk.DeviceTracking;
import com.zing.zalo.zalosdk.core.exception.InitializedException;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.type.LangType;
import com.zing.zalo.zalosdk.payment.direct.Utils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloSDK {
    public static ZaloSDK Instance;
    private boolean a;
    private Authenticator b;
    private LocalizedString c;
    private OauthStorage d;
    private a e;

    static {
        Instance = new ZaloSDK();
    }

    ZaloSDK() {
        this.a = false;
        this.c = new LocalizedString();
    }

    protected void authenticateZaloPlugin(Activity r7, String r8, OAuthCompleteListener r9) {
        checkInitialize();
        this.b.authenticate(r7, LoginVia.APP_OR_WEB, r8, true, r9);
    }

    public void authenticateZaloWithAuthenType(Activity r7, LoginVia r8, String r9, OAuthCompleteListener r10) {
        authenticateZaloWithAuthenType(r7, r8, r9, null, r10);
    }

    public void authenticateZaloWithAuthenType(Activity r8, LoginVia r9, String r10, JSONObject r11, OAuthCompleteListener r12) {
        checkInitialize();
        this.b.authenticate(r8, r9, r10, false, r11, r12);
    }

    public void checkInitialize() {
        if (this.a == false) goto L6;
        return;
    L6:
        throw new InitializedException("Missing call declare com.zing.zalo.zalosdk.oauth.ZaloSDKApplication in Application or call wrap init");
    }

    public void clearGuestSession() {
        checkInitialize();
        if (this.d.getLatestLoginChannel().equals(LoginChannel.GUEST.toString()) == false) goto L6;
        this.d.clearGuestSession();
        return;
    }

    public void getAccessTokenByOAuthCode(Context r2, String r3, String r4, ZaloOpenAPICallback r5) {
        checkInitialize();
        this.e.a(r2, r3, r4, r5);
    }

    public void getAccessTokenByRefreshToken(Context r2, String r3, ZaloOpenAPICallback r4) {
        checkInitialize();
        this.e.a(r2, r3, r4);
    }

    public long getAppID() {
        return Long.parseLong(ZaloSDKApplication.appID);
    L4:
        return 0;
    }

    public Authenticator getAuthenticator() {
        return this.b;
    }

    public DeviceTracking getBaseAppInfo() {
        return DeviceTracking.getInstance();
    }

    public String getDeviceId() {
        return DeviceTracking.getInstance().getDeviceId();
    }

    public void getDeviceId(DeviceTracking.GetInfoListener r2) {
        DeviceTracking.getInstance().getDeviceId(r2);
    }

    public void getFriendListInvitable(Context r8, String r9, int r10, int r11, ZaloOpenAPICallback r12, String[] r13) {
        checkInitialize();
        this.e.a(r8, r9, r10, r11, r12, r13);
    }

    public void getFriendListUsedApp(Context r8, String r9, int r10, int r11, ZaloOpenAPICallback r12, String[] r13) {
        checkInitialize();
        this.e.b(r8, r9, r10, r11, r12, r13);
    }

    public String getGrantType(boolean r2) {
        boolean r0 = latestLoginChannelIsGuest();
        if (r2 == false) goto L7;
        if (r0 == false) goto L6;
        return "guest_oauth_code";
    L6:
        return "authorization_code";
    L7:
        if (r0 == false) goto L9;
        return "guest_refresh_token";
    L9:
        return "refresh_token";
    }

    public String getGuestDeviceId() {
        checkInitialize();
        return this.d.getGuestDeviceId();
    }

    public String getGuestSession() {
        checkInitialize();
        if (this.d.getLatestLoginChannel().equals(LoginChannel.GUEST.toString()) == true) goto L7;
        return "";
    L7:
        return this.d.getOAuthCode();
    }

    public String getLatestLoginChannel() {
        return this.d.getLatestLoginChannel();
    }

    public LocalizedString getLocalizedString() {
        return this.c;
    }

    public OauthStorage getOauthStorage() {
        return this.d;
    }

    public String getPrivateKey() {
        return DeviceTracking.getInstance().getPrivateKey();
    }

    public void getProfile(Context r2, String r3, ZaloOpenAPICallback r4, String[] r5) {
        checkInitialize();
        this.e.a(r2, r3, r4, r5);
    }

    public String getSDKId() {
        return DeviceTracking.getInstance().getSDKId();
    }

    public String getSocialId() {
        checkInitialize();
        return this.d.getSocialId();
    }

    public String getVersion() {
        return com.zing.zalo.zalosdk.core.BuildConfig.VERSION_NAME;
    }

    public String getZaloDisplayname() {
        checkInitialize();
        return this.d.getZaloDisplayName();
    }

    public void getZaloLoginStatus(GetZaloLoginStatus r2) {
        checkInitialize();
        this.b.getZaloLoginStatus(r2);
    }

    protected synchronized void initialize(Application r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.a == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Context r5 = r4.getApplicationContext();     // Catch: Throwable -> L10
        this.d = new OauthStorage(r5);     // Catch: Throwable -> L10
        this.b = new Authenticator(r5, this.d, this.c);     // Catch: Throwable -> L10
        this.a = true;     // Catch: Throwable -> L10
        this.e = new a(this.d);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public void inviteFriendUseApp(Context r7, String r8, String[] r9, String r10, ZaloOpenAPICallback r11) {
        checkInitialize();
        this.e.a(r7, r8, r9, r10, r11);
    }

    public boolean isAuthenticate(String r2, ValidateCallback r3) {
        checkInitialize();
        return this.b.isAuthenticate(r2, r3);
    }

    public boolean isGuestSessionValid(String r2, ValidateCallback r3) {
        checkInitialize();
        return this.b.isGuestSessionValid(r2, r3);
    }

    public boolean latestLoginChannelIsGuest() {
        String r0 = this.d.getLatestLoginChannel();
        return LoginChannel.GUEST.toString().equals(r0);
    }

    public final boolean onActivityResult(Activity r2, int r3, int r4, Intent r5) {
        return this.b.onActivityResult(r2, r3, r4, r5);
    }

    public void registerZalo(Activity r2, OAuthCompleteListener r3) {
        checkInitialize();
        this.b.registerZalo(r2, r3);
    }

    public void setApplicationID(long r1) {
        ZaloSDKApplication.appID = String.valueOf(r1);
    }

    public void setLanguageSDK(Context r1, LangType r2) {
        Utils.setLanguage(r1, r2);
    }

    public void setLocalizedString(LocalizedString r1) {
        this.c = r1;
    }

    public void setLogLevel(int r1) {
        Log.setLogLevel(r1);
    }

    public void setOauthCompletedListener(OAuthCompleteListener r2) {
        checkInitialize();
        this.b.setOAuthCompleteListener(r2);
    }

    public void unauthenticate() {
        checkInitialize();
        this.b.unauthenticate();
    }
}
