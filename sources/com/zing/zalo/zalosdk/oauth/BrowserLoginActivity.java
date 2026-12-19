package com.zing.zalo.zalosdk.oauth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.log.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class BrowserLoginActivity extends Activity {
    public BrowserLoginActivity() {
    }

    private boolean a() {
        Uri r8 = getIntent().getData();
        if (r8 == null) goto L80;
        if (r8.getQuery() == null) goto L80;
        String r10 = r8.getScheme();
        if (r10 == null) goto L78;
        if (r10.startsWith("zalo-" + AppInfo.getAppId(this)) == false) goto L78;
        Intent r11 = new Intent();
        JSONObject r12 = new JSONObject();
        JSONObject r13 = new JSONObject();
        String r14 = r8.getQueryParameter("error");
        String r9 = r8.getQueryParameter("code");
        int r1 = Integer.parseInt(r14);     // Catch: Exception -> L15
    L17:
        if (r14 == null) goto L38;
        if (r1 == 0) goto L38;
        r11.putExtra("error", r1);
        String r2 = r8.getQueryParameter("errorMsg");     // Catch: JSONException -> L35
        String r15 = r8.getQueryParameter("error_description");     // Catch: JSONException -> L35
        String r16 = r8.getQueryParameter("error_reason");     // Catch: JSONException -> L35
        if (r2 != null) goto L25;
        r2 = "";
    L25:
        r13.put("errorMsg", r2);     // Catch: JSONException -> L35
        if (r15 != null) goto L29;
        r15 = "";
    L29:
        r13.put("error_description", r15);     // Catch: JSONException -> L35
        if (r16 != null) goto L33;
        r16 = "";
    L33:
        r13.put("error_reason", r16);     // Catch: JSONException -> L35
        r13.put("from_source", "browser");     // Catch: JSONException -> L35
        r12.put(RemoteMessageConst.DATA, r13);     // Catch: JSONException -> L35
    L37:
        r11.putExtra(RemoteMessageConst.DATA, r12.toString());
    L74:
        boolean r3 = true;
    L75:
        ZaloSDK.Instance.onActivityResult(this, 64728, 0, r11);
        return r3;
    L35:
        e = move-exception;
        Log.e("handleBrowserCallback", e);
    L38:
        if (r9 == null) goto L74;
        String r0 = r8.getQueryParameter("ext_info");
        String r7 = r8.getQueryParameter("uid");
        String r17 = r8.getQueryParameter("state");
        String r23 = null;
        if (TextUtils.isEmpty(r0) == false) goto L83;
        String r4 = null;
        JSONObject r5 = null;
    L52:
        r11.putExtra("code", r9);
        if (TextUtils.isEmpty(r7) == true) goto L91;
        r11.putExtra("uid", Long.parseLong(r7));
    L91:
    L70:
        e = e;
        String r6 = r5;
    L72:
        Log.e("handleBrowserCallback", e);
    L73:
        r11.putExtra(r6, r12.toString());
        r3 = true;
        r11.putExtra("isWebview", true);
        goto L75
    L57:
        if (TextUtils.isEmpty(r4) == true) goto L60;
        r13.put("viewer", r4);     // Catch: JSONException -> L70
    L60:
        if (TextUtils.isEmpty(r17) == true) goto L62;
        r13.put("state", r17);     // Catch: JSONException -> L70
    L62:
        r13.put("display_name", r8.getQueryParameter("display_name"));     // Catch: JSONException -> L70
        r13.put("scope", r8.getQueryParameter("scope"));     // Catch: JSONException -> L70
        r13.put("socialId", r8.getQueryParameter("socialId"));     // Catch: JSONException -> L70
        r13.put("dob", r8.getQueryParameter("dob"));     // Catch: JSONException -> L70
        r13.put("gender", r8.getQueryParameter("gender"));     // Catch: JSONException -> L70
        r13.put("from_source", "browser");     // Catch: JSONException -> L70
        if (r5 == null) goto L65;
        r13.put("ext_info", r5);     // Catch: JSONException -> L70
    L65:
        r6 = RemoteMessageConst.DATA;
        r12.put(r6, r13);     // Catch: JSONException -> L68
    L68:
        e = e;
        goto L72
    L83:
        r5 = new JSONObject(r0);     // Catch: Exception -> L47
        r23 = r5.getString("viewer");     // Catch: Exception -> L45
    L50:
        r4 = r23;
    L45:
        e = e;
    L49:
        e.printStackTrace();
    L47:
        e = e;
        r5 = null;
    L15:
        r1 = 0;
    L78:
        return false;
    L80:
        return false;
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
        if (a() == false) goto L6;
        finish();
        return;
    }
}
