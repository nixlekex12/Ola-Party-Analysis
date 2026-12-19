package org.chromium.net;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.ApplicationStatus;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"NewApi"})
public class NetworkChangeNotifierAutoDetect extends BroadcastReceiver {
    private static final String p = null;
    private final Looper a;
    private final Handler b;
    private final NetworkConnectivityIntentFilter c;
    private final g d;
    private final h e;
    private ConnectivityManager.NetworkCallback f;
    private c g;
    private i h;
    private e i;
    private NetworkRequest j;
    private boolean k;
    private f l;
    private boolean m;
    private boolean n;
    private boolean o;

    private static class NetworkConnectivityIntentFilter extends IntentFilter {
        NetworkConnectivityIntentFilter() {
            addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    class a implements Runnable {
        final /* synthetic */ NetworkChangeNotifierAutoDetect a;

        a(NetworkChangeNotifierAutoDetect r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkChangeNotifierAutoDetect.e(this.a) == true) goto L6;
            return;
        L6:
            if (NetworkChangeNotifierAutoDetect.c(this.a) == false) goto L9;
            NetworkChangeNotifierAutoDetect.d(this.a, false);
            return;
        L9:
            NetworkChangeNotifierAutoDetect.f(this.a);
        }
    }

    @TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    private class b extends ConnectivityManager.NetworkCallback {
        LinkProperties a;
        NetworkCapabilities b;
        final /* synthetic */ NetworkChangeNotifierAutoDetect c;

        private b(NetworkChangeNotifierAutoDetect r1) {
            this.c = r1;
        }

        /* synthetic */ b(NetworkChangeNotifierAutoDetect r1, a r2) {
            this(r1);
        }

        private f a(Network r12) {
            int r3 = -1;
            if (this.b.hasTransport(1) == false) goto L5;
        L23:
            int r6 = 1;
        L24:
            int r7 = -1;
        L26:
            return new f(true, r6, r7, String.valueOf(NetworkChangeNotifierAutoDetect.t(r12)), org.chromium.base.compat.l.d(this.a), org.chromium.base.compat.l.b(this.a));
        L5:
            if (this.b.hasTransport(5) == true) goto L23;
            if (this.b.hasTransport(0) == false) goto L14;
            NetworkInfo r0 = NetworkChangeNotifierAutoDetect.h(this.c).e(r12);
            if (r0 == null) goto L12;
            r3 = r0.getSubtype();
        L12:
            r7 = r3;
            r6 = 0;
            goto L26
        L14:
            if (this.b.hasTransport(3) == false) goto L17;
            r6 = 9;
            goto L24
        L17:
            if (this.b.hasTransport(2) == false) goto L20;
            r6 = 7;
            goto L24
        L20:
            if (this.b.hasTransport(4) == false) goto L22;
            r6 = 17;
            goto L24
        L22:
            r6 = -1;
            goto L24
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network r1) {
            this.a = null;
            this.b = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network r1, NetworkCapabilities r2) {
            this.b = r2;
            if (NetworkChangeNotifierAutoDetect.e(this.c) == true) goto L5;
            return;
        L5:
            if (this.a != null) goto L7;
            return;
        L7:
            if (this.b == null) goto L12;
            NetworkChangeNotifierAutoDetect.g(this.c, a(r1));
            return;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network r1, LinkProperties r2) {
            this.a = r2;
            if (NetworkChangeNotifierAutoDetect.e(this.c) == true) goto L5;
            return;
        L5:
            if (this.a != null) goto L7;
            return;
        L7:
            if (this.b == null) goto L12;
            NetworkChangeNotifierAutoDetect.g(this.c, a(r1));
            return;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network r9) {
            this.a = null;
            this.b = null;
            if (NetworkChangeNotifierAutoDetect.e(this.c) == false) goto L6;
            NetworkChangeNotifierAutoDetect.g(this.c, new f(false, -1, -1, null, false, ""));
            return;
        }
    }

