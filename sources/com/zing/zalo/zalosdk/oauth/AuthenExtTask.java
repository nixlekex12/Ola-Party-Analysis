package com.zing.zalo.zalosdk.oauth;

import android.content.Context;
import android.os.AsyncTask;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zing.zalo.zalosdk.ZaloOAuthResultCode;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.type.EventType;
import com.zing.zalo.zalosdk.oauth.model.ErrorResponse;
import com.zing.zalo.zalosdk.payment.direct.Utils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AuthenExtTask extends AsyncTask<Void, Void, JSONObject> {
    private JSONObject a;
    private EventType b;
    protected Context context;

    protected AuthenExtTask(Context r1, JSONObject r2, EventType r3) {
        this.context = r1.getApplicationContext();
        this.a = r2;
        this.b = r3;
    }

    protected abstract void customizeEventLog(Map<String, String> r1);

    protected abstract void customizeParam(HttpClientRequest r1);

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ JSONObject doInBackground(Void[] r1) {
        return doInBackground2(r1);
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected JSONObject doInBackground2(Void... r4) {
        HttpClientRequest r5 = genRequest();
        customizeParam(r5);
        Log.i("debuglog", "link: " + requestUrl());
        Log.i("debuglog", getClass().getSimpleName() + ": " + r5.getJSONString());     // Catch: JSONException -> L5
    L8:
        return r5.getJSON();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    protected HttpClientRequest genRequest() {
        HttpClientRequest r0 = new HttpClientRequest(requestType(), requestUrl());
        r0.addParams(HiAnalyticsConstant.BI_KEY_APP_ID, String.valueOf(ZaloSDKApplication.appID));
        r0.addParams("sign_key", AppInfo.getApplicationHashKey(this.context));
        r0.addParams("pkg_name", AppInfo.getPackageName(this.context));
        r0.addParams("ext_info", Utils.getExtInfo(this.a, false));     // Catch: Throwable -> L5 UnsupportedEncodingException -> L7
    L9:
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(JSONObject r1) {
        onPostExecute2(r1);
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    protected void onPostExecute2(JSONObject r6) {
        Log.i("debuglog", getClass().getSimpleName() + "--onPostResult-----: " + r6);
        ZaloSDK.Instance.getAuthenticator().getOAuthCompleteListener().onFinishLoading();     // Catch: Exception -> L15
    L4:
        int r0 = 1;
        int r2 = r6.getInt("error");     // Catch: Exception -> L10
        String r7 = r6.getString("errorMsg") + " " + getClass().getSimpleName();     // Catch: Exception -> L10
        if (r2 != 0) goto L8;
        ZaloSDK.Instance.getAuthenticator().getLoginFormOAuthCompleteListener().onRequestAccountProtect(r2, r7);     // Catch: Exception -> L10
    L13:
        submitEventLog(r0);
        return;
    L8:
        ZaloSDK.Instance.getAuthenticator().getLoginFormOAuthCompleteListener().onAuthenError(new ErrorResponse(r2, r7));     // Catch: Exception -> L10
    L12:
        r0 = 0;
    L10:
        e = move-exception;
        e.printStackTrace();
        ZaloSDK.Instance.getAuthenticator().getLoginFormOAuthCompleteListener().onAuthenError(new ErrorResponse(-8000, ZaloOAuthResultCode.findErrorMessageByID(this.context, -8000)));
        goto L12
    }

    protected HttpClientRequest.Type requestType() {
        return HttpClientRequest.Type.POST;
    }

    protected abstract String requestUrl();

    protected void submitEventLog(int r4) {
        if (this.b == null) goto L11;
        HashMap r0 = new HashMap();     // Catch: Exception -> L8
        r0.put("result", r4 + "");     // Catch: Exception -> L8
        customizeEventLog(r0);     // Catch: Exception -> L8
        com.zing.zalo.zalosdk.core.helper.Utils.addEventZingAnalytics(this.b, r0);     // Catch: Exception -> L8
        return;
    L11:
        return;
    }
}
