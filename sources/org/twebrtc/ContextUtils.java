package org.twebrtc;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public class ContextUtils {
    public static Context applicationContext;

    public ContextUtils() {
    }

    @Deprecated
    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static void initialize(Context r1) {
        if (r1 == null) goto L6;
        applicationContext = r1;
        return;
    L6:
        throw new IllegalArgumentException("Application context cannot be null for ContextUtils.initialize.");
    }
}
