package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.f;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class SecureX509TrustManager implements X509TrustManager {
    private static final String c = null;
    protected List<X509TrustManager> a;
    private X509Certificate[] b;

    static {
        c = SecureX509TrustManager.class.getSimpleName();
    }

    public SecureX509TrustManager(Context r2) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, IllegalArgumentException {
        this(r2, false);
    }

    public SecureX509TrustManager(Context r2, boolean r3) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.a = new ArrayList();
        if (r2 == null) goto L13;
        com.huawei.secure.android.common.ssl.util.c.a(r2);
        if (r3 == false) goto L7;
        a();
    L7:
        a(r2);
        if (this.a.isEmpty() == true) goto L11;
        return;
    L11:
        throw new CertificateException("X509TrustManager is empty");
    L13:
        throw new IllegalArgumentException("context is null");
    }

    public SecureX509TrustManager(InputStream r2, String r3) throws IllegalArgumentException {
        this.a = new ArrayList();
        a(r2, r3);
    }

    public SecureX509TrustManager(InputStream r2, String r3, boolean r4) throws IllegalArgumentException {
        this.a = new ArrayList();
        if (r4 == false) goto L5;
        a();
    L5:
        a(r2, r3);
    }

    public SecureX509TrustManager(String r2) throws IllegalArgumentException, FileNotFoundException {
        this(r2, false);
    }

    public SecureX509TrustManager(String r2, boolean r3) throws IllegalArgumentException, FileNotFoundException {
        this.a = new ArrayList();
        FileInputStream r0 = new FileInputStream(r2);     // Catch: Throwable -> L11
        a(r0, "");     // Catch: Throwable -> L9
        f.a(r0);
        if (r3 == false) goto L19;
        a();
        return;
    L19:
        return;
    L9:
        th = th;
    L13:
        f.a(r0);
        throw th;
    L11:
        th = th;
        r0 = null;
        goto L13
    }

    private void a() {
        g.c(c, "loadSystemCA");
        long r0 = System.currentTimeMillis();
        KeyStore r2 = KeyStore.getInstance("AndroidCAStore");     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
        r2.load(null, null);     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
        TrustManagerFactory r3 = TrustManagerFactory.getInstance("X509");     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
        r3.init(r2);     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
        TrustManager[] r4 = r3.getTrustManagers();     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
        int r5 = 0;
    L5:
        if (r5 >= r4.length) goto L18;
        TrustManager r6 = r4[r5];     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
        if ((r6 instanceof X509TrustManager) == false) goto L9;
        this.a.add((X509TrustManager) r6);     // Catch: NoSuchAlgorithmException -> L10 Throwable -> L12 CertificateException -> L14 KeyStoreException -> L16
    L9:
        r5 = r5 + 1;
    L18:
        g.a(c, "loadSystemCA: cost : " + (System.currentTimeMillis() - r0) + " ms");
        return;
    L12:
        e = move-exception;
        g.b(c, "loadSystemCA: exception : " + e.getMessage());
        goto L18
    }

    private void a(Context r8) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
        String r0 = c;
        g.c(r0, "loadBksCA");
        long r1 = System.currentTimeMillis();
        InputStream r3 = BksUtil.getFilesBksIS(r8);
        if (r3 != null) goto L20;
    L14:
        boolean r2 = true;
    L15:
        if (r2 == false) goto L17;
        if (r3 == null) goto L17;
    L18:
        g.a(c, "loadBksCA: cost : " + (System.currentTimeMillis() - r1) + " ms");
        return;
    L17:
        g.c(c, " get bks from assets ");
        a(r8.getAssets().open("hmsrootcas.bks"));
        goto L18
    L20:
        g.c(r0, "get bks not from assets");     // Catch: IOException -> L6 CertificateException -> L8 KeyStoreException -> L10 Throwable -> L12
        a(r3);     // Catch: IOException -> L6 CertificateException -> L8 KeyStoreException -> L10 Throwable -> L12
    L12:
        e = move-exception;
        g.b(c, "loadBksCA: exception : " + e.getMessage());
        r2 = false;
        goto L15
    }

    private void a(InputStream r5) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        TrustManagerFactory r0 = TrustManagerFactory.getInstance("X509");     // Catch: Throwable -> L11
        KeyStore r1 = KeyStore.getInstance("bks");     // Catch: Throwable -> L11
        r1.load(r5, "".toCharArray());     // Catch: Throwable -> L11
        r0.init(r1);     // Catch: Throwable -> L11
        TrustManager[] r2 = r0.getTrustManagers();     // Catch: Throwable -> L11
        int r3 = 0;
    L4:
        if (r3 >= r2.length) goto L9;
        TrustManager r4 = r2[r3];     // Catch: Throwable -> L11
        if ((r4 instanceof X509TrustManager) == false) goto L8;
        this.a.add((X509TrustManager) r4);     // Catch: Throwable -> L11
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        f.a(r5);
        return;
    L11:
        th = move-exception;
        f.a(r5);
        throw th;
    }

    private void a(InputStream r6, String r7) {
        if (r6 == null) goto L29;
        if (r7 == null) goto L29;
        long r0 = System.currentTimeMillis();
        TrustManagerFactory r2 = TrustManagerFactory.getInstance("X509");     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
        KeyStore r3 = KeyStore.getInstance("bks");     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
        r3.load(r6, r7.toCharArray());     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
        r2.init(r3);     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
        TrustManager[] r8 = r2.getTrustManagers();     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
        int r4 = 0;
    L7:
        if (r4 >= r8.length) goto L12;
        TrustManager r5 = r8[r4];     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
        if ((r5 instanceof X509TrustManager) == false) goto L11;
        this.a.add((X509TrustManager) r5);     // Catch: Throwable -> L13 NoSuchAlgorithmException -> L15 IOException -> L17 CertificateException -> L19 Throwable -> L21
    L11:
        r4 = r4 + 1;
    L12:
        f.a(r6);
        g.a(c, "loadInputStream: cost : " + (System.currentTimeMillis() - r0) + " ms");
        return;
    L13:
        th = move-exception;
        f.a(r6);
        throw th;
    L21:
        e = move-exception;
        g.b(c, "loadInputStream: exception : " + e.getMessage());     // Catch: Throwable -> L13
    L29:
        throw new IllegalArgumentException("inputstream or trustPwd is null");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] r6, String r7) throws CertificateException {
        g.c(c, "checkClientTrusted: ");
        Iterator<X509TrustManager> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        r0.next().checkServerTrusted(r6, r7);     // Catch: CertificateException -> L8
        return;
    L8:
        e = move-exception;
        g.b(c, "checkServerTrusted CertificateException" + e.getMessage());
        goto L4
    L11:
        throw new CertificateException("checkServerTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] r12, String r13) throws CertificateException {
        setChain(r12);
        g.c(c, "checkServerTrusted begin ,server ca chain size is : " + r12.length + " ,auth type is : " + r13);
        long r0 = System.currentTimeMillis();
        int r2 = r12.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        X509Certificate r5 = r12[r4];
        String r6 = c;
        g.a(r6, "server ca chain: getSubjectDN is :" + r5.getSubjectDN());
        g.a(r6, "IssuerDN :" + r5.getIssuerDN());
        g.a(r6, "SerialNumber : " + r5.getSerialNumber());
        r4 = r4 + 1;
        goto L3
    L5:
        int r3 = this.a.size();
        int r7 = 0;
    L6:
        if (r7 >= r3) goto L23;
        String r8 = c;     // Catch: CertificateException -> L15
        g.c(r8, "check server i : " + r7);     // Catch: CertificateException -> L15
        X509TrustManager r9 = this.a.get(r7);     // Catch: CertificateException -> L15
        X509Certificate[] r10 = r9.getAcceptedIssuers();     // Catch: CertificateException -> L15
        if (r10 == null) goto L13;
        g.c(r8, "client root ca size is : " + r10.length);     // Catch: CertificateException -> L15
        int r11 = 0;
    L11:
        if (r11 >= r10.length) goto L13;
        g.a(c, "client root ca getIssuerDN :" + r10[r11].getIssuerDN());     // Catch: CertificateException -> L15
        r11 = r11 + 1;     // Catch: CertificateException -> L15
    L13:
        r9.checkServerTrusted(r12, r13);     // Catch: CertificateException -> L15
        g.c(c, "checkServerTrusted succeed ,root ca issuer is : " + r12[r12.length - 1].getIssuerDN());     // Catch: CertificateException -> L15
        return;
    L15:
        e = move-exception;
        String r14 = c;
        g.b(r14, "checkServerTrusted error :" + e.getMessage() + " , time : " + r7);
        if (r7 == (r3 - 1)) goto L19;
        r7 = r7 + 1;
        goto L6
    L19:
        if (r12.length <= 0) goto L21;
        g.b(r14, "root ca issuer : " + r12[r12.length - 1].getIssuerDN());
    L21:
        throw e;
    L23:
        g.a(c, "checkServerTrusted: cost : " + (System.currentTimeMillis() - r0) + " ms");
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L8
        Iterator<X509TrustManager> r1 = this.a.iterator();     // Catch: Exception -> L8
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.addAll(Arrays.asList(r1.next().getAcceptedIssuers()));     // Catch: Exception -> L8
        goto L4
    L6:
        return (X509Certificate[]) r0.toArray(new X509Certificate[r0.size()]);
    L8:
        e = move-exception;
        g.b(c, "getAcceptedIssuers exception : " + e.getMessage());
        return new X509Certificate[0];
    }

    public X509Certificate[] getChain() {
        return this.b;
    }

    public List<X509TrustManager> getX509TrustManagers() {
        return this.a;
    }

    public void setChain(X509Certificate[] r1) {
        this.b = r1;
    }

    public void setX509TrustManagers(List<X509TrustManager> r1) {
        this.a = r1;
    }
}
