package com.google.android.gms.internal.consent_sdk;

import android.annotation.TargetApi;
import android.webkit.WebView;
import androidx.annotation.GuardedBy;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcs {

    @GuardedBy
    private static Boolean zza;

    private zzcs() {
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static void zza(WebView r3, String r4) {
        monitor-enter(zzcs.class);
    L17:
        th = move-exception;
        throw th;
    L6:
        if (zza == null) goto L20;
    L10:
        boolean r1 = zza.booleanValue();     // Catch: Throwable -> L17
        monitor-exit(zzcs.class);     // Catch: Throwable -> L17
        if (r1 == false) goto L15;
        r3.evaluateJavascript(r4, null);
        return;
    L15:
        r3.loadUrl("javascript:".concat(r4));
        return;
    L20:
        r3.evaluateJavascript("(function(){})()", null);     // Catch: IllegalStateException -> L9 Throwable -> L17
        zza = Boolean.TRUE;     // Catch: IllegalStateException -> L9 Throwable -> L17
    L9:
        zza = Boolean.FALSE;     // Catch: Throwable -> L17
        goto L10
    }
}
