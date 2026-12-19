package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: loaded from: classes4.dex */
public class bf {
    private static bf a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f721a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f722a;

    private bf(Context r1) {
        this.f722a = r1.getApplicationContext();
    }

    public static bf a(Context r1) {
        if (a != null) goto L6;
        a = new bf(r1);
    L6:
        return a;
    }

    @SuppressLint({"NewApi"})
    public int a() {
        int r0 = this.f721a;
        if (r0 == 0) goto L9;
        return r0;
    L9:
        this.f721a = Settings.Global.getInt(this.f722a.getContentResolver(), "device_provisioned", 0);     // Catch: Exception -> L8
    L7:
        return this.f721a;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Uri m659a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m660a() {
        String r0 = com.xiaomi.push.j.f601a;
        if (r0.contains("xmsf") == false) goto L5;
    L10:
        return true;
    L5:
        if (r0.contains("xiaomi") == true) goto L10;
        if (r0.contains("miui") == true) goto L10;
        return false;
    }
}