    static class c {
        private final ConnectivityManager a;

        static {
        }

        c(Context r2) {
            this.a = (ConnectivityManager) r2.getSystemService("connectivity");
        }

        @TargetApi(21)
        private NetworkInfo g(NetworkInfo r4) {
            if (r4 != null) goto L6;
            return null;
        L6:
            if (r4.isConnected() == false) goto L9;
            return r4;
        L9:
            if (r4.getDetailedState() == NetworkInfo.DetailedState.BLOCKED) goto L12;
            return null;
        L12:
            if (ApplicationStatus.getStateForApplication() == 1) goto L14;
            return null;
        L14:
            return r4;
        }

        @TargetApi(21)
        @VisibleForTesting
        protected Network[] a() {
            Network[] r0 = this.a.getAllNetworks();
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new Network[0];
        }

        @TargetApi(21)
        int b(Network r3) {
            NetworkInfo r4 = e(r3);
            if (r4 != null) goto L5;
        L7:
            if (r4 != null) goto L9;
            return 6;
        L9:
            if (r4.isConnected() == true) goto L11;
            return 6;
        L11:
            return NetworkChangeNotifierAutoDetect.a(r4.getType(), r4.getSubtype());
        L5:
            if (r4.getType() != 17) goto L7;
            r4 = this.a.getActiveNetworkInfo();
            goto L7
        }

        @TargetApi(21)
        Network c() {
            if (Build.VERSION.SDK_INT < 23) goto L7;
            Network r0 = org.chromium.base.compat.d.a(this.a);
            if (r0 == null) goto L8;
            return r0;
        L8:
            NetworkInfo r2 = this.a.getActiveNetworkInfo();
            if (r2 != null) goto L11;
            return null;
        L11:
            Network[] r1 = NetworkChangeNotifierAutoDetect.b(this, null);
            int r3 = r1.length;
            int r4 = 0;
        L12:
            if (r4 >= r3) goto L21;
            Network r5 = r1[r4];
            NetworkInfo r6 = e(r5);
            if (r6 == null) goto L20;
            if (r6.getType() != r2.getType()) goto L18;
        L19:
            r0 = r5;
            goto L20
        L18:
            if (r6.getType() == 17) goto L19;
        L20:
            r4 = r4 + 1;
            goto L12
        L21:
            return r0;
        L7:
            r0 = null;
            goto L8
        }

        @TargetApi(21)
        @VisibleForTesting
        protected NetworkCapabilities d(Network r2) {
            return this.a.getNetworkCapabilities(r2);
        }

        public NetworkInfo e(Network r2) {
            return this.a.getNetworkInfo(r2);
        L4:
            return this.a.getNetworkInfo(r2);
        L6:
            return null;
        }

        f f(i r19) {
            if (Build.VERSION.SDK_INT < 23) goto L5;
            Network r1 = c();
            NetworkInfo r2 = org.chromium.base.compat.d.d(this.a, r1);
        L6:
            NetworkInfo r3 = g(r2);
            if (r3 == null) goto L9;
            if (r1 == null) goto L18;
            DnsStatus r4 = AndroidNetworkLibrary.getDnsStatus(r1);
            if (r4 != null) goto L16;
            return new f(true, r3.getType(), r3.getSubtype(), String.valueOf(NetworkChangeNotifierAutoDetect.t(r1)), false, "");
        L16:
            return new f(true, r3.getType(), r3.getSubtype(), String.valueOf(NetworkChangeNotifierAutoDetect.t(r1)), r4.getPrivateDnsActive(), r4.getPrivateDnsServerName());
        L18:
            if (r3.getType() != 1) goto L28;
            if (r3.getExtraInfo() == null) goto L26;
            if ("".equals(r3.getExtraInfo()) == true) goto L26;
            return new f(true, r3.getType(), r3.getSubtype(), r3.getExtraInfo(), false, "");
        L26:
            return new f(true, r3.getType(), r3.getSubtype(), r19.b(), false, "");
        L28:
            return new f(true, r3.getType(), r3.getSubtype(), null, false, "");
        L9:
            return new f(false, -1, -1, null, false, "");
        L5:
            r2 = this.a.getActiveNetworkInfo();
            r1 = null;
            goto L6
        }

