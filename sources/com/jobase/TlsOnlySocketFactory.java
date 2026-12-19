package com.jobase;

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
import java.util.regex.Pattern;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class TlsOnlySocketFactory extends SSLSocketFactory {
    private final boolean compatible;
    private final SSLSocketFactory delegate;
    private HostnameVerifier hv;

    /* JADX INFO: renamed from: com.jobase.TlsOnlySocketFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public class DelegateSSLSocket extends SSLSocket {
        protected final SSLSocket delegate;
        final /* synthetic */ TlsOnlySocketFactory this$0;

        DelegateSSLSocket(TlsOnlySocketFactory r1, SSLSocket r2) {
            this.this$0 = r1;
            this.delegate = r2;
        }

        @Override // javax.net.ssl.SSLSocket
        public void addHandshakeCompletedListener(HandshakeCompletedListener r2) {
            this.delegate.addHandshakeCompletedListener(r2);
        }

        @Override // java.net.Socket
        public void bind(SocketAddress r2) throws IOException {
            this.delegate.bind(r2);
        }

        @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            monitor-enter(this);
            this.delegate.close();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void connect(SocketAddress r2) throws IOException {
            this.delegate.connect(r2);
        }

        @Override // java.net.Socket
        public void connect(SocketAddress r2, int r3) throws IOException {
            this.delegate.connect(r2, r3);
        }

        public boolean equals(Object r2) {
            return this.delegate.equals(r2);
        }

        @Override // java.net.Socket
        public SocketChannel getChannel() {
            return this.delegate.getChannel();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getEnableSessionCreation() {
            return this.delegate.getEnableSessionCreation();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getEnabledCipherSuites() {
            return this.delegate.getEnabledCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getEnabledProtocols() {
            return this.delegate.getEnabledProtocols();
        }

        @Override // java.net.Socket
        public InetAddress getInetAddress() {
            return this.delegate.getInetAddress();
        }

        @Override // java.net.Socket
        public InputStream getInputStream() throws IOException {
            return this.delegate.getInputStream();
        }

        @Override // java.net.Socket
        public boolean getKeepAlive() throws SocketException {
            return this.delegate.getKeepAlive();
        }

        @Override // java.net.Socket
        public InetAddress getLocalAddress() {
            return this.delegate.getLocalAddress();
        }

        @Override // java.net.Socket
        public int getLocalPort() {
            return this.delegate.getLocalPort();
        }

        @Override // java.net.Socket
        public SocketAddress getLocalSocketAddress() {
            return this.delegate.getLocalSocketAddress();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getNeedClientAuth() {
            return this.delegate.getNeedClientAuth();
        }

        @Override // java.net.Socket
        public boolean getOOBInline() throws SocketException {
            return this.delegate.getOOBInline();
        }

        @Override // java.net.Socket
        public OutputStream getOutputStream() throws IOException {
            return this.delegate.getOutputStream();
        }

        @Override // java.net.Socket
        public int getPort() {
            return this.delegate.getPort();
        }

        @Override // java.net.Socket
        public synchronized int getReceiveBufferSize() throws SocketException {
            monitor-enter(this);
            int r0 = this.delegate.getReceiveBufferSize();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public SocketAddress getRemoteSocketAddress() {
            return this.delegate.getRemoteSocketAddress();
        }

        @Override // java.net.Socket
        public boolean getReuseAddress() throws SocketException {
            return this.delegate.getReuseAddress();
        }

        @Override // java.net.Socket
        public synchronized int getSendBufferSize() throws SocketException {
            monitor-enter(this);
            int r0 = this.delegate.getSendBufferSize();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // javax.net.ssl.SSLSocket
        public SSLSession getSession() {
            return this.delegate.getSession();
        }

        @Override // java.net.Socket
        public int getSoLinger() throws SocketException {
            return this.delegate.getSoLinger();
        }

        @Override // java.net.Socket
        public synchronized int getSoTimeout() throws SocketException {
            monitor-enter(this);
            int r0 = this.delegate.getSoTimeout();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getSupportedCipherSuites() {
            return this.delegate.getSupportedCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getSupportedProtocols() {
            return this.delegate.getSupportedProtocols();
        }

        @Override // java.net.Socket
        public boolean getTcpNoDelay() throws SocketException {
            return this.delegate.getTcpNoDelay();
        }

        @Override // java.net.Socket
        public int getTrafficClass() throws SocketException {
            return this.delegate.getTrafficClass();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getUseClientMode() {
            return this.delegate.getUseClientMode();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getWantClientAuth() {
            return this.delegate.getWantClientAuth();
        }

        @Override // java.net.Socket
        public boolean isBound() {
            return this.delegate.isBound();
        }

        @Override // java.net.Socket
        public boolean isClosed() {
            return this.delegate.isClosed();
        }

        @Override // java.net.Socket
        public boolean isConnected() {
            return this.delegate.isConnected();
        }

        @Override // java.net.Socket
        public boolean isInputShutdown() {
            return this.delegate.isInputShutdown();
        }

        @Override // java.net.Socket
        public boolean isOutputShutdown() {
            return this.delegate.isOutputShutdown();
        }

        @Override // javax.net.ssl.SSLSocket
        public void removeHandshakeCompletedListener(HandshakeCompletedListener r2) {
            this.delegate.removeHandshakeCompletedListener(r2);
        }

        @Override // java.net.Socket
        public void sendUrgentData(int r2) throws IOException {
            this.delegate.sendUrgentData(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnableSessionCreation(boolean r2) {
            this.delegate.setEnableSessionCreation(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledCipherSuites(String[] r2) {
            this.delegate.setEnabledCipherSuites(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledProtocols(String[] r2) {
            this.delegate.setEnabledProtocols(r2);
        }

        @Override // java.net.Socket
        public void setKeepAlive(boolean r2) throws SocketException {
            this.delegate.setKeepAlive(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setNeedClientAuth(boolean r2) {
            this.delegate.setNeedClientAuth(r2);
        }

        @Override // java.net.Socket
        public void setOOBInline(boolean r2) throws SocketException {
            this.delegate.setOOBInline(r2);
        }

        @Override // java.net.Socket
        public void setPerformancePreferences(int r2, int r3, int r4) {
            this.delegate.setPerformancePreferences(r2, r3, r4);
        }

        @Override // java.net.Socket
        public synchronized void setReceiveBufferSize(int r2) throws SocketException {
            monitor-enter(this);
            this.delegate.setReceiveBufferSize(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setReuseAddress(boolean r2) throws SocketException {
            this.delegate.setReuseAddress(r2);
        }

        @Override // java.net.Socket
        public synchronized void setSendBufferSize(int r2) throws SocketException {
            monitor-enter(this);
            this.delegate.setSendBufferSize(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setSoLinger(boolean r2, int r3) throws SocketException {
            this.delegate.setSoLinger(r2, r3);
        }

        @Override // java.net.Socket
        public synchronized void setSoTimeout(int r2) throws SocketException {
            monitor-enter(this);
            this.delegate.setSoTimeout(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setTcpNoDelay(boolean r2) throws SocketException {
            this.delegate.setTcpNoDelay(r2);
        }

        @Override // java.net.Socket
        public void setTrafficClass(int r2) throws SocketException {
            this.delegate.setTrafficClass(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setUseClientMode(boolean r2) {
            this.delegate.setUseClientMode(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setWantClientAuth(boolean r2) {
            this.delegate.setWantClientAuth(r2);
        }

        @Override // java.net.Socket
        public void shutdownInput() throws IOException {
            this.delegate.shutdownInput();
        }

        @Override // java.net.Socket
        public void shutdownOutput() throws IOException {
            this.delegate.shutdownOutput();
        }

        @Override // javax.net.ssl.SSLSocket
        public void startHandshake() throws IOException {
            this.delegate.startHandshake();
        }

        @Override // javax.net.ssl.SSLSocket, java.net.Socket
        public String toString() {
            return this.delegate.toString();
        }
    }

    private class TlsOnlySSLSocket extends DelegateSSLSocket {
        final boolean compatible;
        final /* synthetic */ TlsOnlySocketFactory this$0;

        private TlsOnlySSLSocket(TlsOnlySocketFactory r5, SSLSocket r6, boolean r7) {
            this.this$0 = r5;
            super(r5, r6);
            this.compatible = r7;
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

        /* synthetic */ TlsOnlySSLSocket(TlsOnlySocketFactory r1, SSLSocket r2, boolean r3, AnonymousClass1 r4) {
            this(r1, r2, r3);
        }

        @Override // com.jobase.TlsOnlySocketFactory.DelegateSSLSocket, javax.net.ssl.SSLSocket
        public void setEnabledProtocols(String[] r4) {
            if (r4 != null) goto L4;
        L15:
            super.setEnabledProtocols(r4);
            return;
        L4:
            if (r4.length != 1) goto L15;
            if ("SSLv3".equals(r4[0]) == false) goto L15;
            if (this.compatible == false) goto L10;
            List r5 = Arrays.asList(this.delegate.getEnabledProtocols());
        L11:
            ArrayList r0 = new ArrayList(r5);
            if (r0.size() <= 1) goto L14;
            r0.remove("SSLv2");
            r0.remove("SSLv3");
        L14:
            r4 = (String[]) r0.toArray(new String[r0.size()]);
            goto L15
        L10:
            r5 = Arrays.asList(this.delegate.getSupportedProtocols());
            goto L11
        }
    }

    public TlsOnlySocketFactory(HostnameVerifier r3) {
        SSLContext r0 = SSLContext.getInstance("TLSv1");     // Catch: KeyManagementException -> L6 NoSuchAlgorithmException -> L9
        r0.init(null, null, null);     // Catch: KeyManagementException -> L6 NoSuchAlgorithmException -> L9
        this.delegate = r0.getSocketFactory();
        this.compatible = false;
        this.hv = r3;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L9:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    private Socket makeSocketSafe(Socket r4) {
        if ((r4 instanceof SSLSocket) == true) goto L5;
        return r4;
    L5:
        return new TlsOnlySSLSocket(this, (SSLSocket) r4, this.compatible, null);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3) throws IOException {
        return makeSocketSafe(this.delegate.createSocket(r2, r3));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3, InetAddress r4, int r5) throws IOException {
        return makeSocketSafe(this.delegate.createSocket(r2, r3, r4, r5));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r4, int r5) throws IOException {
        SSLSocket r6 = (SSLSocket) makeSocketSafe(this.delegate.createSocket(r4, r5));
        HostnameVerifier r0 = this.hv;
        if (r0 == null) goto L8;
        if (r0.verify(r6.getSession().getPeerHost(), r6.getSession()) == false) goto L8;
        return r6;
    L8:
        throw new SSLPeerUnverifiedException("Cannot verify address: " + r4.toString());
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r2, int r3, InetAddress r4, int r5) throws IOException {
        SSLSocket r6 = (SSLSocket) makeSocketSafe(this.delegate.createSocket(r2, r3, r4, r5));
        HostnameVerifier r7 = this.hv;
        if (r7 == null) goto L8;
        if (r7.verify(r6.getSession().getPeerHost(), r6.getSession()) == false) goto L8;
        return r6;
    L8:
        throw new SSLPeerUnverifiedException("Cannot verify address: " + r2.toString());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket r2, String r3, int r4, boolean r5) throws IOException {
        return makeSocketSafe(this.delegate.createSocket(r2, r3, r4, r5));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.delegate.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }
}
