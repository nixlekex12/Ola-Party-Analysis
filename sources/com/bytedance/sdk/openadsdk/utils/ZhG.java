package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class ZhG {
    private static volatile boolean Jd = true;
    private static String icD;
    private static String pvs;
    private static String vG;

    public static class pvs extends com.bytedance.sdk.component.so.so {
        private static final AtomicLong icD = null;
        public static AtomicBoolean pvs;

        static {
            pvs = new AtomicBoolean(false);
            icD = new AtomicLong(0);
        }

        public pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static void pvs() {
            if (pvs.get() == true) goto L9;
            long r0 = System.currentTimeMillis();
            AtomicLong r2 = icD;
            if ((r0 - r2.get()) >= 600000) goto L7;
            return;
        L7:
            r2.set(r0);
            ae.icD(new pvs("UpdateSimStatusTask", 5));
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            pvs.set(true);
            ZhG.Jd();
            pvs.set(false);
        }
    }

    static {
    }

    static /* synthetic */ void Jd() {
        NB();
    }

    private static void NB() {
        if (com.bytedance.sdk.openadsdk.core.mnm.pvs() != null) goto L5;
        return;
    L5:
        Jd = true;
        TelephonyManager r1 = (TelephonyManager) com.bytedance.sdk.openadsdk.core.mnm.pvs().getSystemService("phone");     // Catch: Throwable -> L50
        int r3 = r1.getSimState();     // Catch: Throwable -> L19
        if (r3 == 0) goto L12;
        if (r3 == 1) goto L12;
    L14:
        if (Jd == false) goto L16;
        String r4 = "Have SIM card";
    L17:
        com.bytedance.sdk.component.utils.Ju.pvs("MCC", r4);     // Catch: Throwable -> L19
    L21:
        String r0 = null;
        String r5 = r1.getSimOperatorName();     // Catch: Throwable -> L24
    L57:
        String r6 = r1.getNetworkOperator();     // Catch: Throwable -> L27
    L28:
        if (r6 != null) goto L31;
    L55:
        r6 = r1.getSimOperator();     // Catch: Throwable -> L49
    L34:
        if (TextUtils.isEmpty(r6) == false) goto L36;
    L38:
        String r2 = null;
    L40:
        if (TextUtils.isEmpty(r5) == true) goto L43;
        pvs = r5;     // Catch: Throwable -> L50
    L43:
        if (TextUtils.isEmpty(r0) == true) goto L46;
        icD = r0;     // Catch: Throwable -> L50
    L46:
        if (TextUtils.isEmpty(r2) == true) goto L61;
        vG = r2;     // Catch: Throwable -> L50
        return;
    L61:
        return;
    L36:
        if (r6.length() <= 4) goto L38;
        String r7 = r6.substring(0, 3);     // Catch: Throwable -> L50
        r2 = r6.substring(3);     // Catch: Throwable -> L50
        r0 = r7;
        goto L40
    L31:
        if (r6.length() >= 5) goto L34;
    L27:
        r6 = null;
    L24:
        r5 = null;
        goto L57
        goto L62
    L16:
        r4 = "No SIM card";
    L12:
        Jd = false;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SimUtils", th.getMessage());     // Catch: Throwable -> L50
    }

    public static String icD() {
        pvs.pvs();     // Catch: Throwable -> L18
        if (Jd == true) goto L12;
        StringBuilder r1 = new StringBuilder("getMCC");     // Catch: Throwable -> L18
        if (Jd == false) goto L9;
        String r3 = "Have SIM card";
    L10:
        r1.append(r3);     // Catch: Throwable -> L18
        com.bytedance.sdk.component.utils.Ju.pvs("MCC", r1.toString());     // Catch: Throwable -> L18
        return null;
    L9:
        r3 = "No SIM card, MCC returns null";
        goto L10
    L12:
        Configuration r2 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getResources().getConfiguration();     // Catch: Throwable -> L18
        int r4 = r2.mcc;     // Catch: Throwable -> L18
        if (r4 == 0) goto L15;
        String r5 = String.valueOf(r4);     // Catch: Throwable -> L18
    L16:
        com.bytedance.sdk.component.utils.Ju.pvs("MCC", "config=" + r2.mcc + ",sMCC=" + icD);     // Catch: Throwable -> L18
        return r5;
    L15:
        r5 = icD;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SimUtils", th.getMessage());
        return null;
    }

    public static String pvs() {
        pvs.pvs();
        return pvs;
    }

    public static String vG() {
        pvs.pvs();
        return vG;
    }
}