        @TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
        void h(ConnectivityManager.NetworkCallback r2, Handler r3) {
            org.chromium.base.compat.i.c(this.a, r2, r3);
        }

        @TargetApi(21)
        void i(NetworkRequest r3, ConnectivityManager.NetworkCallback r4, Handler r5) {
            if (Build.VERSION.SDK_INT < 26) goto L5;
            org.chromium.base.compat.i.d(this.a, r3, r4, r5);
            return;
        L5:
            this.a.registerNetworkCallback(r3, r4);
        }

        @TargetApi(21)
        void j(ConnectivityManager.NetworkCallback r2) {
            this.a.unregisterNetworkCallback(r2);
        }

        @TargetApi(21)
        @VisibleForTesting
        protected boolean k(Network r3) {
            Socket r0 = new Socket();
            org.chromium.base.n r1 = org.chromium.base.n.a();     // Catch: Throwable -> L17 IOException -> L20
            r3.bindSocket(r0);     // Catch: Throwable -> L10
            if (r1 == null) goto L30;
            r1.close();     // Catch: Throwable -> L17 IOException -> L20
        L30:
            r0.close();     // Catch: IOException -> L23
            return true;
        L37:
            return true;
        L10:
            th = move-exception;
            if (r1 != null) goto L32;
        L16:
            throw th;     // Catch: Throwable -> L17 IOException -> L20
        L32:
            r1.close();     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L17 IOException -> L20
        L17:
            th = move-exception;
            r0.close();     // Catch: IOException -> L24
        L19:
            throw th;
        L34:
            r0.close();     // Catch: IOException -> L25
        L22:
            return false;
        }
    }

    @TargetApi(21)
    private class d extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ NetworkChangeNotifierAutoDetect a;

        private d(NetworkChangeNotifierAutoDetect r1) {
            this.a = r1;
        }

        /* synthetic */ d(NetworkChangeNotifierAutoDetect r1, a r2) {
            this(r1);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network r1) {
            if (NetworkChangeNotifierAutoDetect.e(this.a) == false) goto L6;
            NetworkChangeNotifierAutoDetect.f(this.a);
            return;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network r1, LinkProperties r2) {
            onAvailable(null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network r1) {
            onAvailable(null);
        }
    }

    @TargetApi(21)
    private class e extends ConnectivityManager.NetworkCallback {
        private Network a;
        final /* synthetic */ NetworkChangeNotifierAutoDetect b;

        class a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ int b;
            final /* synthetic */ boolean c;
            final /* synthetic */ e d;

            a(e r1, long r2, int r4, boolean r5) {
                this.d = r1;
                this.a = r2;
                this.b = r4;
                this.c = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.i(this.d.b).d(this.a, this.b);
                if (this.c == false) goto L6;
                NetworkChangeNotifierAutoDetect.i(this.d.b).a(this.b);
                NetworkChangeNotifierAutoDetect.i(this.d.b).f(new long[]{this.a});
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ int b;
            final /* synthetic */ e c;

            b(e r1, long r2, int r4) {
                this.c = r1;
                this.a = r2;
                this.b = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.i(this.c.b).d(this.a, this.b);
            }
        }

        class c implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ e b;

            c(e r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.i(this.b.b).b(this.a);
            }
        }

        class d implements Runnable {
            final /* synthetic */ Network a;
            final /* synthetic */ e b;

            d(e r1, Network r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.i(this.b.b).c(NetworkChangeNotifierAutoDetect.t(this.a));
            }
        }

        /* JADX INFO: renamed from: org.chromium.net.NetworkChangeNotifierAutoDetect$e$e, reason: collision with other inner class name */
        class RunnableC2820e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ e b;

