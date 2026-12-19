package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    static float icD = 0.0f;
    static int pvs = -1;
    private static long vG;

    public static class pvs {
        public final float icD;
        public final int pvs;

        public pvs(int r1, float r2) {
            this.pvs = r1;
            this.icD = r2;
        }
    }

    static {
    }

    @NonNull
    public static pvs pvs() {
        if (vG != 0) goto L5;
    L6:
        Intent r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r0 == null) goto L10;
        pvs(r0);
        vG = SystemClock.elapsedRealtime();
    L10:
        return new pvs(pvs, icD);
    L5:
        if ((SystemClock.elapsedRealtime() - vG) <= 60000) goto L10;
        goto L6
    }

    private static void pvs(Intent r3) {
        if (r3.getIntExtra("status", -1) != 2) goto L5;
        int r0 = 1;
    L6:
        pvs = r0;
        icD = (r3.getIntExtra("level", -1) * 100) / r3.getIntExtra("scale", -1);
        return;
    L5:
        r0 = 0;
        goto L6
    }
}
