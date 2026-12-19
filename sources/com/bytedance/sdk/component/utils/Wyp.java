package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Wyp {

    @SuppressLint({"StaticFieldLeak"})
    private static Context pvs;

    private static Configuration icD(Context r1, String r2, String r3) {
        Configuration r0 = new Configuration(r1.getResources().getConfiguration());
        r0.setLocale(new Locale(r2, r3));
        return r0;
    }

    public static void pvs(Context r1, String r2, String r3) {
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        pvs = r1.createConfigurationContext(icD(r1, r2, r3));     // Catch: Throwable -> L9
    L11:
        uc.pvs(pvs);
        return;
    L9:
        th = move-exception;
        Ju.icD(th.getMessage());
        goto L11
    }
}
