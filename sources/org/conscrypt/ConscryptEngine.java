package org.conscrypt;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECKey;
import java.security.spec.ECParameterSpec;
import javax.crypto.SecretKey;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
final class ConscryptEngine extends AbstractConscryptEngine implements NativeCrypto.SSLHandshakeCallbacks, SSLParametersImpl.AliasChooser, SSLParametersImpl.PSKCallbacks {
    private static final SSLEngineResult CLOSED_NOT_HANDSHAKING = null;
    private static final SSLEngineResult NEED_UNWRAP_CLOSED = null;
    private static final SSLEngineResult NEED_UNWRAP_OK = null;
    private static final SSLEngineResult NEED_WRAP_CLOSED = null;
    private static final SSLEngineResult NEED_WRAP_OK = null;
    private static BufferAllocator defaultBufferAllocator;
    private ActiveSession activeSession;
    private BufferAllocator bufferAllocator;
    private OpenSSLKey channelIdPrivateKey;
    private SessionSnapshot closedSession;
    private final SSLSession externalSession;
    private boolean handshakeFinished;
    private HandshakeListener handshakeListener;
    private ByteBuffer lazyDirectBuffer;
    private int maxSealOverhead;
    private final NativeSsl.BioWrapper networkBio;
    private String peerHostname;
    private final PeerInfoProvider peerInfoProvider;
    private final ByteBuffer[] singleDstBuffer;
    private final ByteBuffer[] singleSrcBuffer;
    private final NativeSsl ssl;
    private final SSLParametersImpl sslParameters;
    private int state;

