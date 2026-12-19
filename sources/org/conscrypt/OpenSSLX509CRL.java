package org.conscrypt;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import javax.crypto.IllegalBlockSizeException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLX509CRL extends X509CRL {
    private final long mContext;
    private final Date nextUpdate;
    private final Date thisUpdate;

    private OpenSSLX509CRL(long r3) throws OpenSSLX509CertificateFactory.ParsingException {
        this.mContext = r3;
        this.thisUpdate = toDate(NativeCrypto.X509_CRL_get_lastUpdate(r3, this));
        this.nextUpdate = toDate(NativeCrypto.X509_CRL_get_nextUpdate(r3, this));
    }

    static List<OpenSSLX509CRL> fromPkcs7DerInputStream(InputStream r7) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r7, true);
        long[] r8 = NativeCrypto.d2i_PKCS7_bio(r0.getBioContext(), 2);     // Catch: Throwable -> L13 Exception -> L15
        r0.release();
        ArrayList r1 = new ArrayList(r8.length);
        int r2 = 0;
    L6:
        if (r2 >= r8.length) goto L12;
        long r3 = r8[r2];
        if (r3 == 0) goto L11;
        r1.add(new OpenSSLX509CRL(r3));
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r1;
    L13:
        th = move-exception;
        r0.release();
        throw th;
    L15:
        e = move-exception;
        throw new OpenSSLX509CertificateFactory.ParsingException(e);     // Catch: Throwable -> L13
    }

    static List<OpenSSLX509CRL> fromPkcs7PemInputStream(InputStream r7) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r7, true);
        long[] r8 = NativeCrypto.PEM_read_bio_PKCS7(r0.getBioContext(), 2);     // Catch: Throwable -> L13 Exception -> L15
        r0.release();
        ArrayList r1 = new ArrayList(r8.length);
        int r2 = 0;
    L6:
        if (r2 >= r8.length) goto L12;
        long r3 = r8[r2];
        if (r3 == 0) goto L11;
        r1.add(new OpenSSLX509CRL(r3));
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r1;
    L13:
        th = move-exception;
        r0.release();
        throw th;
    L15:
        e = move-exception;
        throw new OpenSSLX509CertificateFactory.ParsingException(e);     // Catch: Throwable -> L13
    }

    static OpenSSLX509CRL fromX509DerInputStream(InputStream r5) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r5, true);
        long r1 = NativeCrypto.d2i_X509_CRL_bio(r0.getBioContext());     // Catch: Throwable -> L11 Exception -> L13
        if (r1 != 0) goto L8;
        r0.release();
        return null;
    L8:
        OpenSSLX509CRL r6 = new OpenSSLX509CRL(r1);     // Catch: Throwable -> L11 Exception -> L13
        r0.release();
        return r6;
    L11:
        th = move-exception;
        r0.release();
        throw th;
    L13:
        e = move-exception;
        throw new OpenSSLX509CertificateFactory.ParsingException(e);     // Catch: Throwable -> L11
    }

    static OpenSSLX509CRL fromX509PemInputStream(InputStream r5) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r5, true);
        long r1 = NativeCrypto.PEM_read_bio_X509_CRL(r0.getBioContext());     // Catch: Throwable -> L11 Exception -> L13
        if (r1 != 0) goto L8;
        r0.release();
        return null;
    L8:
        OpenSSLX509CRL r6 = new OpenSSLX509CRL(r1);     // Catch: Throwable -> L11 Exception -> L13
        r0.release();
        return r6;
    L11:
        th = move-exception;
        r0.release();
        throw th;
    L13:
        e = move-exception;
        throw new OpenSSLX509CertificateFactory.ParsingException(e);     // Catch: Throwable -> L11
    }

    static Date toDate(long r3) throws OpenSSLX509CertificateFactory.ParsingException {
        Calendar r0 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        r0.set(14, 0);
        NativeCrypto.ASN1_TIME_to_Calendar(r3, r0);
        return r0.getTime();
    }

    private void verifyInternal(PublicKey r2, String r3) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        String r0 = getSigAlgName();
        if (r0 != null) goto L5;
        r0 = getSigAlgOID();
    L5:
        if (r3 != null) goto L7;
        Signature r4 = Signature.getInstance(r0);
    L8:
        r4.initVerify(r2);
        r4.update(getTBSCertList());
        if (r4.verify(getSignature()) == false) goto L12;
        return;
    L12:
        throw new SignatureException("signature did not verify");
    L7:
        r4 = Signature.getInstance(r0, r3);
        goto L8
    }

    private void verifyOpenSSL(OpenSSLKey r3) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        NativeCrypto.X509_CRL_verify(this.mContext, this, r3.getNativeRef());     // Catch: IllegalBlockSizeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        throw new SignatureException(e);
    }

    protected void finalize() throws Throwable {
        long r0 = this.mContext;     // Catch: Throwable -> L7
        if (r0 == 0) goto L5;
        NativeCrypto.X509_CRL_free(r0, this);     // Catch: Throwable -> L7
    L5:
        super.finalize();
        return;
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getCriticalExtensionOIDs() {
        String[] r0 = NativeCrypto.get_X509_CRL_ext_oids(this.mContext, this, 1);
        if (r0.length != 0) goto L9;
        if (NativeCrypto.get_X509_CRL_ext_oids(this.mContext, this, 0).length != 0) goto L9;
        return null;
    L9:
        return new HashSet(Arrays.asList(r0));
    }

    @Override // java.security.cert.X509CRL
    public byte[] getEncoded() throws CRLException {
        return NativeCrypto.i2d_X509_CRL(this.mContext, this);
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String r3) {
        return NativeCrypto.X509_CRL_get_ext_oid(this.mContext, this, r3);
    }

    @Override // java.security.cert.X509CRL
    public Principal getIssuerDN() {
        return getIssuerX500Principal();
    }

    @Override // java.security.cert.X509CRL
    public X500Principal getIssuerX500Principal() {
        return new X500Principal(NativeCrypto.X509_CRL_get_issuer_name(this.mContext, this));
    }

    @Override // java.security.cert.X509CRL
    public Date getNextUpdate() {
        return (Date) this.nextUpdate.clone();
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getNonCriticalExtensionOIDs() {
        String[] r0 = NativeCrypto.get_X509_CRL_ext_oids(this.mContext, this, 0);
        if (r0.length != 0) goto L9;
        if (NativeCrypto.get_X509_CRL_ext_oids(this.mContext, this, 1).length != 0) goto L9;
        return null;
    L9:
        return new HashSet(Arrays.asList(r0));
    }

    @Override // java.security.cert.X509CRL
    public X509CRLEntry getRevokedCertificate(BigInteger r6) {
        long r0 = NativeCrypto.X509_CRL_get0_by_serial(this.mContext, this, r6.toByteArray());
        if (r0 != 0) goto L8;
        return null;
    L8:
        return new OpenSSLX509CRLEntry(NativeCrypto.X509_REVOKED_dup(r0));
    L7:
        return null;
    }

    @Override // java.security.cert.X509CRL
    public X509CRLEntry getRevokedCertificate(X509Certificate r8) {
        if ((r8 instanceof OpenSSLX509Certificate) == false) goto L11;
        OpenSSLX509Certificate r6 = (OpenSSLX509Certificate) r8;
        long r0 = NativeCrypto.X509_CRL_get0_by_cert(this.mContext, this, r6.getContext(), r6);
        if (r0 != 0) goto L12;
        return null;
    L12:
        return new OpenSSLX509CRLEntry(NativeCrypto.X509_REVOKED_dup(r0));
    L9:
        return null;
    L11:
        return getRevokedCertificate(r8.getSerialNumber());
    }

    @Override // java.security.cert.X509CRL
    public Set<? extends X509CRLEntry> getRevokedCertificates() {
        long[] r0 = NativeCrypto.X509_CRL_get_REVOKED(this.mContext, this);
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.length == 0) goto L20;
        HashSet r1 = new HashSet();
        int r2 = r0.length;
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L12;
        r1.add(new OpenSSLX509CRLEntry(r0[r3]));     // Catch: OpenSSLX509CertificateFactory.ParsingException -> L15
    L11:
        r3 = r3 + 1;
        goto L8
    L12:
        return r1;
    L20:
        return null;
    }

    @Override // java.security.cert.X509CRL
    public String getSigAlgName() {
        String r0 = getSigAlgOID();
        String r1 = OidData.oidToAlgorithmName(r0);
        if (r1 == null) goto L5;
        return r1;
    L5:
        String r2 = Platform.oidToAlgorithmName(r0);
        if (r2 == null) goto L8;
        return r2;
    L8:
        return r0;
    }

    @Override // java.security.cert.X509CRL
    public String getSigAlgOID() {
        return NativeCrypto.get_X509_CRL_sig_alg_oid(this.mContext, this);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSigAlgParams() {
        return NativeCrypto.get_X509_CRL_sig_alg_parameter(this.mContext, this);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSignature() {
        return NativeCrypto.get_X509_CRL_signature(this.mContext, this);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getTBSCertList() throws CRLException {
        return NativeCrypto.get_X509_CRL_crl_enc(this.mContext, this);
    }

    @Override // java.security.cert.X509CRL
    public Date getThisUpdate() {
        return (Date) this.thisUpdate.clone();
    }

    @Override // java.security.cert.X509CRL
    public int getVersion() {
        return ((int) NativeCrypto.X509_CRL_get_version(this.mContext, this)) + 1;
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        String[] r0 = NativeCrypto.get_X509_CRL_ext_oids(this.mContext, this, 1);
        int r1 = r0.length;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L8;
        String r5 = r0[r4];
        if (NativeCrypto.X509_supported_extension(NativeCrypto.X509_CRL_get_ext(this.mContext, this, r5)) != 1) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L8:
        return false;
    }

    @Override // java.security.cert.CRL
    public boolean isRevoked(Certificate r9) {
        if ((r9 instanceof X509Certificate) == true) goto L6;
        return false;
    L6:
        if ((r9 instanceof OpenSSLX509Certificate) == false) goto L18;
        OpenSSLX509Certificate r10 = (OpenSSLX509Certificate) r9;
    L8:
        OpenSSLX509Certificate r7 = r10;
        if (NativeCrypto.X509_CRL_get0_by_cert(this.mContext, this, r7.getContext(), r7) == 0) goto L20;
        return true;
    L20:
        return false;
    L18:
        r10 = OpenSSLX509Certificate.fromX509DerInputStream(new ByteArrayInputStream(r9.getEncoded()));     // Catch: Exception -> L15
    L15:
        e = move-exception;
        throw new RuntimeException("cannot convert certificate", e);
    }

    @Override // java.security.cert.CRL
    public String toString() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        long r1 = NativeCrypto.create_BIO_OutputStream(r0);
        NativeCrypto.X509_CRL_print(r1, this.mContext, this);     // Catch: Throwable -> L6
        String r2 = r0.toString();     // Catch: Throwable -> L6
        NativeCrypto.BIO_free_all(r1);
        return r2;
    L6:
        th = move-exception;
        NativeCrypto.BIO_free_all(r1);
        throw th;
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey r2) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        if ((r2 instanceof OpenSSLKeyHolder) == false) goto L6;
        verifyOpenSSL(((OpenSSLKeyHolder) r2).getOpenSSLKey());
        return;
    L6:
        verifyInternal(r2, null);
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey r1, String r2) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        verifyInternal(r1, r2);
    }
}
