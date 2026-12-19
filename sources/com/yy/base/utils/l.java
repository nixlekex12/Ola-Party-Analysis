package com.yy.base.utils;

import android.os.Looper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class l {
    private static HashMap<String, SimpleDateFormat> a;

    static {
        a = new HashMap();
    }

    @Deprecated
    public static String a(Date r0, String r1) {
        return b(r1).format(r0);
    L5:
        return "";
    }

    public static SimpleDateFormat b(String r2) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        SimpleDateFormat r0 = a.get(r2);
        if (r0 != null) goto L10;
        SimpleDateFormat r1 = new SimpleDateFormat(r2);
        a.put(r2, r1);
        return r1;
    L10:
        return r0;
    L9:
        return new SimpleDateFormat(r2);
    }

    public static Date c(String r1, String r2) {
        SimpleDateFormat r3 = b(r2);
        r3.setLenient(false);     // Catch: Exception -> L5
        return r3.parse(r1);
    L5:
        return null;
    }
}
