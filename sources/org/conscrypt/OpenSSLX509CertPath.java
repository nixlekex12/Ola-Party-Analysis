package org.conscrypt;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLX509CertPath extends CertPath {
    private static final List<String> ALL_ENCODINGS = null;
    private static final Encoding DEFAULT_ENCODING = null;
    private static final byte[] PKCS7_MARKER = null;
    private static final long serialVersionUID = -3249106005255170761L;
    private final List<? extends X509Certificate> mCertificates;

    /* JADX INFO: renamed from: org.conscrypt.OpenSSLX509CertPath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$conscrypt$OpenSSLX509CertPath$Encoding = null;

        static {
            int[] r0 = new int[Encoding.values().length];
            $SwitchMap$org$conscrypt$OpenSSLX509CertPath$Encoding = r0;
            r0[Encoding.PKI_PATH.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$org$conscrypt$OpenSSLX509CertPath$Encoding[Encoding.PKCS7.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final enum Encoding extends Enum<Encoding> {
        private static final /* synthetic */ Encoding[] $VALUES = null;
        public static final Encoding PKCS7 = null;
        public static final Encoding PKI_PATH = null;
        private final String apiName;

        static {
            Encoding r0 = new Encoding("PKI_PATH", 0, "PkiPath");
            PKI_PATH = r0;
            Encoding r1 = new Encoding("PKCS7", 1, "PKCS7");
            PKCS7 = r1;
            $VALUES = new Encoding[]{r0, r1};
        }

        private Encoding(String r1, int r2, String r3) {
            super(r1, r2);
            this.apiName = r3;
        }

        static /* synthetic */ String access$000(Encoding r0) {
            return r0.apiName;
        }

        static Encoding findByApiName(String r5) throws CertificateEncodingException {
            Encoding[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            Encoding r3 = r0[r2];
            if (r3.apiName.equals(r5) == true) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L8:
            return null;
        }

        public static Encoding valueOf(String r1) {
            return (Encoding) Enum.valueOf(Encoding.class, r1);
        }

        public static Encoding[] values() {
            return (Encoding[]) $VALUES.clone();
        }
    }

    static {
        PKCS7_MARKER = new byte[]{45, 45, 45, 45, 45, 66, 69, 71, 73, 78, 32, 80, 75, 67, 83, 55};
        Encoding r1 = Encoding.PKI_PATH;
        ALL_ENCODINGS = Collections.unmodifiableList(Arrays.asList(new String[]{Encoding.access$000(r1), Encoding.access$000(Encoding.PKCS7)}));
        DEFAULT_ENCODING = r1;
    }

    OpenSSLX509CertPath(List<? extends X509Certificate> r2) {
        super("X.509");
        this.mCertificates = r2;
    }

    static CertPath fromEncoding(InputStream r1) throws CertificateException {
        if (r1 == null) goto L6;
        return fromEncoding(r1, DEFAULT_ENCODING);
    L6:
        throw new CertificateException("inStream == null");
    }

    static CertPath fromEncoding(InputStream r2, String r3) throws CertificateException {
        if (r2 == null) goto L10;
        Encoding r0 = Encoding.findByApiName(r3);
        if (r0 == null) goto L8;
        return fromEncoding(r2, r0);
    L8:
        throw new CertificateException("Invalid encoding: " + r3);
    L10:
        throw new CertificateException("inStream == null");
    }

    private static CertPath fromEncoding(InputStream r1, Encoding r2) throws CertificateException {
        int r3 = AnonymousClass1.$SwitchMap$org$conscrypt$OpenSSLX509CertPath$Encoding[r2.ordinal()];
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L9;
        return fromPkcs7Encoding(r1);
    L9:
        throw new CertificateEncodingException("Unknown encoding");
    L11:
        return fromPkiPathEncoding(r1);
    }

    private static CertPath fromPkcs7Encoding(InputStream r6) throws CertificateException {
        if (r6 != null) goto L36;
    L27:
        return new OpenSSLX509CertPath(Collections.emptyList());
    L29:
        e = move-exception;
        throw new CertificateException("Problem reading input stream", e);
    L36:
        if (r6.available() == 0) goto L27;
        boolean r0 = r6.markSupported();
        if (r0 == false) goto L9;
        r6.mark(64);
    L9:
        PushbackInputStream r2 = new PushbackInputStream(r6, 64);
        byte[] r1 = PKCS7_MARKER;     // Catch: Exception -> L22
        byte[] r3 = new byte[r1.length];     // Catch: Exception -> L22
        int r4 = r2.read(r3);     // Catch: Exception -> L22
        if (r4 < 0) goto L21;
        r2.unread(r3, 0, r4);     // Catch: Exception -> L22
        if (r4 != r1.length) goto L19;
        if (Arrays.equals(r1, r3) == false) goto L19;
        return new OpenSSLX509CertPath(OpenSSLX509Certificate.fromPkcs7PemInputStream(r2));
    L19:
        return new OpenSSLX509CertPath(OpenSSLX509Certificate.fromPkcs7DerInputStream(r2));
    L21:
        throw new OpenSSLX509CertificateFactory.ParsingException("inStream is empty");     // Catch: Exception -> L22
    L22:
        e = move-exception;
        if (r0 == false) goto L26;
        r6.reset();     // Catch: IOException -> L32
    L26:
        throw new CertificateException(e);
    }

    private static CertPath fromPkiPathEncoding(InputStream r7) throws CertificateException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r7, true);
        boolean r2 = r7.markSupported();
        if (r2 == false) goto L34;
        r7.mark(64);
    L34:
        long[] r8 = NativeCrypto.ASN1_seq_unpack_X509_bio(r0.getBioContext());     // Catch: Throwable -> L22 Exception -> L24
        r0.release();
        if (r8 == null) goto L9;
        ArrayList r1 = new ArrayList(r8.length);
        int r3 = r8.length - 1;
    L11:
        if (r3 < 0) goto L21;
        if (r8[r3] == 0) goto L16;
        r1.add(new OpenSSLX509Certificate(r8[r3]));     // Catch: OpenSSLX509CertificateFactory.ParsingException -> L17
    L17:
        e = move-exception;
        throw new CertificateParsingException(e);
    L16:
        r3 = r3 - 1;
        goto L11
    L21:
        return new OpenSSLX509CertPath(r1);
    L9:
        return new OpenSSLX509CertPath(Collections.emptyList());
    L22:
        th = move-exception;
        r0.release();
        throw th;
    L24:
        e = move-exception;
        if (r2 == false) goto L28;
        r7.reset();     // Catch: Throwable -> L22 IOException -> L31
    L28:
        throw new CertificateException(e);     // Catch: Throwable -> L22
    }

    private byte[] getEncoded(Encoding r8) throws CertificateEncodingException {
        int r0 = this.mCertificates.size();
        OpenSSLX509Certificate[] r1 = new OpenSSLX509Certificate[r0];
        long[] r2 = new long[r0];
        int r3 = r0 - 1;
        int r4 = 0;
    L3:
        if (r3 < 0) goto L9;
        X509Certificate r5 = this.mCertificates.get(r4);
        if ((r5 instanceof OpenSSLX509Certificate) == false) goto L7;
        r1[r3] = (OpenSSLX509Certificate) r5;
    L8:
        r2[r3] = r1[r3].getContext();
        r4 = r4 + 1;
        r3 = r3 - 1;
        goto L3
    L7:
        r1[r3] = OpenSSLX509Certificate.fromX509Der(r5.getEncoded());
        goto L8
    L9:
        int r9 = AnonymousClass1.$SwitchMap$org$conscrypt$OpenSSLX509CertPath$Encoding[r8.ordinal()];
        if (r9 == 1) goto L18;
        if (r9 != 2) goto L16;
        return NativeCrypto.i2d_PKCS7(r2);
    L16:
        throw new CertificateEncodingException("Unknown encoding");
    L18:
        return NativeCrypto.ASN1_seq_pack_X509(r2);
    }

    static Iterator<String> getEncodingsIterator() {
        return ALL_ENCODINGS.iterator();
    }

    @Override // java.security.cert.CertPath
    public List<? extends Certificate> getCertificates() {
        return Collections.unmodifiableList(this.mCertificates);
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded() throws CertificateEncodingException {
        return getEncoded(DEFAULT_ENCODING);
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded(String r4) throws CertificateEncodingException {
        Encoding r0 = Encoding.findByApiName(r4);
        if (r0 == null) goto L7;
        return getEncoded(r0);
    L7:
        throw new CertificateEncodingException("Invalid encoding: " + r4);
    }

    @Override // java.security.cert.CertPath
    public Iterator<String> getEncodings() {
        return getEncodingsIterator();
    }
}
