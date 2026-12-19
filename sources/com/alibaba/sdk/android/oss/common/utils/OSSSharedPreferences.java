package com.alibaba.sdk.android.oss.common.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class OSSSharedPreferences {
    private static OSSSharedPreferences sInstance;
    private SharedPreferences mSp;

    private OSSSharedPreferences(Context r3) {
        this.mSp = r3.getSharedPreferences("oss_android_sdk_sp", 0);
    }

    public static OSSSharedPreferences instance(Context r2) {
        if (sInstance != null) goto L15;
        monitor-enter(OSSSharedPreferences.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sInstance != null) goto L9;
        sInstance = new OSSSharedPreferences(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(OSSSharedPreferences.class);     // Catch: Throwable -> L11
    L15:
        return sInstance;
    }

    public boolean contains(String r2) {
        return this.mSp.contains(r2);
    }

    public String getStringValue(String r3) {
        return this.mSp.getString(r3, "");
    }

    public void removeKey(String r2) {
        SharedPreferences.Editor r0 = this.mSp.edit();
        r0.remove(r2);
        r0.commit();
    }

    public void setStringValue(String r2, String r3) {
        SharedPreferences.Editor r0 = this.mSp.edit();
        r0.putString(r2, r3);
        r0.commit();
    }
}
