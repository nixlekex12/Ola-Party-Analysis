package com.yy.gslbsdk.network;

import android.text.TextUtils;
import com.yy.gslbsdk.util.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.SocketChannel;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class c extends SSLSocketFactory {
    private final SSLSocketFactory a;
    private final boolean b;
    private HttpsURLConnection c;

    class a implements HostnameVerifier {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String r1, SSLSession r2) {
            String r3 = c.a(this.a).getRequestProperty("Host");
            if (r3 != null) goto L6;
            r3 = c.a(this.a).getURL().getHost();
        L6:
            if (TextUtils.isEmpty(r3) == false) goto L8;
            return false;
        L8:
            if (r3.equals(com.yy.gslbsdk.util.c.D) == false) goto L14;
            return true;
        L14:
            return false;
        }
    }

    class b implements HostnameVerifier {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String r1, SSLSession r2) {
            String r3 = c.a(this.a).getRequestProperty("Host");
            if (r3 != null) goto L6;
            r3 = c.a(this.a).getURL().getHost();
        L6:
            if (TextUtils.isEmpty(r3) == false) goto L8;
            return false;
        L8:
            if (r3.equals(com.yy.gslbsdk.util.c.D) == false) goto L14;
            return true;
        L14:
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yy.gslbsdk.network.c$c, reason: collision with other inner class name */
    public class C1000c extends SSLSocket {
        protected final SSLSocket a;
        final /* synthetic */ c b;

        C1000c(c r1, SSLSocket r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // javax.net.ssl.SSLSocket
        public void addHandshakeCompletedListener(HandshakeCompletedListener r2) {
            this.a.addHandshakeCompletedListener(r2);
        }

        @Override // java.net.Socket
        public void bind(SocketAddress r2) throws IOException {
            this.a.bind(r2);
        }

        @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            monitor-enter(this);
            this.a.close();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void connect(SocketAddress r2) throws IOException {
            this.a.connect(r2);
        }

        @Override // java.net.Socket
        public void connect(SocketAddress r2, int r3) throws IOException {
            this.a.connect(r2, r3);
        }

        public boolean equals(Object r2) {
            return this.a.equals(r2);
        }

        @Override // java.net.Socket
        public SocketChannel getChannel() {
            return this.a.getChannel();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getEnableSessionCreation() {
            return this.a.getEnableSessionCreation();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getEnabledCipherSuites() {
            return this.a.getEnabledCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getEnabledProtocols() {
            return this.a.getEnabledProtocols();
        }

        @Override // java.net.Socket
        public InetAddress getInetAddress() {
            return this.a.getInetAddress();
        }

        @Override // java.net.Socket
        public InputStream getInputStream() throws IOException {
            return this.a.getInputStream();
        }

        @Override // java.net.Socket
        public boolean getKeepAlive() throws SocketException {
            return this.a.getKeepAlive();
        }

        @Override // java.net.Socket
        public InetAddress getLocalAddress() {
            return this.a.getLocalAddress();
        }

        @Override // java.net.Socket
        public int getLocalPort() {
            return this.a.getLocalPort();
        }

        @Override // java.net.Socket
        public SocketAddress getLocalSocketAddress() {
            return this.a.getLocalSocketAddress();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getNeedClientAuth() {
            return this.a.getNeedClientAuth();
        }

        @Override // java.net.Socket
        public boolean getOOBInline() throws SocketException {
            return this.a.getOOBInline();
        }

        @Override // java.net.Socket
        public OutputStream getOutputStream() throws IOException {
            return this.a.getOutputStream();
        }

        @Override // java.net.Socket
        public int getPort() {
            return this.a.getPort();
        }

        @Override // java.net.Socket
        public synchronized int getReceiveBufferSize() throws SocketException {
            monitor-enter(this);
            int r0 = this.a.getReceiveBufferSize();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public SocketAddress getRemoteSocketAddress() {
            return this.a.getRemoteSocketAddress();
        }

        @Override // java.net.Socket
        public boolean getReuseAddress() throws SocketException {
            return this.a.getReuseAddress();
        }

        @Override // java.net.Socket
        public synchronized int getSendBufferSize() throws SocketException {
            monitor-enter(this);
            int r0 = this.a.getSendBufferSize();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // javax.net.ssl.SSLSocket
        public SSLSession getSession() {
            return this.a.getSession();
        }

        @Override // java.net.Socket
        public int getSoLinger() throws SocketException {
            return this.a.getSoLinger();
        }

        @Override // java.net.Socket
        public synchronized int getSoTimeout() throws SocketException {
            monitor-enter(this);
            int r0 = this.a.getSoTimeout();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getSupportedCipherSuites() {
            return this.a.getSupportedCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getSupportedProtocols() {
            return this.a.getSupportedProtocols();
        }

        @Override // java.net.Socket
        public boolean getTcpNoDelay() throws SocketException {
            return this.a.getTcpNoDelay();
        }

        @Override // java.net.Socket
        public int getTrafficClass() throws SocketException {
            return this.a.getTrafficClass();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getUseClientMode() {
            return this.a.getUseClientMode();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getWantClientAuth() {
            return this.a.getWantClientAuth();
        }

        @Override // java.net.Socket
        public boolean isBound() {
            return this.a.isBound();
        }

        @Override // java.net.Socket
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // java.net.Socket
        public boolean isConnected() {
            return this.a.isConnected();
        }

        @Override // java.net.Socket
        public boolean isInputShutdown() {
            return this.a.isInputShutdown();
        }

        @Override // java.net.Socket
        public boolean isOutputShutdown() {
            return this.a.isOutputShutdown();
        }

        @Override // javax.net.ssl.SSLSocket
        public void removeHandshakeCompletedListener(HandshakeCompletedListener r2) {
            this.a.removeHandshakeCompletedListener(r2);
        }

        @Override // java.net.Socket
        public void sendUrgentData(int r2) throws IOException {
            this.a.sendUrgentData(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnableSessionCreation(boolean r2) {
            this.a.setEnableSessionCreation(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledCipherSuites(String[] r2) {
            this.a.setEnabledCipherSuites(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledProtocols(String[] r2) {
            this.a.setEnabledProtocols(r2);
        }

        @Override // java.net.Socket
        public void setKeepAlive(boolean r2) throws SocketException {
            this.a.setKeepAlive(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setNeedClientAuth(boolean r2) {
            this.a.setNeedClientAuth(r2);
        }

        @Override // java.net.Socket
        public void setOOBInline(boolean r2) throws SocketException {
            this.a.setOOBInline(r2);
        }

        @Override // java.net.Socket
        public void setPerformancePreferences(int r2, int r3, int r4) {
            this.a.setPerformancePreferences(r2, r3, r4);
        }

        @Override // java.net.Socket
        public synchronized void setReceiveBufferSize(int r2) throws SocketException {
            monitor-enter(this);
            this.a.setReceiveBufferSize(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setReuseAddress(boolean r2) throws SocketException {
            this.a.setReuseAddress(r2);
        }

        @Override // java.net.Socket
        public synchronized void setSendBufferSize(int r2) throws SocketException {
            monitor-enter(this);
            this.a.setSendBufferSize(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setSoLinger(boolean r2, int r3) throws SocketException {
            this.a.setSoLinger(r2, r3);
        }

        @Override // java.net.Socket
        public synchronized void setSoTimeout(int r2) throws SocketException {
            monitor-enter(this);
            this.a.setSoTimeout(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setTcpNoDelay(boolean r2) throws SocketException {
            this.a.setTcpNoDelay(r2);
        }

        @Override // java.net.Socket
        public void setTrafficClass(int r2) throws SocketException {
            this.a.setTrafficClass(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setUseClientMode(boolean r2) {
            this.a.setUseClientMode(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setWantClientAuth(boolean r2) {
            this.a.setWantClientAuth(r2);
        }

        @Override // java.net.Socket
        public void shutdownInput() throws IOException {
            this.a.shutdownInput();
        }

        @Override // java.net.Socket
        public void shutdownOutput() throws IOException {
            this.a.shutdownOutput();
        }

        @Override // javax.net.ssl.SSLSocket
        public void startHandshake() throws IOException {
            this.a.startHandshake();
        }

        @Override // javax.net.ssl.SSLSocket, java.net.Socket
        public String toString() {
            return this.a.toString();
        }
    }

    private class d extends C1000c {
        final boolean c;
        final /* synthetic */ c d;

        private d(c r5, SSLSocket r6, boolean r7) {
            this.d = r5;
            super(r5, r6);
            this.c = r7;
            int r8 = 0;
            if (r7 == false) goto L12;
            ArrayList r9 = new ArrayList(Arrays.asList(r6.getEnabledProtocols()));
            r9.remove("SSLv2");
            r9.remove("SSLv3");
            super.setEnabledProtocols((String[]) r9.toArray(new String[r9.size()]));
            ArrayList r10 = new ArrayList(10);
            Pattern r0 = Pattern.compile(".*(EXPORT|NULL|TLS_FALLBACK_SCSV).*");
            String[] r11 = r6.getEnabledCipherSuites();
            int r1 = r11.length;
        L5:
            if (r8 >= r1) goto L10;
            String r2 = r11[r8];
            if (r0.matcher(r2).matches() == true) goto L9;
            r10.add(r2);
        L9:
            r8 = r8 + 1;
            goto L5
        L10:
            super.setEnabledCipherSuites((String[]) r10.toArray(new String[r10.size()]));
            return;
        L12:
            ArrayList r12 = new ArrayList(Arrays.asList(r6.getSupportedProtocols()));
            r12.remove("SSLv2");
            r12.remove("SSLv3");
            super.setEnabledProtocols((String[]) r12.toArray(new String[r12.size()]));
            ArrayList r13 = new ArrayList(10);
            Pattern r3 = Pattern.compile(".*(_DES|DH_|DSS|EXPORT|MD5|NULL|RC4|TLS_FALLBACK_SCSV).*");
            String[] r14 = r6.getSupportedCipherSuites();
            int r4 = r14.length;
        L13:
            if (r8 >= r4) goto L18;
            String r15 = r14[r8];
            if (r3.matcher(r15).matches() == true) goto L17;
            r13.add(r15);
        L17:
            r8 = r8 + 1;
            goto L13
        L18:
            super.setEnabledCipherSuites((String[]) r13.toArray(new String[r13.size()]));
        }

        /* synthetic */ d(c r1, SSLSocket r2, boolean r3, a r4) {
            this(r1, r2, r3);
        }

        @Override // com.yy.gslbsdk.network.c.C1000c, javax.net.ssl.SSLSocket
        public void setEnabledProtocols(String[] r5) {
            if (r5 != null) goto L4;
        L16:
            super.setEnabledProtocols(r5);
            return;
        L4:
            if (r5.length != 1) goto L16;
            if ("SSLv3".equals(r5[0]) == false) goto L16;
            if (this.c == false) goto L10;
            List r6 = Arrays.asList(this.a.getEnabledProtocols());
        L11:
            ArrayList r2 = new ArrayList(r6);
            if (r2.size() <= 1) goto L14;
            r2.remove("SSLv2");
            r2.remove("SSLv3");
        L15:
            r5 = (String[]) r2.toArray(new String[r2.size()]);
            goto L16
        L14:
            e.f("TlsOnlySocketFactory", String.format(Locale.US, "SSL stuck with protocol available for %s", new Object[]{r2.toString()}));
            goto L15
        L10:
            r6 = Arrays.asList(this.a.getSupportedProtocols());
            goto L11
        }
    }

    public c(HttpsURLConnection r2) {
        this.c = r2;
        SSLContext r3 = SSLContext.getInstance("TLSv1");     // Catch: KeyManagementException -> L6 NoSuchAlgorithmException -> L9
        r3.init(null, null, null);     // Catch: KeyManagementException -> L6 NoSuchAlgorithmException -> L9
        this.a = r3.getSocketFactory();
        this.b = false;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L9:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    static /* synthetic */ HttpsURLConnection a(c r0) {
        return r0.c;
    }

    private Socket b(Socket r4) {
        if ((r4 instanceof SSLSocket) == true) goto L5;
        return r4;
    L5:
        return new d(this, (SSLSocket) r4, this.b, null);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3) throws IOException {
        return b(this.a.createSocket(r2, r3));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3, InetAddress r4, int r5) throws IOException {
        return b(this.a.createSocket(r2, r3, r4, r5));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r3, int r4) throws IOException {
        Socket r5 = b(this.a.createSocket(r3, r4));
        if ((r5 instanceof SSLSocket) == true) goto L11;
    L9:
        return r5;
    L11:
        SSLSocket r6 = (SSLSocket) r5;     // Catch: Throwable -> L10
        if (new a(this).verify(r6.getSession().getPeerHost(), r6.getSession()) == true) goto L9;
        throw new SSLHandshakeException("TlsOnlySocketFactory verify erro");     // Catch: Throwable -> L10
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r2, int r3, InetAddress r4, int r5) throws IOException {
        Socket r6 = b(this.a.createSocket(r2, r3, r4, r5));
        if ((r6 instanceof SSLSocket) == true) goto L11;
    L9:
        return r6;
    L11:
        SSLSocket r7 = (SSLSocket) r6;     // Catch: Throwable -> L10
        if (new b(this).verify(r7.getSession().getPeerHost(), r7.getSession()) == true) goto L9;
        throw new SSLHandshakeException("TlsOnlySocketFactory verify erro");     // Catch: Throwable -> L10
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket r2, String r3, int r4, boolean r5) throws IOException {
        return b(this.a.createSocket(r2, r3, r4, r5));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.a.getSupportedCipherSuites();
    }
}
