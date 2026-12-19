package com.hgrouter.navigate.utils;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static String a(String r2) {
        if (r2 != null) goto L4;
        return r2;
    L4:
        if (r2.startsWith("/") == false) goto L6;
        return r2;
    L6:
        return '/' + r2;
    }

    public static String b(Uri r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        return c(r1.getScheme(), r1.getHost());
    }

    @NonNull
    public static String c(String r1, String r2) {
        return e(d(r1)) + "://" + e(d(r2));
    }

    public static String d(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return r1;
    L6:
        return r1.toLowerCase();
    }

    public static String e(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }
}
