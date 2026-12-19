package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.os.AsyncTask;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.zing.zalo.zalosdk.core.SettingsManager;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.helper.DeviceHelper;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class GetPreloadSettingAsyncTask extends AsyncTask<Context, Void, Boolean> {
    Callback callback;
    String deviceId;
    WeakReference<Context> weakContext;

    public interface Callback {
        void onFailed(int r1, String r2);

        void onSuccess();
    }

    public GetPreloadSettingAsyncTask(Context r2, Callback r3, String r4) {
        this.weakContext = new WeakReference(r2);
        this.callback = r3;
        this.deviceId = r4;
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected Boolean doInBackground2(Context... r13) {
        Context r6 = this.weakContext.get();     // Catch: Exception -> L49
        if (r6 != null) goto L7;
        this.callback.onFailed(-1, "Error message: GetPreloadSettingAsyncTask has empty context!");     // Catch: Exception -> L49
        return Boolean.FALSE;
    L7:
        Log.d("DUYTS", "GetPreloadSettingAsyncTask");     // Catch: Exception -> L49
        SettingsManager r7 = SettingsManager.getInstance();     // Catch: Exception -> L49
        HttpClientRequest r9 = new HttpClientRequest(HttpClientRequest.Type.GET, ServiceMapManager.getInstance().urlFor("centralized_http_s", "sdk/mobile/preload/setting"));     // Catch: Exception -> L49
        r9.addParams("pl", "android");     // Catch: Exception -> L49
        r9.addParams("appId", AppInfo.getAppId(r6));     // Catch: Exception -> L49
        r9.addParams("sdkv", DeviceTracking.getInstance().getVersion());     // Catch: Exception -> L49
        r9.addParams("pkg", r6.getPackageName());     // Catch: Exception -> L49
        r9.addParams("adid", DeviceHelper.getAdvertiseID(r6));     // Catch: Exception -> L49
        r9.addParams("zdId", this.deviceId);     // Catch: Exception -> L49
        JSONObject r8 = r9.getJSON();     // Catch: Exception -> L44
        int r10 = r8.getInt("error");     // Catch: Exception -> L44
        if (r10 != 0) goto L41;
        JSONObject r11 = r8.getJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L44
        if (r11 != null) goto L24;
    L38:
        Callback r14 = this.callback;     // Catch: Exception -> L44
        if (r14 == null) goto L53;
    L40:
        r14.onFailed(r10, "");     // Catch: Exception -> L44
    L53:
        Callback r15 = this.callback;
        if (r15 == null) goto L57;
        r15.onSuccess();
    L57:
        return Boolean.TRUE;
    L24:
        if (r11.has("setting") == false) goto L38;
        JSONObject r3 = r11.getJSONObject("setting");     // Catch: Exception -> L44
        if (r3.has("model_preload") == false) goto L30;
        r7.setModelPreloadSetting(r6, r3.getJSONArray("model_preload").toString());     // Catch: Exception -> L44
    L30:
        if (r3.has("brand_preload") == false) goto L33;
        r7.setBrandPreloadSetting(r6, r3.getJSONArray("brand_preload").toString());     // Catch: Exception -> L44
    L33:
        if (r3.has("preload_default") == false) goto L36;
        r7.setPreloadDefaultSetting(r6, r3.getJSONArray("preload_default").toString());     // Catch: Exception -> L44
    L36:
        if (r3.has("expiredTime") == false) goto L53;
        r7.saveExpiredTimePreloadSetting(r6, r3.getLong("expiredTime") + System.currentTimeMillis());     // Catch: Exception -> L44
        goto L53
    L41:
        r14 = this.callback;     // Catch: Exception -> L44
        if (r14 == null) goto L53;
    L44:
        e = move-exception;
        Callback r0 = this.callback;     // Catch: Exception -> L49
        if (r0 == null) goto L53;
        r0.onFailed(-108, "Exception error " + e.getMessage());     // Catch: Exception -> L49
    L49:
        e = move-exception;
        Callback r1 = this.callback;
        if (r1 == null) goto L53;
        r1.onFailed(-1, "Exception error " + e.getMessage());
        goto L53
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Boolean doInBackground(Context[] r1) {
        return doInBackground2(r1);
    }
}
