package org.chromium.net;

import android.annotation.TargetApi;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketImpl;
import java.net.URLConnection;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Enumeration;
import java.util.List;
import org.chromium.base.BuildInfo;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.CalledByNativeUnchecked;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@MainDex
class AndroidNetworkLibrary {
    private static Boolean a;
    private static Boolean b;

    public static class a {
        private static a a;

        static {
            a = new a();
        }

        public a() {
        }

        public static a a() {
            return a;
        }

        @TargetApi(23)
        public boolean b() {
            if (Build.VERSION.SDK_INT >= 23) goto L7;
            return true;
        L7:
            return org.chromium.base.compat.d.f();
        }

        @TargetApi(24)
        public boolean c(String r3) {
            if (Build.VERSION.SDK_INT >= 24) goto L7;
            return b();
        L7:
            return org.chromium.base.compat.e.a(r3);
        }
    }

    private static class b {
        private static final Method a = null;

        static {
            a = FileDescriptor.class.getMethod("setInt$", new Class[]{Integer.TYPE});     // Catch: Throwable -> L4 NoSuchMethodException -> L6
            return;
        L4:
            e = move-exception;
            throw new RuntimeException("Unable to get FileDescriptor.setInt$", e);
        }

        public static FileDescriptor a(int r5) {
            FileDescriptor r1 = new FileDescriptor();     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L8
            a.invoke(r1, new Object[]{Integer.valueOf(r5)});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L8
            return r1;
        L8:
            e = move-exception;
            throw new RuntimeException("FileDescriptor.setInt$() failed", e);
        L5:
            e = move-exception;
            throw new RuntimeException("FileDescriptor.setInt$() failed", e);
        }
    }

    private static class c extends Socket {

        private static class a extends SocketImpl {
            a(FileDescriptor r1) {
                ((SocketImpl) this).fd = r1;
            }

