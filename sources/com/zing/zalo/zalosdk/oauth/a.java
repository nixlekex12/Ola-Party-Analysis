package com.zing.zalo.zalosdk.oauth;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zing.zalo.zalosdk.core.helper.Utils;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import com.zing.zalo.zalosdk.core.type.EventType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
class a {

    /* JADX INFO: renamed from: com.zing.zalo.zalosdk.oauth.a$a, reason: collision with other inner class name */
    private class AsyncTaskC2738a extends AsyncTask<HttpClientRequest, Void, JSONObject> {
        WeakReference<ZaloOpenAPICallback> a;

        AsyncTaskC2738a(a r1, Context r2, WeakReference<ZaloOpenAPICallback> r3) {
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

    private class b extends AsyncTask<HttpClientRequest, Void, JSONObject> {
        WeakReference<ZaloOpenAPICallback> a;
        EventType b;

        b(a r1, Context r2, WeakReference<ZaloOpenAPICallback> r3, EventType r4) {
            this.a = r3;
            this.b = r4;
        }

        protected JSONObject a(HttpClientRequest... r2) {
            return r2[0].getJSON();
        }

        protected void a(JSONObject r4) {
            int r0 = 0;
            if (r4 == null) goto L24;
            int r1 = 1;
        L6:
            WeakReference<ZaloOpenAPICallback> r2 = this.a;     // Catch: Exception -> L12
            if (r2 != null) goto L9;
        L11:
            r0 = r1;
        L22:
            HashMap r5 = new HashMap();     // Catch: Exception -> L21
            r5.put("result", r0 + "");     // Catch: Exception -> L21
            Utils.addEventZingAnalytics(this.b, r5);     // Catch: Exception -> L21
            return;
        L26:
            return;
        L9:
            if (r2.get() == null) goto L11;
            this.a.get().onResult(r4);     // Catch: Exception -> L12
        L12:
            WeakReference<ZaloOpenAPICallback> r6 = this.a;
            if (r6 == null) goto L22;
            if (r6.get() == null) goto L22;
            this.a.get().onResult(new JSONObject());
            goto L22
        L24:
            r4 = new JSONObject("{\"error\":-8000}");     // Catch: Exception -> L12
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

    a(OauthStorage r1) {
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

    private void a(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r2);
    }

    void a(Context r6, String r7, int r8, int r9, ZaloOpenAPICallback r10, String[] r11) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me/invitable_friends"));
        r0.addParams("fields", a(r11));
        r0.addParams("offset", r8 + "");
        r0.addParams("limit", r9 + "");
        r0.addHeader("access_token", r7);
        new b(this, r6, new WeakReference(r10), EventType.GET_INVITABLE_FRIEND).execute(new HttpClientRequest[]{r0});
    }

    public void a(Context r6, String r7, ZaloOpenAPICallback r8) {
        a(r7, "refresh_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/access_token"));
        r0.addParams("refresh_token", r7);
        r0.addParams(HiAnalyticsConstant.BI_KEY_APP_ID, ZaloSDK.Instance.getAppID() + "");
        r0.addParams("grant_type", ZaloSDK.Instance.getGrantType(false));
        new AsyncTaskC2738a(this, r6, new WeakReference(r8)).execute(new HttpClientRequest[]{r0});
    }

    void a(Context r6, String r7, ZaloOpenAPICallback r8, String[] r9) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me"));
        r0.addParams("fields", a(r9));
        r0.addHeader("access_token", r7);
        new b(this, r6, new WeakReference(r8), EventType.GET_PROFILE).execute(new HttpClientRequest[]{r0});
    }

    public void a(Context r6, String r7, String r8, ZaloOpenAPICallback r9) {
        a(r7, "oauthCode must be set.");
        a(r8, "codeVerifier must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/access_token"));
        r0.addParams("code", r7);
        r0.addParams(HiAnalyticsConstant.BI_KEY_APP_ID, ZaloSDK.Instance.getAppID() + "");
        r0.addParams("grant_type", ZaloSDK.Instance.getGrantType(true));
        r0.addParams("code_verifier", r8);
        new AsyncTaskC2738a(this, r6, new WeakReference(r9)).execute(new HttpClientRequest[]{r0});
    }

    public void a(Context r6, String r7, String[] r8, String r9, ZaloOpenAPICallback r10) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/apprequests"));
        r0.addParams(RemoteMessageConst.TO, a(r8));
        r0.addParams(CrashHianalyticsData.MESSAGE, r9);
        r0.addHeader("access_token", r7);
        new b(this, r6, new WeakReference(r10), EventType.SEND_APP_REQUEST).execute(new HttpClientRequest[]{r0});
    }

    void b(Context r6, String r7, int r8, int r9, ZaloOpenAPICallback r10, String[] r11) {
        a(r7, "access_token must be set.");
        HttpClientRequest r0 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("graph_http_s", "/v2.0/me/friends"));
        r0.addParams("fields", a(r11));
        r0.addParams("offset", r8 + "");
        r0.addParams("limit", r9 + "");
        r0.addHeader("access_token", r7);
        new b(this, r6, new WeakReference(r10), EventType.GET_FRIEND).execute(new HttpClientRequest[]{r0});
    }
}
