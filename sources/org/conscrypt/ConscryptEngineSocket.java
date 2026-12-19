package org.conscrypt;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
class ConscryptEngineSocket extends OpenSSLSocketImpl implements SSLParametersImpl.AliasChooser {
    private static final ByteBuffer EMPTY_BUFFER = null;
    private BufferAllocator bufferAllocator;
    private final ConscryptEngine engine;
    private final Object handshakeLock;
    private SSLInputStream in;
    private SSLOutputStream out;
    private int state;
    private final Object stateLock;

    /* JADX INFO: renamed from: org.conscrypt.ConscryptEngineSocket$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = null;
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$Status = null;

        static {
            int[] r0 = new int[SSLEngineResult.Status.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$Status = r0;
            r0[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L25:
            $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.OK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L29:
            $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.CLOSED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L8:
            int[] r3 = new int[SSLEngineResult.HandshakeStatus.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = r3;
            r3[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L37:
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L23:
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L27:
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L35:
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L22
            return;
        }
    }

    private final class SSLInputStream extends InputStream {
        private final AllocatedBuffer allocatedBuffer;
        private final ByteBuffer fromEngine;
        private final ByteBuffer fromSocket;
        private final int fromSocketArrayOffset;
        private final Object readLock;
        private final byte[] singleByte;
        private InputStream socketInputStream;
        final /* synthetic */ ConscryptEngineSocket this$0;

        SSLInputStream(ConscryptEngineSocket r3) {
            this.this$0 = r3;
            this.readLock = new Object();
            this.singleByte = new byte[1];
            if (ConscryptEngineSocket.access$600(r3) == null) goto L5;
            AllocatedBuffer r0 = ConscryptEngineSocket.access$600(r3).allocateDirectBuffer(ConscryptEngineSocket.access$400(r3).getSession().getApplicationBufferSize());
            this.allocatedBuffer = r0;
            ByteBuffer r1 = r0.nioBuffer();
        L6:
            this.fromEngine = r1;
            this.fromEngine.flip();
            ByteBuffer r4 = ByteBuffer.allocate(ConscryptEngineSocket.access$400(r3).getSession().getPacketBufferSize());
            this.fromSocket = r4;
            this.fromSocketArrayOffset = r4.arrayOffset();
            return;
        L5:
            this.allocatedBuffer = null;
            r1 = ByteBuffer.allocateDirect(ConscryptEngineSocket.access$400(r3).getSession().getApplicationBufferSize());
            goto L6
        }

        static /* synthetic */ int access$100(SSLInputStream r0, byte[] r1, int r2, int r3) throws IOException {
            return r0.processDataFromSocket(r1, r2, r3);
        }

        private void init() throws IOException {
            if (this.socketInputStream != null) goto L6;
            this.socketInputStream = ConscryptEngineSocket.access$1100(this.this$0);
            return;
        }

        private boolean isHandshakeFinished() {
            Object r0 = ConscryptEngineSocket.access$700(this.this$0);
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (ConscryptEngineSocket.access$800(this.this$0) < 4) goto L7;
            boolean r1 = true;
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        L7:
            r1 = false;
            goto L8
        }

        private boolean isHandshaking(SSLEngineResult.HandshakeStatus r3) {
            int r4 = AnonymousClass3.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[r3.ordinal()];
            if (r4 != 1) goto L5;
        L10:
            return true;
        L5:
            if (r4 == 2) goto L10;
            if (r4 == 3) goto L10;
            return false;
        }

