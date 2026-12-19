package com.zing.zalo.devicetrackingsdk.model;

import android.content.Context;
import com.zing.zalo.zalosdk.core.SettingsManager;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.helper.DeviceHelper;
import com.zing.zalo.zalosdk.core.log.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PreloadInfo {
    public Context context;
    public String error;
    public String preload;

    public PreloadInfo(Context r1) {
        this.context = r1;
    }

    public PreloadInfo(Context r1, String r2, String r3) {
        this.context = r1;
        this.preload = r2;
        this.error = r3;
    }

    public PreloadInfo(String r1, String r2) {
        this.preload = r1;
        this.error = r2;
    }

    private boolean checkingConditionInJsonArray(String r4, String r5) {
        JSONArray r1 = new JSONArray(r5);     // Catch: JSONException -> L12
        int r6 = 0;
    L5:
        if (r6 >= r1.length()) goto L11;
        if (r4.contains(r1.optString(r6)) == true) goto L8;
        r6 = r6 + 1;
        goto L5
    L8:
        return true;
    L11:
        return false;
    }

    private boolean isPreloadWithNewCondition() {
        String r1 = SettingsManager.getInstance().getBrandPreloadSetting(this.context);     // Catch: Exception -> L12
        String r2 = SettingsManager.getInstance().getModelPreloadSetting(this.context);     // Catch: Exception -> L12
        String r3 = SettingsManager.getInstance().getPreloadDefaultSetting(this.context);     // Catch: Exception -> L12
        String r4 = AppInfo.getPreloadChannel(this.context).toLowerCase();     // Catch: Exception -> L12
        boolean r5 = checkingConditionInJsonArray(DeviceHelper.getBrand().toLowerCase(), r1);     // Catch: Exception -> L12
        boolean r6 = checkingConditionInJsonArray(DeviceHelper.getModel().toLowerCase(), r2);     // Catch: Exception -> L12
        boolean r7 = checkingConditionInJsonArray(r4, r3);     // Catch: Exception -> L12
        if (r5 == false) goto L8;
        if (r6 == true) goto L7;
        if (r7 == false) goto L8;
    L7:
        boolean r8 = true;
    L9:
        if (r8 == false) goto L11;
        this.preload = "preload_apk";     // Catch: Exception -> L12
    L11:
        return r8;
    L8:
        r8 = false;
    L12:
        return false;
    }

    public boolean isPreloaded() {
        String r0 = this.preload;
        if (r0 != null) goto L5;
    L6:
        String r1 = this.error;
        if (r1 != null) goto L9;
    L11:
        boolean r2 = false;
    L12:
        if (r2 == false) goto L14;
        return true;
    L14:
        if (isPreloadWithNewCondition() == true) goto L19;
        return false;
    L19:
        return true;
    L9:
        if (r1.trim().length() <= 0) goto L11;
    L10:
        r2 = true;
        goto L12
    L5:
        if (r0.trim().length() > 0) goto L10;
        goto L6
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("preload", this.preload);     // Catch: JSONException -> L9
        r0.put("error", this.error);     // Catch: JSONException -> L9
        r0.put("isPreload", isPreloaded());     // Catch: JSONException -> L9
    L11:
        return r0;
    L9:
        e = move-exception;
        Log.e(PreloadInfo.class.getSimpleName(), e);
        goto L11
    }
}