            RunnableC2820e(e r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect.i(this.b.b).a(this.a);
            }
        }

        static {
        }

        private e(NetworkChangeNotifierAutoDetect r1) {
            this.b = r1;
        }

        /* synthetic */ e(NetworkChangeNotifierAutoDetect r1, a r2) {
            this(r1);
        }

        private boolean a(Network r2, NetworkCapabilities r3) {
            if (r3 != null) goto L4;
            r3 = NetworkChangeNotifierAutoDetect.h(this.b).d(r2);
        L4:
            if (r3 != null) goto L6;
        L11:
            return true;
        L6:
            if (r3.hasTransport(4) == true) goto L8;
        L10:
            return false;
        L8:
            if (NetworkChangeNotifierAutoDetect.h(this.b).k(r2) == true) goto L10;
            goto L10
        }

        private boolean b(Network r2, NetworkCapabilities r3) {
            if (c(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (a(r2, r3) == true) goto L8;
            return false;
        }

        private boolean c(Network r2) {
            Network r0 = this.a;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.equals(r2) == true) goto L7;
            return true;
        }

        void d() {
            Network[] r0 = NetworkChangeNotifierAutoDetect.b(NetworkChangeNotifierAutoDetect.h(this.b), null);
            this.a = null;
            if (r0.length != 1) goto L10;
            NetworkCapabilities r1 = NetworkChangeNotifierAutoDetect.h(this.b).d(r0[0]);
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.hasTransport(4) == false) goto L12;
            this.a = r0[0];
            return;
        L12:
            return;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network r8) {
            NetworkCapabilities r0 = NetworkChangeNotifierAutoDetect.h(this.b).d(r8);
            if (b(r8, r0) == false) goto L6;
            return;
        L6:
            if (r0.hasTransport(4) == false) goto L12;
            Network r1 = this.a;
            if (r1 != null) goto L10;
        L11:
            boolean r6 = true;
        L13:
            if (r6 == false) goto L15;
            this.a = r8;
        L15:
            long r3 = NetworkChangeNotifierAutoDetect.t(r8);
            int r5 = NetworkChangeNotifierAutoDetect.h(this.b).b(r8);
            NetworkChangeNotifierAutoDetect.j(this.b, new a(this, r3, r5, r6));
            return;
        L10:
            if (r8.equals(r1) == false) goto L11;
        L12:
            r6 = false;
            goto L13
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network r4, NetworkCapabilities r5) {
            if (b(r4, r5) == false) goto L5;
            return;
        L5:
            long r0 = NetworkChangeNotifierAutoDetect.t(r4);
            int r6 = NetworkChangeNotifierAutoDetect.h(this.b).b(r4);
            NetworkChangeNotifierAutoDetect.j(this.b, new b(this, r0, r6));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network r3, int r4) {
            if (b(r3, null) == false) goto L5;
            return;
        L5:
            long r5 = NetworkChangeNotifierAutoDetect.t(r3);
            NetworkChangeNotifierAutoDetect.j(this.b, new c(this, r5));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network r4) {
            if (c(r4) == false) goto L5;
            return;
        L5:
            NetworkChangeNotifierAutoDetect.j(this.b, new d(this, r4));
            if (this.a == null) goto L13;
            this.a = null;
            Network[] r5 = NetworkChangeNotifierAutoDetect.b(NetworkChangeNotifierAutoDetect.h(this.b), r4);
            int r0 = r5.length;
            int r1 = 0;
        L8:
            if (r1 >= r0) goto L10;
            onAvailable(r5[r1]);
            r1 = r1 + 1;
            goto L8
        L10:
            int r6 = this.b.q().b();
            NetworkChangeNotifierAutoDetect.j(this.b, new RunnableC2820e(this, r6));
            return;
        }
    }

    public static class f {
        private final boolean a;
        private final int b;
        private final int c;
        private final String d;
        private final boolean e;
        private final String f;

        public f(boolean r1, int r2, int r3, String r4, boolean r5, String r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            this.d = r4;
            this.e = r5;
            if (r6 != null) goto L8;
            r6 = "";
        L8:
            this.f = r6;
        }

        public int a() {
            if (g() == true) goto L6;
            return 1;
        L6:
            int r0 = e();
            if (r0 == 0) goto L12;
            if (r0 == 4) goto L12;
            if (r0 == 5) goto L12;
            return 0;
        L12:
            switch(d()) {
                case 1: goto L40;
                case 2: goto L38;
                case 3: goto L36;
                case 4: goto L35;
                case 5: goto L33;
                case 6: goto L31;
                case 7: goto L29;
                case 8: goto L27;
                case 9: goto L25;
                case 10: goto L23;
                case 11: goto L22;
                case 12: goto L20;
                case 13: goto L18;
                case 14: goto L16;
                case 15: goto L14;
                default: goto L13;
            };
        L13:
            return 0;
        L14:
            return 17;
        L16:
            return 16;
        L18:
            return 18;
        L20:
            return 13;
        L22:
            return 4;
        L23:
            return 12;
        L25:
            return 15;
        L27:
            return 14;
        L29:
            return 6;
        L31:
            return 11;
        L33:
            return 10;
        L35:
            return 5;
        L36:
            return 9;
        L38:
            return 8;
        L40:
            return 7;
        }

        public int b() {
            if (g() == true) goto L7;
            return 6;
        L7:
            return NetworkChangeNotifierAutoDetect.a(e(), d());
        }

        public String c() {
            return this.d;
        }

        public int d() {
            return this.c;
        }

        public int e() {
            return this.b;
        }

        public String f() {
            return this.f;
        }

        public boolean g() {
            return this.a;
        }

        public boolean h() {
            return this.e;
        }
    }

    public interface g {
        void a(int r1);

        void b(long r1);

        void c(long r1);

        void d(long r1, int r3);

        void e(int r1);

        void f(long[] r1);
    }

    public static abstract class h {
        private NetworkChangeNotifierAutoDetect a;

        static {
        }

        public h() {
        }

        protected abstract void a();

        protected void b(NetworkChangeNotifierAutoDetect r1) {
            this.a = r1;
        }

        protected final void c() {
            this.a.v();
        }

        protected final void d() {
            this.a.y();
        }
    }

    static class i {
        private final Context a;
        private final Object b;

        @GuardedBy
        private boolean c;

        @GuardedBy
        private boolean d;

        @GuardedBy
        private WifiManager e;

        static {
        }

        i(Context r2) {
            this.b = new Object();
            this.a = r2;
        }

        @GuardedBy
        private WifiInfo a() {
            return this.e.getConnectionInfo();
        L4:
            return this.e.getConnectionInfo();
        L6:
            return null;
        }

        @GuardedBy
        @SuppressLint({"WifiManagerPotentialLeak"})
        private boolean c() {
            if (this.c == false) goto L7;
            return this.d;
        L7:
            if (this.a.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", this.a.getPackageName()) != 0) goto L9;
            boolean r0 = true;
        L10:
            this.d = r0;
            if (r0 == false) goto L13;
            WifiManager r1 = (WifiManager) this.a.getSystemService("wifi");
        L14:
            this.e = r1;
            this.c = true;
            return this.d;
        L13:
            r1 = null;
            goto L14
        L9:
            r0 = false;
            goto L10
        }

        String b() {
            Object r0 = this.b;
            monitor-enter(r0);
        L17:
            th = move-exception;
            throw th;
        L5:
            if (c() == false) goto L14;
            WifiInfo r1 = a();     // Catch: Throwable -> L17
            if (r1 == null) goto L12;
            String r2 = r1.getSSID();     // Catch: Throwable -> L17
            monitor-exit(r0);     // Catch: Throwable -> L17
            return r2;
        L12:
            monitor-exit(r0);     // Catch: Throwable -> L17
            return "";
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L17
            return AndroidNetworkLibrary.getWifiSSID();
        }
    }

    static {
        p = NetworkChangeNotifierAutoDetect.class.getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(21)
    public NetworkChangeNotifierAutoDetect(g r4, h r5) {
        Looper r0 = Looper.myLooper();
        this.a = r0;
        this.b = new Handler(r0);
        this.d = r4;
        this.g = new c(org.chromium.base.c.d());
        int r6 = Build.VERSION.SDK_INT;
        if (r6 >= 23) goto L5;
        this.h = new i(org.chromium.base.c.d());
    L5:
        d r1 = null;
        Object[] r2 = 0;
        Object[] r3 = 0;
        this.i = new e(this, 0 == true ? 1 : 0);
        this.j = new NetworkRequest.Builder().addCapability(12).removeCapability(15).build();
        if (r6 < 30) goto L9;
        this.f = new b(this, r3 == true ? 1 : 0);
    L12:
        this.l = q();
        this.c = new NetworkConnectivityIntentFilter();
        this.m = false;
        this.n = false;
        this.e = r5;
        r5.b(this);
        this.n = true;
        return;
    L9:
        if (r6 < 28) goto L11;
        r1 = new d(this, r2 == true ? 1 : 0);
    L11:
        this.f = r1;
        goto L12
    }

    static /* synthetic */ int a(int r0, int r1) {
        return n(r0, r1);
    }

    static /* synthetic */ Network[] b(c r0, Network r1) {
        return p(r0, r1);
    }

    static /* synthetic */ boolean c(NetworkChangeNotifierAutoDetect r0) {
        return r0.m;
    }

    static /* synthetic */ boolean d(NetworkChangeNotifierAutoDetect r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean e(NetworkChangeNotifierAutoDetect r0) {
        return r0.k;
    }

    static /* synthetic */ void f(NetworkChangeNotifierAutoDetect r0) {
        r0.l();
    }

    static /* synthetic */ void g(NetworkChangeNotifierAutoDetect r0, f r1) {
        r0.m(r1);
    }

    static /* synthetic */ c h(NetworkChangeNotifierAutoDetect r0) {
        return r0.g;
    }

    static /* synthetic */ g i(NetworkChangeNotifierAutoDetect r0) {
        return r0.d;
    }

    static /* synthetic */ void j(NetworkChangeNotifierAutoDetect r0, Runnable r1) {
        r0.x(r1);
    }

    private void k() {
        if (org.chromium.build.a.a == true) goto L5;
        return;
    L5:
        if (u() == false) goto L8;
        return;
    L8:
        throw new IllegalStateException("Must be called on NetworkChangeNotifierAutoDetect thread.");
    }

    private void l() {
        m(q());
    }

    private void m(f r3) {
        if (r3.b() == this.l.b()) goto L5;
    L10:
        this.d.a(r3.b());
    L12:
        if (r3.b() == this.l.b()) goto L14;
    L15:
        this.d.e(r3.a());
    L16:
        this.l = r3;
        return;
    L14:
        if (r3.a() == this.l.a()) goto L16;
    L5:
        if (r3.c().equals(this.l.c()) == false) goto L10;
        if (r3.h() != this.l.h()) goto L10;
        if (r3.f().equals(this.l.f()) == true) goto L12;
        goto L10
    }

    private static int n(int r4, int r5) {
        if (r4 == 0) goto L21;
        if (r4 == 1) goto L18;
        if (r4 == 4) goto L21;
        if (r4 == 5) goto L21;
        if (r4 != 6) goto L11;
        return 5;
    L11:
        if (r4 != 7) goto L13;
        return 7;
    L13:
        if (r4 == 9) goto L15;
        return 0;
    L15:
        return 1;
    L18:
        return 2;
    L21:
        if (r5 == 20) goto L28;
        switch(r5) {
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
            case 13: goto L24;
            case 14: goto L25;
            case 15: goto L25;
            default: goto L23;
        };
    L23:
        return 0;
    L24:
        return 5;
    L25:
        return 4;
    L26:
        return 3;
    L28:
        return 8;
    }

    @TargetApi(21)
    private static Network[] p(c r8, Network r9) {
        Network[] r0 = r8.a();
        int r1 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r1) goto L21;
        Network r5 = r0[r3];
        if (r5.equals(r9) == true) goto L19;
        NetworkCapabilities r6 = r8.d(r5);
        if (r6 == null) goto L19;
        if (r6.hasCapability(12) == false) goto L19;
        if (r6.hasTransport(4) == true) goto L15;
        r0[r4] = r5;
        r4 = r4 + 1;
        goto L19
    L15:
        if (r8.k(r5) == false) goto L19;
        return new Network[]{r5};
    L19:
        r3 = r3 + 1;
        goto L3
    L21:
        return (Network[]) Arrays.copyOf(r0, r4);
    }

    @TargetApi(21)
    public static long t(Network r2) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return org.chromium.base.compat.d.c(r2);
    L7:
        return Integer.parseInt(r2.toString());
    }

    private boolean u() {
        if (this.a != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    private void x(Runnable r2) {
        if (u() == false) goto L5;
        r2.run();
        return;
    L5:
        this.b.post(r2);
    }

    public void o() {
        k();
        this.e.a();
        y();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r1, Intent r2) {
        x(new a(this));
    }

    public f q() {
        return this.g.f(this.h);
    }

    public long r() {
        Network r0 = this.g.c();
        if (r0 != null) goto L6;
        return -1;
    L6:
        return t(r0);
    }

    public long[] s() {
        Network[] r0 = p(this.g, null);
        long[] r1 = new long[r0.length * 2];
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L5;
        Network r5 = r0[r3];
        int r6 = r4 + 1;
        r1[r4] = t(r5);
        r4 = r6 + 1;
        r1[r6] = this.g.b(r5);
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    public void v() {
        k();
        if (this.k == false) goto L7;
        l();
        return;
    L7:
        if (this.n == false) goto L9;
        l();
    L9:
        ConnectivityManager.NetworkCallback r0 = this.f;
        if (r0 != null) goto L39;
    L14:
        int r2 = 0;
        if (this.f == null) goto L17;
    L21:
        this.k = true;
        e r1 = this.i;
        if (r1 == null) goto L42;
        r1.d();
        this.g.i(this.j, this.i, this.b);     // Catch: RuntimeException -> L26
    L28:
        if (this.o == false) goto L30;
        return;
    L30:
        if (this.n == false) goto L44;
        Network[] r3 = p(this.g, null);
        long[] r4 = new long[r3.length];
    L33:
        if (r2 >= r3.length) goto L35;
        r4[r2] = t(r3[r2]);
        r2 = r2 + 1;
        goto L33
    L35:
        this.d.f(r4);
        return;
    L44:
        return;
    L26:
        this.o = true;
        this.i = null;
        goto L28
    L42:
        return;
    L17:
        if (org.chromium.base.c.d().registerReceiver(this, this.c) == null) goto L19;
        boolean r5 = true;
    L20:
        this.m = r5;
        goto L21
    L19:
        r5 = false;
        goto L20
    L39:
        this.g.h(r0, this.b);     // Catch: RuntimeException -> L13
    L13:
        this.f = null;
        goto L14
    }

    public boolean w() {
        return this.o;
    }

    public void y() {
        k();
        if (this.k == true) goto L5;
        return;
    L5:
        this.k = false;
        e r0 = this.i;
        if (r0 == null) goto L8;
        this.g.j(r0);
    L8:
        ConnectivityManager.NetworkCallback r1 = this.f;
        if (r1 == null) goto L11;
        this.g.j(r1);
        return;
    L11:
        org.chromium.base.c.d().unregisterReceiver(this);
    }
}