    static {
        NEED_UNWRAP_OK = new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_UNWRAP, 0, 0);
        NEED_UNWRAP_CLOSED = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NEED_UNWRAP, 0, 0);
        NEED_WRAP_OK = new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, 0);
        NEED_WRAP_CLOSED = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, 0);
        CLOSED_NOT_HANDSHAKING = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, 0);
        defaultBufferAllocator = null;
    }

    ConscryptEngine(String r3, int r4, SSLParametersImpl r5) {
        this.bufferAllocator = defaultBufferAllocator;
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        this.sslParameters = r5;
        this.peerInfoProvider = PeerInfoProvider.forHostAndPort(r3, r4);
        NativeSsl r6 = newSsl(r5, this, this);
        this.ssl = r6;
        this.networkBio = r6.newBio();
    }

    ConscryptEngine(SSLParametersImpl r3) {
        this.bufferAllocator = defaultBufferAllocator;
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        this.sslParameters = r3;
        this.peerInfoProvider = PeerInfoProvider.nullProvider();
        NativeSsl r4 = newSsl(r3, this, this);
        this.ssl = r4;
        this.networkBio = r4.newBio();
    }

    ConscryptEngine(SSLParametersImpl r3, PeerInfoProvider r4, SSLParametersImpl.AliasChooser r5) {
        this.bufferAllocator = defaultBufferAllocator;
        this.externalSession = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass1(this)));
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        this.sslParameters = r3;
        this.peerInfoProvider = (PeerInfoProvider) Preconditions.checkNotNull(r4, "peerInfoProvider");
        NativeSsl r6 = newSsl(r3, this, r5);
        this.ssl = r6;
        this.networkBio = r6.newBio();
    }

    static /* synthetic */ ConscryptSession access$000(ConscryptEngine r0) {
        return r0.provideSession();
    }

    static /* synthetic */ ConscryptSession access$100(ConscryptEngine r0) {
        return r0.provideHandshakeSession();
    }

    private void beginHandshakeInternal() throws SSLException {
        int r0 = this.state;
        if (r0 == 0) goto L34;
        if (r0 != 1) goto L7;
        transitionTo(2);
        this.ssl.initialize(getHostname(), this.channelIdPrivateKey);     // Catch: Throwable -> L23 IOException -> L25
        if (getUseClientMode() == false) goto L21;
        NativeSslSession r1 = clientSessionContext().getCachedSession(getHostname(), getPeerPort(), this.sslParameters);     // Catch: Throwable -> L23 IOException -> L25
        if (r1 == null) goto L21;
        r1.offerToResume(this.ssl);     // Catch: Throwable -> L23 IOException -> L25
    L21:
        this.maxSealOverhead = this.ssl.getMaxSealOverhead();     // Catch: Throwable -> L23 IOException -> L25
        handshake();     // Catch: Throwable -> L23 IOException -> L25
        return;
    L23:
        th = move-exception;
        closeAndFreeResources();
        throw th;
    L25:
        e = move-exception;
        if (e.getMessage().contains("unexpected CCS") == false) goto L29;
        Platform.logEvent(String.format("ssl_unexpected_ccs: host=%s", new Object[]{getPeerHost()}));     // Catch: Throwable -> L23
    L29:
        closeAll();     // Catch: Throwable -> L23
        throw SSLUtils.toSSLHandshakeException(e);     // Catch: Throwable -> L23
    L7:
        if (r0 == 6) goto L14;
        if (r0 == 7) goto L14;
        if (r0 == 8) goto L14;
        return;
    L14:
        throw new SSLHandshakeException("Engine has already been closed");
    L34:
        throw new IllegalStateException("Client/server mode must be set before handshake");
    }

    private static int calcDstsLength(ByteBuffer[] r7, int r8, int r9) {
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r1 >= r7.length) goto L18;
        ByteBuffer r3 = r7[r1];
        if (r3 == null) goto L8;
        boolean r4 = true;
    L9:
        Preconditions.checkArgument(r4, "dsts[%d] is null", Integer.valueOf(r1));
        if (r3.isReadOnly() == true) goto L17;
        if (r1 < r8) goto L15;
        if (r1 >= (r8 + r9)) goto L15;
        r2 = r2 + r3.remaining();
    L15:
        r1 = r1 + 1;
        goto L4
    L17:
        throw new ReadOnlyBufferException();
    L8:
        r4 = false;
        goto L9
    L18:
        return r2;
    }

    private static long calcSrcsLength(ByteBuffer[] r4, int r5, int r6) {
        long r0 = 0;
    L3:
        if (r5 >= r6) goto L9;
        ByteBuffer r2 = r4[r5];
        if (r2 == null) goto L8;
        r0 = r0 + ((long) r2.remaining());
        r5 = r5 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException("srcs[" + r5 + "] is null");
    L9:
        return r0;
    }

    private ClientSessionContext clientSessionContext() {
        return this.sslParameters.getClientSessionContext();
    }

    private void closeAll() {
        closeOutbound();
        closeInbound();
    }

    private void closeAndFreeResources() {
        transitionTo(8);
        if (this.ssl.isClosed() == true) goto L6;
        this.ssl.close();
        this.networkBio.close();
        return;
    }

    private SSLException convertException(Throwable r2) {
        if ((r2 instanceof SSLHandshakeException) == true) goto L10;
        if (this.handshakeFinished == false) goto L10;
        return SSLUtils.toSSLException(r2);
    L10:
        return SSLUtils.toSSLHandshakeException(r2);
    }

    private long directByteBufferAddress(ByteBuffer r3, int r4) {
        return NativeCrypto.getDirectBufferAddress(r3) + ((long) r4);
    }

    private void finishHandshake() throws SSLException {
        this.handshakeFinished = true;
        HandshakeListener r0 = this.handshakeListener;
        if (r0 == null) goto L6;
        r0.onHandshakeFinished();
        return;
    }

    private void freeIfDone() {
        if (isInboundDone() == true) goto L5;
        return;
    L5:
        if (isOutboundDone() == false) goto L9;
        closeAndFreeResources();
        return;
    }

    static BufferAllocator getDefaultBufferAllocator() {
        return defaultBufferAllocator;
    }

    private SSLEngineResult.Status getEngineStatus() {
        int r0 = this.state;
        if (r0 == 6) goto L11;
        if (r0 == 7) goto L11;
        if (r0 == 8) goto L11;
        return SSLEngineResult.Status.OK;
    L11:
        return SSLEngineResult.Status.CLOSED;
    }

    private SSLEngineResult.HandshakeStatus getHandshakeStatus(int r2) {
        if (this.handshakeFinished == true) goto L6;
        return pendingStatus(r2);
    L6:
        return SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    private SSLEngineResult.HandshakeStatus getHandshakeStatusInternal() {
        if (this.handshakeFinished == false) goto L7;
        return SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    L7:
        switch(this.state) {
            case 0: goto L15;
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L15;
            case 5: goto L15;
            case 6: goto L15;
            case 7: goto L15;
            case 8: goto L15;
            default: goto L9;
        };
    L9:
        throw new IllegalStateException("Unexpected engine state: " + this.state);
    L11:
        return SSLEngineResult.HandshakeStatus.NEED_WRAP;
    L13:
        return pendingStatus(pendingOutboundEncryptedBytes());
    L15:
        return SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    private ByteBuffer getOrCreateLazyDirectBuffer() {
        if (this.lazyDirectBuffer != null) goto L5;
        this.lazyDirectBuffer = ByteBuffer.allocateDirect(Math.max(16384, 16709));
    L5:
        this.lazyDirectBuffer.clear();
        return this.lazyDirectBuffer;
    }

    private SSLEngineResult.HandshakeStatus handshake() throws SSLException {
        int r0 = this.ssl.doHandshake();     // Catch: Exception -> L13 IOException -> L15
        if (r0 == 2) goto L12;
        if (r0 == 3) goto L10;
        this.activeSession.onPeerCertificateAvailable(getPeerHost(), getPeerPort());     // Catch: Exception -> L13
        finishHandshake();     // Catch: Exception -> L13
        return SSLEngineResult.HandshakeStatus.FINISHED;
    L10:
        return SSLEngineResult.HandshakeStatus.NEED_WRAP;
    L12:
        return pendingStatus(pendingOutboundEncryptedBytes());
    L13:
        e = move-exception;
        throw SSLUtils.toSSLHandshakeException(e);
    L15:
        e = move-exception;
        closeAll();     // Catch: Exception -> L13
        throw e;     // Catch: Exception -> L13
    }

    private boolean isHandshakeStarted() {
        int r0 = this.state;
        if (r0 != 0) goto L5;
        return false;
    L5:
        if (r0 == 1) goto L9;
        return true;
    L9:
        return false;
    }

    private SSLEngineResult.HandshakeStatus mayFinishHandshake(SSLEngineResult.HandshakeStatus r2) throws SSLException {
        if (this.handshakeFinished == false) goto L5;
        return r2;
    L5:
        if (r2 == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) goto L7;
        return r2;
    L7:
        return handshake();
    }

    private SSLEngineResult newResult(int r4, int r5, SSLEngineResult.HandshakeStatus r6) throws SSLException {
        SSLEngineResult.Status r1 = getEngineStatus();
        if (r6 == SSLEngineResult.HandshakeStatus.FINISHED) goto L7;
        r6 = getHandshakeStatusInternal();
    L7:
        return new SSLEngineResult(r1, mayFinishHandshake(r6), r4, r5);
    }

    private static NativeSsl newSsl(SSLParametersImpl r0, ConscryptEngine r1, SSLParametersImpl.AliasChooser r2) {
        return NativeSsl.newInstance(r0, r1, r2, r1);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private SSLException newSslExceptionWithMessage(String r2) {
        if (this.handshakeFinished == true) goto L7;
        return new SSLException(r2);
    L7:
        return new SSLHandshakeException(r2);
    }

    private int pendingInboundCleartextBytes() {
        return this.ssl.getPendingReadableBytes();
    }

    private static SSLEngineResult.HandshakeStatus pendingStatus(int r0) {
        if (r0 <= 0) goto L5;
        return SSLEngineResult.HandshakeStatus.NEED_WRAP;
    L5:
        return SSLEngineResult.HandshakeStatus.NEED_UNWRAP;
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
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.state != 2) goto L7;
        ConscryptSession r1 = this.activeSession;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = SSLNullSession.getNullSession();     // Catch: Throwable -> L10
        goto L8
    }

    private ConscryptSession provideSession() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L20
        if (r1 != 8) goto L13;
        ConscryptSession r2 = this.closedSession;     // Catch: Throwable -> L20
        if (r2 != null) goto L10;
        r2 = SSLNullSession.getNullSession();     // Catch: Throwable -> L20
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r2;
    L13:
        if (r1 >= 3) goto L17;
        ConscryptSession r3 = SSLNullSession.getNullSession();     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r3;
    L17:
        ActiveSession r4 = this.activeSession;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r4;
    L20:
        th = move-exception;
        throw th;
    }

    private int readEncryptedData(ByteBuffer r4, int r5) throws SSLException {
        int r1 = r4.position();     // Catch: Exception -> L12
        if (r4.remaining() < r5) goto L16;
        int r6 = Math.min(r5, r4.limit() - r1);     // Catch: Exception -> L12
        if (r4.isDirect() == false) goto L11;
        int r0 = readEncryptedDataDirect(r4, r1, r6);     // Catch: Exception -> L12
        if (r0 <= 0) goto L17;
        r4.position(r1 + r0);     // Catch: Exception -> L12
        return r0;
    L17:
        return r0;
    L11:
        return readEncryptedDataHeap(r4, r6);
    L16:
        return 0;
    L12:
        e = move-exception;
        throw convertException(e);
    }

    private int readEncryptedDataDirect(ByteBuffer r2, int r3, int r4) throws IOException {
        return this.networkBio.readDirectByteBuffer(directByteBufferAddress(r2, r3), r4);
    }

    private int readEncryptedDataHeap(ByteBuffer r4, int r5) throws IOException {
        AllocatedBuffer r0 = null;
        BufferAllocator r1 = this.bufferAllocator;     // Catch: Throwable -> L13
        if (r1 == null) goto L6;
        r0 = r1.allocateDirectBuffer(r5);     // Catch: Throwable -> L13
        ByteBuffer r2 = r0.nioBuffer();     // Catch: Throwable -> L13
    L7:
        int r6 = readEncryptedDataDirect(r2, 0, Math.min(r5, r2.remaining()));     // Catch: Throwable -> L13
        if (r6 <= 0) goto L10;
        r2.position(r6);     // Catch: Throwable -> L13
        r2.flip();     // Catch: Throwable -> L13
        r4.put(r2);     // Catch: Throwable -> L13
    L10:
        if (r0 == null) goto L12;
        r0.release();
    L12:
        return r6;
    L6:
        r2 = getOrCreateLazyDirectBuffer();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        if (r0 == null) goto L16;
        r0.release();
    L16:
        throw th;
    }

    private SSLEngineResult readPendingBytesFromBIO(ByteBuffer r4, int r5, int r6, SSLEngineResult.HandshakeStatus r7) throws SSLException {
        int r0 = pendingOutboundEncryptedBytes();     // Catch: Exception -> L24
        if (r0 > 0) goto L5;
        return null;
    L5:
        if (r4.remaining() >= r0) goto L12;
        SSLEngineResult.Status r1 = SSLEngineResult.Status.BUFFER_OVERFLOW;     // Catch: Exception -> L24
        if (r7 == SSLEngineResult.HandshakeStatus.FINISHED) goto L11;
        r7 = getHandshakeStatus(r0);     // Catch: Exception -> L24
    L11:
        return new SSLEngineResult(r1, mayFinishHandshake(r7), r5, r6);
    L12:
        int r8 = readEncryptedData(r4, r0);     // Catch: Exception -> L24
        if (r8 > 0) goto L15;
        NativeCrypto.SSL_clear_error();     // Catch: Exception -> L24
    L16:
        SSLEngineResult.Status r2 = getEngineStatus();     // Catch: Exception -> L24
        if (r7 == SSLEngineResult.HandshakeStatus.FINISHED) goto L21;
        r7 = getHandshakeStatus(r0);     // Catch: Exception -> L24
    L21:
        return new SSLEngineResult(r2, mayFinishHandshake(r7), r5, r6);
    L15:
        r6 = r6 + r8;     // Catch: Exception -> L24
        r0 = r0 - r8;     // Catch: Exception -> L24
    L24:
        e = move-exception;
        throw convertException(e);
    }

    private int readPlaintextData(ByteBuffer r4) throws IOException {
        int r0 = r4.position();     // Catch: CertificateException -> L10
        int r1 = Math.min(16709, r4.limit() - r0);     // Catch: CertificateException -> L10
        if (r4.isDirect() == false) goto L9;
        int r2 = readPlaintextDataDirect(r4, r0, r1);     // Catch: CertificateException -> L10
        if (r2 <= 0) goto L7;
        r4.position(r0 + r2);     // Catch: CertificateException -> L10
    L7:
        return r2;
    L9:
        return readPlaintextDataHeap(r4, r1);
    L10:
        e = move-exception;
        throw convertException(e);
    }

    private int readPlaintextDataDirect(ByteBuffer r2, int r3, int r4) throws IOException, CertificateException {
        return this.ssl.readDirectByteBuffer(directByteBufferAddress(r2, r3), r4);
    }

    private int readPlaintextDataHeap(ByteBuffer r4, int r5) throws IOException, CertificateException {
        AllocatedBuffer r0 = null;
        BufferAllocator r1 = this.bufferAllocator;     // Catch: Throwable -> L13
        if (r1 == null) goto L6;
        r0 = r1.allocateDirectBuffer(r5);     // Catch: Throwable -> L13
        ByteBuffer r2 = r0.nioBuffer();     // Catch: Throwable -> L13
    L7:
        int r6 = readPlaintextDataDirect(r2, 0, Math.min(r5, r2.remaining()));     // Catch: Throwable -> L13
        if (r6 <= 0) goto L10;
        r2.position(r6);     // Catch: Throwable -> L13
        r2.flip();     // Catch: Throwable -> L13
        r4.put(r2);     // Catch: Throwable -> L13
    L10:
        if (r0 == null) goto L12;
        r0.release();
    L12:
        return r6;
    L6:
        r2 = getOrCreateLazyDirectBuffer();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        if (r0 == null) goto L16;
        r0.release();
    L16:
        throw th;
    }

    private void resetSingleDstBuffer() {
        this.singleDstBuffer[0] = null;
    }

    private void resetSingleSrcBuffer() {
        this.singleSrcBuffer[0] = null;
    }

    private void sendSSLShutdown() {
        this.ssl.shutdown();     // Catch: IOException -> L4
        return;
    }

    private AbstractSessionContext sessionContext() {
        return this.sslParameters.getSessionContext();
    }

    static void setDefaultBufferAllocator(BufferAllocator r0) {
        defaultBufferAllocator = r0;
    }

    private ByteBuffer[] singleDstBuffer(ByteBuffer r3) {
        ByteBuffer[] r0 = this.singleDstBuffer;
        r0[0] = r3;
        return r0;
    }

    private ByteBuffer[] singleSrcBuffer(ByteBuffer r3) {
        ByteBuffer[] r0 = this.singleSrcBuffer;
        r0[0] = r3;
        return r0;
    }

    private void transitionTo(int r4) {
        if (r4 != 2) goto L5;
        this.handshakeFinished = false;
        this.activeSession = new ActiveSession(this.ssl, this.sslParameters.getSessionContext());
    L14:
        this.state = r4;
        return;
    L5:
        if (r4 != 8) goto L14;
        if (this.ssl.isClosed() == true) goto L14;
        int r2 = this.state;
        if (r2 < 2) goto L14;
        if (r2 >= 8) goto L14;
        this.closedSession = new SessionSnapshot(this.activeSession);
        goto L14
    }

    private int writeEncryptedData(ByteBuffer r3, int r4) throws SSLException {
        int r0 = r3.position();     // Catch: IOException -> L9
        if (r3.isDirect() == false) goto L5;
        int r5 = writeEncryptedDataDirect(r3, r0, r4);     // Catch: IOException -> L9
    L6:
        if (r5 <= 0) goto L8;
        r3.position(r0 + r5);     // Catch: IOException -> L9
    L8:
        return r5;
    L5:
        r5 = writeEncryptedDataHeap(r3, r0, r4);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        closeAll();
        throw new SSLException(e);
    }

    private int writeEncryptedDataDirect(ByteBuffer r2, int r3, int r4) throws IOException {
        return this.networkBio.writeDirectByteBuffer(directByteBufferAddress(r2, r3), r4);
    }

    private int writeEncryptedDataHeap(ByteBuffer r5, int r6, int r7) throws IOException {
        AllocatedBuffer r0 = null;
        BufferAllocator r1 = this.bufferAllocator;     // Catch: Throwable -> L11
        if (r1 == null) goto L6;
        r0 = r1.allocateDirectBuffer(r7);     // Catch: Throwable -> L11
        ByteBuffer r2 = r0.nioBuffer();     // Catch: Throwable -> L11
    L7:
        int r3 = r5.limit();     // Catch: Throwable -> L11
        int r8 = Math.min(Math.min(r3 - r6, r7), r2.remaining());     // Catch: Throwable -> L11
        r5.limit(r6 + r8);     // Catch: Throwable -> L11
        r2.put(r5);     // Catch: Throwable -> L11
        r5.limit(r3);     // Catch: Throwable -> L11
        r5.position(r6);     // Catch: Throwable -> L11
        int r9 = writeEncryptedDataDirect(r2, 0, r8);     // Catch: Throwable -> L11
        r5.position(r6);     // Catch: Throwable -> L11
        if (r0 == null) goto L10;
        r0.release();
    L10:
        return r9;
    L6:
        r2 = getOrCreateLazyDirectBuffer();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        if (r0 == null) goto L14;
        r0.release();
    L14:
        throw th;
    }

    private int writePlaintextData(ByteBuffer r3, int r4) throws SSLException {
        int r0 = r3.position();     // Catch: Exception -> L9
        if (r3.isDirect() == false) goto L5;
        int r5 = writePlaintextDataDirect(r3, r0, r4);     // Catch: Exception -> L9
    L6:
        if (r5 <= 0) goto L8;
        r3.position(r0 + r5);     // Catch: Exception -> L9
    L8:
        return r5;
    L5:
        r5 = writePlaintextDataHeap(r3, r0, r4);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        throw convertException(e);
    }

    private int writePlaintextDataDirect(ByteBuffer r2, int r3, int r4) throws IOException {
        return this.ssl.writeDirectByteBuffer(directByteBufferAddress(r2, r3), r4);
    }

    private int writePlaintextDataHeap(ByteBuffer r5, int r6, int r7) throws IOException {
        AllocatedBuffer r0 = null;
        BufferAllocator r1 = this.bufferAllocator;     // Catch: Throwable -> L11
        if (r1 == null) goto L6;
        r0 = r1.allocateDirectBuffer(r7);     // Catch: Throwable -> L11
        ByteBuffer r2 = r0.nioBuffer();     // Catch: Throwable -> L11
    L7:
        int r3 = r5.limit();     // Catch: Throwable -> L11
        int r8 = Math.min(r7, r2.remaining());     // Catch: Throwable -> L11
        r5.limit(r6 + r8);     // Catch: Throwable -> L11
        r2.put(r5);     // Catch: Throwable -> L11
        r2.flip();     // Catch: Throwable -> L11
        r5.limit(r3);     // Catch: Throwable -> L11
        r5.position(r6);     // Catch: Throwable -> L11
        int r9 = writePlaintextDataDirect(r2, 0, r8);     // Catch: Throwable -> L11
        if (r0 == null) goto L10;
        r0.release();
    L10:
        return r9;
    L6:
        r2 = getOrCreateLazyDirectBuffer();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        if (r0 == null) goto L14;
        r0.release();
    L14:
        throw th;
    }

    @Override // javax.net.ssl.SSLEngine
    public void beginHandshake() throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        beginHandshakeInternal();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.SSLParametersImpl.AliasChooser
    public String chooseClientAlias(X509KeyManager r2, X500Principal[] r3, String[] r4) {
        if ((r2 instanceof X509ExtendedKeyManager) == false) goto L7;
        return ((X509ExtendedKeyManager) r2).chooseEngineClientAlias(r4, r3, this);
    L7:
        return r2.chooseClientAlias(r4, r3, null);
    }

    @Override // org.conscrypt.SSLParametersImpl.PSKCallbacks
    public String chooseClientPSKIdentity(PSKKeyManager r1, String r2) {
        return r1.chooseClientKeyIdentity(r2, this);
    }

    @Override // org.conscrypt.SSLParametersImpl.AliasChooser
    public String chooseServerAlias(X509KeyManager r3, String r4) {
        if ((r3 instanceof X509ExtendedKeyManager) == false) goto L7;
        return ((X509ExtendedKeyManager) r3).chooseEngineServerAlias(r4, null, this);
    L7:
        return r3.chooseServerAlias(r4, null, null);
    }

    @Override // org.conscrypt.SSLParametersImpl.PSKCallbacks
    public String chooseServerPSKIdentityHint(PSKKeyManager r1) {
        return r1.chooseServerKeyIdentityHint(this);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public void clientCertificateRequested(byte[] r2, int[] r3, byte[][] r4) throws CertificateEncodingException, SSLException {
        this.ssl.chooseClientCertificate(r2, r3, r4);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public int clientPSKKeyRequested(String r2, byte[] r3, byte[] r4) {
        return this.ssl.clientPSKKeyRequested(r2, r3, r4);
    }

    @Override // javax.net.ssl.SSLEngine
    public void closeInbound() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L21
        if (r1 != 8) goto L7;
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L7:
        if (r1 == 6) goto L19;
        if (isHandshakeStarted() == true) goto L12;
        closeAndFreeResources();     // Catch: Throwable -> L21
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L12:
        if (this.state != 7) goto L14;
        transitionTo(8);     // Catch: Throwable -> L21
    L15:
        freeIfDone();     // Catch: Throwable -> L21
        goto L17
    L14:
        transitionTo(6);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLEngine
    public void closeOutbound() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L21
        if (r1 != 8) goto L7;
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L7:
        if (r1 == 7) goto L19;
        if (isHandshakeStarted() == true) goto L12;
        closeAndFreeResources();     // Catch: Throwable -> L21
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L12:
        if (this.state != 6) goto L14;
        transitionTo(8);     // Catch: Throwable -> L21
    L15:
        sendSSLShutdown();     // Catch: Throwable -> L21
        freeIfDone();     // Catch: Throwable -> L21
        goto L17
    L14:
        transitionTo(7);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine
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

    protected void finalize() throws Throwable {
        transitionTo(8);     // Catch: Throwable -> L6
        super.finalize();
        return;
    L6:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public String getApplicationProtocol() {
        return provideAfterHandshakeSession().getApplicationProtocol();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    String[] getApplicationProtocols() {
        return this.sslParameters.getApplicationProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    byte[] getChannelId() throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (getUseClientMode() == true) goto L14;
        if (isHandshakeStarted() == true) goto L12;
        byte[] r1 = this.ssl.getTlsChannelId();     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L12:
        throw new IllegalStateException("Channel ID is only available after handshake completes");     // Catch: Throwable -> L15
    L14:
        throw new IllegalStateException("Not allowed in client mode");     // Catch: Throwable -> L15
    }

    @Override // javax.net.ssl.SSLEngine
    public Runnable getDelegatedTask() {
        return null;
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getEnableSessionCreation() {
        return this.sslParameters.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getEnabledCipherSuites() {
        return this.sslParameters.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getEnabledProtocols() {
        return this.sslParameters.getEnabledProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public String getHandshakeApplicationProtocol() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.state < 2) goto L7;
        String r1 = getApplicationProtocol();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = null;
        goto L8
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLEngineResult.HandshakeStatus getHandshakeStatus() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        SSLEngineResult.HandshakeStatus r1 = getHandshakeStatusInternal();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    String getHostname() {
        String r0 = this.peerHostname;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.peerInfoProvider.getHostname();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getNeedClientAuth() {
        return this.sslParameters.getNeedClientAuth();
    }

    @Override // org.conscrypt.SSLParametersImpl.PSKCallbacks
    public SecretKey getPSKKey(PSKKeyManager r1, String r2, String r3) {
        return r1.getKey(r2, r3, this);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public String getPeerHost() {
        String r0 = this.peerHostname;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.peerInfoProvider.getHostnameOrIP();
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public int getPeerPort() {
        return this.peerInfoProvider.getPort();
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLParameters getSSLParameters() {
        SSLParameters r0 = super.getSSLParameters();
        Platform.getSSLParameters(r0, this.sslParameters, this);
        return r0;
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLSession getSession() {
        return this.externalSession;
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getSupportedCipherSuites() {
        return NativeCrypto.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getSupportedProtocols() {
        return NativeCrypto.getSupportedProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    byte[] getTlsUnique() {
        return this.ssl.getTlsUnique();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getUseClientMode() {
        return this.sslParameters.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getWantClientAuth() {
        return this.sslParameters.getWantClientAuth();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    SSLSession handshakeSession() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.state != 2) goto L10;
        SSLSession r1 = Platform.wrapSSLSession(new ExternalSession(new AnonymousClass2(this)));     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean isInboundDone() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L16
        if (r1 == 8) goto L11;
        if (r1 == 6) goto L11;
        if (this.ssl.wasShutdownReceived() == true) goto L11;
    L13:
        boolean r2 = false;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r2;
    L11:
        if (pendingInboundCleartextBytes() != 0) goto L13;
        r2 = true;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean isOutboundDone() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L16
        if (r1 == 8) goto L11;
        if (r1 == 7) goto L11;
        if (this.ssl.wasShutdownSent() == true) goto L11;
    L13:
        boolean r2 = false;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r2;
    L11:
        if (pendingOutboundEncryptedBytes() != 0) goto L13;
        r2 = true;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    int maxSealOverhead() {
        return this.maxSealOverhead;
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public void onNewSessionEstablished(long r2) {
        NativeCrypto.SSL_SESSION_up_ref(r2);     // Catch: Exception -> L4
        NativeSslSession r3 = NativeSslSession.newInstance(new NativeRef.SSL_SESSION(r2), this.activeSession);     // Catch: Exception -> L4
        sessionContext().cacheSession(r3);     // Catch: Exception -> L4
        return;
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public void onSSLStateChange(int r3, int r4) {
        NativeSsl r5 = this.ssl;
        monitor-enter(r5);
        if (r3 != 16) goto L7;
        transitionTo(2);     // Catch: Throwable -> L20
    L18:
        monitor-exit(r5);     // Catch: Throwable -> L20
        return;
    L7:
        if (r3 != 32) goto L18;
        int r6 = this.state;     // Catch: Throwable -> L20
        if (r6 != 2) goto L12;
    L16:
        transitionTo(3);     // Catch: Throwable -> L20
        goto L18
    L12:
        if (r6 == 4) goto L16;
        throw new IllegalStateException("Completed handshake while in mode " + this.state);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    int pendingOutboundEncryptedBytes() {
        return this.networkBio.getPendingWrittenBytes();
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
    public void serverCertificateRequested() throws IOException {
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
    public int serverPSKKeyRequested(String r2, String r3, byte[] r4) {
        return this.ssl.serverPSKKeyRequested(r2, r3, r4);
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public long serverSessionRequested(byte[] r3) {
        return 0;
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setApplicationProtocolSelector(ApplicationProtocolSelector r2) {
        if (r2 != null) goto L4;
        ApplicationProtocolSelectorAdapter r3 = null;
    L5:
        setApplicationProtocolSelector(r3);
        return;
    L4:
        r3 = new ApplicationProtocolSelectorAdapter(this, r2);
        goto L5
    }

    void setApplicationProtocolSelector(ApplicationProtocolSelectorAdapter r2) {
        this.sslParameters.setApplicationProtocolSelector(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setApplicationProtocols(String[] r2) {
        this.sslParameters.setApplicationProtocols(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setBufferAllocator(BufferAllocator r3) {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (isHandshakeStarted() == true) goto L10;
        this.bufferAllocator = r3;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Could not set buffer allocator after the initial handshake has begun.");     // Catch: Throwable -> L11
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setChannelIdEnabled(boolean r3) {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (getUseClientMode() == true) goto L14;
        if (isHandshakeStarted() == true) goto L12;
        this.sslParameters.channelIdEnabled = r3;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        throw new IllegalStateException("Could not enable/disable Channel ID after the initial handshake has begun.");     // Catch: Throwable -> L15
    L14:
        throw new IllegalStateException("Not allowed in client mode");     // Catch: Throwable -> L15
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setChannelIdPrivateKey(PrivateKey r5) {
        if (getUseClientMode() == false) goto L28;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L7:
        if (isHandshakeStarted() == true) goto L23;
        ECParameterSpec r1 = null;
        if (r5 != null) goto L13;
        this.sslParameters.channelIdEnabled = false;     // Catch: Throwable -> L24
        this.channelIdPrivateKey = null;     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L13:
        this.sslParameters.channelIdEnabled = true;     // Catch: Throwable -> L24
        if ((r5 instanceof ECKey) == false) goto L17;
        r1 = ((ECKey) r5).getParams();     // Catch: InvalidKeyException -> L29 Throwable -> L24
    L17:
        if (r1 != null) goto L19;
        r1 = OpenSSLECGroupContext.getCurveByName("prime256v1").getECParameterSpec();     // Catch: InvalidKeyException -> L29 Throwable -> L24
    L19:
        this.channelIdPrivateKey = OpenSSLKey.fromECPrivateKeyForTLSStackOnly(r5, r1);     // Catch: InvalidKeyException -> L29 Throwable -> L24
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L23:
        throw new IllegalStateException("Could not change Channel ID private key after the initial handshake has begun.");     // Catch: Throwable -> L24
    L28:
        throw new IllegalStateException("Not allowed in server mode");
    }

    @Override // javax.net.ssl.SSLEngine
    public void setEnableSessionCreation(boolean r2) {
        this.sslParameters.setEnableSessionCreation(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setEnabledCipherSuites(String[] r2) {
        this.sslParameters.setEnabledCipherSuites(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setEnabledProtocols(String[] r2) {
        this.sslParameters.setEnabledProtocols(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setHandshakeListener(HandshakeListener r3) {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (isHandshakeStarted() == true) goto L10;
        this.handshakeListener = r3;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Handshake listener must be set before starting the handshake.");     // Catch: Throwable -> L11
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setHostname(String r3) {
        SSLParametersImpl r0 = this.sslParameters;
        if (r3 == null) goto L5;
        boolean r1 = true;
    L6:
        r0.setUseSni(r1);
        this.peerHostname = r3;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // javax.net.ssl.SSLEngine
    public void setNeedClientAuth(boolean r2) {
        this.sslParameters.setNeedClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setSSLParameters(SSLParameters r2) {
        super.setSSLParameters(r2);
        Platform.setSSLParameters(r2, this.sslParameters, this);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setUseClientMode(boolean r4) {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (isHandshakeStarted() == true) goto L10;
        transitionTo(1);     // Catch: Throwable -> L11
        this.sslParameters.setUseClientMode(r4);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalArgumentException("Can not change mode after handshake: state == " + this.state);     // Catch: Throwable -> L11
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setUseSessionTickets(boolean r2) {
        this.sslParameters.setUseSessionTickets(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setWantClientAuth(boolean r2) {
        this.sslParameters.setWantClientAuth(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer r2, ByteBuffer r3) throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        SSLEngineResult r4 = unwrap(singleSrcBuffer(r2), singleDstBuffer(r3));     // Catch: Throwable -> L8
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        resetSingleDstBuffer();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r4;
    L8:
        th = move-exception;
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        resetSingleDstBuffer();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer r2, ByteBuffer[] r3) throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        SSLEngineResult r4 = unwrap(singleSrcBuffer(r2), r3);     // Catch: Throwable -> L8
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r4;
    L8:
        th = move-exception;
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer r9, ByteBuffer[] r10, int r11, int r12) throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        SSLEngineResult r13 = unwrap(singleSrcBuffer(r9), 0, 1, r10, r11, r12);     // Catch: Throwable -> L8
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r13;
    L8:
        th = move-exception;
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    SSLEngineResult unwrap(ByteBuffer[] r18, int r19, int r20, ByteBuffer[] r21, int r22, int r23) throws SSLException {
        int r2 = r19;
        int r4 = r22;
        boolean r5 = true;
        int r6 = 0;
        if (r18 == null) goto L5;
        boolean r7 = true;
    L6:
        Preconditions.checkArgument(r7, "srcs is null");
        if (r21 == null) goto L9;
        boolean r8 = true;
    L10:
        Preconditions.checkArgument(r8, "dsts is null");
        int r9 = r2 + r20;
        Preconditions.checkPositionIndexes(r2, r9, r18.length);
        int r10 = r4 + r23;
        Preconditions.checkPositionIndexes(r4, r10, r21.length);
        int r11 = calcDstsLength(r21, r22, r23);
        long r12 = calcSrcsLength(r18, r2, r9);
        NativeSsl r13 = this.ssl;
        monitor-enter(r13);
        int r14 = this.state;     // Catch: Throwable -> L136
        if (r14 == 0) goto L135;
        if (r14 != 1) goto L17;
        beginHandshakeInternal();     // Catch: Throwable -> L136
    L24:
        SSLEngineResult.HandshakeStatus r15 = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;     // Catch: Throwable -> L136
        if (this.handshakeFinished == true) goto L37;
        r15 = handshake();     // Catch: Throwable -> L136
        if (r15 != SSLEngineResult.HandshakeStatus.NEED_WRAP) goto L32;
        SSLEngineResult r0 = NEED_WRAP_OK;     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r0;
    L32:
        if (this.state != 8) goto L37;
        SSLEngineResult r1 = NEED_WRAP_CLOSED;     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r1;
    L37:
        if (pendingInboundCleartextBytes() <= 0) goto L41;
        r5 = false;
    L41:
        if (r12 <= 0) goto L57;
        if (r5 == false) goto L57;
        if (r12 >= 5) goto L48;
        SSLEngineResult r3 = new SSLEngineResult(SSLEngineResult.Status.BUFFER_UNDERFLOW, getHandshakeStatus(), 0, 0);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r3;
    L48:
        int r16 = SSLUtils.getEncryptedPacketLength(r18, r19);     // Catch: Throwable -> L136
        if (r16 < 0) goto L56;
        if (r12 >= r16) goto L62;
        SSLEngineResult r17 = new SSLEngineResult(SSLEngineResult.Status.BUFFER_UNDERFLOW, getHandshakeStatus(), 0, 0);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r17;
    L62:
        if (r16 <= 0) goto L79;
        if (r2 >= r9) goto L79;
        int r110 = 0;
    L65:
        ByteBuffer r111 = r18[r2];     // Catch: Throwable -> L136
        int r112 = r111.remaining();     // Catch: Throwable -> L136
        if (r112 != 0) goto L68;
    L67:
        r2 = r2 + 1;     // Catch: Throwable -> L136
        if (r2 < r9) goto L65;
    L144:
        if (r11 <= 0) goto L140;
        int r24 = 0;
    L82:
        if (r4 >= r10) goto L115;
        ByteBuffer r25 = r21[r4];     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        if (r25.hasRemaining() == false) goto L91;
        int r26 = readPlaintextData(r25);     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        if (r26 <= 0) goto L93;
        r24 = r24 + r26;     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        if (r25.hasRemaining() == false) goto L91;
    L93:
        if (r26 != (-6)) goto L95;
        closeAll();     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        SSLEngineResult.Status r27 = SSLEngineResult.Status.CLOSED;     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        if (pendingOutboundEncryptedBytes() <= 0) goto L107;
        SSLEngineResult.HandshakeStatus r28 = SSLEngineResult.HandshakeStatus.NEED_WRAP;     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
    L108:
        SSLEngineResult r29 = new SSLEngineResult(r27, r28, r110, r24);     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r29;
    L107:
        r28 = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        goto L108
    L95:
        if (r26 != (-3)) goto L97;
    L101:
        SSLEngineResult r30 = newResult(r110, r24, r15);     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r30;
    L97:
        if (r26 == (-2)) goto L101;
        closeAll();     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
        throw newSslExceptionWithMessage("SSL_read");     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
    L91:
        r4 = r4 + 1;     // Catch: InterruptedIOException -> L111 IOException -> L128 Throwable -> L136
    L111:
        r6 = r24;
    L131:
        SSLEngineResult r31 = newResult(r110, r6, r15);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r31;
    L115:
        if (this.handshakeFinished == false) goto L117;
        r6 = pendingInboundCleartextBytes();     // Catch: Throwable -> L136
    L117:
        if (r6 <= 0) goto L125;
        SSLEngineResult.Status r32 = SSLEngineResult.Status.BUFFER_OVERFLOW;     // Catch: Throwable -> L136
        if (r15 == SSLEngineResult.HandshakeStatus.FINISHED) goto L122;
        r15 = getHandshakeStatusInternal();     // Catch: Throwable -> L136
    L122:
        SSLEngineResult r33 = new SSLEngineResult(r32, mayFinishHandshake(r15), r110, r24);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r33;
    L125:
        SSLEngineResult r34 = newResult(r110, r24, r15);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r34;
    L140:
        this.ssl.forceRead();     // Catch: IOException -> L128 InterruptedIOException -> L139 Throwable -> L136
        r24 = 0;
    L128:
        e = move-exception;
        closeAll();     // Catch: Throwable -> L136
        throw convertException(e);     // Catch: Throwable -> L136
    L68:
        int r113 = writeEncryptedData(r111, Math.min(r16, r112));     // Catch: Throwable -> L136
        if (r113 <= 0) goto L77;
        r110 = r110 + r113;     // Catch: Throwable -> L136
        r16 = r16 - r113;     // Catch: Throwable -> L136
        if (r16 == 0) goto L144;
        if (r113 != r112) goto L144;
    L77:
        NativeCrypto.SSL_clear_error();     // Catch: Throwable -> L136
    L79:
        r110 = 0;
        goto L144
    L56:
        throw new SSLException("Unable to parse TLS packet header");     // Catch: Throwable -> L136
    L57:
        if (r5 == false) goto L61;
        SSLEngineResult r35 = new SSLEngineResult(SSLEngineResult.Status.BUFFER_UNDERFLOW, getHandshakeStatus(), 0, 0);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r35;
    L61:
        r16 = 0;
        goto L62
    L17:
        if (r14 == 6) goto L20;
        if (r14 != 8) goto L24;
    L20:
        freeIfDone();     // Catch: Throwable -> L136
        SSLEngineResult r36 = new SSLEngineResult(SSLEngineResult.Status.CLOSED, getHandshakeStatusInternal(), 0, 0);     // Catch: Throwable -> L136
        monitor-exit(r13);     // Catch: Throwable -> L136
        return r36;
    L135:
        throw new IllegalStateException("Client/server mode must be set before calling unwrap");     // Catch: Throwable -> L136
    L136:
        th = move-exception;
        throw th;
    L9:
        r8 = false;
        goto L10
    L5:
        r7 = false;
        goto L6
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    SSLEngineResult unwrap(ByteBuffer[] r10, ByteBuffer[] r11) throws SSLException {
        boolean r0 = true;
        if (r10 == null) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "srcs is null");
        if (r11 != null) goto L10;
        r0 = false;
    L10:
        Preconditions.checkArgument(r0, "dsts is null");
        return unwrap(r10, 0, r10.length, r11, 0, r11.length);
    L5:
        r2 = false;
        goto L6
    }

    @Override // org.conscrypt.NativeCrypto.SSLHandshakeCallbacks
    public void verifyCertificateChain(byte[][] r5, String r6) throws CertificateException {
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
        this.activeSession.onPeerCertificatesReceived(getPeerHost(), getPeerPort(), r7);     // Catch: Exception -> L16 CertificateException -> L19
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

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer r2, ByteBuffer r3) throws SSLException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        SSLEngineResult r4 = wrap(singleSrcBuffer(r2), r3);     // Catch: Throwable -> L8
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r4;
    L8:
        th = move-exception;
        resetSingleSrcBuffer();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer[] r12, int r13, int r14, ByteBuffer r15) throws SSLException {
        if (r12 == null) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "srcs is null");
        if (r15 == null) goto L9;
        boolean r3 = true;
    L10:
        Preconditions.checkArgument(r3, "dst is null");
        int r16 = r14 + r13;
        Preconditions.checkPositionIndexes(r13, r16, r12.length);
        if (r15.isReadOnly() == true) goto L123;
        NativeSsl r4 = this.ssl;
        monitor-enter(r4);
        int r5 = this.state;     // Catch: Throwable -> L119
        if (r5 == 0) goto L118;
        if (r5 != 1) goto L19;
        beginHandshakeInternal();     // Catch: Throwable -> L119
    L31:
        SSLEngineResult.HandshakeStatus r6 = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;     // Catch: Throwable -> L119
        if (this.handshakeFinished == true) goto L43;
        r6 = handshake();     // Catch: Throwable -> L119
        if (r6 != SSLEngineResult.HandshakeStatus.NEED_UNWRAP) goto L39;
        SSLEngineResult r17 = NEED_UNWRAP_OK;     // Catch: Throwable -> L119
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r17;
    L39:
        if (this.state != 8) goto L43;
        SSLEngineResult r18 = NEED_UNWRAP_CLOSED;     // Catch: Throwable -> L119
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r18;
    L43:
        int r7 = r13;
        int r8 = 0;
    L45:
        if (r7 >= r16) goto L58;
        ByteBuffer r9 = r12[r7];     // Catch: Throwable -> L119
        if (r9 == null) goto L56;
        if (r8 == 16384) goto L54;
        r8 = r8 + r9.remaining();     // Catch: Throwable -> L119
        if (r8 > 16384) goto L53;
        if (r8 >= 0) goto L54;
    L53:
        r8 = 16384;
    L54:
        r7 = r7 + 1;     // Catch: Throwable -> L119
        goto L45
    L56:
        throw new IllegalArgumentException("srcs[" + r7 + "] is null");     // Catch: Throwable -> L119
    L58:
        if (r15.remaining() >= SSLUtils.calculateOutNetBufSize(r8)) goto L62;
        SSLEngineResult r19 = new SSLEngineResult(SSLEngineResult.Status.BUFFER_OVERFLOW, getHandshakeStatusInternal(), 0, 0);     // Catch: Throwable -> L119
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r19;
    L62:
        int r10 = 0;
        int r11 = 0;
    L63:
        if (r13 >= r16) goto L109;
        ByteBuffer r20 = r12[r13];     // Catch: Throwable -> L119
        if (r20 == null) goto L67;
        boolean r21 = true;
    L68:
        Preconditions.checkArgument(r21, "srcs[%d] is null", Integer.valueOf(r13));     // Catch: Throwable -> L119
    L70:
        if (r20.hasRemaining() == false) goto L108;
        int r22 = writePlaintextData(r20, Math.min(r20.remaining(), 16384 - r11));     // Catch: Throwable -> L119
        if (r22 <= 0) goto L82;
        r11 = r11 + r22;     // Catch: Throwable -> L119
        SSLEngineResult r23 = readPendingBytesFromBIO(r15, r11, r10, r6);     // Catch: Throwable -> L119
        if (r23 == null) goto L80;
        if (r23.getStatus() != SSLEngineResult.Status.OK) goto L77;
        r10 = r23.bytesProduced();     // Catch: Throwable -> L119
        goto L80
    L77:
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r23;
    L80:
        if (r11 != 16384) goto L70;
    L82:
        int r110 = this.ssl.getError(r22);     // Catch: Throwable -> L119
        if (r110 != 2) goto L85;
        SSLEngineResult r111 = readPendingBytesFromBIO(r15, r11, r10, r6);     // Catch: Throwable -> L119
        if (r111 != null) goto L106;
        r111 = new SSLEngineResult(getEngineStatus(), SSLEngineResult.HandshakeStatus.NEED_UNWRAP, r11, r10);     // Catch: Throwable -> L119
    L106:
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r111;
    L85:
        if (r110 != 3) goto L87;
        SSLEngineResult r112 = readPendingBytesFromBIO(r15, r11, r10, r6);     // Catch: Throwable -> L119
        if (r112 != null) goto L100;
        r112 = NEED_WRAP_CLOSED;     // Catch: Throwable -> L119
    L100:
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r112;
    L87:
        if (r110 != 6) goto L94;
        closeAll();     // Catch: Throwable -> L119
        SSLEngineResult r113 = readPendingBytesFromBIO(r15, r11, r10, r6);     // Catch: Throwable -> L119
        if (r113 != null) goto L92;
        r113 = CLOSED_NOT_HANDSHAKING;     // Catch: Throwable -> L119
    L92:
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r113;
    L94:
        closeAll();     // Catch: Throwable -> L119
        throw newSslExceptionWithMessage("SSL_write");     // Catch: Throwable -> L119
    L108:
        r13 = r13 + 1;     // Catch: Throwable -> L119
        goto L63
    L67:
        r21 = false;
    L109:
        if (r11 != 0) goto L114;
        SSLEngineResult r114 = readPendingBytesFromBIO(r15, 0, r10, r6);     // Catch: Throwable -> L119
        if (r114 == null) goto L114;
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r114;
    L114:
        SSLEngineResult r115 = newResult(r11, r10, r6);     // Catch: Throwable -> L119
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r115;
    L19:
        if (r5 == 7) goto L22;
        if (r5 != 8) goto L31;
    L22:
        SSLEngineResult r116 = readPendingBytesFromBIO(r15, 0, 0, SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING);     // Catch: Throwable -> L119
        if (r116 == null) goto L27;
        freeIfDone();     // Catch: Throwable -> L119
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r116;
    L27:
        SSLEngineResult r117 = new SSLEngineResult(SSLEngineResult.Status.CLOSED, getHandshakeStatusInternal(), 0, 0);     // Catch: Throwable -> L119
        monitor-exit(r4);     // Catch: Throwable -> L119
        return r117;
    L118:
        throw new IllegalStateException("Client/server mode must be set before calling wrap");     // Catch: Throwable -> L119
    L119:
        th = move-exception;
        throw th;
    L123:
        throw new ReadOnlyBufferException();
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = false;
        goto L6
    }
}
