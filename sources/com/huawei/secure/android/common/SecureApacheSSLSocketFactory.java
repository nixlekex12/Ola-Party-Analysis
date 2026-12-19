package com.huawei.secure.android.common;

import android.content.Context;
import com.huawei.secure.android.common.ssl.SSLUtil;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SecureApacheSSLSocketFactory extends SSLSocketFactory {
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = null;
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = null;
    private static volatile SecureApacheSSLSocketFactory c;
    private SSLContext a;
    private Context b;

    static {
        BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();
        STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();
        c = null;
    }

    private SecureApacheSSLSocketFactory(KeyStore r1) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        super(r1);
    }

    private SecureApacheSSLSocketFactory(KeyStore r3, Context r4) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException, IllegalAccessException {
        super(r3);
        this.b = r4;
        this.a = SSLUtil.setSSLContext();
        SecureX509TrustManager r5 = new SecureX509TrustManager(this.b);
        this.a.init(null, new X509TrustManager[]{r5}, null);
    }

    @Deprecated
    public SecureApacheSSLSocketFactory(KeyStore r2, InputStream r3, String r4) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
        super(r2);
        this.a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager r5 = new HiCloudX509TrustManager(r3, r4);
        this.a.init(null, new X509TrustManager[]{r5}, null);
    }

    private void a(Socket r1) {
        SSLSocket r2 = (SSLSocket) r1;
        SSLUtil.setEnabledProtocols(r2);
        SSLUtil.setEnableSafeCipherSuites(r2);
    }

    @Deprecated
    public static SecureApacheSSLSocketFactory getInstance(KeyStore r2, Context r3) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException, IllegalAccessException {
        if (c != null) goto L15;
        monitor-enter(SecureApacheSSLSocketFactory.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new SecureApacheSSLSocketFactory(r2, r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(SecureApacheSSLSocketFactory.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        Socket r0 = this.a.getSocketFactory().createSocket();
        a(r0);
        return r0;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket r2, String r3, int r4, boolean r5) throws IOException {
        Socket r6 = this.a.getSocketFactory().createSocket(r2, r3, r4, r5);
        a(r6);
        return r6;
    }
}
