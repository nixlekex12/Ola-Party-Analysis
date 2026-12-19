package com.orangefilter;

import android.content.Context;
import android.graphics.Typeface;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class OrangeFilterTypefaces {
    private static final HashMap<String, Typeface> sTypefaceCache = null;

    static {
        sTypefaceCache = new HashMap();
    }

    public OrangeFilterTypefaces() {
    }

    public static synchronized Typeface get(Context r3, String r4) {
        monitor-enter(OrangeFilterTypefaces.class);
        HashMap<String, Typeface> r1 = sTypefaceCache;     // Catch: Throwable -> L14
        if (r1.containsKey(r4) == false) goto L7;
    L11:
        Typeface r5 = r1.get(r4);     // Catch: Throwable -> L14
        monitor-exit(OrangeFilterTypefaces.class);
        return r5;
    L7:
        if (r4.startsWith("/") == false) goto L9;
        Typeface r6 = Typeface.createFromFile(r4);     // Catch: Throwable -> L14
    L10:
        r1.put(r4, r6);     // Catch: Throwable -> L14
        goto L11
    L9:
        r6 = Typeface.createFromAsset(r3.getAssets(), r4);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }
}
