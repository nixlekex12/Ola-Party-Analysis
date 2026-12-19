package com.thunder.livesdk.system;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.app.i;
import androidx.core.app.j;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static NetworkInfo.DetailedState c;
    private static volatile NetworkInfo d;
    private Context a;
    private BroadcastReceiver b;

    class a extends BroadcastReceiver {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r6, Intent r7) {
            if (ThunderLog.isInfoValid() == false) goto L5;
            ThunderLog.info("ysdk-Java", "NetworkStateService onReceive pid %d", new Object[]{Long.valueOf(Thread.currentThread().getId())});
        L5:
            String r8 = r7.getAction();
            if (r8 != null) goto L8;
            return;
        L8:
            if (r8.equals("android.net.conn.CONNECTIVITY_CHANGE") == true) goto L10;
            return;
        L10:
            if (ThunderLog.isInfoValid() == false) goto L12;
            ThunderLog.info("ysdk-Java", "current network connectivity action");
        L12:
            e.a(r6);
        }
    }

    static {
        c = NetworkInfo.DetailedState.IDLE;
    }

    public e(Context r2) {
        this.b = new a(this);
        this.a = r2;
    }

    static /* synthetic */ void a(Context r0) {
        i(r0);
    }

    private static NetworkInfo c(Context r2) {
        NetworkInfo r0 = d;
        if (r0 != null) goto L6;
    L4:
        d = d(r2);
        return d;
    L6:
        if (r0.isAvailable() == false) goto L4;
        if (r0.isConnectedOrConnecting() == false) goto L4;
        return r0;
    }

    private static NetworkInfo d(Context r2) {
        if (r2 == null) goto L13;
    L7:
        th = move-exception;
        ThunderLog.error("ysdk-Java", "error on getActiveNetworkInfo " + th);
        return null;
    L4:
        if (e(r2) == null) goto L14;
        return e(r2).getActiveNetworkInfo();
    L14:
        return null;
    L13:
        return null;
    }

    private static ConnectivityManager e(Context r1) {
        return (ConnectivityManager) r1.getSystemService("connectivity");
    }

    private static int f(Context r3) {
        NetworkInfo r4 = c(r3);
        if (r4.getType() != 0) goto L14;
        int r5 = r4.getSubtype();
        switch(r5) {
            case 1: goto L12;
            case 2: goto L12;
            case 3: goto L10;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L10;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L10;
            case 10: goto L10;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L10;
            case 15: goto L10;
            case 16: goto L12;
            case 17: goto L10;
            case 18: goto L8;
            default: goto L6;
        };
    L6:
        ThunderLog.warn("ysdk-Java", "unknown mobile network type:" + r5);
        return 1;
    L8:
        return 5;
    L10:
        return 4;
    L12:
        return 3;
    L14:
        return 1;
    }

    private static boolean g(Context r4, String r5) {
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        return true;
    L6:
        if (r4.checkPermission(r5, Process.myPid(), Process.myUid()) != (-1)) goto L8;
        return false;
    L8:
        String r6 = i.a(r5);
        if (TextUtils.isEmpty(r6) == false) goto L12;
        return true;
    L12:
        if (j.a((AppOpsManager) r4.getSystemService("appops"), r6, r4.getPackageName()) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    private static void i(Context r5) {
        if (r5 != null) goto L53;
        return;
    L53:
    L50:
        e = move-exception;
        ThunderLog.warn("ysdk-Java", "update net info error:" + e);
        return;
    L6:
        if (g(r5, "android.permission.INTERNET") == false) goto L47;
        if (g(r5, "android.permission.ACCESS_NETWORK_STATE") == false) goto L47;
        ConnectivityManager r1 = (ConnectivityManager) r5.getSystemService("connectivity");     // Catch: Exception -> L50
        if (r1 == null) goto L13;
        NetworkInfo r2 = r1.getActiveNetworkInfo();     // Catch: Exception -> L50
        int r3 = 2;
        if (r2 == null) goto L45;
        NetworkInfo.DetailedState r4 = r2.getDetailedState();     // Catch: Exception -> L50
        c = r4;     // Catch: Exception -> L50
        if (r2.isAvailable() == false) goto L34;
        int r6 = r2.getType();     // Catch: Exception -> L50
        if (r6 != 0) goto L26;
        int r7 = f(r5);     // Catch: Exception -> L50
        if (ThunderLog.isInfoValid() == false) goto L25;
        ThunderLog.info("ysdk-Java", "current network TYPE_MOBILE, netState: %d", new Object[]{Integer.valueOf(r7)});     // Catch: Exception -> L50
    L25:
        r3 = r7;
        goto L45
    L26:
        if (r6 == 1) goto L28;
        ThunderLog.warn("ysdk-Java", "current network %s is omitted", new Object[]{r2.getTypeName()});     // Catch: Exception -> L50
        return;
    L28:
        if (ThunderLog.isInfoValid() == false) goto L30;
        ThunderLog.info("ysdk-Java", "current network wifi");     // Catch: Exception -> L50
    L30:
        r3 = 0;
        goto L45
    L34:
        if (r4 != NetworkInfo.DetailedState.CONNECTING) goto L43;
        if (c.ordinal() != NetworkInfo.DetailedState.FAILED.ordinal()) goto L38;
    L41:
        r3 = 21;
        goto L43
    L38:
        if (c.ordinal() == NetworkInfo.DetailedState.BLOCKED.ordinal()) goto L41;
        r3 = 20;
    L43:
        if (ThunderLog.isInfoValid() == false) goto L45;
        ThunderLog.info("ysdk-Java", "current network No usable network!!");     // Catch: Exception -> L50
    L45:
        ThunderNative.notifyNetState(r3);     // Catch: Exception -> L50
        return;
    L13:
        if (ThunderLog.isInfoValid() == false) goto L54;
        ThunderLog.info("ysdk-Java", "cannot get ConnectivityManager!!");     // Catch: Exception -> L50
        return;
    L54:
        return;
    L47:
        if (ThunderLog.isInfoValid() == false) goto L55;
        ThunderLog.info("ysdk-Java", "cannot get permission INTERNET or ACCESS_NETWORK_STATE!!");     // Catch: Exception -> L50
        return;
    }

    public void b() {
        this.a.unregisterReceiver(this.b);
    }

    public void h() {
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.a.registerReceiver(this.b, r0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        ThunderLog.warn("ysdk-Java", "ThunderNetStateService registerReceiver failed, error:" + e);
    }
}
