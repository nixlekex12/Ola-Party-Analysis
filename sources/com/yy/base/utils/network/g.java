package com.yy.base.utils.network;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.gson.JsonParseException;
import com.hiyo.grace.o0;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"MissingPermission"})
public class g {
    private static volatile String a;
    private static volatile String b;
    private static volatile BroadcastReceiver c;
    private static Runnable d;
    private static volatile String e;
    private static volatile String f;
    private static volatile String g;
    private static volatile NetworkInfo h;
    private static final d i = null;
    private static int j;
    private static final AtomicBoolean k = null;
    private static final AtomicBoolean l = null;
    private static final AtomicBoolean m = null;
    private static final AtomicBoolean n = null;
    private static volatile boolean o;
    private static Runnable p;
    private static Runnable q;
    private static volatile boolean r;
    private static c s;
    private static final List<com.yy.base.utils.network.a> t = null;
    private static boolean u;
    private static List<Object> v;

    class a implements Runnable {

        /* JADX INFO: renamed from: com.yy.base.utils.network.g$a$a, reason: collision with other inner class name */
        class RunnableC0849a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0849a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.l(com.yy.base.g.b);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.j().get() == true) goto L5;
            return;
        L5:
            if (g.g().get() == false) goto L7;
        L31:
            g.j().set(false);
            return;
        L7:
            if (g.f().get() == false) goto L31;
            NetworkInfo r0 = g.k(com.yy.base.g.b);
            if (r0 != null) goto L12;
        L19:
            boolean r1 = false;
        L21:
            if (com.yy.base.g.f == false) goto L24;
            if (r1 == true) goto L24;
            com.yy.base.a.l("NetworkUtils", "checkNetWhenNotConnect false", new Object[0]);
        L24:
            if (r1 == false) goto L28;
            g.j().set(false);
            com.yy.base.f.i(new RunnableC0849a(this));
            if (g.h() == null) goto L34;
            g.h().f(true);
            return;
        L34:
            return;
        L28:
            com.yy.base.f.d(5000, g.i());
            if (g.h() == null) goto L36;
            g.h().f(false);
            return;
        L36:
            return;
        L12:
            if (r0.isAvailable() == false) goto L19;
            if (r0.isConnected() == false) goto L19;
            if (com.yy.base.g.f == false) goto L18;
            com.yy.base.a.l("NetworkUtils", "checkNetWhenNotConnect true", new Object[0]);
        L18:
            r1 = true;
            goto L21
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            g.l(r1);
        }
    }

    public interface c {
        void a(boolean r1);

        void b(String r1, String r2);

        void c(String r1, String r2);

        boolean d();

        void e(String r1, String r2);

        void f(boolean r1);
    }

    public static class d {
        private String a;
        private String b;

        public d() {
            this.a = "";
            this.b = "";
        }

        public String a() {
            return this.a;
        }
    }

    static {
        i = new d();
        j = 0;
        k = new AtomicBoolean(true);
        l = new AtomicBoolean(false);
        m = new AtomicBoolean(false);
        n = new AtomicBoolean(false);
        o = true;
        r = false;
        t = new ArrayList();
        u = true;
        v = new ArrayList();
    }

    private g() {
    }

    @Deprecated
    private static String A(Context r2) {
        String r0 = y(r2);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r0) == true) goto L6;
        return r0;
    L6:
        if (q1.q(r2) == null) goto L18;
        WifiInfo r3 = q1.q(r2).getConnectionInfo();     // Catch: Throwable -> L12
        if (r3 == null) goto L19;
        String r4 = r3.getMacAddress();     // Catch: Throwable -> L12
        if (r4 == null) goto L20;
        return r4;
    L20:
        return "YY_FAKE_MAC";
    L19:
        return "YY_FAKE_MAC";
    L18:
        return "YY_FAKE_MAC";
    L12:
        th = move-exception;
        com.yy.base.a.c("NetworkUtils", "getMac error! " + th, new Object[0]);
        return "YY_FAKE_MAC";
    }

    public static int B(int r5) {
        if (r5 == 7) goto L38;
        if (r5 == 3) goto L38;
        if (r5 == 14) goto L38;
        if (r5 == 5) goto L38;
        if (r5 == 6) goto L38;
        if (r5 == 12) goto L38;
        if (r5 == 8) goto L38;
        if (r5 == 10) goto L38;
        if (r5 == 15) goto L38;
        if (r5 == 9) goto L38;
        if (r5 != 1) goto L25;
    L37:
        return 2;
    L25:
        if (r5 == 4) goto L37;
        if (r5 == 2) goto L37;
        if (r5 == 11) goto L37;
        if (r5 != 13) goto L34;
        return 4;
    L34:
        if (r5 != 20) goto L36;
        return 6;
    L36:
        return 5;
    L38:
        return 3;
    }

    public static String C(Context r1) {
        if (p1.E(b) == false) goto L6;
        b = D(r1);
    L6:
        if (p1.E(b) == false) goto L10;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L10:
        return b;
    }

    private static String D(Context r0) {
        return q1.o(r0).getNetworkOperatorName();
    }

    public static c E() {
        return s;
    }

    public static String F(Context r1) {
        switch(G(r1)) {
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L7;
            case 4: goto L6;
            case 5: goto L11;
            case 6: goto L5;
            default: goto L11;
        };
    L5:
        return "5g";
    L6:
        return "4g";
    L7:
        return "3g";
    L8:
        return "2g";
    L9:
        return "wifi";
    L11:
        return "unknown";
    }

    public static int G(Context r3) {
        NetworkInfo r4 = q(r3);
        if (r4 == null) goto L11;
        int r1 = r4.getType();
        if (r1 != 1) goto L7;
        return 1;
    L7:
        if (r1 == 6) goto L15;
        if (r1 != 0) goto L11;
        return B(r4.getSubtype());
    L15:
        return 1;
    L11:
        return 5;
    }

    public static String H(Context r1) {
        if (p1.E(a) == false) goto L5;
        a = I(r1);
    L5:
        String r2 = a;
        if (p1.E(r2) == false) goto L10;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L10:
        if (r2.startsWith("46003") == false) goto L12;
        return "CTL";
    L12:
        if (r2.startsWith("46005") == false) goto L15;
        return "CTL";
    L15:
        if (r2.startsWith("46001") == false) goto L17;
        return "UNICOM";
    L17:
        if (r2.startsWith("46006") == false) goto L20;
        return "UNICOM";
    L20:
        if (r2.startsWith("46000") == false) goto L22;
        return "CMCC";
    L22:
        if (r2.startsWith("46002") == false) goto L24;
        return "CMCC";
    L24:
        if (r2.startsWith("46007") == false) goto L26;
        return "CMCC";
    L26:
        if (r2.startsWith("46020") == true) goto L37;
        return r2;
    L37:
        return "CMCC";
    }

    private static String I(Context r0) {
        return q1.o(r0).getSimOperator();
    }

    @Deprecated
    public static String J(Context r1) {
        return q1.q(r1).getConnectionInfo().getSSID();
    L5:
        th = move-exception;
        com.yy.base.a.d("NetworkUtils", th);
        return "";
    }

    @Deprecated
    public static int K(Context r2) {
        WifiInfo r3 = q1.q(r2).getConnectionInfo();     // Catch: Throwable -> L7
        if (r3.getBSSID() == null) goto L12;
        return WifiManager.calculateSignalLevel(r3.getRssi(), 5);
    L12:
        return 0;
    L7:
        th = move-exception;
        com.yy.base.a.d("NetworkUtils", th);
        return 0;
    }

    public static void L(Context r1) {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        a0(r1);
        N(r1);
        return;
    L5:
        if (com.yy.base.f.o() == false) goto L9;
        throw new RuntimeException("should not call in main thread!");
    }

    public static boolean M(Context r5) {
        ConnectivityManager r6 = q1.h(r5);     // Catch: Throwable -> L11
        Network[] r1 = r6.getAllNetworks();     // Catch: Throwable -> L11
        int r2 = r1.length;     // Catch: Throwable -> L11
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L10;
        if (r6.getNetworkInfo(r1[r3]).getType() == 0) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public static boolean N(Context r5) {
        boolean r0 = false;
        if (r5 != null) goto L5;
        return false;
    L5:
        NetworkInfo r6 = q(r5);
        if (r6 != null) goto L8;
    L14:
        if (r6 == null) goto L28;
        StringBuilder r1 = new StringBuilder();
        r1.append("network type = ");
        r1.append(r6.getType());
        r1.append(", ");
        if (r6.isAvailable() == false) goto L18;
        String r3 = "available";
    L19:
        r1.append(r3);
        r1.append(", ");
        String r4 = "";
        if (r6.isConnected() == false) goto L22;
        String r2 = "";
    L23:
        r1.append(r2);
        r1.append(" connected, ");
        if (r6.isConnectedOrConnecting() == true) goto L27;
        r4 = "not";
    L27:
        r1.append(r4);
        r1.append(" isConnectedOrConnecting");
        String r7 = r1.toString();
    L29:
        com.yy.base.a.c("NetworkUtils", "isNetworkAvailable network info: " + r7, new Object[0]);
    L30:
        W(r0, r6);
        return r0;
    L22:
        r2 = "not";
        goto L23
    L18:
        r3 = "inavailable";
        goto L19
    L28:
        r7 = "no active network";
        goto L29
    L8:
        if (r6.isConnected() == false) goto L10;
    L13:
        r0 = true;
        goto L30
    L10:
        if (r6.isAvailable() == false) goto L14;
        if (r6.isConnectedOrConnecting() == false) goto L14;
        goto L13
    }

    public static boolean O(Context r6) {
        if (r6 != null) goto L6;
        com.yy.base.a.c("NetworkUtils", "isNetworkStrictlyAvailable context is NULL", new Object[0]);     // Catch: Throwable -> L32
        return false;
    L6:
        NetworkInfo r7 = q(r6);     // Catch: Throwable -> L32
        if (r7 != null) goto L9;
    L14:
        if (r7 == null) goto L29;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L32
        r3.append("network type = ");     // Catch: Throwable -> L32
        r3.append(r7.getType());     // Catch: Throwable -> L32
        r3.append(", ");     // Catch: Throwable -> L32
        if (r7.isAvailable() == false) goto L18;
        String r4 = "available";
    L19:
        r3.append(r4);     // Catch: Throwable -> L32
        r3.append(", ");     // Catch: Throwable -> L32
        String r5 = "";
        if (r7.isConnected() == false) goto L23;
        String r0 = "";
    L24:
        r3.append(r0);     // Catch: Throwable -> L32
        r3.append(" connected, ");     // Catch: Throwable -> L32
        if (r7.isConnectedOrConnecting() == true) goto L28;
        r5 = "not";
    L28:
        r3.append(r5);     // Catch: Throwable -> L32
        r3.append(" isConnectedOrConnecting");     // Catch: Throwable -> L32
        String r1 = r3.toString();     // Catch: Throwable -> L32
    L30:
        com.yy.base.a.c("NetworkUtils", "isNetworkStrictlyAvailable network info" + r1, new Object[0]);     // Catch: Throwable -> L32
        W(false, r7);     // Catch: Throwable -> L32
        return false;
    L23:
        r0 = "not";
        goto L24
    L18:
        r4 = "inavailable";
        goto L19
    L29:
        r1 = "no active network";
        goto L30
    L9:
        if (r7.isAvailable() == false) goto L14;
        if (r7.isConnected() == false) goto L14;
        W(true, r7);     // Catch: Throwable -> L32
        return true;
    L32:
        th = move-exception;
        com.yy.base.a.d("NetworkUtils", th);
        return false;
    }

    public static boolean P(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (r1.equalsIgnoreCase("02:00:00:00:00:00") == true) goto L7;
        return true;
    }

    public static boolean Q(Context r3) {
        if (r3 != null) goto L6;
        com.yy.base.a.c("NetworkUtils", "isWifiActive is NULL", new Object[0]);
        return false;
    L6:
        NetworkInfo r4 = q(r3);
        if (r4 != null) goto L9;
        return false;
    L9:
        if (r4.getType() != 1) goto L13;
        return true;
    L13:
        return false;
    }

    private static /* synthetic */ void R(NetworkInfo r3, boolean r4) {
        if (o == false) goto L7;
        com.yy.base.a.c("NetworkUtils", "notifyNetStatusIfNeed onNetworkChange!", new Object[0]);
        Y(G(com.yy.base.g.b), r3);
        c r5 = s;
        if (r5 == null) goto L7;
        r5.a(r4);
    L7:
        p = null;
    }

    private static /* synthetic */ void S(final NetworkInfo r3, final boolean r4) {
        com.yy.base.a.b("NetworkUtils", "notifyNetStatusIfNeed", new Object[0]);
        Runnable r0 = new com.yy.base.utils.network.c(r3, r4);
        p = r0;
        com.yy.base.f.d(3000, r0);
    }

    private static /* synthetic */ void T(Context r9) {
        if (com.yy.base.g.b == null) goto L5;
        Context r0 = com.yy.base.g.b;
    L6:
        d0(r0);
        e = v();
        f = A(r0);
        String r1 = A(r0);
        if ("YY_FAKE_MAC".equals(r1) == false) goto L9;
        r1 = "";
    L9:
        g = r1;
        o = false;
        boolean r4 = true;
        if (N(r0) == false) goto L12;
        d = null;
        j = 0;
        boolean r5 = true;
    L27:
        if (r5 == false) goto L29;
        Y(G(r9), q(r9));
    L29:
        o = true;
        NetworkInfo r10 = h;
        if (r10 == null) goto L40;
        StringBuilder r2 = new StringBuilder();
        r2.append("onNetConnectChanged: ");
        if (r10.isConnected() == false) goto L34;
    L39:
        r2.append(r4);
        com.yy.base.a.l("NetworkUtils", r2.toString(), new Object[0]);
        return;
    L34:
        if (r10.isAvailable() == true) goto L36;
    L38:
        r4 = false;
        goto L39
    L36:
        if (r10.isConnectedOrConnecting() == false) goto L38;
    L40:
        com.yy.base.a.l("NetworkUtils", "onNetConnectChanged: false", new Object[0]);
        return;
    L12:
        int r3 = j;
        if (r3 <= 0) goto L15;
        long r7 = ((long) r3) * 5000;
    L16:
        long r8 = r7 + 5000;
        if (r3 == 0) goto L19;
        r5 = false;
    L20:
        int r6 = r3 + 1;
        j = r6;
        if (r6 < 4) goto L23;
        h = null;
        d = null;
        n();
        goto L27
    L23:
        if (com.yy.base.g.f == false) goto L25;
        com.yy.base.a.b("NetworkUtils", "get net info runnable delay: " + r8 + ", retryTimes: " + j, new Object[0]);
    L25:
        com.yy.base.f.d(r8, d);
        goto L27
    L19:
        r5 = true;
        goto L20
    L15:
        r7 = 0;
        goto L16
    L5:
        r0 = r9;
        goto L6
    }

    private static /* synthetic */ void U(final Context r1) {
        j = 0;
        Runnable r0 = d;
        if (r0 != null) goto L5;
        r0 = new f(r1);
        d = r0;
    L5:
        com.yy.base.f.e(r0);
    }

    private static /* synthetic */ void V(List r1, int r2, NetworkInfo r3) {
        Iterator r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        com.yy.base.utils.network.a r0 = (com.yy.base.utils.network.a) r4.next();
        if (r0 == null) goto L4;
        r0.a(r2, r3);
        goto L4
    }

    private static void W(final boolean r2, final NetworkInfo r3) {
        if (l.compareAndSet(!r2, r2) == false) goto L12;
        if (r == false) goto L12;
        if (m.get() == false) goto L12;
        if (o == false) goto L12;
        com.yy.base.f.e(new com.yy.base.utils.network.b(r3, r2));
    L12:
        if (r == false) goto L14;
        n();
    L14:
        m.set(true);
    }

    @MainThread
    private static void X(final Context r1) {
        com.yy.base.f.e(new e(r1));
    }

    private static void Y(final int r4, final NetworkInfo r5) {
        monitor-enter(g.class);
        final ArrayList r1 = new ArrayList(t);     // Catch: Throwable -> L11
        monitor-exit(g.class);     // Catch: Throwable -> L11
        com.yy.base.f.e(new com.yy.base.utils.network.d(r1, r4, r5));
        if (r5 == null) goto L9;
        com.yy.base.a.c("NetworkUtils", "onNetworkChange connect %d type %d!", new Object[]{Integer.valueOf(r5.isConnected() ? 1 : 0), Integer.valueOf(r5.getType())});
        return;
    L9:
        com.yy.base.a.c("NetworkUtils", "onNetworkChange connect 0 type -1!", new Object[0]);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static boolean Z(String r6) {
        Process r2 = Runtime.getRuntime().exec("ping -c 1 -w 10 " + r6);     // Catch: Throwable -> L12
        r2.waitFor();     // Catch: Throwable -> L12
        if (r2.exitValue() != 0) goto L7;
        boolean r3 = true;
    L16:
        com.yy.base.a.c("NetworkUtils", "pingHost %s result:%s", new Object[]{r6, String.valueOf(r3)});     // Catch: Throwable -> L10
    L15:
        return r3;
    L10:
        th = th;
    L14:
        com.yy.base.a.c("NetworkUtils", "Empty Catch on pingHost" + th, new Object[0]);
        goto L15
    L7:
        r3 = false;
    L12:
        th = th;
        r3 = false;
        goto L14
    }

    public static /* synthetic */ void a(NetworkInfo r0, boolean r1) {
        S(r0, r1);
    }

    private static void a0(Context r3) {
        if (c == null) goto L5;
        return;
    L5:
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new b();     // Catch: Throwable -> L11
        IntentFilter r1 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Throwable -> L11
        r3.registerReceiver(c, r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    }

    public static /* synthetic */ void b(Context r0) {
        U(r0);
    }

    public static synchronized void b0(com.yy.base.utils.network.a r2) {
        monitor-enter(g.class);
        if (r2 != null) goto L12;
    L10:
        monitor-exit(g.class);
        return;
    L12:
        t.remove(r2);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void c(Context r0) {
        T(r0);
    }

    public static void c0(boolean r0, c r1) {
        r = r0;
        s = r1;
    }

    public static /* synthetic */ void d(NetworkInfo r0, boolean r1) {
        R(r0, r1);
    }

    private static void d0(Context r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        h = r(r0);
    }

    public static /* synthetic */ void e(List r0, int r1, NetworkInfo r2) {
        V(r0, r1, r2);
    }

    static /* bridge */ /* synthetic */ AtomicBoolean f() {
        return k;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean g() {
        return l;
    }

    static /* bridge */ /* synthetic */ c h() {
        return s;
    }

    static /* bridge */ /* synthetic */ Runnable i() {
        return q;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean j() {
        return n;
    }

    static /* bridge */ /* synthetic */ NetworkInfo k(Context r0) {
        return r(r0);
    }

    static /* bridge */ /* synthetic */ void l(Context r0) {
        X(r0);
    }

    public static synchronized void m(com.yy.base.utils.network.a r3) {
        monitor-enter(g.class);
        if (r3 != null) goto L14;
    L12:
        monitor-exit(g.class);
        return;
    L14:
        List<com.yy.base.utils.network.a> r1 = t;     // Catch: Throwable -> L9
        if (r1.contains(r3) == true) goto L12;
        r1.add(r3);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private static void n() {
        if (r == false) goto L12;
        if (l.get() == true) goto L12;
        if (n.compareAndSet(false, true) == true) goto L9;
        return;
    L9:
        if (q != null) goto L16;
        a r0 = new a();
        q = r0;
        com.yy.base.f.d(5000, r0);
        return;
    L16:
        return;
    L12:
        if (l.get() == false) goto L18;
        n.compareAndSet(true, false);
        return;
    }

    public static void o() {
        if (k.compareAndSet(true, false) == false) goto L6;
        com.yy.base.a.b("NetworkUtils", "enter background", new Object[0]);
        return;
    }

    public static void p() {
        if (k.compareAndSet(false, true) == false) goto L6;
        com.yy.base.a.b("NetworkUtils", "enter foreground", new Object[0]);
        N(com.yy.base.g.b);
        n();
        return;
    }

    private static NetworkInfo q(Context r2) {
        NetworkInfo r0 = h;
        if (r0 != null) goto L6;
    L4:
        h = r(r2);
        return h;
    L6:
        if (r0.isAvailable() == false) goto L4;
        if (r0.isConnectedOrConnecting() == false) goto L4;
        return r0;
    }

    private static NetworkInfo r(Context r2) {
        if (r2 == null) goto L13;
        ConnectivityManager r3 = q1.h(r2);     // Catch: Throwable -> L7
        if (r3 == null) goto L14;
        return r3.getActiveNetworkInfo();
    L14:
        return null;
    L7:
        th = move-exception;
        com.yy.base.a.c("NetworkUtils", "error on getActiveNetworkInfo " + th, new Object[0]);
        return null;
    L13:
        return null;
    }

    public static int s(Throwable r2) {
        if (r2 != null) goto L5;
    L10:
        int r1 = 31;
    L11:
        if (r1 == 31) goto L14;
        return r1;
    L14:
        return o0.a.c(r2);
    L5:
        if ((r2 instanceof JsonParseException) == false) goto L8;
        r1 = 101;
        goto L11
    L8:
        if ((r2 instanceof NoTokenException) == false) goto L10;
        r1 = 82;
        goto L11
    }

    public static d t() {
        return i;
    }

    @Nullable
    public static String u() {
        if (e != null) goto L5;
        e = v();
        return e;
    L5:
        return e;
    }

    @Nullable
    private static String v() {
        Enumeration<NetworkInterface> r0 = NetworkInterface.getNetworkInterfaces();     // Catch: Throwable -> L14
    L4:
        if (r0.hasMoreElements() == false) goto L27;
        Enumeration<InetAddress> r1 = r0.nextElement().getInetAddresses();     // Catch: Throwable -> L14
    L7:
        if (r1.hasMoreElements() == false) goto L4;
        InetAddress r2 = r1.nextElement();     // Catch: Throwable -> L14
        if (r2.isLoopbackAddress() == true) goto L7;
        if ((r2 instanceof Inet4Address) == false) goto L7;
        return r2.getHostAddress();
    L27:
        return null;
    L14:
        th = move-exception;
        com.yy.base.a.c("NetworkUtils getLocalIpAddress:", th.toString(), new Object[0]);
        return null;
    }

    public static String w(Context r0) {
        return z(r0);
    }

    @SuppressLint({"NewApi"})
    private static String x() {
        String r2 = null;
        Enumeration<NetworkInterface> r3 = NetworkInterface.getNetworkInterfaces();     // Catch: Throwable -> L21
    L4:
        if (r3.hasMoreElements() == false) goto L6;
        NetworkInterface r4 = r3.nextElement();     // Catch: Throwable -> L21
        if (r4.getName().equalsIgnoreCase("wlan0") == false) goto L4;
        byte[] r5 = r4.getHardwareAddress();     // Catch: Throwable -> L21
        if (r5 == null) goto L4;
        if (r5.length == 0) goto L4;
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L21
        int r7 = r5.length;     // Catch: Throwable -> L21
        int r8 = 0;
    L14:
        if (r8 >= r7) goto L17;
        r6.append(p1.p("%02X:", new Object[]{Byte.valueOf(r5[r8])}));     // Catch: Throwable -> L21
        r8 = r8 + 1;     // Catch: Throwable -> L21
        goto L14
    L17:
        if (r6.length() <= 0) goto L19;
        r6.deleteCharAt(r6.length() - 1);     // Catch: Throwable -> L21
    L19:
        r2 = r6.toString();     // Catch: Throwable -> L21
        goto L4
    L6:
        return r2;
    L21:
        th = move-exception;
        com.yy.base.a.c("NetworkUtils", "exception on getMacAddr2", new Object[]{th});
        return r2;
    }

    @Deprecated
    private static String y(Context r3) {
        String r0 = null;
    L10:
        th = move-exception;
        com.yy.base.a.c("NetworkUtils", "exception on getMacAddrV23", new Object[]{th});
    L13:
        if (P(r0) == true) goto L20;
        String r4 = x();
        if (P(r4) == true) goto L17;
        return r0;
    L17:
        return r4;
    L20:
        return r0;
    L4:
        if (q1.q(r3) == null) goto L13;
        WifiInfo r5 = q1.q(r3).getConnectionInfo();     // Catch: Throwable -> L10
        if (r5 == null) goto L13;
        r0 = r5.getMacAddress();     // Catch: Throwable -> L10
        goto L13
    }

    private static String z(Context r1) {
        if (f != null) goto L5;
        f = A(r1);
        return f;
    L5:
        return f;
    }
}
