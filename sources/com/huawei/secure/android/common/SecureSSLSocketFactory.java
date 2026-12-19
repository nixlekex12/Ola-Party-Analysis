package com.huawei.secure.android.common;

import android.content.Context;
import com.huawei.secure.android.common.ssl.SSLUtil;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SecureSSLSocketFactory extends SSLSocketFactory {
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = null;
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = null;
    private static volatile SecureSSLSocketFactory c;
    private SSLContext a;
    private Context b;

    static {
        BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();
        STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();
        c = null;
    }

    private SecureSSLSocketFactory(Context r5) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, KeyManagementException, IllegalAccessException {
        this.a = null;
        this.b = r5;
        this.a = SSLUtil.setSSLContext();
        SecureX509TrustManager r6 = new SecureX509TrustManager(this.b);
        this.a.init(null, new X509TrustManager[]{r6}, null);
    }

    @Deprecated
    public SecureSSLSocketFactory(InputStream r4, String r5) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, KeyManagementException {
        this.a = null;
        this.a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager r1 = new HiCloudX509TrustManager(r4, r5);
        this.a.init(null, new X509TrustManager[]{r1}, null);
    }

    private void a(Socket r1) {
        SSLSocket r2 = (SSLSocket) r1;
        SSLUtil.setEnabledProtocols(r2);
        SSLUtil.setEnableSafeCipherSuites(r2);
    }

    @Deprecated
    public static SecureSSLSocketFactory getInstance(Context r2) throws IOException, NoSuchAlgorithmException, CertificateException, KeyStoreException, IllegalAccessException, KeyManagementException {
        if (c != null) goto L15;
        monitor-enter(SecureSSLSocketFactory.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new SecureSSLSocketFactory(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(SecureSSLSocketFactory.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3) throws IOException, UnknownHostException {
        Socket r4 = this.a.getSocketFactory().createSocket(r2, r3);
        if ((r4 instanceof SSLSocket) == false) goto L5;
        a(r4);
    L5:
        return r4;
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
    public Socket createSocket(Socket r2, String r3, int r4, boolean r5) throws IOException {
        Socket r6 = this.a.getSocketFactory().createSocket(r2, r3, r4, r5);
        if ((r6 instanceof SSLSocket) == false) goto L5;
        a(r6);
    L5:
        return r6;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }
}
