package org.conscrypt;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes12.dex */
final class SSLUtils {
    static final boolean USE_ENGINE_SOCKET_BY_DEFAULT = false;
    private static final Charset US_ASCII = null;

    static final class EngineStates {
        private EngineStates() {
        }
    }

    static final enum SessionType extends Enum<SessionType> {
        private static final /* synthetic */ SessionType[] $VALUES = null;
        public static final SessionType OPEN_SSL = null;
        public static final SessionType OPEN_SSL_WITH_OCSP = null;
        public static final SessionType OPEN_SSL_WITH_TLS_SCT = null;
        final int value;

        static {
            SessionType r0 = new SessionType("OPEN_SSL", 0, 1);
            OPEN_SSL = r0;
            SessionType r1 = new SessionType("OPEN_SSL_WITH_OCSP", 1, 2);
            OPEN_SSL_WITH_OCSP = r1;
            SessionType r4 = new SessionType("OPEN_SSL_WITH_TLS_SCT", 2, 3);
            OPEN_SSL_WITH_TLS_SCT = r4;
            $VALUES = new SessionType[]{r0, r1, r4};
        }

        private SessionType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        static boolean isSupportedType(int r1) {
            if (r1 != OPEN_SSL.value) goto L5;
        L10:
            return true;
        L5:
            if (r1 == OPEN_SSL_WITH_OCSP.value) goto L10;
            if (r1 == OPEN_SSL_WITH_TLS_SCT.value) goto L10;
            return false;
        }

        public static SessionType valueOf(String r1) {
            return (SessionType) Enum.valueOf(SessionType.class, r1);
        }

        public static SessionType[] values() {
            return (SessionType[]) $VALUES.clone();
        }
    }

    static {
        USE_ENGINE_SOCKET_BY_DEFAULT = Boolean.parseBoolean(System.getProperty("org.conscrypt.useEngineSocketByDefault", "true"));
        US_ASCII = Charset.forName("US-ASCII");
    }

    private SSLUtils() {
    }

    static int calculateOutNetBufSize(int r1) {
        return Math.min(16709, Math.min(2147483561, r1) + 86);
    }

    static String[] concat(String[]... r7) {
        int r0 = r7.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r3 = r3 + r7[r2].length;
        r2 = r2 + 1;
        goto L3
    L5:
        String[] r1 = new String[r3];
        int r4 = r7.length;
        int r5 = 0;
        int r6 = 0;
    L6:
        if (r5 >= r4) goto L8;
        String[] r8 = r7[r5];
        System.arraycopy(r8, 0, r1, r6, r8.length);
        r6 = r6 + r8.length;
        r5 = r5 + 1;
        goto L6
    L8:
        return r1;
    }

    static String[] decodeProtocols(byte[] r8) {
        if (r8.length == 0) goto L5;
        int r0 = 0;
        int r1 = 0;
        int r2 = 0;
    L8:
        if (r1 >= r8.length) goto L21;
        byte r3 = r8[r1];
        if (r3 < 0) goto L15;
        if (r3 > (r8.length - r1)) goto L15;
        r2 = r2 + 1;
        r1 = r1 + (r3 + 1);
    L15:
        StringBuilder r4 = new StringBuilder();
        r4.append("Protocol has invalid length (");
        r4.append(r3);
        r4.append(" at position ");
        r4.append(r1);
        r4.append("): ");
        if (r8.length >= 50) goto L18;
        String r9 = Arrays.toString(r8);
    L19:
        r4.append(r9);
        throw new IllegalArgumentException(r4.toString());
    L18:
        r9 = r8.length + " byte array";
        goto L19
    L21:
        String[] r5 = new String[r2];
        int r6 = 0;
    L23:
        if (r0 >= r8.length) goto L29;
        byte r7 = r8[r0];
        int r10 = r6 + 1;
        if (r7 <= 0) goto L27;
        String r11 = new String(r8, r0 + 1, r7, US_ASCII);
    L28:
        r5[r6] = r11;
        r0 = r0 + (r7 + 1);
        r6 = r10;
        goto L23
    L27:
        r11 = "";
        goto L28
    L29:
        return r5;
    L5:
        return EmptyArray.STRING;
    }

