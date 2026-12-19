package com.tencent.tcr.sdk.plugin.manager;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public SharedPreferences a;

    public static class a {
        public static final d a = null;

        static {
            a = new d();
        }
    }

    public d() {
    }

    public void a(String r3, int r4) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.component.utils.d.l("SharedPreferencesManager", "put() mPref=null k:" + r3 + " v:" + r4);
        return;
    L6:
        SharedPreferences.Editor r1 = r0.edit();
        r1.putInt(r3, r4);
        r1.apply();
    }

    public void a(String r3, boolean r4) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.component.utils.d.l("SharedPreferencesManager", "put() mPref=null k:" + r3 + " v:" + r4);
        return;
    L6:
        SharedPreferences.Editor r1 = r0.edit();
        r1.putBoolean(r3, r4);
        r1.apply();
    }
}
