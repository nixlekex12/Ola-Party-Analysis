package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ny {
    private static volatile int Jd;
    private static volatile long NB;
    private static final Map<pvs, Object> icD = null;
    private static final Object pvs = null;
    private static volatile int sUS;
    private static final AtomicBoolean so = null;
    private static AtomicBoolean vG;
    private static vA yiw;

    private static class icD extends BroadcastReceiver {
        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r4, Intent r5) {
            boolean r1 = false;
            boolean r0 = r5.getBooleanExtra("noConnectivity", false);
            if (ny.vG() != null) goto L5;
        L7:
            ny.pvs(r4, r5, r1, r0);
            return;
        L5:
            if (ny.vG().size() <= 0) goto L7;
            r1 = true;
            goto L7
        }
    }

    public interface pvs {
        void pvs(Context r1, Intent r2, boolean r3, int r4);
    }

    static {
        pvs = new Object();
        icD = new ConcurrentHashMap();
        vG = new AtomicBoolean(false);
        Jd = -1;
        NB = 0;
        sUS = 60000;
        yiw = null;
        so = new AtomicBoolean(false);
    }

    static /* synthetic */ int icD() {
        return Jd;
    }

    private static int icD(Context r2) {
        Jd = vG(r2);
        NB = SystemClock.elapsedRealtime();
        return Jd;
    }

    private static void icD(Context r3, Intent r4, int r5, boolean r6) {
        Map<pvs, Object> r0 = icD;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L19;
        Iterator<pvs> r1 = r0.keySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L20;
        pvs r2 = r1.next();
        if (r2 == null) goto L9;
        r2.pvs(r3, r4, !r6, r5);
        goto L9
    L20:
        return;
    }

    private static void icD(final Context r7, final Intent r8, final boolean r9, final boolean r10) {
        if (r9 == true) goto L8;
        if (r10 == false) goto L8;
        Jd = 0;
        return;
    L8:
        if (so.compareAndSet(false, true) == false) goto L11;
        final String r2 = "getNetworkType";
        com.bytedance.sdk.component.so.sUS.icD(new AnonymousClass1(r2, r10, r7, r9, r8));
        return;
    }

    static /* synthetic */ int pvs(int r0) {
        Jd = r0;
        return r0;
    }

    static /* synthetic */ int pvs(Context r0) {
        return icD(r0);
    }

    public static int pvs(Context r4, long r5) {
        long r0 = SystemClock.elapsedRealtime();
        if ((NB + r5) > r0) goto L7;
        return icD(r4);
    L7:
        if (Jd != (-1)) goto L11;
        return icD(r4);
    L11:
        if ((r0 - NB) < sUS) goto L14;
        icD(r4, null, false, false);
    L14:
        return Jd;
    }

    static /* synthetic */ AtomicBoolean pvs() {
        return so;
    }

    static /* synthetic */ void pvs(Context r0, Intent r1, int r2, boolean r3) {
        icD(r0, r1, r2, r3);
    }

    static /* synthetic */ void pvs(Context r0, Intent r1, boolean r2, boolean r3) {
        icD(r0, r1, r2, r3);
    }

    public static void pvs(pvs r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        icD.remove(r1);
    }

    public static void pvs(pvs r3, Context r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (vG.get() == false) goto L10;
    L7:
        icD.put(r3, pvs);
        return;
    L10:
        IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Throwable -> L9
        r4.registerReceiver(new icD(null), r0);     // Catch: Throwable -> L9
        vG.set(true);     // Catch: Throwable -> L9
        goto L7
    }

    private static int vG(Context r6) {
        NetworkInfo r1 = ((ConnectivityManager) r6.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Throwable -> L40
        if (r1 != null) goto L6;
        return 0;
    L6:
        if (r1.isAvailable() == false) goto L43;
        int r2 = r1.getType();     // Catch: Throwable -> L40
        if (r2 == 0) goto L14;
        if (r2 == 1) goto L12;
        return 1;
    L12:
        return 4;
    L14:
        TelephonyManager r3 = (TelephonyManager) r6.getSystemService("phone");     // Catch: Throwable -> L40
        switch(r1.getSubtype()) {
            case 1: goto L26;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L26;
            case 5: goto L25;
            case 6: goto L25;
            case 7: goto L26;
            case 8: goto L25;
            case 9: goto L25;
            case 10: goto L25;
            case 11: goto L26;
            case 12: goto L25;
            case 13: goto L18;
            case 14: goto L25;
            case 15: goto L25;
            case 16: goto L26;
            case 17: goto L25;
            case 18: goto L18;
            case 19: goto L18;
            case 20: goto L17;
            default: goto L16;
        };     // Catch: Throwable -> L40
    L16:
        String r7 = r1.getSubtypeName();     // Catch: Throwable -> L40
        if (TextUtils.isEmpty(r7) == false) goto L31;
    L37:
        return 1;
    L31:
        if (r7.equalsIgnoreCase("TD-SCDMA") == false) goto L33;
    L36:
        return 3;
    L33:
        if (r7.equalsIgnoreCase("WCDMA") == true) goto L36;
        if (r7.equalsIgnoreCase("CDMA2000") == false) goto L37;
    L17:
        return 6;
    L18:
        vA r4 = yiw;     // Catch: Throwable -> L40
        if (r4 != null) goto L21;
        return 5;
    L21:
        if (r4.pvs(r6, r3) == false) goto L42;
        return 6;
    L42:
        return 5;
    L25:
        return 3;
    L26:
        return 2;
    L43:
        return 0;
    L40:
        return 1;
    }

    static /* synthetic */ Map vG() {
        return icD;
    }
}