    private static X509Certificate decodeX509Certificate(CertificateFactory r1, byte[] r2) throws CertificateException {
        if (r1 == null) goto L6;
        return (X509Certificate) r1.generateCertificate(new ByteArrayInputStream(r2));
    L6:
        return OpenSSLX509Certificate.fromX509Der(r2);
    }

    static X509Certificate[] decodeX509CertificateChain(byte[][] r5) throws CertificateException {
        CertificateFactory r0 = getCertificateFactory();
        int r1 = r5.length;
        X509Certificate[] r2 = new X509Certificate[r1];
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r2[r3] = decodeX509Certificate(r0, r5[r3]);
        r3 = r3 + 1;
        goto L3
    L5:
        return r2;
    }

    static byte[] encodeProtocols(String[] r9) {
        if (r9 == null) goto L34;
        if (r9.length == 0) goto L6;
        int r1 = 0;
        int r2 = 0;
    L9:
        if (r1 >= r9.length) goto L21;
        String r3 = r9[r1];
        if (r3 == null) goto L20;
        int r4 = r3.length();
        if (r4 == 0) goto L18;
        if (r4 > 255) goto L18;
        r2 = r2 + (r4 + 1);
        r1 = r1 + 1;
    L18:
        throw new IllegalArgumentException("protocol[" + r1 + "] has invalid length: " + r4);
    L20:
        throw new IllegalArgumentException("protocol[" + r1 + "] is null");
    L21:
        byte[] r5 = new byte[r2];
        int r6 = 0;
        int r7 = 0;
    L23:
        if (r6 >= r9.length) goto L32;
        String r8 = r9[r6];
        int r10 = r8.length();
        r5[r7] = (byte) r10;
        r7 = r7 + 1;
        int r11 = 0;
    L25:
        if (r11 >= r10) goto L31;
        char r12 = r8.charAt(r11);
        if (r12 > 127) goto L30;
        r5[r7] = (byte) r12;
        r11 = r11 + 1;
        r7 = r7 + 1;
        goto L25
    L30:
        throw new IllegalArgumentException("Protocol contains invalid character: " + r12 + "(protocol=" + r8 + ")");
    L31:
        r6 = r6 + 1;
        goto L23
    L32:
        return r5;
    L6:
        return EmptyArray.BYTE;
    L34:
        throw new IllegalArgumentException("protocols array must be non-null");
    }

