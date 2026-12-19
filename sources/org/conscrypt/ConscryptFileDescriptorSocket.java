package org.conscrypt;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECKey;
import java.security.spec.ECParameterSpec;
import javax.crypto.SecretKey;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
class ConscryptFileDescriptorSocket extends OpenSSLSocketImpl implements NativeCrypto.SSLHandshakeCallbacks, SSLParametersImpl.PSKCallbacks, SSLParametersImpl.AliasChooser {
    private final ActiveSession activeSession;
    private OpenSSLKey channelIdPrivateKey;
    private SessionSnapshot closedSession;
    private final SSLSession externalSession;
    private final Object guard;
    private int handshakeTimeoutMilliseconds;
    private SSLInputStream is;
    private SSLOutputStream os;
    private final NativeSsl ssl;
    private final SSLParametersImpl sslParameters;
    private int state;
    private int writeTimeoutMilliseconds;

    private class SSLInputStream extends InputStream {
        private final Object readLock;
        final /* synthetic */ ConscryptFileDescriptorSocket this$0;

        SSLInputStream(ConscryptFileDescriptorSocket r1) {
            this.this$0 = r1;
            this.readLock = new Object();
        }

        @Override // java.io.InputStream
        public int available() {
            return ConscryptFileDescriptorSocket.access$100(this.this$0).getPendingReadableBytes();
        }

        void awaitPendingOps() {
            Object r0 = this.readLock;
            monitor-enter(r0);
            monitor-exit(r0);     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            byte[] r1 = new byte[1];
            if (read(r1, 0, 1) != (-1)) goto L5;
            return -1;
        L5:
            return r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        @Override // java.io.InputStream
        public int read(byte[] r11, int r12, int r13) throws IOException {
            Platform.blockGuardOnNetwork();
            this.this$0.checkOpen();
            ArrayUtils.checkOffsetAndCount(r11.length, r12, r13);
            if (r13 != 0) goto L6;
            return 0;
        L6:
            Object r0 = this.readLock;
            monitor-enter(r0);
            NativeSsl r1 = ConscryptFileDescriptorSocket.access$100(this.this$0);     // Catch: Throwable -> L33
            monitor-enter(r1);     // Catch: Throwable -> L33
        L30:
            th = move-exception;
            throw th;     // Catch: Throwable -> L33
        L11:
            if (ConscryptFileDescriptorSocket.access$200(this.this$0) == 8) goto L29;
            monitor-exit(r1);     // Catch: Throwable -> L30
            int r14 = ConscryptFileDescriptorSocket.access$100(this.this$0).read(Platform.getFileDescriptor(this.this$0.socket), r11, r12, r13, this.this$0.getSoTimeout());     // Catch: Throwable -> L33
            if (r14 != (-1)) goto L26;
            NativeSsl r15 = ConscryptFileDescriptorSocket.access$100(this.this$0);     // Catch: Throwable -> L33
            monitor-enter(r15);     // Catch: Throwable -> L33
        L23:
            th = move-exception;
            throw th;     // Catch: Throwable -> L33
        L18:
            if (ConscryptFileDescriptorSocket.access$200(this.this$0) == 8) goto L22;
            monitor-exit(r15);     // Catch: Throwable -> L23
            goto L26
        L22:
            throw new SocketException("socket is closed");     // Catch: Throwable -> L23
        L26:
            monitor-exit(r0);     // Catch: Throwable -> L33
            return r14;
        L29:
            throw new SocketException("socket is closed");     // Catch: Throwable -> L30
        L33:
            th = move-exception;
            throw th;
        }
    }

    private class SSLOutputStream extends OutputStream {
        final /* synthetic */ ConscryptFileDescriptorSocket this$0;
        private final Object writeLock;

        SSLOutputStream(ConscryptFileDescriptorSocket r1) {
            this.this$0 = r1;
            this.writeLock = new Object();
        }