        private int processDataFromSocket(byte[] r7, int r8, int r9) throws IOException {
            Platform.blockGuardOnNetwork();
            this.this$0.checkOpen();
            init();
        L4:
            if (this.fromEngine.remaining() > 0) goto L5;
            this.fromSocket.flip();
            this.fromEngine.clear();
            boolean r0 = isHandshaking(ConscryptEngineSocket.access$400(this.this$0).getHandshakeStatus());
            SSLEngineResult r1 = ConscryptEngineSocket.access$400(this.this$0).unwrap(this.fromSocket, this.fromEngine);
            this.fromSocket.compact();
            this.fromEngine.flip();
            int r2 = AnonymousClass3.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[r1.getStatus().ordinal()];
            boolean r3 = true;
            if (r2 == 1) goto L24;
            if (r2 != 2) goto L12;
            if (r0 == false) goto L18;
        L26:
            r3 = false;
        L27:
            if (r3 == false) goto L29;
        L31:
            if (r3 == false) goto L4;
            if (readFromSocket() != (-1)) goto L4;
            return -1;
        L29:
            if (r1.bytesProduced() != 0) goto L31;
            return 0;
        L18:
            if (isHandshaking(r1.getHandshakeStatus()) == false) goto L26;
            if (isHandshakeFinished() == false) goto L26;
            renegotiate();
            return 0;
        L12:
            if (r2 != 3) goto L15;
            return -1;
        L15:
            throw new SSLException("Unexpected engine result " + r1.getStatus());
        L24:
            if (r1.bytesProduced() != 0) goto L26;
        L5:
            int r10 = Math.min(this.fromEngine.remaining(), r9);
            this.fromEngine.get(r7, r8, r10);
            return r10;
        }

        private int readFromSocket() throws IOException {
            int r0 = this.fromSocket.position();     // Catch: EOFException -> L6
            int r1 = this.fromSocket.limit();     // Catch: EOFException -> L6
            int r2 = this.socketInputStream.read(this.fromSocket.array(), this.fromSocketArrayOffset + r0, r1 - r0);     // Catch: EOFException -> L6
            if (r2 <= 0) goto L5;
            this.fromSocket.position(r0 + r2);     // Catch: EOFException -> L6
        L5:
            return r2;
        L6:
            return -1;
        }

        private int readUntilDataAvailable(byte[] r2, int r3, int r4) throws IOException {
        L2:
            int r0 = processDataFromSocket(r2, r3, r4);
            if (r0 == 0) goto L2;
            return r0;
        }

