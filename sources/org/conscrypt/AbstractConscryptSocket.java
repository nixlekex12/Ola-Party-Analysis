package org.conscrypt;

import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.SocketChannel;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HandshakeCompletedEvent;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractConscryptSocket extends SSLSocket {
    private final boolean autoClose;
    private final List<HandshakeCompletedListener> listeners;
    private String peerHostname;
    private final PeerInfoProvider peerInfoProvider;
    private final int peerPort;
    private int readTimeoutMilliseconds;
    final Socket socket;

    AbstractConscryptSocket() throws IOException {
        this.peerInfoProvider = new AnonymousClass1(this);
        this.listeners = new ArrayList(2);
        this.socket = this;
        this.peerHostname = null;
        this.peerPort = -1;
        this.autoClose = false;
    }

    AbstractConscryptSocket(String r3, int r4) throws IOException {
        super(r3, r4);
        this.peerInfoProvider = new AnonymousClass1(this);
        this.listeners = new ArrayList(2);
        this.socket = this;
        this.peerHostname = r3;
        this.peerPort = r4;
        this.autoClose = false;
    }

    AbstractConscryptSocket(String r1, int r2, InetAddress r3, int r4) throws IOException {
        super(r1, r2, r3, r4);
        this.peerInfoProvider = new AnonymousClass1(this);
        this.listeners = new ArrayList(2);
        this.socket = this;
        this.peerHostname = r1;
        this.peerPort = r2;
        this.autoClose = false;
    }

    AbstractConscryptSocket(InetAddress r1, int r2) throws IOException {
        super(r1, r2);
        this.peerInfoProvider = new AnonymousClass1(this);
        this.listeners = new ArrayList(2);
        this.socket = this;
        this.peerHostname = null;
        this.peerPort = -1;
        this.autoClose = false;
    }

    AbstractConscryptSocket(InetAddress r1, int r2, InetAddress r3, int r4) throws IOException {
        super(r1, r2, r3, r4);
        this.peerInfoProvider = new AnonymousClass1(this);
        this.listeners = new ArrayList(2);
        this.socket = this;
        this.peerHostname = null;
        this.peerPort = -1;
        this.autoClose = false;
    }

    AbstractConscryptSocket(Socket r3, String r4, int r5, boolean r6) throws IOException {
        this.peerInfoProvider = new AnonymousClass1(this);
        this.listeners = new ArrayList(2);
        this.socket = (Socket) Preconditions.checkNotNull(r3, "socket");
        this.peerHostname = r4;
        this.peerPort = r5;
        this.autoClose = r6;
    }

    private boolean isDelegating() {
        Socket r0 = this.socket;
        if (r0 == null) goto L6;
        if (r0 == this) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // javax.net.ssl.SSLSocket
    public void addHandshakeCompletedListener(HandshakeCompletedListener r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "Provided listener is null");
        this.listeners.add(r3);
        return;
    L4:
        r0 = false;
        goto L5
    }

    @Override // java.net.Socket
    public void bind(SocketAddress r2) throws IOException {
        if (isDelegating() == false) goto L5;
        this.socket.bind(r2);
        return;
    L5:
        super.bind(r2);
    }

    final void checkOpen() throws SocketException {
        if (isClosed() == true) goto L6;
        return;
    L6:
        throw new SocketException("Socket is closed");
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (isDelegating() == false) goto L10;
        if (this.autoClose == true) goto L7;
        return;
    L7:
        if (this.socket.isClosed() == true) goto L14;
        this.socket.close();
        return;
    L14:
        return;
    L10:
        if (super.isClosed() == true) goto L16;
        super.close();
        return;
    }

    @Override // java.net.Socket
    public final void connect(SocketAddress r2) throws IOException {
        connect(r2, 0);
    }

    @Override // java.net.Socket
    public final void connect(SocketAddress r2, int r3) throws IOException {
        if (this.peerHostname != null) goto L8;
        if ((r2 instanceof InetSocketAddress) == false) goto L8;
        this.peerHostname = Platform.getHostStringFromInetSocketAddress((InetSocketAddress) r2);
    L8:
        if (isDelegating() == false) goto L10;
        this.socket.connect(r2, r3);
        return;
    L10:
        super.connect(r2, r3);
    }

    abstract byte[] exportKeyingMaterial(String r1, byte[] r2, int r3) throws SSLException;

    abstract SSLSession getActiveSession();

    @Deprecated
    abstract byte[] getAlpnSelectedProtocol();

    @Override // javax.net.ssl.SSLSocket
    public abstract String getApplicationProtocol();

    abstract String[] getApplicationProtocols();

    @Override // java.net.Socket
    public SocketChannel getChannel() {
        return null;
    }

    abstract byte[] getChannelId() throws SSLException;

    public FileDescriptor getFileDescriptor$() {
        if (isDelegating() == false) goto L7;
        return Platform.getFileDescriptor(this.socket);
    L7:
        return Platform.getFileDescriptorFromSSLSocket(this);
    }

    @Override // javax.net.ssl.SSLSocket
    public abstract String getHandshakeApplicationProtocol();

    @Override // javax.net.ssl.SSLSocket
    public abstract SSLSession getHandshakeSession();

    String getHostname() {
        return this.peerHostname;
    }

    String getHostnameOrIP() {
        String r0 = this.peerHostname;
        if (r0 == null) goto L5;
        return r0;
    L5:
        InetAddress r1 = getInetAddress();
        if (r1 != null) goto L8;
        return null;
    L8:
        return Platform.getOriginalHostNameFromInetAddress(r1);
    }

    @Override // java.net.Socket
    public InetAddress getInetAddress() {
        if (isDelegating() == false) goto L7;
        return this.socket.getInetAddress();
    L7:
        return super.getInetAddress();
    }

    @Override // java.net.Socket
    public InputStream getInputStream() throws IOException {
        if (isDelegating() == false) goto L7;
        return this.socket.getInputStream();
    L7:
        return super.getInputStream();
    }

    @Override // java.net.Socket
    public boolean getKeepAlive() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getKeepAlive();
    L7:
        return super.getKeepAlive();
    }

    @Override // java.net.Socket
    public InetAddress getLocalAddress() {
        if (isDelegating() == false) goto L7;
        return this.socket.getLocalAddress();
    L7:
        return super.getLocalAddress();
    }

    @Override // java.net.Socket
    public int getLocalPort() {
        if (isDelegating() == false) goto L7;
        return this.socket.getLocalPort();
    L7:
        return super.getLocalPort();
    }

    @Override // java.net.Socket
    public SocketAddress getLocalSocketAddress() {
        if (isDelegating() == false) goto L7;
        return this.socket.getLocalSocketAddress();
    L7:
        return super.getLocalSocketAddress();
    }

    @Deprecated
    byte[] getNpnSelectedProtocol() {
        return null;
    }

    @Override // java.net.Socket
    public boolean getOOBInline() throws SocketException {
        return false;
    }

    @Override // java.net.Socket
    public OutputStream getOutputStream() throws IOException {
        if (isDelegating() == false) goto L7;
        return this.socket.getOutputStream();
    L7:
        return super.getOutputStream();
    }

    @Override // java.net.Socket
    public final int getPort() {
        if (isDelegating() == true) goto L5;
        int r0 = this.peerPort;
        if (r0 == (-1)) goto L10;
        return r0;
    L10:
        return super.getPort();
    L5:
        return this.socket.getPort();
    }

    @Override // java.net.Socket
    public int getReceiveBufferSize() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getReceiveBufferSize();
    L7:
        return super.getReceiveBufferSize();
    }

    @Override // java.net.Socket
    public SocketAddress getRemoteSocketAddress() {
        if (isDelegating() == false) goto L7;
        return this.socket.getRemoteSocketAddress();
    L7:
        return super.getRemoteSocketAddress();
    }

    @Override // java.net.Socket
    public boolean getReuseAddress() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getReuseAddress();
    L7:
        return super.getReuseAddress();
    }

    @Override // java.net.Socket
    public int getSendBufferSize() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getSendBufferSize();
    L7:
        return super.getSendBufferSize();
    }

    @Override // java.net.Socket
    public int getSoLinger() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getSoLinger();
    L7:
        return super.getSoLinger();
    }

    @Override // java.net.Socket
    public final int getSoTimeout() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getSoTimeout();
    L7:
        return this.readTimeoutMilliseconds;
    }

    int getSoWriteTimeout() throws SocketException {
        return 0;
    }

    @Override // java.net.Socket
    public boolean getTcpNoDelay() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getTcpNoDelay();
    L7:
        return super.getTcpNoDelay();
    }

    abstract byte[] getTlsUnique();

    @Override // java.net.Socket
    public int getTrafficClass() throws SocketException {
        if (isDelegating() == false) goto L7;
        return this.socket.getTrafficClass();
    L7:
        return super.getTrafficClass();
    }

    @Override // java.net.Socket
    public boolean isBound() {
        if (isDelegating() == false) goto L7;
        return this.socket.isBound();
    L7:
        return super.isBound();
    }

    @Override // java.net.Socket
    public boolean isClosed() {
        if (isDelegating() == false) goto L7;
        return this.socket.isClosed();
    L7:
        return super.isClosed();
    }

    @Override // java.net.Socket
    public boolean isConnected() {
        if (isDelegating() == false) goto L7;
        return this.socket.isConnected();
    L7:
        return super.isConnected();
    }

    @Override // java.net.Socket
    public boolean isInputShutdown() {
        if (isDelegating() == false) goto L7;
        return this.socket.isInputShutdown();
    L7:
        return super.isInputShutdown();
    }

    @Override // java.net.Socket
    public boolean isOutputShutdown() {
        if (isDelegating() == false) goto L7;
        return this.socket.isOutputShutdown();
    L7:
        return super.isOutputShutdown();
    }

    final void notifyHandshakeCompletedListeners() {
        ArrayList r0 = new ArrayList(this.listeners);
        if (r0.isEmpty() == true) goto L12;
        HandshakeCompletedEvent r1 = new HandshakeCompletedEvent(this, getActiveSession());
        Iterator r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L19;
        ((HandshakeCompletedListener) r2.next()).handshakeCompleted(r1);     // Catch: RuntimeException -> L10
    L10:
        e = move-exception;
        Thread r3 = Thread.currentThread();
        r3.getUncaughtExceptionHandler().uncaughtException(r3, e);
        goto L6
    L19:
        return;
    }

    final PeerInfoProvider peerInfoProvider() {
        return this.peerInfoProvider;
    }

    @Override // javax.net.ssl.SSLSocket
    public void removeHandshakeCompletedListener(HandshakeCompletedListener r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "Provided listener is null");
        if (this.listeners.remove(r3) == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("Provided listener is not registered");
    L4:
        r0 = false;
        goto L5
    }

    @Override // java.net.Socket
    public final void sendUrgentData(int r2) throws IOException {
        throw new SocketException("Method sendUrgentData() is not supported.");
    }

    @Deprecated
    abstract void setAlpnProtocols(byte[] r1);

    @Deprecated
    abstract void setAlpnProtocols(String[] r1);

    abstract void setApplicationProtocolSelector(ApplicationProtocolSelector r1);

    abstract void setApplicationProtocolSelector(ApplicationProtocolSelectorAdapter r1);

    abstract void setApplicationProtocols(String[] r1);

    abstract void setChannelIdEnabled(boolean r1);

    abstract void setChannelIdPrivateKey(PrivateKey r1);

    void setHandshakeTimeout(int r2) throws SocketException {
        throw new SocketException("Method setHandshakeTimeout() is not supported.");
    }

    void setHostname(String r1) {
        this.peerHostname = r1;
    }

    @Override // java.net.Socket
    public void setKeepAlive(boolean r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setKeepAlive(r2);
        return;
    L5:
        super.setKeepAlive(r2);
    }

    @Deprecated
    void setNpnProtocols(byte[] r1) {
    }

    @Override // java.net.Socket
    public final void setOOBInline(boolean r2) throws SocketException {
        throw new SocketException("Method setOOBInline() is not supported.");
    }

    @Override // java.net.Socket
    public void setPerformancePreferences(int r2, int r3, int r4) {
        if (isDelegating() == false) goto L5;
        this.socket.setPerformancePreferences(r2, r3, r4);
        return;
    L5:
        super.setPerformancePreferences(r2, r3, r4);
    }

    @Override // java.net.Socket
    public void setReceiveBufferSize(int r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setReceiveBufferSize(r2);
        return;
    L5:
        super.setReceiveBufferSize(r2);
    }

    @Override // java.net.Socket
    public void setReuseAddress(boolean r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setReuseAddress(r2);
        return;
    L5:
        super.setReuseAddress(r2);
    }

    @Override // java.net.Socket
    public void setSendBufferSize(int r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setSendBufferSize(r2);
        return;
    L5:
        super.setSendBufferSize(r2);
    }

    @Override // java.net.Socket
    public void setSoLinger(boolean r2, int r3) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setSoLinger(r2, r3);
        return;
    L5:
        super.setSoLinger(r2, r3);
    }

    @Override // java.net.Socket
    public final void setSoTimeout(int r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setSoTimeout(r2);
        return;
    L5:
        super.setSoTimeout(r2);
        this.readTimeoutMilliseconds = r2;
    }

    void setSoWriteTimeout(int r2) throws SocketException {
        throw new SocketException("Method setSoWriteTimeout() is not supported.");
    }

    @Override // java.net.Socket
    public void setTcpNoDelay(boolean r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setTcpNoDelay(r2);
        return;
    L5:
        super.setTcpNoDelay(r2);
    }

    @Override // java.net.Socket
    public void setTrafficClass(int r2) throws SocketException {
        if (isDelegating() == false) goto L5;
        this.socket.setTrafficClass(r2);
        return;
    L5:
        super.setTrafficClass(r2);
    }

    abstract void setUseSessionTickets(boolean r1);

    @Override // java.net.Socket
    public void shutdownInput() throws IOException {
        if (isDelegating() == false) goto L5;
        this.socket.shutdownInput();
        return;
    L5:
        super.shutdownInput();
    }

    @Override // java.net.Socket
    public void shutdownOutput() throws IOException {
        if (isDelegating() == false) goto L5;
        this.socket.shutdownOutput();
        return;
    L5:
        super.shutdownOutput();
    }

    @Override // javax.net.ssl.SSLSocket, java.net.Socket
    public String toString() {
        StringBuilder r0 = new StringBuilder("SSL socket over ");
        if (isDelegating() == false) goto L5;
        String r1 = this.socket.toString();
    L6:
        r0.append(r1);
        return r0.toString();
    L5:
        r1 = super.toString();
        goto L6
    }
}
