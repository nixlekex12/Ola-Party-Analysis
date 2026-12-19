package org.chromium.net;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@MainDex
public class g0 {
    private static CertificateFactory a;
    private static d b;
    private static c c;
    private static d d;
    private static KeyStore e;
    private static KeyStore f;
    private static File g;
    private static Set<Pair<X500Principal, PublicKey>> h;
    private static boolean i;
    private static final Object j = null;
    private static final char[] k = null;

    static /* synthetic */ class a {
    }

    interface b {
        void a();
    }

    private static final class c extends BroadcastReceiver {
        private c() {
        }

        /* synthetic */ c(a r1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r6, Intent r7) {
            if (Build.VERSION.SDK_INT >= 26) goto L5;
            boolean r8 = "android.security.STORAGE_CHANGED".equals(r7.getAction());
        L17:
            if (r8 == false) goto L29;
            g0.a();     // Catch: NoSuchAlgorithmException -> L20 KeyStoreException -> L22 CertificateException -> L24
        L32:
            return;
        L22:
            e = move-exception;
            org.chromium.base.h.a("X509Util", "Unable to reload the default TrustManager", new Object[]{e});
            return;
        L20:
            e = move-exception;
            org.chromium.base.h.a("X509Util", "Unable to reload the default TrustManager", new Object[]{e});
            return;
        L24:
            e = move-exception;
            org.chromium.base.h.a("X509Util", "Unable to reload the default TrustManager", new Object[]{e});
            return;
        L29:
            return;
        L5:
            if ("android.security.action.KEYCHAIN_CHANGED".equals(r7.getAction()) == false) goto L7;
        L15:
            r8 = true;
            goto L17
        L7:
            if ("android.security.action.TRUST_STORE_CHANGED".equals(r7.getAction()) == true) goto L15;
            if ("android.security.action.KEY_ACCESS_CHANGED".equals(r7.getAction()) == true) goto L12;
        L14:
            r8 = false;
            goto L17
        L12:
            if (r7.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false) == true) goto L14;
            goto L14
        }
    }

    private interface d {
        List<X509Certificate> a(X509Certificate[] r1, String r2, String r3) throws CertificateException;
    }

    private static final class e implements d {
        private final X509TrustManagerExtensions a;

        @SuppressLint({"NewApi"})
        public e(X509TrustManager r2) {
            this.a = new X509TrustManagerExtensions(r2);
        }

        @Override // org.chromium.net.g0.d
        @SuppressLint({"NewApi"})
        public List<X509Certificate> a(X509Certificate[] r2, String r3, String r4) throws CertificateException {
            return this.a.checkServerTrusted(r2, r3, r4);
        L4:
            e = move-exception;
            org.chromium.base.h.a("X509Util", "checkServerTrusted() unexpectedly threw: %s", new Object[]{e});
            throw new CertificateException(e);
        }
    }

    static {
        j = new Object();
        k = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    static /* synthetic */ void a() throws KeyStoreException, NoSuchAlgorithmException, CertificateException {
        j();
    }

    public static void b(byte[] r4) throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        f();
        X509Certificate r5 = d(r4);
        Object r0 = j;
        monitor-enter(r0);
        e.setCertificateEntry("root_cert_" + Integer.toString(e.size()), r5);     // Catch: Throwable -> L7
        k();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void c() throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        f();
        Object r0 = j;
        monitor-enter(r0);
        e.load(null);     // Catch: Throwable -> L6 IOException -> L12
        k();     // Catch: Throwable -> L6 IOException -> L12
    L6:
        th = move-exception;
        throw th;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L6
    }

    public static X509Certificate d(byte[] r2) throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        f();
        return (X509Certificate) a.generateCertificate(new ByteArrayInputStream(r2));
    }

    private static d e(KeyStore r8) throws KeyStoreException, NoSuchAlgorithmException {
        TrustManagerFactory r1 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r1.init(r8);
        TrustManager[] r2 = r1.getTrustManagers();     // Catch: RuntimeException -> L15
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L13;
        TrustManager r5 = r2[r4];
        if ((r5 instanceof X509TrustManager) == false) goto L12;
        return new e((X509TrustManager) r5);
    L10:
        e = move-exception;
        org.chromium.base.h.a("X509Util", "Error creating trust manager (" + r5.getClass().getName() + "): " + e, new Object[0]);
    L12:
        r4 = r4 + 1;
        goto L5
    L13:
        org.chromium.base.h.a("X509Util", "Could not find suitable trust manager", new Object[0]);
        return null;
    L15:
        e = move-exception;
        org.chromium.base.h.a("X509Util", "TrustManagerFactory.getTrustManagers() unexpectedly threw: %s", new Object[]{e});
        throw new KeyStoreException(e);
    }

    private static void f() throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        Object r0 = j;
        monitor-enter(r0);
        g();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void g() throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        if (a != null) goto L5;
        a = CertificateFactory.getInstance("X.509");
    L5:
        a r1 = null;
        if (b != null) goto L9;
        b = e(null);
    L9:
        if (i == true) goto L15;
        KeyStore r0 = KeyStore.getInstance("AndroidCAStore");     // Catch: KeyStoreException -> L35
        f = r0;     // Catch: KeyStoreException -> L35
        r0.load(null);     // Catch: IOException -> L34 KeyStoreException -> L35
    L12:
        g = new File(System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");     // Catch: KeyStoreException -> L35
    L13:
        i = true;
    L15:
        if (h != null) goto L18;
        h = new HashSet();
    L18:
        if (e != null) goto L24;
        KeyStore r2 = KeyStore.getInstance(KeyStore.getDefaultType());
        e = r2;
        r2.load(null);     // Catch: IOException -> L22
    L24:
        if (d != null) goto L27;
        d = e(e);
    L27:
        if (c != null) goto L42;
        c = new c(r1);
        IntentFilter r3 = new IntentFilter();
        if (Build.VERSION.SDK_INT < 26) goto L31;
        r3.addAction("android.security.action.KEYCHAIN_CHANGED");
        r3.addAction("android.security.action.KEY_ACCESS_CHANGED");
        String r4 = "android.security.action.TRUST_STORE_CHANGED";
    L32:
        r3.addAction(r4);
        org.chromium.base.c.d().registerReceiver(c, r3);
        return;
    L31:
        r4 = "android.security.STORAGE_CHANGED";
        goto L32
    }

    private static String h(X500Principal r6) throws NoSuchAlgorithmException {
        byte[] r7 = MessageDigest.getInstance("MD5").digest(r6.getEncoded());
        char[] r0 = new char[8];
        int r1 = 0;
    L4:
        if (r1 >= 4) goto L7;
        int r2 = r1 * 2;
        char[] r3 = k;
        byte r4 = r7[3 - r1];
        r0[r2] = r3[(r4 >> 4) & 15];
        r0[r2 + 1] = r3[r4 & 15];
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r0);
    }

    private static boolean i(X509Certificate r9) throws NoSuchAlgorithmException, KeyStoreException {
        if (f != null) goto L5;
        return false;
    L5:
        Pair<X500Principal, PublicKey> r0 = new Pair(r9.getSubjectX500Principal(), r9.getPublicKey());
        if (h.contains(r0) == false) goto L8;
        return true;
    L8:
        String r2 = h(r9.getSubjectX500Principal());
        int r4 = 0;
    L9:
        String r5 = r2 + '.' + r4;
        if (new File(g, r5).exists() == false) goto L11;
        Certificate r6 = f.getCertificate("system:" + r5);
        if (r6 == null) goto L24;
        if ((r6 instanceof X509Certificate) == true) goto L18;
        org.chromium.base.h.a("X509Util", "Anchor " + r5 + " not an X509Certificate: " + r6.getClass().getName(), new Object[0]);
        goto L24
    L18:
        X509Certificate r7 = (X509Certificate) r6;
        if (r9.getSubjectX500Principal().equals(r7.getSubjectX500Principal()) == false) goto L24;
        if (r9.getPublicKey().equals(r7.getPublicKey()) == false) goto L24;
        h.add(r0);
        return true;
    L24:
        r4 = r4 + 1;
        goto L9
    L11:
        return false;
    }

    private static void j() throws KeyStoreException, NoSuchAlgorithmException, CertificateException {
        Object r0 = j;
        monitor-enter(r0);
        b = null;     // Catch: Throwable -> L9
        h = null;     // Catch: Throwable -> L9
        g();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        h0.b().a();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private static void k() throws KeyStoreException, NoSuchAlgorithmException {
        d = e(e);
    }

    static boolean l(X509Certificate r4) throws CertificateException {
        List<String> r5 = r4.getExtendedKeyUsage();     // Catch: NullPointerException -> L20
        if (r5 != null) goto L7;
        return true;
    L7:
        Iterator<String> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L19;
        String r2 = r6.next();
        if (r2.equals("1.3.6.1.5.5.7.3.1") == true) goto L18;
        if (r2.equals("2.5.29.37.0") == true) goto L18;
        if (r2.equals("2.16.840.1.113730.4.1") == true) goto L18;
        if (r2.equals("1.3.6.1.4.1.311.10.3.3") == false) goto L9;
    L18:
        return true;
    L19:
        return false;
    }

    public static AndroidCertVerifyResult m(byte[][] r8, String r9, String r10) throws KeyStoreException, NoSuchAlgorithmException {
        if (r8 == null) goto L58;
        if (r8.length == 0) goto L58;
        if (r8[0] == null) goto L58;
        f();     // Catch: CertificateException -> L55
        ArrayList r2 = new ArrayList();
        r2.add(d(r8[0]));     // Catch: CertificateException -> L53
        int r4 = 1;
    L13:
        if (r4 >= r8.length) goto L18;
        r2.add(d(r8[r4]));     // Catch: CertificateException -> L16
    L17:
        r4 = r4 + 1;
    L16:
        org.chromium.base.h.g("X509Util", "intermediate " + r4 + " failed parsing", new Object[0]);
        goto L17
    L18:
        X509Certificate[] r11 = (X509Certificate[]) r2.toArray(new X509Certificate[r2.size()]);
        r11[0].checkValidity();     // Catch: CertificateException -> L47 CertificateNotYetValidException -> L49 CertificateExpiredException -> L51
        if (l(r11[0]) == true) goto L23;
        return new AndroidCertVerifyResult(-6);
    L23:
        Object r3 = j;
        monitor-enter(r3);
        d r5 = b;     // Catch: Throwable -> L44
        if (r5 != null) goto L62;
        AndroidCertVerifyResult r12 = new AndroidCertVerifyResult(-1);     // Catch: Throwable -> L44
        monitor-exit(r3);     // Catch: Throwable -> L44
        return r12;
    L62:
        List<X509Certificate> r13 = r5.a(r11, r9, r10);     // Catch: CertificateException -> L32 Throwable -> L44
    L35:
        if (r13.size() <= 0) goto L37;
        boolean r14 = i(r13.get(r13.size() - 1));     // Catch: Throwable -> L44
    L38:
        AndroidCertVerifyResult r15 = new AndroidCertVerifyResult(0, r14, r13);     // Catch: Throwable -> L44
        monitor-exit(r3);     // Catch: Throwable -> L44
        return r15;
    L37:
        r14 = false;
    L32:
        e = move-exception;
        r13 = d.a(r11, r9, r10);     // Catch: CertificateException -> L41 Throwable -> L44
    L41:
        org.chromium.base.h.e("X509Util", "Failed to validate the certificate chain, error: " + e.getMessage(), new Object[0]);     // Catch: Throwable -> L44
        return new AndroidCertVerifyResult(-2);
    L44:
        th = move-exception;
        throw th;
    L52:
        return new AndroidCertVerifyResult(-3);
    L50:
        return new AndroidCertVerifyResult(-4);
    L48:
        return new AndroidCertVerifyResult(-1);
    L54:
        return new AndroidCertVerifyResult(-5);
    L56:
        return new AndroidCertVerifyResult(-1);
    L58:
        throw new IllegalArgumentException("Expected non-null and non-empty certificate chain passed as |certChain|. |certChain|=" + Arrays.deepToString(r8));
    }
}
