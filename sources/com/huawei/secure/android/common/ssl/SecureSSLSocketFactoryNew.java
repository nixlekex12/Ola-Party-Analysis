package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class SecureSSLSocketFactoryNew extends SSLSocketFactory {
    private static final String i = null;
    private static volatile SecureSSLSocketFactoryNew j;
    protected SSLContext a;
    protected SSLSocket b;
    protected Context c;
    protected String[] d;
    protected X509TrustManager e;
    protected String[] f;
    protected String[] g;
    protected String[] h;

    static {
        i = SecureSSLSocketFactoryNew.class.getSimpleName();
        j = null;
    }

    private SecureSSLSocketFactoryNew(Context r5) throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException, KeyManagementException {
        this.a = null;
        this.b = null;
        if (r5 != null) goto L6;
        g.b(i, "SecureSSLSocketFactory: context is null");
        return;
    L6:
        setContext(r5);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager r6 = SecureX509SingleInstance.getInstance(r5);
        this.e = r6;
        this.a.init(null, new X509TrustManager[]{r6}, null);
    }

    public SecureSSLSocketFactoryNew(InputStream r4, String r5) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        this.a = null;
        this.b = null;
        this.a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager r1 = new HiCloudX509TrustManager(r4, r5);
        setX509TrustManager(r1);
        this.a.init(null, new X509TrustManager[]{r1}, null);
    }

    public SecureSSLSocketFactoryNew(X509TrustManager r5) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.a = null;
        this.b = null;
        this.a = SSLUtil.setSSLContext();
        setX509TrustManager(r5);
        this.a.init(null, new X509TrustManager[]{r5}, null);
    }

    private void a(Socket r5) {
        boolean r1 = true;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.h) == true) goto L5;
        g.c(i, "set protocols");
        SSLUtil.setEnabledProtocols((SSLSocket) r5, this.h);
        boolean r0 = true;
    L7:
        if (com.huawei.secure.android.common.ssl.util.a.a(this.g) == true) goto L9;
    L12:
        g.c(i, "set white cipher or black cipher");
        SSLSocket r2 = (SSLSocket) r5;
        SSLUtil.setEnabledProtocols(r2);
        if (com.huawei.secure.android.common.ssl.util.a.a(this.g) == true) goto L15;
        SSLUtil.setWhiteListCipherSuites(r2, this.g);
    L16:
        if (r0 == true) goto L18;
        g.c(i, "set default protocols");
        SSLUtil.setEnabledProtocols((SSLSocket) r5);
    L18:
        if (r1 == true) goto L21;
        g.c(i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) r5);
        return;
    L21:
        return;
    L15:
        SSLUtil.setBlackListCipherSuites(r2, this.f);
        goto L16
    L9:
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f) == false) goto L12;
        r1 = false;
        goto L16
    L5:
        r0 = false;
        goto L7
    }

    public static SecureSSLSocketFactoryNew getInstance(Context r5) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, IllegalAccessException, KeyManagementException, IllegalArgumentException {
        long r0 = System.currentTimeMillis();
        com.huawei.secure.android.common.ssl.util.c.a(r5);
        if (j != null) goto L15;
        monitor-enter(SecureSSLSocketFactoryNew.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (j != null) goto L9;
        j = new SecureSSLSocketFactoryNew(r5);     // Catch: Throwable -> L11
    L9:
        monitor-exit(SecureSSLSocketFactoryNew.class);     // Catch: Throwable -> L11
    L15:
        if (j.c != null) goto L18;
        if (r5 == null) goto L18;
        j.setContext(r5);
    L18:
        g.a(i, "getInstance: cost : " + (System.currentTimeMillis() - r0) + " ms");
        return j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r3, int r4) throws IOException {
        g.c(i, "createSocket: host , port");
        Socket r5 = this.a.getSocketFactory().createSocket(r3, r4);
        if ((r5 instanceof SSLSocket) == false) goto L5;
        a(r5);
        SSLSocket r6 = (SSLSocket) r5;
        this.b = r6;
        this.d = (String[]) r6.getEnabledCipherSuites().clone();
    L5:
        return r5;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r1, int r2, InetAddress r3, int r4) throws IOException, UnknownHostException {
        return createSocket(r1, r2);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r1, int r2) throws IOException {
        return createSocket(r1.getHostAddress(), r2);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r1, int r2, InetAddress r3, int r4) throws IOException {
        return createSocket(r1.getHostAddress(), r2);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket r3, String r4, int r5, boolean r6) throws IOException {
        g.c(i, "createSocket s host port autoClose");
        Socket r7 = this.a.getSocketFactory().createSocket(r3, r4, r5, r6);
        if ((r7 instanceof SSLSocket) == false) goto L5;
        a(r7);
        SSLSocket r8 = (SSLSocket) r7;
        this.b = r8;
        this.d = (String[]) r8.getEnabledCipherSuites().clone();
    L5:
        return r7;
    }

    public String[] getBlackCiphers() {
        return this.f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager r0 = this.e;
        if ((r0 instanceof SecureX509TrustManager) == false) goto L7;
        return ((SecureX509TrustManager) r0).getChain();
    L7:
        return new X509Certificate[0];
    }

    public Context getContext() {
        return this.c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getProtocols() {
        return this.h;
    }

    public SSLContext getSslContext() {
        return this.a;
    }

    public SSLSocket getSslSocket() {
        return this.b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] r0 = this.d;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.e;
    }

    public void setBlackCiphers(String[] r1) {
        this.f = r1;
    }

    public void setContext(Context r1) {
        this.c = r1.getApplicationContext();
    }

    public void setProtocols(String[] r1) {
        this.h = r1;
    }

    public void setSslContext(SSLContext r1) {
        this.a = r1;
    }

    public void setWhiteCiphers(String[] r1) {
        this.g = r1;
    }

    public void setX509TrustManager(X509TrustManager r1) {
        this.e = r1;
    }
}
