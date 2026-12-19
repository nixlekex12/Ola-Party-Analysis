package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1wSDK implements AFb1eSDK {

    @VisibleForTesting
    private static IntentFilter AFInAppEventType;

    static {
        AFInAppEventType = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    }

    public AFa1wSDK() {
    }

    @Override // com.appsflyer.internal.AFb1eSDK
    @NonNull
    public final AFb1eSDK.AFa1vSDK values(@NonNull Context r7) {
        String r0 = null;
        float r1 = 0.0f;
        Intent r8 = r7.registerReceiver(null, AFInAppEventType);     // Catch: Throwable -> L24
        if (r8 == null) goto L27;
        if (2 != r8.getIntExtra("status", -1)) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L19;
        int r3 = r8.getIntExtra("plugged", -1);     // Catch: Throwable -> L24
        if (r3 == 1) goto L18;
        if (r3 != 2) goto L14;
        r0 = "usb";
    L20:
        int r4 = r8.getIntExtra("level", -1);     // Catch: Throwable -> L24
        int r9 = r8.getIntExtra("scale", -1);     // Catch: Throwable -> L24
        if ((-1) == r4) goto L27;
        if ((-1) == r9) goto L27;
        r1 = (r4 * 100.0f) / r9;
        goto L27
    L14:
        if (r3 == 4) goto L16;
        r0 = "other";
        goto L20
    L16:
        r0 = "wireless";
        goto L20
    L18:
        r0 = "ac";
        goto L20
    L19:
        r0 = "no";
        goto L20
    L8:
        r2 = false;
    L27:
        return new AFb1eSDK.AFa1vSDK(r1, r0);
    L24:
        th = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("Device that failed to register receiver", th);
        goto L27
    }
}
