package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class SASFCompatiableSystemCA extends SSLSocketFactory {
    private static final String i = null;
    private static volatile SASFCompatiableSystemCA j;
    private SSLContext a;
    private SSLSocket b;
    private Context c;
    private String[] d;
    private X509TrustManager e;
    private String[] f;
    private String[] g;
    private String[] h;

    static {
        i = SASFCompatiableSystemCA.class.getSimpleName();
        j = null;
    }

    private SASFCompatiableSystemCA(KeyStore r1) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        super(r1);
        this.b = null;
    }

    private SASFCompatiableSystemCA(KeyStore r4, Context r5) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException, IllegalArgumentException {
        super(r4);
        this.b = null;
        if (r5 != null) goto L6;
        g.b(i, "SecureSSLSocketFactory: context is null");
        return;
    L6:
        setContext(r5);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager r6 = SSFSecureX509SingleInstance.getInstance(r5);
        this.e = r6;
        this.a.init(null, new X509TrustManager[]{r6}, null);
    }

    public SASFCompatiableSystemCA(KeyStore r4, X509TrustManager r5) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException, UnrecoverableKeyException, KeyStoreException {
        super(r4);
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

    static void a(X509TrustManager r5) {
        g.c(i, "sasfc update socket factory trust manager");
        long r0 = System.currentTimeMillis();
        j = new SASFCompatiableSystemCA(null, r5);     // Catch: KeyStoreException -> L5 UnrecoverableKeyException -> L6 KeyManagementException -> L7 NoSuchAlgorithmException -> L8
    L10:
        g.a(i, "sasf system ca update: cost : " + (System.currentTimeMillis() - r0) + " ms");
        return;
    L7:
        String r6 = i;
        String r2 = "KeyManagementException";
    L9:
        g.b(r6, r2);
    L5:
        r6 = i;
        r2 = "KeyStoreException";
    L8:
        r6 = i;
        r2 = "NoSuchAlgorithmException";
    L6:
        r6 = i;
        r2 = "UnrecoverableKeyException";
        goto L9
    }

    public static SASFCompatiableSystemCA getInstance(KeyStore r2, Context r3) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException, IllegalArgumentException {
        com.huawei.secure.android.common.ssl.util.c.a(r3);
        if (j != null) goto L15;
        monitor-enter(SecureApacheSSLSocketFactory.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (j != null) goto L9;
        j = new SASFCompatiableSystemCA(r2, r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(SecureApacheSSLSocketFactory.class);     // Catch: Throwable -> L11
    L15:
        return j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        g.c(i, "createSocket: ");
        Socket r0 = this.a.getSocketFactory().createSocket();
        if ((r0 instanceof SSLSocket) == false) goto L5;
        a(r0);
        SSLSocket r1 = (SSLSocket) r0;
        this.b = r1;
        this.d = (String[]) r1.getEnabledCipherSuites().clone();
    L5:
        return r0;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket r3, String r4, int r5, boolean r6) throws IOException {
        g.c(i, "createSocket: socket host port autoClose");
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

    public String[] getProtocols() {
        return this.h;
    }

    public SSLContext getSslContext() {
        return this.a;
    }

    public SSLSocket getSslSocket() {
        return this.b;
    }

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

    public void setSslSocket(SSLSocket r1) {
        this.b = r1;
    }

    public void setWhiteCiphers(String[] r1) {
        this.g = r1;
    }

    public void setX509TrustManager(X509TrustManager r1) {
        this.e = r1;
    }
}
