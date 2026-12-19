package com.xiaomi.push;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
public class n {
    public static boolean a(Context r1) {
        return ((KeyguardManager) r1.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return false;
    }

    public static boolean b(Context r3) {
        Intent r1 = null;
        r1 = r3.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: Exception -> L5
    L7:
        if (r1 != null) goto L9;
        return false;
    L9:
        int r0 = r1.getIntExtra("status", -1);
        if (r0 != 2) goto L12;
    L13:
        return true;
    L12:
        if (r0 == 5) goto L13;
        return false;
    }
}
