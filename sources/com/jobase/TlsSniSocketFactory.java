package com.jobase;

import android.net.SSLCertificateSocketFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
class TlsSniSocketFactory extends SSLSocketFactory {
    private final String TAG;
    private HttpsURLConnection conn;

    public static class HostnameVerifierEx implements HostnameVerifier {
        public HttpsURLConnection mConn;

        public HostnameVerifierEx(HttpsURLConnection r1) {
            this.mConn = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String r1, SSLSession r2) {
            return false;
        }
    }

    public TlsSniSocketFactory(HttpsURLConnection r2) {
        this.TAG = TlsSniSocketFactory.class.getSimpleName();
        this.conn = r2;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r1, int r2) throws IOException, UnknownHostException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r1, int r2, InetAddress r3, int r4) throws IOException, UnknownHostException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r1, int r2) throws IOException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r1, int r2, InetAddress r3, int r4) throws IOException {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket r3, String r4, int r5, boolean r6) throws IOException {
        String r0 = this.conn.getRequestProperty("Host");
        if (r0 == null) goto L6;
        r4 = r0;
    L6:
        InetAddress r1 = r3.getInetAddress();
        if (r6 == false) goto L9;
        r3.close();
    L9:
        SSLCertificateSocketFactory r7 = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket r8 = (SSLSocket) r7.createSocket(r1, r5);
        r8.setEnabledProtocols(r8.getSupportedProtocols());
        r7.setHostname(r8, r4);
        if (this.conn.getHostnameVerifier().verify(r4, r8.getSession()) == false) goto L13;
        return r8;
    L13:
        throw new SSLPeerUnverifiedException("Cannot verify host: " + r4);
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