            @Override // java.net.SocketImpl
            protected void accept(SocketImpl r2) {
                throw new RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            protected int available() {
                throw new RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            protected void bind(InetAddress r1, int r2) {
                throw new RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            protected void close() {
            }

            @Override // java.net.SocketImpl
            protected void connect(String r1, int r2) {
                throw new RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketImpl
            protected void connect(InetAddress r1, int r2) {
                throw new RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketImpl
            protected void connect(SocketAddress r1, int r2) {
                throw new RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketImpl
            protected void create(boolean r1) {
            }

            @Override // java.net.SocketImpl
            protected InputStream getInputStream() {
                throw new RuntimeException("getInputStream not implemented");
            }

            @Override // java.net.SocketOptions
            public Object getOption(int r2) {
                throw new RuntimeException("getOption not implemented");
            }

            @Override // java.net.SocketImpl
            protected OutputStream getOutputStream() {
                throw new RuntimeException("getOutputStream not implemented");
            }

            @Override // java.net.SocketImpl
            protected void listen(int r2) {
                throw new RuntimeException("listen not implemented");
            }

            @Override // java.net.SocketImpl
            protected void sendUrgentData(int r2) {
                throw new RuntimeException("sendUrgentData not implemented");
            }

            @Override // java.net.SocketOptions
            public void setOption(int r1, Object r2) {
                throw new RuntimeException("setOption not implemented");
            }
        }

        c(FileDescriptor r2) throws IOException {
            super(new a(r2));
        }
    }

    AndroidNetworkLibrary() {
    }

    private static WifiInfo a() {
        if (c() == true) goto L5;
        Intent r0 = org.chromium.base.c.d().registerReceiver(null, new IntentFilter("android.net.wifi.STATE_CHANGE"));
        if (r0 != null) goto L25;
        return null;
    L25:
        return (WifiInfo) r0.getParcelableExtra("wifiInfo");
    L5:
        if (BuildInfo.b() == false) goto L21;
        ConnectivityManager r1 = (ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity");
        Network[] r2 = r1.getAllNetworks();
        int r3 = r2.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L19;
        NetworkCapabilities r5 = r1.getNetworkCapabilities(r2[r4]);
        if (r5 == null) goto L18;
        if (r5.hasTransport(1) == false) goto L18;
        TransportInfo r6 = org.chromium.base.compat.o.b(r5);
        if (r6 == null) goto L18;
        if ((r6 instanceof WifiInfo) == false) goto L18;
        return (WifiInfo) r6;
    L18:
        r4 = r4 + 1;
        goto L7
    L19:
        return null;
    L21:
        return ((WifiManager) org.chromium.base.c.d().getSystemService("wifi")).getConnectionInfo();
    }

    @CalledByNativeUnchecked
    public static void addTestRootCertificate(byte[] r0) throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        g0.b(r0);
    }

    private static boolean b() {
        if (a != null) goto L10;
        if (org.chromium.base.a.a(org.chromium.base.c.d(), "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) goto L7;
        boolean r0 = true;
    L8:
        a = Boolean.valueOf(r0);
        goto L10
    L7:
        r0 = false;
    L10:
        return a.booleanValue();
    }

    private static boolean c() {
        if (b != null) goto L10;
        if (org.chromium.base.a.a(org.chromium.base.c.d(), "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) != 0) goto L7;
        boolean r0 = true;
    L8:
        b = Boolean.valueOf(r0);
        goto L10
    L7:
        r0 = false;
    L10:
        return b.booleanValue();
    }

    @CalledByNativeUnchecked
    public static void clearTestRootCertificates() throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        g0.c();
    }

    @TargetApi(23)
    @CalledByNative
    public static DnsStatus getDnsStatus(Network r4) {
        if (b() == true) goto L5;
        return null;
    L5:
        ConnectivityManager r0 = (ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity");
        if (r0 != null) goto L8;
        return null;
    L8:
        if (r4 != null) goto L10;
        r4 = org.chromium.base.compat.d.a(r0);
    L10:
        if (r4 != null) goto L22;
        return null;
    L22:
        LinkProperties r5 = r0.getLinkProperties(r4);     // Catch: RuntimeException -> L21
        if (r5 != null) goto L15;
        return null;
    L15:
        List<InetAddress> r1 = r5.getDnsServers();
        String r2 = r5.getDomains();
        if (Build.VERSION.SDK_INT < 28) goto L20;
        return new DnsStatus(r1, org.chromium.base.compat.l.d(r5), org.chromium.base.compat.l.b(r5), r2);
    L20:
        return new DnsStatus(r1, false, "", r2);
    L21:
        return null;
    }

    @TargetApi(23)
    @CalledByNative
    private static boolean getIsCaptivePortal() {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return false;
    L5:
        ConnectivityManager r0 = (ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity");
        if (r0 != null) goto L8;
        return false;
    L8:
        Network r2 = org.chromium.base.compat.d.a(r0);
        if (r2 != null) goto L11;
        return false;
    L11:
        NetworkCapabilities r1 = r0.getNetworkCapabilities(r2);
        if (r1 != null) goto L14;
        return false;
    L14:
        if (r1.hasCapability(17) == false) goto L18;
        return true;
    L18:
        return false;
    }

    @CalledByNative
    private static boolean getIsRoaming() {
        NetworkInfo r0 = ((ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity")).getActiveNetworkInfo();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isRoaming();
    }

    @CalledByNative
    public static String getMimeTypeFromExtension(String r2) {
        return URLConnection.guessContentTypeFromName("foo." + r2);
    }

    @CalledByNative
    private static String getNetworkOperator() {
        return org.chromium.net.b.e().f();
    }

    @CalledByNative
    private static String getSimOperator() {
        return org.chromium.net.b.e().g();
    }

    @CalledByNative
    public static String getWifiSSID() {
        WifiInfo r0 = a();
        if (r0 == null) goto L9;
        String r1 = r0.getSSID();
        if (r1 != null) goto L7;
        return "";
    L7:
        if (r1.equals("<unknown ssid>") == true) goto L12;
        return r1;
    L12:
        return "";
    L9:
        return "";
    }

    @CalledByNative
    public static int getWifiSignalLevel(int r6) {
        if (org.chromium.base.c.d() != null) goto L6;
        return -1;
    L6:
        if (org.chromium.base.c.d().getContentResolver() != null) goto L9;
        return -1;
    L9:
        if (c() == false) goto L27;
        WifiInfo r0 = a();
        if (r0 != null) goto L13;
        return -1;
    L13:
        int r1 = r0.getRssi();
    L18:
        if (r1 != Integer.MIN_VALUE) goto L20;
        return -1;
    L20:
        int r2 = WifiManager.calculateSignalLevel(r1, r6);
        if (r2 < 0) goto L25;
        if (r2 >= r6) goto L25;
        return r2;
    L25:
        return -1;
    L27:
        Intent r3 = org.chromium.base.c.d().registerReceiver(null, new IntentFilter("android.net.wifi.RSSI_CHANGED"));     // Catch: IllegalArgumentException -> L26
        if (r3 != null) goto L17;
        return -1;
    L17:
        r1 = r3.getIntExtra("newRssi", Integer.MIN_VALUE);
        goto L18
    }

    @CalledByNative
    public static boolean haveOnlyLoopbackAddresses() {
        Enumeration<NetworkInterface> r1 = NetworkInterface.getNetworkInterfaces();     // Catch: Exception -> L17
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.hasMoreElements() == false) goto L15;
        NetworkInterface r2 = r1.nextElement();
        if (r2.isUp() == false) goto L7;
        if (r2.isLoopback() == true) goto L7;
        return false;
    L15:
        return true;
    L17:
        e = move-exception;
        org.chromium.base.h.g("AndroidNetworkLibrary", "could not get network interfaces: " + e, new Object[0]);
        return false;
    }

    @CalledByNative
    private static boolean isCleartextPermitted(String r1) {
        return a.a().c(r1);
    L5:
        return a.a().b();
    }

    @TargetApi(23)
    @CalledByNative
    private static boolean reportBadDefaultNetwork() {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return false;
    L5:
        ConnectivityManager r0 = (ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity");
        if (r0 != null) goto L8;
        return false;
    L8:
        org.chromium.base.compat.d.g(r0, null, false);
        return true;
    }

    @CalledByNative
    private static void tagSocket(int r4, int r5, int r6) throws IOException {
        int r0 = TrafficStats.getThreadStatsTag();
        if (r6 == r0) goto L6;
        TrafficStats.setThreadStatsTag(r6);
    L6:
        if (r5 == (-1)) goto L9;
        y.b(r5);
    L9:
        if (Build.VERSION.SDK_INT >= 23) goto L11;
        ParcelFileDescriptor r2 = null;
        FileDescriptor r7 = b.a(r4);
    L12:
        c r3 = new c(r7);
        TrafficStats.tagSocket(r3);
        r3.close();
        if (r2 == null) goto L15;
        r2.detachFd();
    L15:
        if (r6 == r0) goto L17;
        TrafficStats.setThreadStatsTag(r0);
    L17:
        if (r5 == (-1)) goto L20;
        y.a();
        return;
    L20:
        return;
    L11:
        r2 = ParcelFileDescriptor.adoptFd(r4);
        r7 = r2.getFileDescriptor();
        goto L12
    }

    @CalledByNative
    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] r4, String r5, String r6) {
        AndroidCertVerifyResult r7 = g0.m(r4, r5, r6);     // Catch: IllegalArgumentException -> L5 NoSuchAlgorithmException -> L7 KeyStoreException -> L9
    L11:
        r7.getStatus();
        r7.isIssuedByKnownRoot();
        int r8 = r7.getCertificateChainEncoded().length;
        return r7;
    L5:
        e = move-exception;
        org.chromium.base.h.a("AndroidNetworkLibrary", "verifyServerCertificates IllegalArgumentException", new Object[]{e});
        r7 = new AndroidCertVerifyResult(-1);
    L9:
        e = move-exception;
        org.chromium.base.h.a("AndroidNetworkLibrary", "verifyServerCertificates KeyStoreException", new Object[]{e});
        r7 = new AndroidCertVerifyResult(-1);
    L7:
        e = move-exception;
        org.chromium.base.h.a("AndroidNetworkLibrary", "verifyServerCertificates NoSuchAlgorithmException", new Object[]{e});
        r7 = new AndroidCertVerifyResult(-1);
        goto L11
    }
}
