package com.zing.zalo.zalosdk.oauth;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zing.zalo.zalosdk.core.helper.Utils;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import com.zing.zalo.zalosdk.core.type.EventType;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class OpenAPIService {
    private static OpenAPIService k;
    public boolean _autoBack;
    public String _shareTo;
    private boolean a;
    protected WeakReference<ZaloPluginCallback> b;
    protected WeakReference<Context> c;
    protected FeedData d;
    private String e;
    private BroadcastReceiver f;
    private boolean g;
    private WeakReference<ZaloPluginCallback> h;
    private ShareVia i;
    private boolean j;

    private class GetTokenTask extends AsyncTask<HttpClientRequest, Void, JSONObject> {
        WeakReference<ZaloOpenAPICallback> a;

        GetTokenTask(OpenAPIService r1, Context r2, WeakReference<ZaloOpenAPICallback> r3) {
            this.a = r3;
        }

        protected JSONObject a(HttpClientRequest... r2) {
            JSONObject r3 = r2[0].getJSON();
            if (r3 != null) goto L11;
            return new JSONObject("{\"error\":-7001}");
        L6:
            e = move-exception;
            e.printStackTrace();
            return null;
        L11:
            return r3;
        }

        protected void a(JSONObject r3) {
            if (r3 == null) goto L8;
            WeakReference<ZaloOpenAPICallback> r0 = this.a;     // Catch: Exception -> L14
            if (r0 != null) goto L6;
        L15:
            return;
        L6:
            if (r0.get() == null) goto L15;
            this.a.get().onResult(r3);     // Catch: Exception -> L14
            goto L15
        L8:
            WeakReference<ZaloOpenAPICallback> r4 = this.a;     // Catch: Exception -> L14
            if (r4 == null) goto L15;
            if (r4.get() == null) goto L15;
            this.a.get().onResult(new JSONObject("{\"error\":-8000}"));     // Catch: Exception -> L14
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ JSONObject doInBackground(HttpClientRequest[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(JSONObject r1) {
            a(r1);
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
        }
    }

    private class RequestAPITask extends AsyncTask<HttpClientRequest, Void, JSONObject> {
        ZaloOpenAPICallback a;
        EventType b;

        RequestAPITask(OpenAPIService r1, Context r2, ZaloOpenAPICallback r3, EventType r4) {
            this.a = r3;
            this.b = r4;
        }

        protected JSONObject a(HttpClientRequest... r2) {
            return r2[0].getJSON();
        }

        protected void a(JSONObject r4) {
            int r0 = 0;
            if (r4 == null) goto L16;
            int r1 = 1;
        L6:
            this.a.onResult(r4);     // Catch: Exception -> L8
            r0 = r1;
        L14:
            HashMap r5 = new HashMap();     // Catch: Exception -> L13
            r5.put("result", r0 + "");     // Catch: Exception -> L13
            Utils.addEventZingAnalytics(this.b, r5);     // Catch: Exception -> L13
            return;
        L18:
            return;
        L8:
            this.a.onResult(new JSONObject());
            goto L14
        L16:
            r4 = new JSONObject("{\"error\":-8000}");     // Catch: Exception -> L8
            r1 = 0;
            goto L6
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ JSONObject doInBackground(HttpClientRequest[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(JSONObject r1) {
            a(r1);
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
        }
    }

    public OpenAPIService() {
        this.a = true;
        this._shareTo = "";
        this._autoBack = false;
        this.e = "";
        this.g = false;
        this.i = ShareVia.AppThenWeb;
        this.j = false;
        ZaloSDK.Instance.getOauthStorage();
    }

    private Intent a(Context r3) {
        return new Intent(r3, OpenAPIActivity.class);
    }

    private Intent a(Context r4, FeedData r5, String r6, boolean r7) {
        Intent r8 = new Intent("android.intent.action.SEND");
        r8.setType("text/plain");
        r8.setComponent(new ComponentName("com.zing.zalo", "com.zing.zalo.ui.TempShareViaActivity"));
        r8.putExtra("android.intent.extra.SUBJECT", r5.getMsg());
        r8.putExtra("android.intent.extra.TEXT", r5.getLink());
        String r9 = String.valueOf(System.currentTimeMillis());
        this.e = r9;
        r8.putExtra("token", r9);
        if (TextUtils.isEmpty(r6) == false) goto L5;
    L13:
        if (r7 == false) goto L15;
        r8.putExtra("autoBack2S", true);
    L15:
        r8.putExtra("backToSource", true);
        return r8;
    L5:
        if (r6.equals("feed") == false) goto L9;
        String r10 = "postFeed";
    L7:
        r8.putExtra(r10, true);
        goto L13
    L9:
        if (r6.equals(CrashHianalyticsData.MESSAGE) == false) goto L13;
        if (this.j == false) goto L13;
        r10 = "hidePostFeed";
        goto L7
    }

    private Intent a(Context r3, String r4, boolean r5) {
        Intent r6 = a(r3);
        r6.addFlags(268435456);
        r6.putExtra("login_from_share_feed", true);
        r6.putExtra("share_to", r4);
        r6.putExtra("autoBack", r5);
        return r6;
    }

    static /* synthetic */ String a(OpenAPIService r0) {
        return r0.e;
    }

    private String a(String[] r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.length <= 0) goto L14;
        StringBuffer r0 = new StringBuffer();
        int r1 = 0;
    L7:
        if (r1 >= (r4.length - 1)) goto L9;
        r0.append(r4[r1]);
        r0.append(",");
        r1 = r1 + 1;
        goto L7
    L9:
        r0.append(r4[r4.length - 1]);
        return r0.toString();
    L14:
        return "";
    }

    private void a(final Context r10, final FeedData r11, final ZaloPluginCallback r12, final boolean r13) {
        AlertDialog.Builder r1 = new AlertDialog.Builder(r10);
        r1.setTitle("Chọn");
        r1.setItems(new CharSequence[]{"Gửi tin nhắn Zalo", "Đăng lên Zalo"}, new AnonymousClass1(this, r10, r11, r12, r13));
        r1.show();
    }

    static /* synthetic */ void a(OpenAPIService r0, Context r1) {
        r0.c(r1);
    }

    static /* synthetic */ void a(OpenAPIService r0, Context r1, FeedData r2, ZaloPluginCallback r3, String r4, boolean r5) {
        r0.c(r1, r2, r3, r4, r5);
    }

    private void a(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r2);
    }

    static /* synthetic */ boolean a(OpenAPIService r0, boolean r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ WeakReference b(OpenAPIService r0) {
        return r0.h;
    }

    private void b(Context r4) {
        if (Utilities.isZaloSupportCallBack(r4) == true) goto L5;
        WeakReference<ZaloPluginCallback> r5 = this.h;
        if (r5 == null) goto L15;
        ZaloPluginCallback r6 = r5.get();
        if (r6 == null) goto L16;
        r6.onResult(true, 0, null, null);
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if (this.g == true) goto L13;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("com.zing.zalo.shareFeedResultInfo");
        BroadcastReceiver r2 = new AnonymousClass3(this);
        this.f = r2;
        r4.registerReceiver(r2, r0);
        this.g = true;
        return;
    }

    private void b(Context r1, FeedData r2, ZaloPluginCallback r3, String r4, boolean r5) {
        a(r1, r2, r3, r4, r5);
    }

    private void c(Context r2) {
        BroadcastReceiver r0 = this.f;
        if (r0 == null) goto L6;
        r2.unregisterReceiver(r0);
        this.g = false;
        return;
    }

    private void c(Context r1, FeedData r2, ZaloPluginCallback r3, String r4, boolean r5) {
        this.d = r2;
        this.b = new WeakReference(r3);
        this.c = new WeakReference(r1);
        r1.startActivity(a(r1, r4, r5));
    }

    private void d(final Context r11, final FeedData r12, final ZaloPluginCallback r13, final String r14, final boolean r15) {
        StringBuffer r2 = new StringBuffer();     // Catch: Exception -> L23
        r2.append("msg=");     // Catch: Exception -> L23
        r2.append(URLEncoder.encode(r12.getMsg(), "UTF-8"));     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r2.append("link=");     // Catch: Exception -> L23
        r2.append(URLEncoder.encode(r12.getLink(), "UTF-8"));     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r2.append("app_name=");     // Catch: Exception -> L23
        r2.append(URLEncoder.encode(r12.getAppName(), "UTF-8"));     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r2.append("app_id=");     // Catch: Exception -> L23
        r2.append(String.valueOf(ZaloSDK.Instance.getAppID()));     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r14) == true) goto L6;
        r2.append("share_to=");     // Catch: Exception -> L23
        r2.append(r14);     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
    L6:
        int r5 = 0;
        String r3 = r11.getPackageManager().getPackageInfo(r11.getPackageName(), 0).versionName;     // Catch: Exception -> L23
        r2.append("app_version=");     // Catch: Exception -> L23
        r2.append(r3);     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r2.append("sdk_version=");     // Catch: Exception -> L23
        r2.append(String.valueOf(ZaloSDK.Instance.getVersion()));     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r2.append("device_id=");     // Catch: Exception -> L23
        r2.append(ZaloSDK.Instance.getDeviceId());     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        StringBuffer r4 = new StringBuffer();     // Catch: Exception -> L23
        r4.append("link_title=");     // Catch: Exception -> L23
        r4.append(URLEncoder.encode(r12.getLinkTitle(), "UTF-8"));     // Catch: Exception -> L23
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r4.append("link_desc=");     // Catch: Exception -> L23
        r4.append(URLEncoder.encode(r12.getLinkDesc(), "UTF-8"));     // Catch: Exception -> L23
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r4.append("link_source=");     // Catch: Exception -> L23
        r4.append(URLEncoder.encode(r12.getLinkSource(), "UTF-8"));     // Catch: Exception -> L23
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        if (r12.getLinkThumb() == null) goto L12;
        int r6 = r12.getLinkThumb().length;     // Catch: Exception -> L23
    L9:
        if (r5 >= r6) goto L12;
        r4.append("link_thumb=");     // Catch: Exception -> L23
        r4.append(URLEncoder.encode(r12.getLinkThumb()[r5], "UTF-8"));     // Catch: Exception -> L23
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
        r5 = r5 + 1;     // Catch: Exception -> L23
    L12:
        if (r12.getParams() == null) goto L17;
        Iterator<Map.Entry<String, String>> r7 = r12.getParams().entrySet().iterator();     // Catch: Exception -> L23
    L15:
        if (r7.hasNext() == false) goto L17;
        Map.Entry<String, String> r8 = r7.next();     // Catch: Exception -> L23
        String r9 = r8.getKey();     // Catch: Exception -> L23
        String r10 = r8.getValue();     // Catch: Exception -> L23
        r2.append(r9 + ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L23
        r2.append(URLEncoder.encode(r10, "UTF-8"));     // Catch: Exception -> L23
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
    L17:
        Bundle r0 = new Bundle();     // Catch: Exception -> L23
        r0.putString("querystring", r2.toString());     // Catch: Exception -> L23
        r0.putString("bodyrequest", r4.toString());     // Catch: Exception -> L23
        final WebDialog r1 = new WebDialog.FeedDialogBuilder(r11, r0).build();     // Catch: Exception -> L23
        r1.setFeedCallBackListener(new AnonymousClass2(this, r1, r11, r12, r13, r14, r15));     // Catch: Exception -> L23
        r1.show();     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        e.printStackTrace();
    }

    private void e(Context r2, FeedData r3, ZaloPluginCallback r4, String r5, boolean r6) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        a(r2, r3, r4, r6);
        return;
    L5:
        Intent r7 = a(r2, r3, r5, r6);
        boolean r8 = false;
        if (r7.resolveActivityInfo(r2.getPackageManager(), 0) == null) goto L8;
        r8 = true;
    L8:
        if (r8 == false) goto L10;
        b(r2);
        this.h = new WeakReference(r4);
        r2.startActivity(r7);
        return;
    L10:
        Utilities.invokeMarketApp(r2, "com.zing.zalo");
    }

    @Deprecated
    public static OpenAPIService getInstance() {
        if (k != null) goto L6;
        k = new OpenAPIService();
    L6:
        return k;
    }

    protected void a(Context r3, FeedData r4, ZaloPluginCallback r5, String r6, boolean r7) {
        this.d = r4;
        this._shareTo = r6;
        this._autoBack = r7;
        if (this.a == false) goto L7;
        e(r3, r4, r5, r6, r7);
        return;
    L7:
        if (this.i == ShareVia.AppThenWeb) goto L9;
    L11:
        d(r3, r4, r5, r6, r7);
        return;
    L9:
        if (Utilities.isZaloInstalled(r3) == false) goto L11;
        e(r3, r4, r5, r6, r7);
    }

    public void broadcastViaOfficalAccount(Context r6, String r7, String r8, String r9, ZaloOpenAPICallback r10) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/oa/message"));
        r0.addParams("templateid", r8);
        r0.addParams("templatedata", r9);
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r10, EventType.SEND_OA_MSG).execute(new HttpClientRequest[]{r0});
    }

    public void getAccessTokenByOAuthCode(Context r6, String r7, String r8, ZaloOpenAPICallback r9) {
        a(r7, "oauthCode must be set.");
        a(r8, "codeVerifier must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/access_token"));
        r0.addParams("code", r7);
        r0.addParams(HiAnalyticsConstant.BI_KEY_APP_ID, ZaloSDK.Instance.getAppID() + "");
        r0.addParams("grant_type", ZaloSDK.Instance.getGrantType(true));
        r0.addParams("code_verifier", r8);
        new GetTokenTask(this, r6, new WeakReference(r9)).execute(new HttpClientRequest[]{r0});
    }

    public void getAccessTokenByRefreshToken(Context r6, String r7, ZaloOpenAPICallback r8) {
        a(r7, "refresh_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/access_token"));
        r0.addParams("refresh_token", r7);
        r0.addParams(HiAnalyticsConstant.BI_KEY_APP_ID, ZaloSDK.Instance.getAppID() + "");
        r0.addParams("grant_type", ZaloSDK.Instance.getGrantType(false));
        new GetTokenTask(this, r6, new WeakReference(r8)).execute(new HttpClientRequest[]{r0});
    }

    public void getFriendListInvitable(Context r6, String r7, int r8, int r9, ZaloOpenAPICallback r10, String[] r11) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me/invitable_friends"));
        r0.addParams("fields", a(r11));
        r0.addParams("offset", r8 + "");
        r0.addParams("limit", r9 + "");
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r10, EventType.GET_INVITABLE_FRIEND).execute(new HttpClientRequest[]{r0});
    }

    public void getFriendListUsedApp(Context r6, String r7, int r8, int r9, ZaloOpenAPICallback r10, String[] r11) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me/friends"));
        r0.addParams("fields", a(r11));
        r0.addParams("offset", r8 + "");
        r0.addParams("limit", r9 + "");
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r10, EventType.GET_FRIEND).execute(new HttpClientRequest[]{r0});
    }

    public void getProfile(Context r6, String r7, ZaloOpenAPICallback r8, String[] r9) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me"));
        r0.addParams("fields", a(r9));
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r8, EventType.GET_PROFILE).execute(new HttpClientRequest[]{r0});
    }

    public ShareVia getShareZaloUsing() {
        return this.i;
    }

    public void inviteFriendUseApp(Context r6, String r7, String[] r8, String r9, ZaloOpenAPICallback r10) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/apprequests"));
        r0.addParams(RemoteMessageConst.TO, a(r8));
        r0.addParams(CrashHianalyticsData.MESSAGE, r9);
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r10, EventType.SEND_APP_REQUEST).execute(new HttpClientRequest[]{r0});
    }

    public void postToWall(Context r6, String r7, String r8, String r9, ZaloOpenAPICallback r10) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me/feed"));
        r0.addParams("link", r8);
        r0.addParams(CrashHianalyticsData.MESSAGE, r9);
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r10, EventType.POST_FEED).execute(new HttpClientRequest[]{r0});
    }

    public void sendMsgToFriend(Context r6, String r7, String r8, String r9, String r10, ZaloOpenAPICallback r11) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me/message"));
        r0.addParams(RemoteMessageConst.TO, r8);
        r0.addParams(CrashHianalyticsData.MESSAGE, r9);
        r0.addParams("link", r10);
        r0.addHeader("access_token", r7);
        new RequestAPITask(this, r6, r11, EventType.SEND_MSG).execute(new HttpClientRequest[]{r0});
    }

    public void setShareZaloChatOnly(boolean r1) {
        this.j = r1;
    }

    public void setShareZaloUsing(ShareVia r1) {
        this.i = r1;
    }

    public void share(Context r7, FeedData r8, ZaloPluginCallback r9) {
        b(r7, r8, r9, null, false);
    }

    public void share(Context r7, FeedData r8, ZaloPluginCallback r9, boolean r10) {
        b(r7, r8, r9, null, r10);
    }

    public void shareFeed(Context r7, FeedData r8, ZaloPluginCallback r9) {
        b(r7, r8, r9, "feed", false);
    }

    public void shareFeed(Context r7, FeedData r8, ZaloPluginCallback r9, boolean r10) {
        b(r7, r8, r9, "feed", r10);
    }

    public void shareMessage(Context r7, FeedData r8, ZaloPluginCallback r9) {
        b(r7, r8, r9, CrashHianalyticsData.MESSAGE, false);
    }

    public void shareMessage(Context r7, FeedData r8, ZaloPluginCallback r9, boolean r10) {
        b(r7, r8, r9, CrashHianalyticsData.MESSAGE, r10);
    }
}