    static byte[][] encodeSubjectX509Principals(X509Certificate[] r3) throws CertificateEncodingException {
        byte[][] r0 = new byte[r3.length][];
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L6;
        r0[r1] = r3[r1].getSubjectX500Principal().getEncoded();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private static CertificateFactory getCertificateFactory() {
        return CertificateFactory.getInstance("X.509");
    L4:
        return null;
    }

    static String getClientKeyType(byte r1) {
        if (r1 != 1) goto L5;
        return "RSA";
    L5:
        if (r1 == 64) goto L8;
        return null;
    L8:
        return "EC";
    }

    static String getClientKeyTypeFromSignatureAlg(int r1) {
        int r2 = NativeCrypto.SSL_get_signature_algorithm_key_type(r1);
        if (r2 != 6) goto L5;
        return "RSA";
    L5:
        if (r2 == 408) goto L8;
        return null;
    L8:
        return "EC";
    }

    private static int getEncryptedPacketLength(ByteBuffer r4) {
        int r0 = r4.position();
        switch(unsignedByte(r4.get(r0))) {
            case 20: goto L6;
            case 21: goto L6;
            case 22: goto L6;
            case 23: goto L6;
            default: goto L4;
        };
    L4:
        return -1;
    L6:
        if (unsignedByte(r4.get(r0 + 1)) == 3) goto L8;
        return -1;
    L8:
        int r5 = unsignedShort(r4.getShort(r0 + 3)) + 5;
        if (r5 > 5) goto L11;
        return -1;
    L11:
        return r5;
    }

    static int getEncryptedPacketLength(ByteBuffer[] r6, int r7) {
        ByteBuffer r0 = r6[r7];
        if (r0.remaining() >= 5) goto L5;
        ByteBuffer r1 = ByteBuffer.allocate(5);
    L7:
        int r2 = r7 + 1;
        ByteBuffer r8 = r6[r7];
        int r3 = r8.position();
        int r4 = r8.limit();
        if (r8.remaining() <= r1.remaining()) goto L19;
        r8.limit(r1.remaining() + r3);
    L19:
        r1.put(r8);     // Catch: Throwable -> L16
        r8.limit(r4);
        r8.position(r3);
        if (r1.hasRemaining() == false) goto L13;
        r7 = r2;
        goto L7
    L13:
        r1.flip();
        return getEncryptedPacketLength(r1);
    L16:
        th = move-exception;
        r8.limit(r4);
        r8.position(r3);
        throw th;
    L5:
        return getEncryptedPacketLength(r0);
    }

    static String getServerX509KeyType(long r1) {
        String r2 = NativeCrypto.SSL_CIPHER_get_kx_name(r1);
        if (r2.equals("RSA") == false) goto L5;
    L15:
        return "RSA";
    L5:
        if (r2.equals("DHE_RSA") == true) goto L15;
        if (r2.equals("ECDHE_RSA") == true) goto L15;
        if (r2.equals("ECDHE_ECDSA") == false) goto L13;
        return "EC";
    L13:
        return null;
    }

    static Set<String> getSupportedClientKeyTypes(byte[] r5, int[] r6) {
        HashSet r0 = new HashSet(r5.length);
        int r1 = r5.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        String r4 = getClientKeyType(r5[r3]);
        if (r4 == null) goto L8;
        r0.add(r4);
    L8:
        r3 = r3 + 1;
        goto L3
    L9:
        LinkedHashSet r7 = new LinkedHashSet(r6.length);
        int r8 = r6.length;
    L10:
        if (r2 >= r8) goto L17;
        String r9 = getClientKeyTypeFromSignatureAlg(r6[r2]);
        if (r9 == null) goto L15;
        r7.add(r9);
    L15:
        r2 = r2 + 1;
        goto L10
    L17:
        if (r5.length <= 0) goto L23;
        if (r6.length <= 0) goto L23;
        r7.retainAll(r0);
        return r7;
    L23:
        if (r6.length <= 0) goto L25;
        return r7;
    L25:
        return r0;
    }

    static javax.security.cert.X509Certificate[] toCertificateChain(X509Certificate[] r3) throws SSLPeerUnverifiedException {
        javax.security.cert.X509Certificate[] r0 = new javax.security.cert.X509Certificate[r3.length];     // Catch: javax.security.cert.CertificateException -> L8 CertificateEncodingException -> L11
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L7;
        r0[r1] = javax.security.cert.X509Certificate.getInstance(r3[r1].getEncoded());     // Catch: javax.security.cert.CertificateException -> L8 CertificateEncodingException -> L11
        r1 = r1 + 1;
        goto L4
    L7:
        return r0;
    L11:
        e = move-exception;
        Throwable r2 = new SSLPeerUnverifiedException(e.getMessage());
        r2.initCause(r2);
        throw r2;
    L8:
        e = move-exception;
        Throwable r4 = new SSLPeerUnverifiedException(e.getMessage());
        r4.initCause(r4);
        throw r4;
    }

    static byte[] toProtocolBytes(String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return r1.getBytes(US_ASCII);
    }

    static String toProtocolString(byte[] r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return new String(r2, US_ASCII);
    }

    static SSLException toSSLException(Throwable r1) {
        if ((r1 instanceof SSLException) == false) goto L7;
        return (SSLException) r1;
    L7:
        return new SSLException(r1);
    }

    static SSLHandshakeException toSSLHandshakeException(Throwable r2) {
        if ((r2 instanceof SSLHandshakeException) == false) goto L7;
        return (SSLHandshakeException) r2;
    L7:
        return (SSLHandshakeException) new SSLHandshakeException(r2.getMessage()).initCause(r2);
    }

    private static short unsignedByte(byte r0) {
        return (short) (r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private static int unsignedShort(short r1) {
        return r1 & 65535;
    }
}
