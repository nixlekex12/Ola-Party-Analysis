package com.android.installreferrer.commons;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class InstallReferrerCommons {
    public InstallReferrerCommons() {
    }

    public static void logVerbose(String r0, String r1) {
        Log.isLoggable(r0, 2);
    }

    public static void logWarn(String r1, String r2) {
        if (Log.isLoggable(r1, 5) == false) goto L6;
        Log.w(r1, r2);
        return;
    }
}
