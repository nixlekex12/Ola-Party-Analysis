package org.conscrypt;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
abstract class NativeSslSession {
    private static final Logger logger = null;

    /* JADX INFO: renamed from: org.conscrypt.NativeSslSession$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class Impl extends NativeSslSession {
        private final String cipherSuite;
        private final AbstractSessionContext context;
        private final String host;
        private final X509Certificate[] peerCertificates;
        private final byte[] peerOcspStapledResponse;
        private final byte[] peerSignedCertificateTimestamp;
        private final int port;
        private final String protocol;
        private final NativeRef.SSL_SESSION ref;

        private Impl(AbstractSessionContext r1, NativeRef.SSL_SESSION r2, String r3, int r4, X509Certificate[] r5, byte[] r6, byte[] r7) {
            this.context = r1;
            this.host = r3;
            this.port = r4;
            this.peerCertificates = r5;
            this.peerOcspStapledResponse = r6;
            this.peerSignedCertificateTimestamp = r7;
            this.protocol = NativeCrypto.SSL_SESSION_get_version(r2.address);
            this.cipherSuite = NativeCrypto.cipherSuiteToJava(NativeCrypto.SSL_SESSION_cipher(r2.address));
            this.ref = r2;
        }

        /* synthetic */ Impl(AbstractSessionContext r1, NativeRef.SSL_SESSION r2, String r3, int r4, X509Certificate[] r5, byte[] r6, byte[] r7, AnonymousClass1 r8) {
            this(r1, r2, r3, r4, r5, r6, r7);
        }

        static /* synthetic */ long access$300(Impl r2) {
            return r2.getCreationTime();
        }

        private long getCreationTime() {
            return NativeCrypto.SSL_SESSION_get_time(this.ref.address);
        }

        @Override // org.conscrypt.NativeSslSession
        String getCipherSuite() {
            return this.cipherSuite;
        }

        @Override // org.conscrypt.NativeSslSession
        byte[] getId() {
            return NativeCrypto.SSL_SESSION_session_id(this.ref.address);
        }

        @Override // org.conscrypt.NativeSslSession
        String getPeerHost() {
            return this.host;
        }

        @Override // org.conscrypt.NativeSslSession
        byte[] getPeerOcspStapledResponse() {
            return this.peerOcspStapledResponse;
        }

        @Override // org.conscrypt.NativeSslSession
        int getPeerPort() {
            return this.port;
        }

        @Override // org.conscrypt.NativeSslSession
        byte[] getPeerSignedCertificateTimestamp() {
            return this.peerSignedCertificateTimestamp;
        }

        @Override // org.conscrypt.NativeSslSession
        String getProtocol() {
            return this.protocol;
        }

        @Override // org.conscrypt.NativeSslSession
        boolean isSingleUse() {
            return NativeCrypto.SSL_SESSION_should_be_single_use(this.ref.address);
        }

        @Override // org.conscrypt.NativeSslSession
        boolean isValid() {
            if ((System.currentTimeMillis() - (Math.max(0, Math.min(this.context.getSessionTimeout(), NativeCrypto.SSL_SESSION_get_timeout(this.ref.address))) * 1000)) >= getCreationTime()) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // org.conscrypt.NativeSslSession
        void offerToResume(NativeSsl r3) throws SSLException {
            r3.offerToResumeSession(this.ref.address);
        }

        @Override // org.conscrypt.NativeSslSession
        byte[] toBytes() {
            ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: CertificateEncodingException -> L16 IOException -> L19
            DataOutputStream r2 = new DataOutputStream(r1);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.writeInt(SSLUtils.SessionType.OPEN_SSL_WITH_TLS_SCT.value);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            byte[] r3 = NativeCrypto.i2d_SSL_SESSION(this.ref.address);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.writeInt(r3.length);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.write(r3);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.writeInt(this.peerCertificates.length);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            X509Certificate[] r4 = this.peerCertificates;     // Catch: CertificateEncodingException -> L16 IOException -> L19
            int r5 = r4.length;     // Catch: CertificateEncodingException -> L16 IOException -> L19
            int r6 = 0;
        L4:
            if (r6 >= r5) goto L7;
            byte[] r7 = r4[r6].getEncoded();     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.writeInt(r7.length);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.write(r7);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r6 = r6 + 1;     // Catch: CertificateEncodingException -> L16 IOException -> L19
            goto L4
        L7:
            if (this.peerOcspStapledResponse == null) goto L9;
            r2.writeInt(1);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.writeInt(this.peerOcspStapledResponse.length);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.write(this.peerOcspStapledResponse);     // Catch: CertificateEncodingException -> L16 IOException -> L19
        L10:
            byte[] r8 = this.peerSignedCertificateTimestamp;     // Catch: CertificateEncodingException -> L16 IOException -> L19
            if (r8 == null) goto L13;
            r2.writeInt(r8.length);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            r2.write(this.peerSignedCertificateTimestamp);     // Catch: CertificateEncodingException -> L16 IOException -> L19
        L14:
            return r1.toByteArray();
        L13:
            r2.writeInt(0);     // Catch: CertificateEncodingException -> L16 IOException -> L19
            goto L14
        L9:
            r2.writeInt(0);     // Catch: CertificateEncodingException -> L16 IOException -> L19
        L19:
            e = move-exception;
            NativeSslSession.access$100().log(Level.WARNING, "Failed to convert saved SSL Session: ", e);
            return null;
        L16:
            e = move-exception;
            NativeSslSession.access$200(e);
            return null;
        }

        @Override // org.conscrypt.NativeSslSession
        SSLSession toSSLSession() {
            return new AnonymousClass1(this);
        }
    }