        void awaitPendingOps() {
            Object r0 = this.writeLock;
            monitor-enter(r0);
            monitor-exit(r0);     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.OutputStream
        public void write(int r3) throws IOException {
            write(new byte[]{(byte) (r3 & 255)});
        }

        @Override // java.io.OutputStream
        public void write(byte[] r11, int r12, int r13) throws IOException {
            Platform.blockGuardOnNetwork();
            this.this$0.checkOpen();
            ArrayUtils.checkOffsetAndCount(r11.length, r12, r13);
            if (r13 != 0) goto L5;
            return;
        L5:
            Object r0 = this.writeLock;
            monitor-enter(r0);
            NativeSsl r1 = ConscryptFileDescriptorSocket.access$100(this.this$0);     // Catch: Throwable -> L29
            monitor-enter(r1);     // Catch: Throwable -> L29
        L26:
            th = move-exception;
            throw th;     // Catch: Throwable -> L29
        L10:
            if (ConscryptFileDescriptorSocket.access$200(this.this$0) == 8) goto L25;
            monitor-exit(r1);     // Catch: Throwable -> L26
            ConscryptFileDescriptorSocket.access$100(this.this$0).write(Platform.getFileDescriptor(this.this$0.socket), r11, r12, r13, ConscryptFileDescriptorSocket.access$300(this.this$0));     // Catch: Throwable -> L29
            NativeSsl r14 = ConscryptFileDescriptorSocket.access$100(this.this$0);     // Catch: Throwable -> L29
            monitor-enter(r14);     // Catch: Throwable -> L29
        L21:
            th = move-exception;
            throw th;     // Catch: Throwable -> L29
        L15:
            if (ConscryptFileDescriptorSocket.access$200(this.this$0) == 8) goto L20;
            monitor-exit(r14);     // Catch: Throwable -> L21
            monitor-exit(r0);     // Catch: Throwable -> L29
            return;
        L20:
            throw new SocketException("socket is closed");     // Catch: Throwable -> L21
        L25:
            throw new SocketException("socket is closed");     // Catch: Throwable -> L26
        L29:
            th = move-exception;
            throw th;
        }
    }

    ConscryptFileDescriptorSocket(String r1, int r2, InetAddress r3, int r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4);
        this.guard = Platform.closeGuardGet();
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.writeTimeoutMilliseconds = 0;
        this.handshakeTimeoutMilliseconds = -1;
        this.sslParameters = r5;
        NativeSsl r6 = newSsl(r5, this);
        this.ssl = r6;
        this.activeSession = new ActiveSession(r6, r5.getSessionContext());
    }

    ConscryptFileDescriptorSocket(String r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2);
        this.guard = Platform.closeGuardGet();
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.writeTimeoutMilliseconds = 0;
        this.handshakeTimeoutMilliseconds = -1;
        this.sslParameters = r3;
        NativeSsl r4 = newSsl(r3, this);
        this.ssl = r4;
        this.activeSession = new ActiveSession(r4, r3.getSessionContext());
    }

