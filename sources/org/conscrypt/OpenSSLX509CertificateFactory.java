package org.conscrypt;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLX509CertificateFactory extends CertificateFactorySpi {
    private static final byte[] PKCS7_MARKER = null;
    private Parser<OpenSSLX509Certificate> certificateParser;
    private Parser<OpenSSLX509CRL> crlParser;

    private static abstract class Parser<T> {
        private Parser() {
        }

        /* synthetic */ Parser(AnonymousClass1 r1) {
            this();
        }

        protected abstract List<? extends T> fromPkcs7DerInputStream(InputStream r1) throws ParsingException;

        protected abstract List<? extends T> fromPkcs7PemInputStream(InputStream r1) throws ParsingException;

        protected abstract T fromX509DerInputStream(InputStream r1) throws ParsingException;

        protected abstract T fromX509PemInputStream(InputStream r1) throws ParsingException;

        T generateItem(InputStream r9) throws ParsingException {
            if (r9 == null) goto L38;
            boolean r0 = r9.markSupported();
            if (r0 == false) goto L6;
            r9.mark(OpenSSLX509CertificateFactory.access$000().length);
        L6:
            PushbackInputStream r1 = new PushbackInputStream(r9, 64);
            byte[] r2 = new byte[OpenSSLX509CertificateFactory.access$000().length];     // Catch: Exception -> L32
            int r3 = r1.read(r2);     // Catch: Exception -> L32
            if (r3 < 0) goto L31;
            r1.unread(r2, 0, r3);     // Catch: Exception -> L32
            if (r2[0] != 45) goto L22;
            if (r3 != OpenSSLX509CertificateFactory.access$000().length) goto L20;
            if (Arrays.equals(OpenSSLX509CertificateFactory.access$000(), r2) == false) goto L20;
            List<? extends T> r4 = fromPkcs7PemInputStream(r1);     // Catch: Exception -> L32
            if (r4.size() != 0) goto L18;
            return null;
        L18:
            r4.get(0);     // Catch: Exception -> L32
        L20:
            return fromX509PemInputStream(r1);
        L22:
            if (r2[4] != 6) goto L29;
            List<? extends T> r5 = fromPkcs7DerInputStream(r1);     // Catch: Exception -> L32
            if (r5.size() != 0) goto L27;
            return null;
        L27:
            return r5.get(0);
        L29:
            return fromX509DerInputStream(r1);
        L31:
            throw new ParsingException("inStream is empty");     // Catch: Exception -> L32
        L32:
            e = move-exception;
            if (r0 == false) goto L36;
            r9.reset();     // Catch: IOException -> L39
        L36:
            throw new ParsingException(e);
        L38:
            throw new ParsingException("inStream == null");
        }

        Collection<? extends T> generateItems(InputStream r7) throws ParsingException {
            if (r7 == null) goto L45;
        L41:
            e = move-exception;
            throw new ParsingException("Problem reading input stream", e);
        L4:
            if (r7.available() != 0) goto L7;
            return new ArrayList();
        L7:
            boolean r0 = r7.markSupported();
            if (r0 == false) goto L10;
            r7.mark(64);
        L10:
            PushbackInputStream r2 = new PushbackInputStream(r7, 64);
            byte[] r3 = new byte[OpenSSLX509CertificateFactory.access$000().length];     // Catch: Exception -> L36
            int r4 = r2.read(r3);     // Catch: Exception -> L36
            if (r4 < 0) goto L35;
            r2.unread(r3, 0, r4);     // Catch: Exception -> L36
            if (r4 != OpenSSLX509CertificateFactory.access$000().length) goto L20;
            if (Arrays.equals(OpenSSLX509CertificateFactory.access$000(), r3) == false) goto L20;
            return fromPkcs7PemInputStream(r2);
        L20:
            if (r3[4] == 6) goto L22;
            ArrayList r5 = new ArrayList();
        L24:
            if (r0 == false) goto L50;
            r7.mark(64);
        L50:
            T r6 = generateItem(r2);     // Catch: ParsingException -> L28
            r5.add(r6);     // Catch: ParsingException -> L28
        L32:
            if (r6 != null) goto L24;
            return r5;
        L29:
            if (r0 == true) goto L52;
        L31:
            r6 = null;
            goto L32
        L52:
            r7.reset();     // Catch: IOException -> L46
            goto L31
        L22:
            return fromPkcs7DerInputStream(r2);
        L35:
            throw new ParsingException("inStream is empty");     // Catch: Exception -> L36
        L36:
            e = move-exception;
            if (r0 == false) goto L40;
            r7.reset();     // Catch: IOException -> L47
        L40:
            throw new ParsingException(e);
        L45:
            throw new ParsingException("inStream == null");
        }
    }

    static class ParsingException extends Exception {
        private static final long serialVersionUID = 8390802697728301325L;

        ParsingException(Exception r1) {
            super(r1);
        }

        ParsingException(String r1) {
            super(r1);
        }

        ParsingException(String r1, Exception r2) {
            super(r1, r2);
        }
    }

    static {
        PKCS7_MARKER = new byte[]{45, 45, 45, 45, 45, 66, 69, 71, 73, 78, 32, 80, 75, 67, 83, 55};
    }

    public OpenSSLX509CertificateFactory() {
        this.certificateParser = new AnonymousClass1(this);
        this.crlParser = new AnonymousClass2(this);
    }

    static /* synthetic */ byte[] access$000() {
        return PKCS7_MARKER;
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CRL engineGenerateCRL(InputStream r2) throws CRLException {
        return this.crlParser.generateItem(r2);
    L4:
        e = move-exception;
        throw new CRLException(e);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Collection<? extends CRL> engineGenerateCRLs(InputStream r2) throws CRLException {
        if (r2 == null) goto L4;
        return this.crlParser.generateItems(r2);
    L7:
        e = move-exception;
        throw new CRLException(e);
    L4:
        return Collections.emptyList();
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(InputStream r1) throws CertificateException {
        return OpenSSLX509CertPath.fromEncoding(r1);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(InputStream r1, String r2) throws CertificateException {
        return OpenSSLX509CertPath.fromEncoding(r1, r2);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(List<? extends Certificate> r5) throws CertificateException {
        ArrayList r0 = new ArrayList(r5.size());
        int r1 = 0;
    L4:
        if (r1 >= r5.size()) goto L11;
        Certificate r2 = r5.get(r1);
        if ((r2 instanceof X509Certificate) == false) goto L9;
        r0.add((X509Certificate) r2);
        r1 = r1 + 1;
        goto L4
    L9:
        throw new CertificateException("Certificate not X.509 type at index " + r1);
    L11:
        return new OpenSSLX509CertPath(r0);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Certificate engineGenerateCertificate(InputStream r2) throws CertificateException {
        return this.certificateParser.generateItem(r2);
    L4:
        e = move-exception;
        throw new CertificateException(e);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Collection<? extends Certificate> engineGenerateCertificates(InputStream r2) throws CertificateException {
        return this.certificateParser.generateItems(r2);
    L4:
        e = move-exception;
        throw new CertificateException(e);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Iterator<String> engineGetCertPathEncodings() {
        return OpenSSLX509CertPath.getEncodingsIterator();
    }
}
