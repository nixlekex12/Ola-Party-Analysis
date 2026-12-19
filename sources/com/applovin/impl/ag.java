package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ag {
    private static ag e;
    private final Handler a;
    private final CopyOnWriteArrayList b;
    private final Object c;
    private int d;

    static /* synthetic */ class a {
    }

    public static final class b {
        private static volatile boolean a;

        static /* synthetic */ boolean a() {
            return a;
        }
    }

    public interface c {
        void a(int r1);
    }

    private final class d extends BroadcastReceiver {
        final /* synthetic */ ag a;

        private d(ag r1) {
            this.a = r1;
        }

        /* synthetic */ d(ag r1, a r2) {
            this(r1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r5, Intent r6) {
            int r7 = ag.a(r5);
            int r0 = yp.a;
            if (r0 >= 29) goto L5;
        L14:
            ag.a(this.a, r7);
            return;
        L5:
            if (b.a() == true) goto L14;
            if (r7 != 5) goto L14;
            TelephonyManager r8 = (TelephonyManager) a1.a((TelephonyManager) r5.getSystemService("phone"));     // Catch: RuntimeException -> L16
            e r1 = new e(this.a, null);     // Catch: RuntimeException -> L16
            if (r0 >= 31) goto L11;
            r8.listen(r1, 1);     // Catch: RuntimeException -> L16
        L12:
            r8.listen(r1, 0);     // Catch: RuntimeException -> L16
            return;
        L11:
            r8.listen(r1, 1048576);     // Catch: RuntimeException -> L16
            goto L12
        }
    }

    private class e extends PhoneStateListener {
        final /* synthetic */ ag a;

        private e(ag r1) {
            this.a = r1;
        }

        /* synthetic */ e(ag r1, a r2) {
            this(r1);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDisplayInfoChanged(TelephonyDisplayInfo r2) {
            int r3 = jt.a(r2);
            if (r3 != 3) goto L5;
        L8:
            boolean r4 = true;
        L9:
            ag r0 = this.a;
            if (r4 == false) goto L12;
            int r5 = 10;
        L13:
            ag.a(r0, r5);
            return;
        L12:
            r5 = 5;
            goto L13
        L5:
            if (r3 == 4) goto L8;
            r4 = false;
            goto L9
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState r2) {
            if (r2 != null) goto L4;
            String r3 = "";
        L6:
            if (r3.contains("nrState=CONNECTED") == false) goto L8;
        L11:
            boolean r4 = true;
        L12:
            ag r0 = this.a;
            if (r4 == false) goto L15;
            int r5 = 10;
        L16:
            ag.a(r0, r5);
            return;
        L15:
            r5 = 5;
            goto L16
        L8:
            if (r3.contains("nrState=NOT_RESTRICTED") == true) goto L11;
            r4 = false;
            goto L12
        L4:
            r3 = r2.toString();
            goto L6
        }
    }

    private ag(Context r4) {
        this.a = new Handler(Looper.getMainLooper());
        this.b = new CopyOnWriteArrayList();
        this.c = new Object();
        this.d = 0;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        r4.registerReceiver(new d(this, null), r0);
    }

    static /* synthetic */ int a(Context r0) {
        return c(r0);
    }

    private static int a(NetworkInfo r1) {
        switch(r1.getSubtype()) {
            case 1: goto L17;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L15;
            case 5: goto L15;
            case 6: goto L15;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L15;
            case 11: goto L15;
            case 12: goto L15;
            case 13: goto L13;
            case 14: goto L15;
            case 15: goto L15;
            case 16: goto L4;
            case 17: goto L15;
            case 18: goto L11;
            case 19: goto L4;
            case 20: goto L7;
            default: goto L4;
        };
    L4:
        return 6;
    L11:
        return 2;
    L13:
        return 5;
    L15:
        return 4;
    L17:
        return 3;
    L7:
        if (yp.a < 29) goto L9;
        return 9;
    L9:
        return 0;
    }

    private void a(int r4) {
        Object r0 = this.c;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.d != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L8:
        this.d = r4;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        Iterator r1 = this.b.iterator();
    L12:
        if (r1.hasNext() == false) goto L17;
        WeakReference r2 = (WeakReference) r1.next();
        c r3 = (c) r2.get();
        if (r3 != null) goto L15;
        this.b.remove(r2);
        goto L12
    L15:
        r3.a(r4);
        goto L12
    }

    private /* synthetic */ void a(c r2) {
        r2.a(a());
    }

    static /* synthetic */ void a(ag r0, int r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void a(ag r0, c r1) {
        r0.a(r1);
    }

    public static synchronized ag b(Context r2) {
        monitor-enter(ag.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L7;
        e = new ag(r2);     // Catch: Throwable -> L10
    L7:
        ag r3 = e;     // Catch: Throwable -> L10
        monitor-exit(ag.class);
        return r3;
    }

    private void b() {
        Iterator r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        WeakReference r1 = (WeakReference) r0.next();
        if (r1.get() != null) goto L4;
        this.b.remove(r1);
        goto L4
    }

    private static int c(Context r2) {
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");
        int r0 = 0;
        if (r3 != null) goto L33;
        return 0;
    L33:
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: SecurityException -> L32
        r0 = 1;
        if (r4 == null) goto L31;
        if (r4.isConnected() == false) goto L31;
        int r1 = r4.getType();
        if (r1 == 0) goto L30;
        if (r1 != 1) goto L15;
        return 2;
    L15:
        if (r1 != 9) goto L17;
        return 7;
    L17:
        if (r1 == 4) goto L30;
        if (r1 == 5) goto L30;
        if (r1 == 6) goto L24;
        return 8;
    L24:
        return 5;
    L30:
        return a(r4);
    L31:
        return r0;
    }

    public int a() {
        Object r0 = this.c;
        monitor-enter(r0);
        int r1 = this.d;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(final c r3) {
        b();
        this.b.add(new WeakReference(r3));
        this.a.post(new ht(this, r3));
    }
}
