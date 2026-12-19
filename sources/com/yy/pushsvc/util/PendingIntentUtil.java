package com.yy.pushsvc.util;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes10.dex */
public final class PendingIntentUtil {
    private PendingIntentUtil() {
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static PendingIntent getActivity(Context r2, int r3, Intent r4, int r5) {
        if (Build.VERSION.SDK_INT < 31) goto L6;
        r5 = r5 | 33554432;
    L6:
        return PendingIntent.getActivity(r2, r3, r4, r5);
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static PendingIntent getBroadcast(Context r2, int r3, Intent r4, int r5) {
        if (Build.VERSION.SDK_INT < 31) goto L6;
        r5 = r5 | 33554432;
    L6:
        return PendingIntent.getBroadcast(r2, r3, r4, r5);
    }
}
