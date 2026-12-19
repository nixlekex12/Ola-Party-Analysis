package com.iab.omid.library.applovin.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static void a(String r1) {
        if (com.iab.omid.library.applovin.a.a.booleanValue() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L9;
        Log.i("OMIDLIB", r1);
        return;
    }

    public static void a(String r1, Exception r2) {
        if (com.iab.omid.library.applovin.a.a.booleanValue() == true) goto L5;
    L6:
        if (r2 == null) goto L9;
    L7:
        Log.e("OMIDLIB", r1, r2);
        return;
    L9:
        return;
    L5:
        if (TextUtils.isEmpty(r1) == false) goto L7;
        goto L6
    }

    public static void b(String r1) {
        if (com.iab.omid.library.applovin.a.a.booleanValue() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L9;
        Log.w("OMIDLIB", r1);
        return;
    }
}
