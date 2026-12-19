package com.google.android.gms.internal.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zza {
    public static final int zza = 0;

    static {
        int r0 = Build.VERSION.SDK_INT;
        int r1 = 33554432;
        if (r0 < 31) goto L6;
    L15:
        zza = r1;
        return;
    L6:
        if (r0 < 30) goto L14;
        String r2 = Build.VERSION.CODENAME;
        if (r2.length() != 1) goto L14;
        if (r2.charAt(0) < 'S') goto L14;
        if (r2.charAt(0) <= 'Z') goto L15;
    L14:
        r1 = 0;
        goto L15
    }

    public static PendingIntent zza(Context r0, int r1, Intent r2, int r3) {
        return PendingIntent.getBroadcast(r0, 0, r2, r3);
    }
}
