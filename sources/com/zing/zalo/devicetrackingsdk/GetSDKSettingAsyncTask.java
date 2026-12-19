package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.os.AsyncTask;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.zing.zalo.zalosdk.core.SettingsManager;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.helper.DeviceHelper;
import com.zing.zalo.zalosdk.core.helper.Utils;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class GetSDKSettingAsyncTask extends AsyncTask<Context, Void, String> {
    Callback callback;
    long expiredTime;
    long wakeup_interval;
    boolean wakeup_interval_enable;
    WeakReference<Context> weakContext;
    String zdId;

    public interface Callback {
        void onFailed(int r1, String r2);

        void onSucc(long r1);
    }

    public GetSDKSettingAsyncTask(Context r2, Callback r3, String r4) {
        this.weakContext = new WeakReference(r2);
        this.callback = r3;
        this.zdId = r4;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ String doInBackground(Context[] r1) {
        return doInBackground2(r1);
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected String doInBackground2(Context... r13) {
        Context r7 = this.weakContext.get();     // Catch: Exception -> L58
        if (r7 != null) goto L6;
        return "";
    L6:
        SettingsManager r8 = SettingsManager.getInstance();     // Catch: Exception -> L58
        HttpClientRequest r10 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("centralized_http_s", "/sdk/mobile/setting"));     // Catch: Exception -> L58
        r10.addParams("pl", "android");     // Catch: Exception -> L58
        r10.addParams("appId", AppInfo.getAppId(r7));     // Catch: Exception -> L58
        r10.addParams("sdkv", DeviceTracking.getInstance().getVersion());     // Catch: Exception -> L58
        r10.addParams("pkg", r7.getPackageName());     // Catch: Exception -> L58
        r10.addParams("adid", DeviceHelper.getAdvertiseID(r7));     // Catch: Exception -> L58
        r10.addParams("zdId", this.zdId);     // Catch: Exception -> L58
        JSONObject r9 = r10.getJSON();     // Catch: Exception -> L53
        int r11 = r9.getInt("error");     // Catch: Exception -> L53
        if (r11 != 0) goto L50;
        JSONObject r12 = r9.getJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L53
        if (r12 != null) goto L22;
    L47:
        Callback r14 = this.callback;     // Catch: Exception -> L53
        if (r14 != null) goto L46;
    L60:
        return "";
    L46:
        r14.onFailed(r11, "");     // Catch: Exception -> L53
        goto L60
    L22:
        if (r12.has("setting") == false) goto L47;
        r8.setUseWebViewUnLoginZalo(r7, Utils.getBoolean(r12, "webview_login"));     // Catch: Exception -> L53
        r8.setLoginViaBrowser(r7, Utils.getBoolean(r12, "isOutAppLogin"));     // Catch: Exception -> L53
        JSONObject r5 = r12.getJSONObject("setting");     // Catch: Exception -> L53
        if (r5.has("model_preload") == false) goto L28;
        r8.setModelPreloadSetting(r7, r5.getJSONArray("model_preload").toString());     // Catch: Exception -> L53
    L28:
        if (r5.has("brand_preload") == false) goto L31;
        r8.setBrandPreloadSetting(r7, r5.getJSONArray("brand_preload").toString());     // Catch: Exception -> L53
    L31:
        if (r5.has("preload_default") == false) goto L34;
        r8.setPreloadDefaultSetting(r7, r5.getJSONArray("preload_default").toString());     // Catch: Exception -> L53
    L34:
        if (r5.has("wakeup_interval") == false) goto L44;
        long r1 = r5.getLong("wakeup_interval");     // Catch: Exception -> L53
        this.wakeup_interval = r1;     // Catch: Exception -> L53
        r8.saveWakeUpInterval(r7, r1);     // Catch: Exception -> L53
        if (r5.has("expiredTime") == false) goto L39;
        long r0 = r5.getLong("expiredTime");     // Catch: Exception -> L53
        this.expiredTime = r0;     // Catch: Exception -> L53
        r8.saveExpiredSetting(r7, r0 + System.currentTimeMillis());     // Catch: Exception -> L53
    L39:
        if (r5.has("wakeup_interval_enable") == false) goto L41;
        boolean r15 = r5.getBoolean("wakeup_interval_enable");     // Catch: Exception -> L53
        this.wakeup_interval_enable = r15;     // Catch: Exception -> L53
        r8.saveWakeUpSetting(r7, r15);     // Catch: Exception -> L53
    L41:
        Callback r16 = this.callback;     // Catch: Exception -> L53
        if (r16 == null) goto L60;
        r16.onSucc(this.wakeup_interval);     // Catch: Exception -> L53
        goto L60
    L44:
        r14 = this.callback;     // Catch: Exception -> L53
        if (r14 == null) goto L60;
    L50:
        r14 = this.callback;     // Catch: Exception -> L53
        if (r14 == null) goto L60;
    L53:
        e = move-exception;
        Callback r2 = this.callback;     // Catch: Exception -> L58
        if (r2 == null) goto L60;
        r2.onFailed(-108, "Exception error " + e.getMessage());     // Catch: Exception -> L58
    L58:
        e = move-exception;
        e.printStackTrace();
        goto L60
    }
}