    ConscryptFileDescriptorSocket(InetAddress r1, int r2, InetAddress r3, int r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4);
        this.guard = Platform.closeGuardGet();
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.writeTimeoutMilliseconds = 0;
        this.handshakeTimeoutMilliseconds = -1;
        this.sslParameters = r5;
        NativeSsl r6 = newSsl(r5, this);
        this.ssl = r6;
        this.activeSession = new ActiveSession(r6, r5.getSessionContext());
    }

    ConscryptFileDescriptorSocket(InetAddress r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2);
        this.guard = Platform.closeGuardGet();
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.writeTimeoutMilliseconds = 0;
        this.handshakeTimeoutMilliseconds = -1;
        this.sslParameters = r3;
        NativeSsl r4 = newSsl(r3, this);
        this.ssl = r4;
        this.activeSession = new ActiveSession(r4, r3.getSessionContext());
    }

    ConscryptFileDescriptorSocket(Socket r1, String r2, int r3, boolean r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4);
        this.guard = Platform.closeGuardGet();
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.writeTimeoutMilliseconds = 0;
        this.handshakeTimeoutMilliseconds = -1;
        this.sslParameters = r5;
        NativeSsl r6 = newSsl(r5, this);
        this.ssl = r6;
        this.activeSession = new ActiveSession(r6, r5.getSessionContext());
    }

    ConscryptFileDescriptorSocket(SSLParametersImpl r3) throws IOException {
        this.guard = Platform.closeGuardGet();
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.writeTimeoutMilliseconds = 0;
        this.handshakeTimeoutMilliseconds = -1;
        this.sslParameters = r3;
        NativeSsl r0 = newSsl(r3, this);
        this.ssl = r0;
        this.activeSession = new ActiveSession(r0, r3.getSessionContext());
    }

    static /* synthetic */ ConscryptSession access$000(ConscryptFileDescriptorSocket r0) {
        return r0.provideSession();
    }

    static /* synthetic */ NativeSsl access$100(ConscryptFileDescriptorSocket r0) {
        return r0.ssl;
    }

    static /* synthetic */ int access$200(ConscryptFileDescriptorSocket r0) {
        return r0.state;
    }

    static /* synthetic */ int access$300(ConscryptFileDescriptorSocket r0) {
        return r0.writeTimeoutMilliseconds;
    }

    static /* synthetic */ ConscryptSession access$400(ConscryptFileDescriptorSocket r0) {
        return r0.provideHandshakeSession();
    }

    private void assertReadableOrWriteableState() {
        int r0 = this.state;
        if (r0 != 5) goto L5;
        return;
    L5:
        if (r0 != 4) goto L8;
        return;
    L8:
        throw new AssertionError("Invalid state: " + this.state);
    }

    private ClientSessionContext clientSessionContext() {
        return this.sslParameters.getClientSessionContext();
    }

    private void closeUnderlyingSocket() throws IOException {
        super.close();
    }

    private void free() {
        if (this.ssl.isClosed() == true) goto L6;
        this.ssl.close();
        Platform.closeGuardClose(this.guard);
        return;
    }

    private static NativeSsl newSsl(SSLParametersImpl r0, ConscryptFileDescriptorSocket r1) throws SSLException {
        return NativeSsl.newInstance(r0, r1, r1, r1);
    }

    private ConscryptSession provideAfterHandshakeSession() {
        if (this.state >= 2) goto L6;
        return SSLNullSession.getNullSession();
    L6:
        return provideSession();
    }

    private ConscryptSession provideHandshakeSession() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L12
        if (r1 >= 2) goto L7;
    L9:
        ConscryptSession r2 = SSLNullSession.getNullSession();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L7:
        if (r1 >= 5) goto L9;
        r2 = this.activeSession;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    private ConscryptSession provideSession() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L29
        if (r1 != 8) goto L12;
        ConscryptSession r2 = this.closedSession;     // Catch: Throwable -> L29
        if (r2 != null) goto L10;
        r2 = SSLNullSession.getNullSession();     // Catch: Throwable -> L29
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L29
        return r2;
    L12:
        boolean r3 = true;
        if (r1 < 5) goto L15;
        boolean r4 = true;
    L16:
        if (r4 == false) goto L33;
    L21:
        r3 = r4;
    L22:
        r4 = r3;
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L29
        if (r4 == true) goto L28;
        return SSLNullSession.getNullSession();
    L28:
        return this.activeSession;
    L33:
        if (isConnected() == false) goto L21;
        waitForHandshake();     // Catch: IOException -> L32 Throwable -> L29
    L15:
        r4 = false;
    L29:
        th = move-exception;
        throw th;
    }

    private AbstractSessionContext sessionContext() {
        return this.sslParameters.getSessionContext();
    }

    private void shutdownAndFreeSslNative() throws IOException {
        Platform.blockGuardOnNetwork();     // Catch: Throwable -> L4 IOException -> L9
        this.ssl.shutdown(Platform.getFileDescriptor(this.socket));     // Catch: Throwable -> L4 IOException -> L9
    L4:
        th = move-exception;
        free();
        closeUnderlyingSocket();
        throw th;
    L7:
        free();
        closeUnderlyingSocket();
    }

    private void transitionTo(int r4) {
        if (r4 == 8) goto L6;
    L11:
        this.state = r4;
        return;
    L6:
        if (this.ssl.isClosed() == true) goto L11;
        int r1 = this.state;
        if (r1 < 2) goto L11;
        if (r1 >= 8) goto L11;
        this.closedSession = new SessionSnapshot(this.activeSession);
        goto L11
    }

    private void waitForHandshake() throws IOException {
        startHandshake();
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L23:
        int r1 = this.state;     // Catch: Throwable -> L20
        if (r1 == 5) goto L15;
        if (r1 == 4) goto L15;
        if (r1 == 8) goto L15;
        this.ssl.wait();     // Catch: InterruptedException -> L12 Throwable -> L20
    L12:
        e = move-exception;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L20
        throw new IOException("Interrupted waiting for handshake", e);     // Catch: Throwable -> L20
    L15:
        if (r1 == 8) goto L19;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L19:
        throw new SocketException("Socket is closed");     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.SSLParametersImpl.AliasChooser
    public final String chooseClientAlias(X509KeyManager r1, X500Principal[] r2, String[] r3) {
        return r1.chooseClientAlias(r3, r2, this);
    }

    @Override // org.conscrypt.SSLParametersImpl.PSKCallbacks
    public final String chooseClientPSKIdentity(PSKKeyManager r1, String r2) {
        return r1.chooseClientKeyIdentity(r2, this);
    }

    @Override // org.conscrypt.SSLParametersImpl.AliasChooser
    public final String chooseServerAlias(X509KeyManager r2, String r3) {
        return r2.chooseServerAlias(r3, null, this);
    }

    @Override // org.conscrypt.SSLParametersImpl.PSKCallbacks
    public final String chooseServerPSKIdentityHint(PSKKeyManager r1) {
        return r1.chooseServerKeyIdentityHint(this);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final void clientCertificateRequested(byte[] r2, int[] r3, byte[][] r4) throws CertificateEncodingException, SSLException {
        this.ssl.chooseClientCertificate(r2, r3, r4);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final int clientPSKKeyRequested(String r2, byte[] r3, byte[] r4) {
        return this.ssl.clientPSKKeyRequested(r2, r3, r4);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        NativeSsl r0 = this.ssl;
        if (r0 != null) goto L5;
        return;
    L5:
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L33
        if (r1 != 8) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L10:
        transitionTo(8);     // Catch: Throwable -> L33
        if (r1 != 0) goto L16;
        free();     // Catch: Throwable -> L33
        closeUnderlyingSocket();     // Catch: Throwable -> L33
        this.ssl.notifyAll();     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L16:
        if (r1 != 5) goto L18;
    L22:
        this.ssl.notifyAll();     // Catch: Throwable -> L33
        SSLInputStream r2 = this.is;     // Catch: Throwable -> L33
        SSLOutputStream r3 = this.os;     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        if (r2 != null) goto L26;
        if (r3 != null) goto L26;
    L27:
        if (r2 == null) goto L29;
        r2.awaitPendingOps();
    L29:
        if (r3 == null) goto L31;
        r3.awaitPendingOps();
    L31:
        shutdownAndFreeSslNative();
        return;
    L26:
        this.ssl.interrupt();
        goto L27
    L18:
        if (r1 == 4) goto L22;
        this.ssl.interrupt();     // Catch: Throwable -> L33
        this.ssl.notifyAll();     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L33:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    byte[] exportKeyingMaterial(String r4, byte[] r5, int r6) throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L15
        if (r1 < 3) goto L13;
        if (r1 == 8) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return this.ssl.exportKeyingMaterial(r4, r5, r6);
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    protected final void finalize() throws Throwable {
        Object r0 = this.guard;     // Catch: Throwable -> L17
        if (r0 == null) goto L5;
        Platform.closeGuardWarnIfOpen(r0);     // Catch: Throwable -> L17
    L5:
        NativeSsl r1 = this.ssl;     // Catch: Throwable -> L17
        if (r1 == null) goto L15;
        monitor-enter(r1);     // Catch: Throwable -> L17
        transitionTo(8);     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L15:
        super.finalize();
        return;
    L17:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final SSLSession getActiveSession() {
        return this.activeSession;
    }

    @Override // org.conscrypt.AbstractConscryptSocket, javax.net.ssl.SSLSocket
    public final String getApplicationProtocol() {
        return provideAfterHandshakeSession().getApplicationProtocol();
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final String[] getApplicationProtocols() {
        return this.sslParameters.getApplicationProtocols();
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final byte[] getChannelId() throws SSLException {
        if (getUseClientMode() == true) goto L17;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (this.state != 5) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return this.ssl.getTlsChannelId();
    L12:
        throw new IllegalStateException("Channel ID is only available after handshake completes");     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("Client mode");
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getEnableSessionCreation() {
        return this.sslParameters.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getEnabledCipherSuites() {
        return this.sslParameters.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getEnabledProtocols() {
        return this.sslParameters.getEnabledProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptSocket, javax.net.ssl.SSLSocket
    public final String getHandshakeApplicationProtocol() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L12
        if (r1 >= 2) goto L7;
    L9:
        String r2 = null;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L7:
        if (r1 >= 5) goto L9;
        r2 = getApplicationProtocol();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, javax.net.ssl.SSLSocket
    public final SSLSession getHandshakeSession() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L14
        if (r1 < 2) goto L12;
        if (r1 >= 5) goto L12;
        SSLSession r2 = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass2(this)));     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, java.net.Socket
    public final InputStream getInputStream() throws IOException {
        checkOpen();
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.state == 8) goto L14;
        if (this.is != null) goto L9;
        this.is = new SSLInputStream(this);     // Catch: Throwable -> L15
    L9:
        SSLInputStream r1 = this.is;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        waitForHandshake();
        return r1;
    L14:
        throw new SocketException("Socket is closed.");     // Catch: Throwable -> L15
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getNeedClientAuth() {
        return this.sslParameters.getNeedClientAuth();
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, java.net.Socket
    public final OutputStream getOutputStream() throws IOException {
        checkOpen();
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.state == 8) goto L14;
        if (this.os != null) goto L9;
        this.os = new SSLOutputStream(this);     // Catch: Throwable -> L15
    L9:
        SSLOutputStream r1 = this.os;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        waitForHandshake();
        return r1;
    L14:
        throw new SocketException("Socket is closed.");     // Catch: Throwable -> L15
    }

    @Override // org.conscrypt.SSLParametersImpl.PSKCallbacks
    public final SecretKey getPSKKey(PSKKeyManager r1, String r2, String r3) {
        return r1.getKey(r2, r3, this);
    }

    @Override // javax.net.ssl.SSLSocket
    public final SSLParameters getSSLParameters() {
        SSLParameters r0 = super.getSSLParameters();
        Platform.getSSLParameters(r0, this.sslParameters, this);
        return r0;
    }

    @Override // javax.net.ssl.SSLSocket
    public final SSLSession getSession() {
        return this.externalSession;
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final int getSoWriteTimeout() throws SocketException {
        return this.writeTimeoutMilliseconds;
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getSupportedCipherSuites() {
        return NativeCrypto.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getSupportedProtocols() {
        return NativeCrypto.getSupportedProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    byte[] getTlsUnique() {
        return this.ssl.getTlsUnique();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getUseClientMode() {
        return this.sslParameters.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getWantClientAuth() {
        return this.sslParameters.getWantClientAuth();
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final void onNewSessionEstablished(long r2) {
        NativeCrypto.SSL_SESSION_up_ref(r2);     // Catch: Exception -> L4
        NativeSslSession r3 = NativeSslSession.newInstance(new NativeRef.SSL_SESSION(r2), this.activeSession);     // Catch: Exception -> L4
        sessionContext().cacheSession(r3);     // Catch: Exception -> L4
        return;
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final void onSSLStateChange(int r2, int r3) {
        if (r2 == 32) goto L5;
        return;
    L5:
        NativeSsl r4 = this.ssl;
        monitor-enter(r4);
    L21:
        th = move-exception;
        throw th;
    L8:
        if (this.state != 8) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L21
        return;
    L11:
        transitionTo(5);     // Catch: Throwable -> L21
        monitor-exit(r4);     // Catch: Throwable -> L21
        notifyHandshakeCompletedListeners();
        NativeSsl r5 = this.ssl;
        monitor-enter(r5);
        this.ssl.notifyAll();     // Catch: Throwable -> L18
        monitor-exit(r5);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public int selectApplicationProtocol(byte[] r2) {
        ApplicationProtocolSelectorAdapter r0 = this.sslParameters.getApplicationProtocolSelector();
        if (r0 != null) goto L7;
        return 3;
    L7:
        return r0.selectApplicationProtocol(r2);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final void serverCertificateRequested() throws IOException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        this.ssl.configureServerCertificate();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final int serverPSKKeyRequested(String r2, String r3, byte[] r4) {
        return this.ssl.serverPSKKeyRequested(r2, r3, r4);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final long serverSessionRequested(byte[] r3) {
        return 0;
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    public final void setApplicationProtocolSelector(ApplicationProtocolSelector r2) {
        if (r2 != null) goto L4;
        ApplicationProtocolSelectorAdapter r3 = null;
    L5:
        setApplicationProtocolSelector(r3);
        return;
    L4:
        r3 = new ApplicationProtocolSelectorAdapter(this, r2);
        goto L5
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final void setApplicationProtocolSelector(ApplicationProtocolSelectorAdapter r2) {
        this.sslParameters.setApplicationProtocolSelector(r2);
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final void setApplicationProtocols(String[] r2) {
        this.sslParameters.setApplicationProtocols(r2);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setChannelIdEnabled(boolean r3) {
        if (getUseClientMode() == true) goto L17;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (this.state != 0) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.sslParameters.channelIdEnabled = r3;
        return;
    L12:
        throw new IllegalStateException("Could not enable/disable Channel ID after the initial handshake has begun.");     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("Client mode");
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setChannelIdPrivateKey(PrivateKey r4) {
        if (getUseClientMode() == false) goto L26;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L7:
        if (this.state != 0) goto L21;
        monitor-exit(r0);     // Catch: Throwable -> L22
        ECParameterSpec r1 = null;
        if (r4 != null) goto L12;
        this.sslParameters.channelIdEnabled = false;
        this.channelIdPrivateKey = null;
        return;
    L12:
        this.sslParameters.channelIdEnabled = true;
        if ((r4 instanceof ECKey) == false) goto L16;
        r1 = ((ECKey) r4).getParams();     // Catch: InvalidKeyException -> L27
    L16:
        if (r1 != null) goto L18;
        r1 = OpenSSLECGroupContext.getCurveByName("prime256v1").getECParameterSpec();     // Catch: InvalidKeyException -> L27
    L18:
        this.channelIdPrivateKey = OpenSSLKey.fromECPrivateKeyForTLSStackOnly(r4, r1);     // Catch: InvalidKeyException -> L27
        return;
    L32:
        return;
    L21:
        throw new IllegalStateException("Could not change Channel ID private key after the initial handshake has begun.");     // Catch: Throwable -> L22
    L26:
        throw new IllegalStateException("Server mode");
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnableSessionCreation(boolean r2) {
        this.sslParameters.setEnableSessionCreation(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnabledCipherSuites(String[] r2) {
        this.sslParameters.setEnabledCipherSuites(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnabledProtocols(String[] r2) {
        this.sslParameters.setEnabledProtocols(r2);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setHandshakeTimeout(int r1) throws SocketException {
        this.handshakeTimeoutMilliseconds = r1;
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setHostname(String r3) {
        SSLParametersImpl r0 = this.sslParameters;
        if (r3 == null) goto L5;
        boolean r1 = true;
    L6:
        r0.setUseSni(r1);
        super.setHostname(r3);
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setNeedClientAuth(boolean r2) {
        this.sslParameters.setNeedClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setSSLParameters(SSLParameters r2) {
        super.setSSLParameters(r2);
        Platform.setSSLParameters(r2, this.sslParameters, this);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setSoWriteTimeout(int r3) throws SocketException {
        this.writeTimeoutMilliseconds = r3;
        Platform.setSocketWriteTimeout(this, r3);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setUseClientMode(boolean r3) {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.state != 0) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.sslParameters.setUseClientMode(r3);
        return;
    L10:
        throw new IllegalArgumentException("Could not change the mode after the initial handshake has begun.");     // Catch: Throwable -> L11
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setUseSessionTickets(boolean r2) {
        this.sslParameters.setUseSessionTickets(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setWantClientAuth(boolean r2) {
        this.sslParameters.setWantClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void startHandshake() throws IOException {
        checkOpen();
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L128:
        th = move-exception;
        throw th;
    L5:
        if (this.state != 0) goto L126;
        transitionTo(2);     // Catch: Throwable -> L128
        monitor-exit(r0);     // Catch: Throwable -> L128
        boolean r1 = true;
        Platform.closeGuardOpen(this.guard, "close");     // Catch: Throwable -> L110 SSLProtocolException -> L112
        this.ssl.initialize(getHostname(), this.channelIdPrivateKey);     // Catch: Throwable -> L110 SSLProtocolException -> L112
        if (getUseClientMode() == false) goto L14;
        NativeSslSession r3 = clientSessionContext().getCachedSession(getHostnameOrIP(), getPort(), this.sslParameters);     // Catch: Throwable -> L110 SSLProtocolException -> L112
        if (r3 == null) goto L14;
        r3.offerToResume(this.ssl);     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L14:
        int r4 = getSoTimeout();     // Catch: Throwable -> L110 SSLProtocolException -> L112
        int r5 = getSoWriteTimeout();     // Catch: Throwable -> L110 SSLProtocolException -> L112
        int r6 = this.handshakeTimeoutMilliseconds;     // Catch: Throwable -> L110 SSLProtocolException -> L112
        if (r6 < 0) goto L17;
        setSoTimeout(r6);     // Catch: Throwable -> L110 SSLProtocolException -> L112
        setSoWriteTimeout(this.handshakeTimeoutMilliseconds);     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L17:
        NativeSsl r7 = this.ssl;     // Catch: Throwable -> L110 SSLProtocolException -> L112
        monitor-enter(r7);     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L107:
        th = move-exception;
        throw th;     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L20:
        if (this.state != 8) goto L31;
        monitor-exit(r7);     // Catch: Throwable -> L107
        NativeSsl r2 = this.ssl;
        monitor-enter(r2);
        transitionTo(8);     // Catch: Throwable -> L28
        this.ssl.notifyAll();     // Catch: Throwable -> L28
        monitor-exit(r2);     // Catch: Throwable -> L28
        shutdownAndFreeSslNative();     // Catch: IOException -> L131
        return;
    L165:
        return;
    L28:
        th = move-exception;
        throw th;
    L31:
        monitor-exit(r7);     // Catch: Throwable -> L107
        this.ssl.doHandshake(Platform.getFileDescriptor(this.socket), getSoTimeout());     // Catch: SSLException -> L81 CertificateException -> L104 Throwable -> L110
        this.activeSession.onPeerCertificateAvailable(getHostnameOrIP(), getPort());     // Catch: SSLException -> L81 CertificateException -> L104 Throwable -> L110
        NativeSsl r8 = this.ssl;     // Catch: Throwable -> L110 SSLProtocolException -> L112
        monitor-enter(r8);     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L78:
        th = move-exception;
        throw th;     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L37:
        if (this.state != 8) goto L48;
        monitor-exit(r8);     // Catch: Throwable -> L78
        NativeSsl r9 = this.ssl;
        monitor-enter(r9);
        transitionTo(8);     // Catch: Throwable -> L45
        this.ssl.notifyAll();     // Catch: Throwable -> L45
        monitor-exit(r9);     // Catch: Throwable -> L45
        shutdownAndFreeSslNative();     // Catch: IOException -> L132
        return;
    L166:
        return;
    L45:
        th = move-exception;
        throw th;
    L48:
        monitor-exit(r8);     // Catch: Throwable -> L78
        if (this.handshakeTimeoutMilliseconds < 0) goto L52;
        setSoTimeout(r4);     // Catch: Throwable -> L110 SSLProtocolException -> L112
        setSoWriteTimeout(r5);     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L52:
        NativeSsl r10 = this.ssl;     // Catch: Throwable -> L110 SSLProtocolException -> L112
        monitor-enter(r10);     // Catch: Throwable -> L110 SSLProtocolException -> L112
        int r11 = this.state;     // Catch: Throwable -> L75
        if (r11 == 8) goto L58;
        r1 = false;
    L58:
        if (r11 != 2) goto L60;
        transitionTo(4);     // Catch: Throwable -> L75
    L61:
        if (r1 == true) goto L63;
        this.ssl.notifyAll();     // Catch: Throwable -> L75
    L63:
        monitor-exit(r10);     // Catch: Throwable -> L75
        if (r1 == false) goto L74;
        NativeSsl r12 = this.ssl;
        monitor-enter(r12);
        transitionTo(8);     // Catch: Throwable -> L71
        this.ssl.notifyAll();     // Catch: Throwable -> L71
        monitor-exit(r12);     // Catch: Throwable -> L71
        shutdownAndFreeSslNative();     // Catch: IOException -> L133
        return;
    L168:
        return;
    L71:
        th = move-exception;
        throw th;
    L74:
        return;
    L60:
        transitionTo(5);     // Catch: Throwable -> L75
    L75:
        th = move-exception;
        throw th;     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L104:
        e = move-exception;
        SSLHandshakeException r13 = new SSLHandshakeException(e.getMessage());     // Catch: Throwable -> L110 SSLProtocolException -> L112
        r13.initCause(e);     // Catch: Throwable -> L110 SSLProtocolException -> L112
        throw r13;     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L81:
        e = move-exception;
        monitor-enter(this.ssl);     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L101:
        th = move-exception;
        throw th;     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L85:
        if (this.state != 8) goto L98;
        monitor-enter(this.ssl);
        transitionTo(8);     // Catch: Throwable -> L93
        this.ssl.notifyAll();     // Catch: Throwable -> L93
        shutdownAndFreeSslNative();     // Catch: IOException -> L134
        return;
    L169:
        return;
    L93:
        th = move-exception;
        throw th;
    L98:
        if (e.getMessage().contains("unexpected CCS") == false) goto L100;
        Platform.logEvent(String.format("ssl_unexpected_ccs: host=%s", new Object[]{getHostnameOrIP()}));     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L100:
        throw e;     // Catch: Throwable -> L110 SSLProtocolException -> L112
    L110:
        th = move-exception;
        if (1 != 0) goto L117;
    L125:
        throw th;
    L117:
        monitor-enter(this.ssl);
        transitionTo(8);     // Catch: Throwable -> L122
        this.ssl.notifyAll();     // Catch: Throwable -> L122
        shutdownAndFreeSslNative();     // Catch: IOException -> L135
    L122:
        th = move-exception;
        throw th;
    L112:
        e = move-exception;
        throw ((SSLHandshakeException) new SSLHandshakeException("Handshake failed").initCause(e));     // Catch: Throwable -> L110
    L126:
        monitor-exit(r0);     // Catch: Throwable -> L128
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public final void verifyCertificateChain(byte[][] r5, String r6) throws CertificateException {
        if (r5 == null) goto L15;
    L19:
        e = move-exception;
        throw e;
    L16:
        e = move-exception;
        throw new CertificateException(e);
    L4:
        if (r5.length == 0) goto L15;
        X509Certificate[] r7 = SSLUtils.decodeX509CertificateChain(r5);     // Catch: Exception -> L16 CertificateException -> L19
        X509TrustManager r0 = this.sslParameters.getX509TrustManager();     // Catch: Exception -> L16 CertificateException -> L19
        if (r0 == null) goto L13;
        this.activeSession.onPeerCertificatesReceived(getHostnameOrIP(), getPort(), r7);     // Catch: Exception -> L16 CertificateException -> L19
        if (getUseClientMode() == false) goto L10;
        Platform.checkServerTrusted(r0, r7, r6, this);     // Catch: Exception -> L16 CertificateException -> L19
        return;
    L10:
        Platform.checkClientTrusted(r0, r7, r7[0].getPublicKey().getAlgorithm(), this);     // Catch: Exception -> L16 CertificateException -> L19
        return;
    L13:
        throw new CertificateException("No X.509 TrustManager");     // Catch: Exception -> L16 CertificateException -> L19
    L15:
        throw new CertificateException("Peer sent no certificate");     // Catch: Exception -> L16 CertificateException -> L19
    }
}
