package com.zing.zalo.zalosdk.core;

import android.content.Context;
import com.zing.zalo.devicetrackingsdk.GetPreloadSettingAsyncTask;
import com.zing.zalo.devicetrackingsdk.GetSDKSettingAsyncTask;
import com.zing.zalo.zalosdk.core.helper.Storage;
import com.zing.zalo.zalosdk.core.helper.Utils;

/* JADX INFO: loaded from: classes10.dex */
public class SettingsManager {
    private static final SettingsManager settingsManager = null;
    public boolean isInitilzed;

    static {
        settingsManager = new SettingsManager();
    }

    public SettingsManager() {
        this.isInitilzed = false;
    }

    public static SettingsManager getInstance() {
        return settingsManager;
    }

    public String getBrandPreloadSetting(Context r3) {
        return Utils.getSavedString(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.brand_preload");
    }

    public long getExpiredSetting(Context r3) {
        return Utils.getSavedLong(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.expiresetting");
    }

    public long getExpiredTimePreloadSetting(Context r3) {
        return Utils.getSavedLong(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.expiredsetting");
    }

    public long getLastTimeWakeup(Context r3) {
        return Utils.getSavedLong(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.lastimewakeup");
    }

    public String getModelPreloadSetting(Context r3) {
        return Utils.getSavedString(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.model_preload");
    }

    public String getPreloadDefaultSetting(Context r3) {
        return Utils.getSavedString(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.preload_default");
    }

    public long getWakeUpInterval(Context r5) {
        long r0 = Utils.getSavedLong(r5, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.wakeupsetting");
        if (r0 > 0) goto L6;
        return 600000;
    L6:
        return r0;
    }

    public boolean getWakeupSetting(Context r3) {
        return Utils.getSavedBoolean(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.wakeupenable");
    }

    public synchronized void init(Context r6, String r7) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.isInitilzed == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.isInitilzed = true;     // Catch: Throwable -> L13
        if (isExpiredSetting(r6) == false) goto L11;
        new GetSDKSettingAsyncTask(r6, null, r7).execute(new Context[]{r6});     // Catch: Throwable -> L13
        new GetPreloadSettingAsyncTask(r6, null, r7).execute(new Context[]{r6});     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
    }

    public boolean isExpiredPreloadSetting(Context r5) {
        long r0 = getExpiredTimePreloadSetting(r5);
        if (System.currentTimeMillis() <= r0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isExpiredSetting(Context r5) {
        long r0 = getExpiredSetting(r5);
        if (System.currentTimeMillis() <= r0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isLoginViaBrowser(Context r3) {
        return Utils.getSavedBoolean(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.settings.outapplogin");
    }

    public boolean isUseWebViewUnLoginZalo(Context r2) {
        return Storage.getBoolean(r2, "com.zing.zalo.sdk.settings.useWebViewForUnloginZalo");
    }

    public void saveExpiredSetting(Context r3, long r4) {
        Utils.saveLong(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.expiresetting", r4);
    }

    public void saveExpiredTimePreloadSetting(Context r3, long r4) {
        Utils.saveLong(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.expiredsetting", r4);
    }

    public void saveLastTimeWakeUp(Context r3, long r4) {
        Utils.saveLong(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.lastimewakeup", r4);
    }

    public void saveWakeUpInterval(Context r3, long r4) {
        Utils.saveLong(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.wakeupsetting", r4);
    }

    public void saveWakeUpSetting(Context r3, boolean r4) {
        Utils.saveBoolean(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.wakeupenable", r4);
    }

    public void setBrandPreloadSetting(Context r3, String r4) {
        Utils.saveString(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.brand_preload", r4);
    }

    public void setLoginViaBrowser(Context r3, boolean r4) {
        Utils.saveBoolean(r3, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.settings.outapplogin", r4);
    }

    public void setModelPreloadSetting(Context r3, String r4) {
        Utils.saveString(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.model_preload", r4);
    }

    public void setPreloadDefaultSetting(Context r3, String r4) {
        Utils.saveString(r3, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.settings.preload.preload_default", r4);
    }

    public void setUseWebViewUnLoginZalo(Context r2, boolean r3) {
        Storage.setBoolean(r2, "com.zing.zalo.sdk.settings.useWebViewForUnloginZalo", r3);
    }
}
