package org.conscrypt;

import java.io.FileDescriptor;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.X509KeyManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
final class NativeSsl {
    private final SSLParametersImpl.AliasChooser aliasChooser;
    private final NativeCrypto.SSLHandshakeCallbacks handshakeCallbacks;
    private X509Certificate[] localCertificates;
    private final ReadWriteLock lock;
    private final SSLParametersImpl parameters;
    private final SSLParametersImpl.PSKCallbacks pskCallbacks;
    private volatile long ssl;

    /* JADX INFO: renamed from: org.conscrypt.NativeSsl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    final class BioWrapper {
        private volatile long bio;
        final /* synthetic */ NativeSsl this$0;

        private BioWrapper(NativeSsl r3) throws SSLException {
            this.this$0 = r3;
            this.bio = NativeCrypto.SSL_BIO_new(NativeSsl.access$100(r3), r3);
        }

        /* synthetic */ BioWrapper(NativeSsl r1, AnonymousClass1 r2) throws SSLException {
            this(r1);
        }

        void close() {
            long r0 = this.bio;
            this.bio = 0;
            NativeCrypto.BIO_free_all(r0);
        }

        int getPendingWrittenBytes() {
            if (this.bio != 0) goto L5;
            return 0;
        L5:
            return NativeCrypto.SSL_pending_written_bytes_in_BIO(this.bio);
        }

        int readDirectByteBuffer(long r11, int r13) throws IOException {
            return NativeCrypto.ENGINE_SSL_read_BIO_direct(NativeSsl.access$100(this.this$0), this.this$0, this.bio, r11, r13, NativeSsl.access$200(this.this$0));
        }