    static {
        logger = Logger.getLogger(NativeSslSession.class.getName());
    }

    NativeSslSession() {
    }

    static /* synthetic */ Logger access$100() {
        return logger;
    }

    static /* synthetic */ void access$200(Throwable r0) {
        log(r0);
    }

    private static void checkRemaining(ByteBuffer r3, int r4) throws IOException {
        if (r4 < 0) goto L9;
        if (r4 > r3.remaining()) goto L7;
        return;
    L7:
        throw new IOException("Length of blob is longer than available: " + r4 + " > " + r3.remaining());
    L9:
        throw new IOException("Length is negative: " + r4);
    }

    private static byte[] getOcspResponse(ConscryptSession r2) {
        List<byte[]> r3 = r2.getStatusResponses();
        if (r3.size() >= 1) goto L5;
        return null;
    L5:
        return r3.get(0);
    }

    private static void log(Throwable r3) {
        Logger r0 = logger;
        Level r1 = Level.INFO;
        if (r3.getMessage() == null) goto L5;
        String r4 = r3.getMessage();
    L6:
        r0.log(r1, "Error inflating SSL session: {0}", r4);
        return;
    L5:
        r4 = r3.getClass().getName();
        goto L6
    }

    static NativeSslSession newInstance(AbstractSessionContext r14, byte[] r15, String r16, int r17) {
        ByteBuffer r0 = ByteBuffer.wrap(r15);
        int r2 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        if (SSLUtils.SessionType.isSupportedType(r2) == false) goto L34;
        int r3 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r3);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        byte[] r4 = new byte[r3];     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r0.get(r4);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        int r5 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r5);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        X509Certificate[] r10 = new X509Certificate[r5];     // Catch: BufferUnderflowException -> L35 IOException -> L38
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L13;
        int r7 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r7);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        byte[] r8 = new byte[r7];     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r0.get(r8);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r10[r6] = OpenSSLX509Certificate.fromX509Der(r8);     // Catch: Exception -> L10
        r6 = r6 + 1;
        goto L6
    L11:
        throw new IOException("Can not read certificate " + r6 + "/" + r5);     // Catch: BufferUnderflowException -> L35 IOException -> L38
    L13:
        if (r2 < SSLUtils.SessionType.OPEN_SSL_WITH_OCSP.value) goto L20;
        int r9 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r9);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        int r11 = 1;
        if (r9 < 1) goto L20;
        int r12 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r12);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        byte[] r13 = new byte[r12];     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r0.get(r13);     // Catch: BufferUnderflowException -> L35 IOException -> L38
    L17:
        if (r11 >= r9) goto L19;
        int r18 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r18);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r0.position(r0.position() + r18);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r11 = r11 + 1;     // Catch: BufferUnderflowException -> L35 IOException -> L38
        goto L17
    L19:
        byte[] r19 = r13;
    L22:
        if (r2 != SSLUtils.SessionType.OPEN_SSL_WITH_TLS_SCT.value) goto L26;
        int r20 = r0.getInt();     // Catch: BufferUnderflowException -> L35 IOException -> L38
        checkRemaining(r0, r20);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        if (r20 <= 0) goto L26;
        byte[] r21 = new byte[r20];     // Catch: BufferUnderflowException -> L35 IOException -> L38
        r0.get(r21);     // Catch: BufferUnderflowException -> L35 IOException -> L38
        byte[] r110 = r21;
    L28:
        if (r0.remaining() == 0) goto L32;
        log(new AssertionError("Read entire session, but data still remains; rejecting"));     // Catch: BufferUnderflowException -> L35 IOException -> L38
        return null;
    L32:
        return new Impl(r14, new NativeRef.SSL_SESSION(NativeCrypto.d2i_SSL_SESSION(r4)), r16, r17, r10, r19, r110, null);
    L26:
        r110 = null;
    L20:
        r19 = null;
        goto L22
    L34:
        throw new IOException("Unexpected type ID: " + r2);     // Catch: BufferUnderflowException -> L35 IOException -> L38
    L38:
        e = move-exception;
        log(e);
        return null;
    L35:
        e = move-exception;
        log(e);
        return null;
    }

    static NativeSslSession newInstance(NativeRef.SSL_SESSION r10, ConscryptSession r11) throws SSLPeerUnverifiedException {
        AbstractSessionContext r2 = (AbstractSessionContext) r11.getSessionContext();
        if ((r2 instanceof ClientSessionContext) == false) goto L7;
        return new Impl(r2, r10, r11.getPeerHost(), r11.getPeerPort(), r11.getPeerCertificates(), getOcspResponse(r11), r11.getPeerSignedCertificateTimestamp(), null);
    L7:
        return new Impl(r2, r10, null, -1, null, null, null, null);
    }

    abstract String getCipherSuite();

    abstract byte[] getId();

    abstract String getPeerHost();

    abstract byte[] getPeerOcspStapledResponse();

    abstract int getPeerPort();

    abstract byte[] getPeerSignedCertificateTimestamp();

    abstract String getProtocol();

    abstract boolean isSingleUse();

    abstract boolean isValid();

    abstract void offerToResume(NativeSsl r1) throws SSLException;

    abstract byte[] toBytes();

    abstract SSLSession toSSLSession();
}
