package com.zing.zalo.zalosdk.core.helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: classes10.dex */
public class Storage {
    protected Context context;
    protected SharedPreferences localPref;

    public Storage(Context r1) {
        this.context = r1;
        this.localPref = PreferenceManager.getDefaultSharedPreferences(r1);
    }

    public static boolean getBoolean(Context r1, String r2) {
        return PreferenceManager.getDefaultSharedPreferences(r1).getBoolean(r2, false);
    }

    public static void setBoolean(Context r0, String r1, boolean r2) {
        SharedPreferences.Editor r3 = PreferenceManager.getDefaultSharedPreferences(r0).edit();
        r3.putBoolean(r1, r2);
        r3.apply();
    }

    protected int getInt(String r3) {
        return this.localPref.getInt(r3, 0);
    }

    protected long getLong(String r4) {
        return this.localPref.getLong(r4, 0);
    }

    protected String getString(String r3) {
        return this.localPref.getString(r3, "");
    }

    protected void setInt(String r2, int r3) {
        SharedPreferences.Editor r0 = this.localPref.edit();
        r0.putInt(r2, r3);
        r0.apply();
    }

    protected void setLong(String r2, long r3) {
        SharedPreferences.Editor r0 = this.localPref.edit();
        r0.putLong(r2, r3);
        r0.apply();
    }

    protected void setString(String r2, String r3) {
        SharedPreferences.Editor r0 = this.localPref.edit();
        r0.putString(r2, r3);
        r0.apply();
    }
}
