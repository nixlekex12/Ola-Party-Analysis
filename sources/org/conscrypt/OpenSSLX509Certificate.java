package org.conscrypt;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import javax.crypto.BadPaddingException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLX509Certificate extends X509Certificate {
    private static final long serialVersionUID = 1992239142393372128L;
    private final transient long mContext;
    private transient Integer mHashCode;
    private final Date notAfter;
    private final Date notBefore;

    OpenSSLX509Certificate(long r3) throws OpenSSLX509CertificateFactory.ParsingException {
        this.mContext = r3;
        this.notBefore = toDate(NativeCrypto.X509_get_notBefore(r3, this));
        this.notAfter = toDate(NativeCrypto.X509_get_notAfter(r3, this));
    }

    private OpenSSLX509Certificate(long r1, Date r3, Date r4) {
        this.mContext = r1;
        this.notBefore = r3;
        this.notAfter = r4;
    }

    private static Collection<List<?>> alternativeNameArrayToList(Object[][] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList(r3.length);
        int r1 = 0;
    L7:
        if (r1 >= r3.length) goto L10;
        r0.add(Collections.unmodifiableList(Arrays.asList(r3[r1])));
        r1 = r1 + 1;
        goto L7
    L10:
        return Collections.unmodifiableCollection(r0);
    }

    public static OpenSSLX509Certificate fromCertificate(Certificate r1) throws CertificateEncodingException {
        if ((r1 instanceof OpenSSLX509Certificate) == false) goto L7;
        return (OpenSSLX509Certificate) r1;
    L7:
        if ((r1 instanceof X509Certificate) == false) goto L11;
        return fromX509Der(r1.getEncoded());
    L11:
        throw new CertificateEncodingException("Only X.509 certificates are supported");
    }

    public static List<OpenSSLX509Certificate> fromPkcs7DerInputStream(InputStream r7) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r7, true);
        long[] r8 = NativeCrypto.d2i_PKCS7_bio(r0.getBioContext(), 1);     // Catch: Throwable -> L17 Exception -> L19
        r0.release();
        if (r8 == null) goto L7;
        ArrayList r1 = new ArrayList(r8.length);
        int r2 = 0;
    L10:
        if (r2 >= r8.length) goto L16;
        long r3 = r8[r2];
        if (r3 == 0) goto L15;
        r1.add(new OpenSSLX509Certificate(r3));
    L15:
        r2 = r2 + 1;
        goto L10
    L16:
        return r1;
    L7:
        return new ArrayList();
    L19:
        e = move-exception;
        throw new OpenSSLX509CertificateFactory.ParsingException(e);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r0.release();
        throw th;
    }

    public static List<OpenSSLX509Certificate> fromPkcs7PemInputStream(InputStream r7) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r7, true);
        long[] r8 = NativeCrypto.PEM_read_bio_PKCS7(r0.getBioContext(), 1);     // Catch: Throwable -> L13 Exception -> L15
        r0.release();
        ArrayList r1 = new ArrayList(r8.length);
        int r2 = 0;
    L6:
        if (r2 >= r8.length) goto L12;
        long r3 = r8[r2];
        if (r3 == 0) goto L11;
        r1.add(new OpenSSLX509Certificate(r3));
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

    public static OpenSSLX509Certificate fromX509Der(byte[] r3) throws CertificateEncodingException {
        return new OpenSSLX509Certificate(NativeCrypto.d2i_X509(r3));
    L4:
        e = move-exception;
        throw new CertificateEncodingException(e);
    }

    public static OpenSSLX509Certificate fromX509DerInputStream(InputStream r5) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r5, true);
        long r1 = NativeCrypto.d2i_X509_bio(r0.getBioContext());     // Catch: Throwable -> L11 Exception -> L13
        if (r1 != 0) goto L8;
        r0.release();
        return null;
    L8:
        OpenSSLX509Certificate r6 = new OpenSSLX509Certificate(r1);     // Catch: Throwable -> L11 Exception -> L13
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

    public static OpenSSLX509Certificate fromX509PemInputStream(InputStream r5) throws OpenSSLX509CertificateFactory.ParsingException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r5, true);
        long r1 = NativeCrypto.PEM_read_bio_X509(r0.getBioContext());     // Catch: Throwable -> L11 Exception -> L13
        if (r1 != 0) goto L8;
        r0.release();
        return null;
    L8:
        OpenSSLX509Certificate r6 = new OpenSSLX509Certificate(r1);     // Catch: Throwable -> L11 Exception -> L13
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

    private static Date toDate(long r3) throws OpenSSLX509CertificateFactory.ParsingException {
        Calendar r0 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        r0.set(14, 0);
        NativeCrypto.ASN1_TIME_to_Calendar(r3, r0);
        return r0.getTime();
    }

    private void verifyInternal(PublicKey r2, String r3) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        if (r3 != null) goto L4;
        Signature r4 = Signature.getInstance(getSigAlgName());
    L5:
        r4.initVerify(r2);
        r4.update(getTBSCertificate());
        if (r4.verify(getSignature()) == false) goto L9;
        return;
    L9:
        throw new SignatureException("signature did not verify");
    L4:
        r4 = Signature.getInstance(getSigAlgName(), r3);
        goto L5
    }

    private void verifyOpenSSL(OpenSSLKey r3) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        NativeCrypto.X509_verify(this.mContext, this, r3.getNativeRef());     // Catch: BadPaddingException -> L4 RuntimeException -> L6
        return;
    L6:
        e = move-exception;
        throw new CertificateException(e);
    L5:
        throw new SignatureException();
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date r6) throws CertificateExpiredException, CertificateNotYetValidException {
        if (getNotBefore().compareTo(r6) > 0) goto L10;
        if (getNotAfter().compareTo(r6) < 0) goto L8;
        return;
    L8:
        throw new CertificateExpiredException("Certificate expired at " + getNotAfter().toString() + " (compared to " + r6.toString() + ")");
    L10:
        throw new CertificateNotYetValidException("Certificate not valid until " + getNotBefore().toString() + " (compared to " + r6.toString() + ")");
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object r8) {
        if ((r8 instanceof OpenSSLX509Certificate) == false) goto L10;
        OpenSSLX509Certificate r6 = (OpenSSLX509Certificate) r8;
        if (NativeCrypto.X509_cmp(this.mContext, this, r6.mContext, r6) != 0) goto L7;
        return true;
    L7:
        return false;
    L10:
        return super.equals(r8);
    }

    protected void finalize() throws Throwable {
        long r0 = this.mContext;     // Catch: Throwable -> L7
        if (r0 == 0) goto L5;
        NativeCrypto.X509_free(r0, this);     // Catch: Throwable -> L7
    L5:
        super.finalize();
        return;
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // java.security.cert.X509Certificate
    public int getBasicConstraints() {
        if ((NativeCrypto.get_X509_ex_flags(this.mContext, this) & 16) != 0) goto L5;
        return -1;
    L5:
        int r0 = NativeCrypto.get_X509_ex_pathlen(this.mContext, this);
        if (r0 != (-1)) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return r0;
    }

    public long getContext() {
        return this.mContext;
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getCriticalExtensionOIDs() {
        String[] r0 = NativeCrypto.get_X509_ext_oids(this.mContext, this, 1);
        if (r0.length != 0) goto L9;
        if (NativeCrypto.get_X509_ext_oids(this.mContext, this, 0).length != 0) goto L9;
        return null;
    L9:
        return new HashSet(Arrays.asList(r0));
    }

    @Override // java.security.cert.Certificate
    public byte[] getEncoded() throws CertificateEncodingException {
        return NativeCrypto.i2d_X509(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public List<String> getExtendedKeyUsage() throws CertificateParsingException {
        String[] r0 = NativeCrypto.get_X509_ex_xkusage(this.mContext, this);
        if (r0 != null) goto L7;
        return null;
    L7:
        return Arrays.asList(r0);
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String r3) {
        return NativeCrypto.X509_get_ext_oid(this.mContext, this, r3);
    }

    @Override // java.security.cert.X509Certificate
    public Collection<List<?>> getIssuerAlternativeNames() throws CertificateParsingException {
        return alternativeNameArrayToList(NativeCrypto.get_X509_GENERAL_NAME_stack(this.mContext, this, 2));
    }

    @Override // java.security.cert.X509Certificate
    public Principal getIssuerDN() {
        return getIssuerX500Principal();
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getIssuerUniqueID() {
        return NativeCrypto.get_X509_issuerUID(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        return new X500Principal(NativeCrypto.X509_get_issuer_name(this.mContext, this));
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getKeyUsage() {
        boolean[] r0 = NativeCrypto.get_X509_ex_kusage(this.mContext, this);
        if (r0 != null) goto L7;
        return null;
    L7:
        if (r0.length < 9) goto L9;
        return r0;
    L9:
        boolean[] r1 = new boolean[9];
        System.arraycopy(r0, 0, r1, 0, r0.length);
        return r1;
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getNonCriticalExtensionOIDs() {
        String[] r0 = NativeCrypto.get_X509_ext_oids(this.mContext, this, 0);
        if (r0.length != 0) goto L9;
        if (NativeCrypto.get_X509_ext_oids(this.mContext, this, 1).length != 0) goto L9;
        return null;
    L9:
        return new HashSet(Arrays.asList(r0));
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotAfter() {
        return (Date) this.notAfter.clone();
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotBefore() {
        return (Date) this.notBefore.clone();
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        return new OpenSSLKey(NativeCrypto.X509_get_pubkey(this.mContext, this)).getPublicKey();
    L4:
        String r0 = NativeCrypto.get_X509_pubkey_oid(this.mContext, this);
        byte[] r1 = NativeCrypto.i2d_X509_PUBKEY(this.mContext, this);
        return KeyFactory.getInstance(r0).generatePublic(new X509EncodedKeySpec(r1));
    L8:
        return new X509PublicKey(r0, r1);
    }

    @Override // java.security.cert.X509Certificate
    public BigInteger getSerialNumber() {
        return new BigInteger(NativeCrypto.X509_get_serialNumber(this.mContext, this));
    }

    @Override // java.security.cert.X509Certificate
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

    @Override // java.security.cert.X509Certificate
    public String getSigAlgOID() {
        return NativeCrypto.get_X509_sig_alg_oid(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSigAlgParams() {
        return NativeCrypto.get_X509_sig_alg_parameter(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSignature() {
        return NativeCrypto.get_X509_signature(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public Collection<List<?>> getSubjectAlternativeNames() throws CertificateParsingException {
        return alternativeNameArrayToList(NativeCrypto.get_X509_GENERAL_NAME_stack(this.mContext, this, 1));
    }

    @Override // java.security.cert.X509Certificate
    public Principal getSubjectDN() {
        return getSubjectX500Principal();
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getSubjectUniqueID() {
        return NativeCrypto.get_X509_subjectUID(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        return new X500Principal(NativeCrypto.X509_get_subject_name(this.mContext, this));
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getTBSCertificate() throws CertificateEncodingException {
        return NativeCrypto.get_X509_cert_info_enc(this.mContext, this);
    }

    @Override // java.security.cert.X509Certificate
    public int getVersion() {
        return ((int) NativeCrypto.X509_get_version(this.mContext, this)) + 1;
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        if ((NativeCrypto.get_X509_ex_flags(this.mContext, this) & 512) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
        Integer r0 = this.mHashCode;
        if (r0 != null) goto L5;
        Integer r1 = Integer.valueOf(super.hashCode());
        this.mHashCode = r1;
        return r1.intValue();
    L5:
        return r0.intValue();
    }

    @Override // java.security.cert.Certificate
    public String toString() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        long r10 = NativeCrypto.create_BIO_OutputStream(r0);
        NativeCrypto.X509_print_ex(r10, this.mContext, this, 0, 0);     // Catch: Throwable -> L6
        String r1 = r0.toString();     // Catch: Throwable -> L6
        NativeCrypto.BIO_free_all(r10);
        return r1;
    L6:
        th = move-exception;
        NativeCrypto.BIO_free_all(r10);
        throw th;
    }

    @Override // java.security.cert.Certificate
    public void verify(PublicKey r2) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        if ((r2 instanceof OpenSSLKeyHolder) == false) goto L6;
        verifyOpenSSL(((OpenSSLKeyHolder) r2).getOpenSSLKey());
        return;
    L6:
        verifyInternal(r2, null);
    }

    @Override // java.security.cert.Certificate
    public void verify(PublicKey r1, String r2) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        verifyInternal(r1, r2);
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public void verify(PublicKey r2, Provider r3) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        if ((r2 instanceof OpenSSLKeyHolder) == true) goto L5;
    L8:
        if (r3 != null) goto L10;
        Signature r4 = Signature.getInstance(getSigAlgName());
    L11:
        r4.initVerify(r2);
        r4.update(getTBSCertificate());
        if (r4.verify(getSignature()) == false) goto L15;
        return;
    L15:
        throw new SignatureException("signature did not verify");
    L10:
        r4 = Signature.getInstance(getSigAlgName(), r3);
        goto L11
    L5:
        if ((r3 instanceof OpenSSLProvider) == false) goto L8;
        verifyOpenSSL(((OpenSSLKeyHolder) r2).getOpenSSLKey());
    }

    public OpenSSLX509Certificate withDeletedExtension(String r6) {
        OpenSSLX509Certificate r0 = new OpenSSLX509Certificate(NativeCrypto.X509_dup(this.mContext, this), this.notBefore, this.notAfter);
        NativeCrypto.X509_delete_ext(r0.getContext(), r0, r6);
        return r0;
    }
}