        private void renegotiate() throws IOException {
            Object r0 = ConscryptEngineSocket.access$900(this.this$0);
            monitor-enter(r0);
            ConscryptEngineSocket.access$1000(this.this$0);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.readLock;
            monitor-enter(r0);
            init();     // Catch: Throwable -> L7
            int r1 = this.fromEngine.remaining();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.this$0.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.readLock;
            monitor-enter(r0);
            int r1 = read(this.singleByte, 0, 1);     // Catch: Throwable -> L14
            if (r1 != (-1)) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L14
            return -1;
        L8:
            if (r1 != 1) goto L13;
            int r2 = this.singleByte[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
            return r2;
        L13:
            throw new SSLException("read incorrect number of bytes " + r1);     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public int read(byte[] r4) throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.readLock;
            monitor-enter(r0);
            int r5 = read(r4, 0, r4.length);     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            return r5;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public int read(byte[] r2, int r3, int r4) throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.readLock;
            monitor-enter(r0);
            int r5 = readUntilDataAvailable(r2, r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        void release() {
            Object r0 = this.readLock;
            monitor-enter(r0);
            AllocatedBuffer r1 = this.allocatedBuffer;     // Catch: Throwable -> L9
            if (r1 == null) goto L7;
            r1.release();     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }
    }

    private final class SSLOutputStream extends OutputStream {
        private OutputStream socketOutputStream;
        private final ByteBuffer target;
        private final int targetArrayOffset;
        final /* synthetic */ ConscryptEngineSocket this$0;
        private final Object writeLock;

        SSLOutputStream(ConscryptEngineSocket r2) {
            this.this$0 = r2;
            this.writeLock = new Object();
            ByteBuffer r3 = ByteBuffer.allocate(ConscryptEngineSocket.access$400(r2).getSession().getPacketBufferSize());
            this.target = r3;
            this.targetArrayOffset = r3.arrayOffset();
        }

        static /* synthetic */ void access$200(SSLOutputStream r0, ByteBuffer r1) throws IOException {
            r0.writeInternal(r1);
        }

        static /* synthetic */ void access$300(SSLOutputStream r0) throws IOException {
            r0.flushInternal();
        }

        private void flushInternal() throws IOException {
            this.this$0.checkOpen();
            init();
            this.socketOutputStream.flush();
        }

        private void init() throws IOException {
            if (this.socketOutputStream != null) goto L6;
            this.socketOutputStream = ConscryptEngineSocket.access$500(this.this$0);
            return;
        }

        private void writeInternal(ByteBuffer r5) throws IOException {
            Platform.blockGuardOnNetwork();
            this.this$0.checkOpen();
            init();
            int r0 = r5.remaining();
        L3:
            this.target.clear();
            SSLEngineResult r1 = ConscryptEngineSocket.access$400(this.this$0).wrap(r5, this.target);
            if (r1.getStatus() == SSLEngineResult.Status.OK) goto L11;
            if (r1.getStatus() == SSLEngineResult.Status.CLOSED) goto L11;
            throw new SSLException("Unexpected engine result " + r1.getStatus());
        L11:
            if (this.target.position() != r1.bytesProduced()) goto L28;
            r0 = r0 - r1.bytesConsumed();
            if (r0 != r5.remaining()) goto L26;
            if (r1.getStatus() == SSLEngineResult.Status.CLOSED) goto L17;
        L22:
            this.target.flip();
            writeToSocket();
            if (r0 > 0) goto L3;
            return;
        L17:
            if (r1.bytesProduced() != 0) goto L22;
            if (r0 > 0) goto L21;
            return;
        L21:
            throw new SocketException("Socket closed");
        L26:
            throw new SSLException("Engine did not read the correct number of bytes");
        L28:
            throw new SSLException("Engine bytesProduced " + r1.bytesProduced() + " does not match bytes written " + this.target.position());
        }

        private void writeToSocket() throws IOException {
            this.socketOutputStream.write(this.target.array(), this.targetArrayOffset, this.target.limit());
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.this$0.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.writeLock;
            monitor-enter(r0);
            flushInternal();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.io.OutputStream
        public void write(int r4) throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.writeLock;
            monitor-enter(r0);
            write(new byte[]{(byte) r4});     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // java.io.OutputStream
        public void write(byte[] r2) throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.writeLock;
            monitor-enter(r0);
            writeInternal(ByteBuffer.wrap(r2));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.io.OutputStream
        public void write(byte[] r2, int r3, int r4) throws IOException {
            this.this$0.startHandshake();
            Object r0 = this.writeLock;
            monitor-enter(r0);
            writeInternal(ByteBuffer.wrap(r2, r3, r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static {
        EMPTY_BUFFER = ByteBuffer.allocate(0);
    }

    ConscryptEngineSocket(String r1, int r2, InetAddress r3, int r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4);
        this.stateLock = new Object();
        this.handshakeLock = new Object();
        this.bufferAllocator = ConscryptEngine.getDefaultBufferAllocator();
        this.state = 0;
        this.engine = newEngine(r5, this);
    }

    ConscryptEngineSocket(String r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2);
        this.stateLock = new Object();
        this.handshakeLock = new Object();
        this.bufferAllocator = ConscryptEngine.getDefaultBufferAllocator();
        this.state = 0;
        this.engine = newEngine(r3, this);
    }

    ConscryptEngineSocket(InetAddress r1, int r2, InetAddress r3, int r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4);
        this.stateLock = new Object();
        this.handshakeLock = new Object();
        this.bufferAllocator = ConscryptEngine.getDefaultBufferAllocator();
        this.state = 0;
        this.engine = newEngine(r5, this);
    }

    ConscryptEngineSocket(InetAddress r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2);
        this.stateLock = new Object();
        this.handshakeLock = new Object();
        this.bufferAllocator = ConscryptEngine.getDefaultBufferAllocator();
        this.state = 0;
        this.engine = newEngine(r3, this);
    }

    ConscryptEngineSocket(Socket r1, String r2, int r3, boolean r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4);
        this.stateLock = new Object();
        this.handshakeLock = new Object();
        this.bufferAllocator = ConscryptEngine.getDefaultBufferAllocator();
        this.state = 0;
        this.engine = newEngine(r5, this);
    }

    ConscryptEngineSocket(SSLParametersImpl r2) throws IOException {
        this.stateLock = new Object();
        this.handshakeLock = new Object();
        this.bufferAllocator = ConscryptEngine.getDefaultBufferAllocator();
        this.state = 0;
        this.engine = newEngine(r2, this);
    }

    static /* synthetic */ void access$000(ConscryptEngineSocket r0) {
        r0.onHandshakeFinished();
    }

    static /* synthetic */ void access$1000(ConscryptEngineSocket r0) throws IOException {
        r0.doHandshake();
    }

    static /* synthetic */ InputStream access$1100(ConscryptEngineSocket r0) throws IOException {
        return r0.getUnderlyingInputStream();
    }

    static /* synthetic */ ConscryptEngine access$400(ConscryptEngineSocket r0) {
        return r0.engine;
    }

    static /* synthetic */ OutputStream access$500(ConscryptEngineSocket r0) throws IOException {
        return r0.getUnderlyingOutputStream();
    }

    static /* synthetic */ BufferAllocator access$600(ConscryptEngineSocket r0) {
        return r0.bufferAllocator;
    }

    static /* synthetic */ Object access$700(ConscryptEngineSocket r0) {
        return r0.stateLock;
    }

    static /* synthetic */ int access$800(ConscryptEngineSocket r0) {
        return r0.state;
    }

    static /* synthetic */ Object access$900(ConscryptEngineSocket r0) {
        return r0.handshakeLock;
    }

    private void doHandshake() throws IOException {
        boolean r2 = false;
    L3:
        if (r2 == true) goto L35;
        int r3 = AnonymousClass3.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[this.engine.getHandshakeStatus().ordinal()];     // Catch: Exception -> L26 IOException -> L29 SSLException -> L32
        if (r3 != 1) goto L7;
        if (SSLInputStream.access$100(this.in, EmptyArray.BYTE, 0, 0) >= 0) goto L3;
        throw SSLUtils.toSSLHandshakeException(new EOFException("connection closed"));     // Catch: Exception -> L26 IOException -> L29 SSLException -> L32
    L7:
        if (r3 != 2) goto L9;
        SSLOutputStream.access$200(this.out, EMPTY_BUFFER);     // Catch: Exception -> L26 IOException -> L29 SSLException -> L32
        SSLOutputStream.access$300(this.out);     // Catch: Exception -> L26 IOException -> L29 SSLException -> L32
        goto L3
    L9:
        if (r3 == 3) goto L19;
        if (r3 != 4) goto L13;
    L17:
        r2 = true;
        goto L3
    L13:
        if (r3 == 5) goto L17;
        throw new IllegalStateException("Unknown handshake status: " + this.engine.getHandshakeStatus());     // Catch: Exception -> L26 IOException -> L29 SSLException -> L32
    L19:
        throw new IllegalStateException("Engine tasks are unsupported");     // Catch: Exception -> L26 IOException -> L29 SSLException -> L32
    L32:
        e = move-exception;
        drainOutgoingQueue();
        close();
        throw e;
    L29:
        e = move-exception;
        close();
        throw e;
    L26:
        e = move-exception;
        close();
        throw SSLUtils.toSSLHandshakeException(e);
    }

    private void drainOutgoingQueue() {
    L8:
        if (this.engine.pendingOutboundEncryptedBytes() <= 0) goto L12;
        SSLOutputStream.access$200(this.out, EMPTY_BUFFER);     // Catch: IOException -> L7
        SSLOutputStream.access$300(this.out);     // Catch: IOException -> L7
    L12:
        return;
    }

    private static X509TrustManager getDelegatingTrustManager(X509TrustManager r1, final ConscryptEngineSocket r2) {
        if ((r1 instanceof X509ExtendedTrustManager) == false) goto L6;
        final X509ExtendedTrustManager r3 = (X509ExtendedTrustManager) r1;
        return new AnonymousClass2(r3, r2);
    L6:
        return r1;
    }

    private InputStream getUnderlyingInputStream() throws IOException {
        return super.getInputStream();
    }

    private OutputStream getUnderlyingOutputStream() throws IOException {
        return super.getOutputStream();
    }

    private static ConscryptEngine newEngine(SSLParametersImpl r3, final ConscryptEngineSocket r4) {
        if (Platform.supportsX509ExtendedTrustManager() == false) goto L5;
        SSLParametersImpl r0 = r3.cloneWithTrustManager(getDelegatingTrustManager(r3.getX509TrustManager(), r4));
    L6:
        ConscryptEngine r1 = new ConscryptEngine(r0, r4.peerInfoProvider(), r4);
        r1.setHandshakeListener(new AnonymousClass1(r4));
        r1.setUseClientMode(r3.getUseClientMode());
        return r1;
    L5:
        r0 = r3;
        goto L6
    }

    private void onHandshakeFinished() {
        Object r0 = this.stateLock;
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L18
        if (r1 != 8) goto L7;
        boolean r2 = false;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L18
        if (r2 == false) goto L23;
        notifyHandshakeCompletedListeners();
        return;
    L23:
        return;
    L7:
        if (r1 != 2) goto L10;
        this.state = 4;     // Catch: Throwable -> L18
    L12:
        this.stateLock.notifyAll();     // Catch: Throwable -> L18
        r2 = true;
        goto L14
    L10:
        if (r1 != 3) goto L12;
        this.state = 5;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    private void waitForHandshake() throws IOException {
        startHandshake();
        Object r0 = this.stateLock;
        monitor-enter(r0);
    L23:
        int r1 = this.state;     // Catch: Throwable -> L20
        if (r1 == 5) goto L15;
        if (r1 == 4) goto L15;
        if (r1 == 8) goto L15;
        this.stateLock.wait();     // Catch: InterruptedException -> L12 Throwable -> L20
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

    @Override // org.conscrypt.SSLParametersImpl.AliasChooser
    public final String chooseServerAlias(X509KeyManager r2, String r3) {
        return r2.chooseServerAlias(r3, null, this);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Object r0 = this.stateLock;
        if (r0 != null) goto L5;
        return;
    L5:
        monitor-enter(r0);
        int r1 = this.state;     // Catch: Throwable -> L36
        if (r1 != 8) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L36
        return;
    L10:
        this.state = 8;     // Catch: Throwable -> L36
        this.stateLock.notifyAll();     // Catch: Throwable -> L36
        monitor-exit(r0);     // Catch: Throwable -> L36
        this.engine.closeInbound();     // Catch: Throwable -> L25
        this.engine.closeOutbound();     // Catch: Throwable -> L25
        if (r1 < 2) goto L41;
        drainOutgoingQueue();     // Catch: Throwable -> L25
        this.engine.closeOutbound();     // Catch: Throwable -> L25
    L41:
        super.close();     // Catch: Throwable -> L20
        SSLInputStream r2 = this.in;
        if (r2 == null) goto L46;
        r2.release();
        return;
    L46:
        return;
    L20:
        th = move-exception;
        if (this.in == null) goto L24;
        this.in.release();
    L24:
        throw th;
    L25:
        th = move-exception;
        super.close();     // Catch: Throwable -> L31
        SSLInputStream r3 = this.in;
        if (r3 == null) goto L30;
        r3.release();
    L30:
        throw th;
    L31:
        th = move-exception;
        if (this.in == null) goto L35;
        this.in.release();
    L35:
        throw th;
    L36:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    byte[] exportKeyingMaterial(String r2, byte[] r3, int r4) throws SSLException {
        return this.engine.exportKeyingMaterial(r2, r3, r4);
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final SSLSession getActiveSession() {
        return this.engine.getSession();
    }

    @Override // org.conscrypt.AbstractConscryptSocket, javax.net.ssl.SSLSocket
    public final String getApplicationProtocol() {
        return this.engine.getApplicationProtocol();
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final String[] getApplicationProtocols() {
        return this.engine.getApplicationProtocols();
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final byte[] getChannelId() throws SSLException {
        return this.engine.getChannelId();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getEnableSessionCreation() {
        return this.engine.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getEnabledCipherSuites() {
        return this.engine.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getEnabledProtocols() {
        return this.engine.getEnabledProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptSocket, javax.net.ssl.SSLSocket
    public final String getHandshakeApplicationProtocol() {
        return this.engine.getHandshakeApplicationProtocol();
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, javax.net.ssl.SSLSocket
    public final SSLSession getHandshakeSession() {
        return this.engine.handshakeSession();
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, java.net.Socket
    public final InputStream getInputStream() throws IOException {
        checkOpen();
        waitForHandshake();
        return this.in;
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getNeedClientAuth() {
        return this.engine.getNeedClientAuth();
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket, java.net.Socket
    public final OutputStream getOutputStream() throws IOException {
        checkOpen();
        waitForHandshake();
        return this.out;
    }

    @Override // javax.net.ssl.SSLSocket
    public final SSLParameters getSSLParameters() {
        return this.engine.getSSLParameters();
    }

    @Override // javax.net.ssl.SSLSocket
    public final SSLSession getSession() {
        if (isConnected() == false) goto L6;
        waitForHandshake();     // Catch: IOException -> L7
    L6:
        return this.engine.getSession();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getSupportedCipherSuites() {
        return this.engine.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocket
    public final String[] getSupportedProtocols() {
        return this.engine.getSupportedProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    byte[] getTlsUnique() {
        return this.engine.getTlsUnique();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getUseClientMode() {
        return this.engine.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLSocket
    public final boolean getWantClientAuth() {
        return this.engine.getWantClientAuth();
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
        this.engine.setApplicationProtocolSelector(r2);
    }

    @Override // org.conscrypt.AbstractConscryptSocket
    final void setApplicationProtocols(String[] r2) {
        this.engine.setApplicationProtocols(r2);
    }

    void setBufferAllocator(BufferAllocator r2) {
        this.engine.setBufferAllocator(r2);
        this.bufferAllocator = r2;
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setChannelIdEnabled(boolean r2) {
        this.engine.setChannelIdEnabled(r2);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setChannelIdPrivateKey(PrivateKey r2) {
        this.engine.setChannelIdPrivateKey(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnableSessionCreation(boolean r2) {
        this.engine.setEnableSessionCreation(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnabledCipherSuites(String[] r2) {
        this.engine.setEnabledCipherSuites(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setEnabledProtocols(String[] r2) {
        this.engine.setEnabledProtocols(r2);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public void setHandshakeTimeout(int r1) throws SocketException {
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setHostname(String r2) {
        this.engine.setHostname(r2);
        super.setHostname(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setNeedClientAuth(boolean r2) {
        this.engine.setNeedClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setSSLParameters(SSLParameters r2) {
        this.engine.setSSLParameters(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setUseClientMode(boolean r2) {
        this.engine.setUseClientMode(r2);
    }

    @Override // org.conscrypt.OpenSSLSocketImpl, org.conscrypt.AbstractConscryptSocket
    public final void setUseSessionTickets(boolean r2) {
        this.engine.setUseSessionTickets(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void setWantClientAuth(boolean r2) {
        this.engine.setWantClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLSocket
    public final void startHandshake() throws IOException {
        checkOpen();
        Object r0 = this.handshakeLock;     // Catch: Exception -> L23 IOException -> L26 SSLException -> L29
        monitor-enter(r0);     // Catch: Exception -> L23 IOException -> L26 SSLException -> L29
        Object r1 = this.stateLock;     // Catch: Throwable -> L20
        monitor-enter(r1);     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L8:
        if (this.state != 0) goto L14;
        this.state = 2;     // Catch: Throwable -> L17
        this.engine.beginHandshake();     // Catch: Throwable -> L17
        this.in = new SSLInputStream(this);     // Catch: Throwable -> L17
        this.out = new SSLOutputStream(this);     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        doHandshake();     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;     // Catch: Exception -> L23 IOException -> L26 SSLException -> L29
    L29:
        e = move-exception;
        close();
        throw e;
    L26:
        e = move-exception;
        close();
        throw e;
    L23:
        e = move-exception;
        close();
        throw SSLUtils.toSSLHandshakeException(e);
    }
}