        int writeDirectByteBuffer(long r11, int r13) throws IOException {
            return NativeCrypto.ENGINE_SSL_write_BIO_direct(NativeSsl.access$100(this.this$0), this.this$0, this.bio, r11, r13, NativeSsl.access$200(this.this$0));
        }
    }

    private NativeSsl(long r2, SSLParametersImpl r4, NativeCrypto.SSLHandshakeCallbacks r5, SSLParametersImpl.AliasChooser r6, SSLParametersImpl.PSKCallbacks r7) {
        this.lock = new ReentrantReadWriteLock();
        this.ssl = r2;
        this.parameters = r4;
        this.handshakeCallbacks = r5;
        this.aliasChooser = r6;
        this.pskCallbacks = r7;
    }

    static /* synthetic */ long access$100(NativeSsl r2) {
        return r2.ssl;
    }

    static /* synthetic */ NativeCrypto.SSLHandshakeCallbacks access$200(NativeSsl r0) {
        return r0.handshakeCallbacks;
    }

    private void enablePSKKeyManagerIfRequested() throws SSLException {
        PSKKeyManager r0 = this.parameters.getPSKKeyManager();
        if (r0 == null) goto L23;
        String[] r1 = this.parameters.enabledCipherSuites;
        int r2 = r1.length;
        boolean r3 = false;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L13;
        String r6 = r1[r4];
        if (r6 == null) goto L12;
        if (r6.contains("PSK") == false) goto L12;
        r3 = true;
    L12:
        r4 = r4 + 1;
    L13:
        if (r3 == true) goto L15;
        return;
    L15:
        if (isClient() == false) goto L17;
        NativeCrypto.set_SSL_psk_client_callback_enabled(this.ssl, this, true);
        return;
    L17:
        NativeCrypto.set_SSL_psk_server_callback_enabled(this.ssl, this, true);
        String r5 = this.pskCallbacks.chooseServerPSKIdentityHint(r0);
        NativeCrypto.SSL_use_psk_identity_hint(this.ssl, this, r5);
        return;
    }

    private Set<String> getCipherKeyTypes() {
        HashSet r0 = new HashSet();
        long[] r1 = NativeCrypto.SSL_get_ciphers(this.ssl, this);
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        String r4 = SSLUtils.getServerX509KeyType(r1[r3]);
        if (r4 == null) goto L7;
        r0.add(r4);
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    private boolean isClient() {
        return this.parameters.getUseClientMode();
    }

    static NativeSsl newInstance(SSLParametersImpl r10, NativeCrypto.SSLHandshakeCallbacks r11, SSLParametersImpl.AliasChooser r12, SSLParametersImpl.PSKCallbacks r13) throws SSLException {
        AbstractSessionContext r0 = r10.getSessionContext();
        return new NativeSsl(NativeCrypto.SSL_new(r0.sslCtxNativePointer, r0), r10, r11, r12, r13);
    }

    private void setCertificate(String r6) throws CertificateEncodingException, SSLException {
        if (r6 != null) goto L4;
        return;
    L4:
        X509KeyManager r0 = this.parameters.getX509KeyManager();
        if (r0 != null) goto L7;
        return;
    L7:
        PrivateKey r1 = r0.getPrivateKey(r6);
        if (r1 != null) goto L10;
        return;
    L10:
        X509Certificate[] r7 = r0.getCertificateChain(r6);
        this.localCertificates = r7;
        if (r7 != null) goto L13;
        return;
    L13:
        int r2 = r7.length;
        int r3 = 0;
        if (r2 <= 0) goto L16;
        PublicKey r8 = r7[0].getPublicKey();
    L17:
        byte[][] r4 = new byte[r2][];
    L18:
        if (r3 >= r2) goto L26;
        r4[r3] = this.localCertificates[r3].getEncoded();
        r3 = r3 + 1;
        goto L18
    L26:
        OpenSSLKey r9 = OpenSSLKey.fromPrivateKeyForTLSStackOnly(r1, r8);     // Catch: InvalidKeyException -> L23
        NativeCrypto.setLocalCertsAndPrivateKey(this.ssl, this, r4, r9.getNativeRef());
        return;
    L23:
        e = move-exception;
        throw new SSLException(e);
    L16:
        r8 = null;
        goto L17
    }

    private void setCertificateValidation() throws SSLException {
        if (isClient() == true) goto L22;
        boolean r1 = false;
        if (this.parameters.getNeedClientAuth() == false) goto L9;
        NativeCrypto.SSL_set_verify(this.ssl, this, 3);
    L7:
        r1 = true;
    L12:
        if (r1 == false) goto L25;
        X509Certificate[] r0 = this.parameters.getX509TrustManager().getAcceptedIssuers();
        if (r0 != null) goto L16;
        return;
    L16:
        if (r0.length == 0) goto L27;
        byte[][] r2 = SSLUtils.encodeSubjectX509Principals(r0);     // Catch: CertificateEncodingException -> L19
        NativeCrypto.SSL_set_client_CA_list(this.ssl, this, r2);
        return;
    L19:
        e = move-exception;
        throw new SSLException("Problem encoding principals", e);
    L27:
        return;
    L25:
        return;
    L9:
        if (this.parameters.getWantClientAuth() == false) goto L11;
        NativeCrypto.SSL_set_verify(this.ssl, this, 1);
        goto L7
    L11:
        NativeCrypto.SSL_set_verify(this.ssl, this, 0);
        goto L12
    }

    private void setTlsChannelId(OpenSSLKey r3) throws SSLException {
        SSLParametersImpl r0 = this.parameters;
        if (r0.channelIdEnabled == true) goto L6;
        return;
    L6:
        if (r0.getUseClientMode() == false) goto L11;
        if (r3 == null) goto L10;
        NativeCrypto.SSL_set1_tls_channel_id(this.ssl, this, r3.getNativeRef());
        return;
    L10:
        throw new SSLHandshakeException("Invalid TLS channel ID key specified");
    L11:
        NativeCrypto.SSL_enable_tls_channel_id(this.ssl, this);
    }

    private void verifyWithSniMatchers(String r4) throws SSLHandshakeException {
        if (AddressUtils.isValidSniHostname(r4) == true) goto L6;
        return;
    L6:
        if (Platform.serverNamePermitted(this.parameters, r4) == false) goto L9;
        return;
    L9:
        throw new SSLHandshakeException("SNI match failed: " + r4);
    }

    void chooseClientCertificate(byte[] r5, int[] r6, byte[][] r7) throws SSLException, CertificateEncodingException {
        Set<String> r8 = SSLUtils.getSupportedClientKeyTypes(r5, r6);
        String[] r9 = (String[]) r8.toArray(new String[r8.size()]);
        String r10 = null;
        if (r7 != null) goto L5;
        X500Principal[] r0 = null;
    L9:
        X509KeyManager r11 = this.parameters.getX509KeyManager();
        if (r11 == null) goto L12;
        r10 = this.aliasChooser.chooseClientAlias(r11, r0, r9);
    L12:
        setCertificate(r10);
        return;
    L5:
        r0 = new X500Principal[r7.length];
        int r1 = 0;
    L7:
        if (r1 >= r7.length) goto L9;
        r0[r1] = new X500Principal(r7[r1]);
        r1 = r1 + 1;
        goto L7
    }

    int clientPSKKeyRequested(String r8, byte[] r9, byte[] r10) {
        PSKKeyManager r0 = this.parameters.getPSKKeyManager();
        if (r0 != null) goto L5;
        return 0;
    L5:
        String r2 = this.pskCallbacks.chooseClientPSKIdentity(r0, r8);
        if (r2 != null) goto L9;
        byte[] r3 = EmptyArray.BYTE;
        String r4 = "";
    L15:
        if ((r3.length + 1) <= r9.length) goto L18;
        return 0;
    L18:
        if (r3.length <= 0) goto L20;
        System.arraycopy(r3, 0, r9, 0, r3.length);
    L20:
        r9[r3.length] = 0;
        byte[] r11 = this.pskCallbacks.getPSKKey(r0, r8, r4).getEncoded();
        if (r11 != null) goto L24;
        return 0;
    L24:
        if (r11.length <= r10.length) goto L26;
        return 0;
    L26:
        System.arraycopy(r11, 0, r10, 0, r11.length);
        return r11.length;
    L9:
        if (r2.isEmpty() == false) goto L31;
        byte[] r5 = EmptyArray.BYTE;
    L11:
        byte[] r6 = r5;
        r4 = r2;
        r3 = r6;
        goto L15
    L31:
        r5 = r2.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L28
    L28:
        e = move-exception;
        throw new RuntimeException("UTF-8 encoding not supported", e);
    }

    void close() {
        this.lock.writeLock().lock();
    L8:
        th = move-exception;
        this.lock.writeLock().unlock();
        throw th;
    L4:
        if (isClosed() == true) goto L6;
        long r0 = this.ssl;     // Catch: Throwable -> L8
        this.ssl = 0;     // Catch: Throwable -> L8
        NativeCrypto.SSL_free(r0, this);     // Catch: Throwable -> L8
    L6:
        this.lock.writeLock().unlock();
    }

    void configureServerCertificate() throws IOException {
        verifyWithSniMatchers(getRequestedServerName());
        if (isClient() == false) goto L5;
        return;
    L5:
        X509KeyManager r0 = this.parameters.getX509KeyManager();
        if (r0 == null) goto L16;
        Iterator<String> r1 = getCipherKeyTypes().iterator();
    L9:
        if (r1.hasNext() == false) goto L21;
        String r2 = r1.next();
        setCertificate(this.aliasChooser.chooseServerAlias(r0, r2));     // Catch: CertificateEncodingException -> L13
    L13:
        e = move-exception;
        throw new IOException(e);
    L21:
        return;
    }

    int doHandshake() throws IOException {
        this.lock.readLock().lock();
        int r0 = NativeCrypto.ENGINE_SSL_do_handshake(this.ssl, this, this.handshakeCallbacks);     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return r0;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    void doHandshake(FileDescriptor r8, int r9) throws CertificateException, IOException {
        this.lock.readLock().lock();
    L13:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    L4:
        if (isClosed() == true) goto L12;
        if (r8 == null) goto L12;
        if (r8.valid() == false) goto L12;
        NativeCrypto.SSL_do_handshake(this.ssl, this, r8, this.handshakeCallbacks, r9);     // Catch: Throwable -> L13
        this.lock.readLock().unlock();
        return;
    L12:
        throw new SocketException("Socket is closed");     // Catch: Throwable -> L13
    }

    byte[] exportKeyingMaterial(String r8, byte[] r9, int r10) throws SSLException {
        if (r8 == null) goto L6;
        byte[] r4 = r8.getBytes(Charset.forName("US-ASCII"));
        return NativeCrypto.SSL_export_keying_material(this.ssl, this, r4, r9, r10);
    L6:
        throw new NullPointerException("Label is null");
    }

    protected final void finalize() throws Throwable {
        close();     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    void forceRead() throws IOException {
        this.lock.readLock().lock();
        NativeCrypto.ENGINE_SSL_force_read(this.ssl, this, this.handshakeCallbacks);     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    byte[] getApplicationProtocol() {
        return NativeCrypto.getApplicationProtocol(this.ssl, this);
    }

    String getCipherSuite() {
        return NativeCrypto.cipherSuiteToJava(NativeCrypto.SSL_get_current_cipher(this.ssl, this));
    }

    int getError(int r3) {
        return NativeCrypto.SSL_get_error(this.ssl, this, r3);
    }

    X509Certificate[] getLocalCertificates() {
        return this.localCertificates;
    }

    int getMaxSealOverhead() {
        return NativeCrypto.SSL_max_seal_overhead(this.ssl, this);
    }

    byte[] getPeerCertificateOcspData() {
        return NativeCrypto.SSL_get_ocsp_response(this.ssl, this);
    }

    X509Certificate[] getPeerCertificates() throws CertificateException {
        byte[][] r0 = NativeCrypto.SSL_get0_peer_certificates(this.ssl, this);
        if (r0 != null) goto L6;
        return null;
    L6:
        return SSLUtils.decodeX509CertificateChain(r0);
    }

    byte[] getPeerTlsSctData() {
        return NativeCrypto.SSL_get_signed_cert_timestamp_list(this.ssl, this);
    }

    int getPendingReadableBytes() {
        this.lock.readLock().lock();
    L9:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    L4:
        if (isClosed() == true) goto L8;
        int r0 = NativeCrypto.SSL_pending_readable_bytes(this.ssl, this);     // Catch: Throwable -> L9
    L6:
        this.lock.readLock().unlock();
        return r0;
    L8:
        r0 = 0;
        goto L6
    }

    String getRequestedServerName() {
        return NativeCrypto.SSL_get_servername(this.ssl, this);
    }

    byte[] getSessionId() {
        return NativeCrypto.SSL_session_id(this.ssl, this);
    }

    long getTime() {
        return NativeCrypto.SSL_get_time(this.ssl, this);
    }

    long getTimeout() {
        return NativeCrypto.SSL_get_timeout(this.ssl, this);
    }

    byte[] getTlsChannelId() throws SSLException {
        return NativeCrypto.SSL_get_tls_channel_id(this.ssl, this);
    }

    byte[] getTlsUnique() {
        return NativeCrypto.SSL_get_tls_unique(this.ssl, this);
    }

    String getVersion() {
        return NativeCrypto.SSL_get_version(this.ssl, this);
    }

    void initialize(String r8, OpenSSLKey r9) throws IOException {
        if (this.parameters.getEnableSessionCreation() == true) goto L5;
        NativeCrypto.SSL_set_session_creation_enabled(this.ssl, this, false);
    L5:
        NativeCrypto.SSL_accept_renegotiations(this.ssl, this);
        if (isClient() == false) goto L10;
        NativeCrypto.SSL_set_connect_state(this.ssl, this);
        NativeCrypto.SSL_enable_ocsp_stapling(this.ssl, this);
        if (this.parameters.isCTVerificationEnabled(r8) == false) goto L14;
        NativeCrypto.SSL_enable_signed_cert_timestamps(this.ssl, this);
    L14:
        if (this.parameters.getEnabledProtocols().length == 0) goto L16;
    L20:
        NativeCrypto.setEnabledProtocols(this.ssl, this, this.parameters.enabledProtocols);
        long r0 = this.ssl;
        SSLParametersImpl r2 = this.parameters;
        NativeCrypto.setEnabledCipherSuites(r0, this, r2.enabledCipherSuites, r2.enabledProtocols);
        if (this.parameters.applicationProtocols.length <= 0) goto L24;
        NativeCrypto.setApplicationProtocols(this.ssl, this, isClient(), this.parameters.applicationProtocols);
    L24:
        if (isClient() == true) goto L29;
        if (this.parameters.applicationProtocolSelector == null) goto L29;
        NativeCrypto.setHasApplicationProtocolSelector(this.ssl, this, true);
    L29:
        if (isClient() == true) goto L36;
        NativeCrypto.SSL_set_options(this.ssl, this, 4194304);
        if (this.parameters.sctExtension == null) goto L34;
        NativeCrypto.SSL_set_signed_cert_timestamp_list(this.ssl, this, this.parameters.sctExtension);
    L34:
        if (this.parameters.ocspResponse == null) goto L36;
        NativeCrypto.SSL_set_ocsp_response(this.ssl, this, this.parameters.ocspResponse);
    L36:
        enablePSKKeyManagerIfRequested();
        boolean r1 = this.parameters.useSessionTickets;
        long r3 = this.ssl;
        if (r1 == false) goto L39;
        NativeCrypto.SSL_clear_options(r3, this, 16384);
    L41:
        if (this.parameters.getUseSni() == true) goto L43;
    L45:
        NativeCrypto.SSL_set_mode(this.ssl, this, 256);
        setCertificateValidation();
        setTlsChannelId(r9);
        return;
    L43:
        if (AddressUtils.isValidSniHostname(r8) == false) goto L45;
        NativeCrypto.SSL_set_tlsext_host_name(this.ssl, this, r8);
        goto L45
    L39:
        NativeCrypto.SSL_set_options(r3, this, NativeCrypto.SSL_get_options(this.ssl, this) | 16384);
        goto L41
    L16:
        if (this.parameters.isEnabledProtocolsFiltered == false) goto L20;
        throw new SSLHandshakeException("No enabled protocols; SSLv3 is no longer supported and was filtered from the list");
    L10:
        NativeCrypto.SSL_set_accept_state(this.ssl, this);
        if (this.parameters.getOCSPResponse() == null) goto L14;
        NativeCrypto.SSL_enable_ocsp_stapling(this.ssl, this);
        goto L14
    }

    void interrupt() {
        NativeCrypto.SSL_interrupt(this.ssl, this);
    }

    boolean isClosed() {
        if (this.ssl != 0) goto L5;
        return true;
    L5:
        return false;
    }

    BioWrapper newBio() {
        return new BioWrapper(this, null);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    void offerToResumeSession(long r3) throws SSLException {
        NativeCrypto.SSL_set_session(this.ssl, this, r3);
    }

    int read(FileDescriptor r11, byte[] r12, int r13, int r14, int r15) throws IOException {
        this.lock.readLock().lock();
    L13:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    L4:
        if (isClosed() == true) goto L12;
        if (r11 == null) goto L12;
        if (r11.valid() == false) goto L12;
        int r16 = NativeCrypto.SSL_read(this.ssl, this, r11, this.handshakeCallbacks, r12, r13, r14, r15);     // Catch: Throwable -> L13
        this.lock.readLock().unlock();
        return r16;
    L12:
        throw new SocketException("Socket is closed");     // Catch: Throwable -> L13
    }

    int readDirectByteBuffer(long r9, int r11) throws IOException, CertificateException {
        this.lock.readLock().lock();
        int r10 = NativeCrypto.ENGINE_SSL_read_direct(this.ssl, this, r9, r11, this.handshakeCallbacks);     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return r10;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    int serverPSKKeyRequested(String r4, String r5, byte[] r6) {
        PSKKeyManager r0 = this.parameters.getPSKKeyManager();
        if (r0 != null) goto L5;
        return 0;
    L5:
        byte[] r7 = this.pskCallbacks.getPSKKey(r0, r4, r5).getEncoded();
        if (r7 != null) goto L9;
        return 0;
    L9:
        if (r7.length <= r6.length) goto L11;
        return 0;
    L11:
        System.arraycopy(r7, 0, r6, 0, r7.length);
        return r7.length;
    }

    void setTimeout(long r3) {
        NativeCrypto.SSL_set_timeout(this.ssl, this, r3);
    }

    void shutdown() throws IOException {
        this.lock.readLock().lock();
        NativeCrypto.ENGINE_SSL_shutdown(this.ssl, this, this.handshakeCallbacks);     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    void shutdown(FileDescriptor r4) throws IOException {
        NativeCrypto.SSL_shutdown(this.ssl, this, r4, this.handshakeCallbacks);
    }

    boolean wasShutdownReceived() {
        this.lock.readLock().lock();
        if ((NativeCrypto.SSL_get_shutdown(this.ssl, this) & 2) == 0) goto L7;
        boolean r0 = true;
    L8:
        this.lock.readLock().unlock();
        return r0;
    L7:
        r0 = false;
    L10:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    boolean wasShutdownSent() {
        this.lock.readLock().lock();
        boolean r1 = true;
        if ((NativeCrypto.SSL_get_shutdown(this.ssl, this) & 1) != 0) goto L8;
        r1 = false;
    L8:
        this.lock.readLock().unlock();
        return r1;
    L10:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    void write(FileDescriptor r11, byte[] r12, int r13, int r14, int r15) throws IOException {
        this.lock.readLock().lock();
    L13:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    L4:
        if (isClosed() == true) goto L12;
        if (r11 == null) goto L12;
        if (r11.valid() == false) goto L12;
        NativeCrypto.SSL_write(this.ssl, this, r11, this.handshakeCallbacks, r12, r13, r14, r15);     // Catch: Throwable -> L13
        this.lock.readLock().unlock();
        return;
    L12:
        throw new SocketException("Socket is closed");     // Catch: Throwable -> L13
    }

    int writeDirectByteBuffer(long r9, int r11) throws IOException {
        this.lock.readLock().lock();
        int r10 = NativeCrypto.ENGINE_SSL_write_direct(this.ssl, this, r9, r11, this.handshakeCallbacks);     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return r10;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }
}
