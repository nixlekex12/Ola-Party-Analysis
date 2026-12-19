package org.conscrypt;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLX509CRLEntry extends X509CRLEntry {
    private final long mContext;
    private final Date revocationDate;

    OpenSSLX509CRLEntry(long r1) throws OpenSSLX509CertificateFactory.ParsingException {
        this.mContext = r1;
        this.revocationDate = OpenSSLX509CRL.toDate(NativeCrypto.get_X509_REVOKED_revocationDate(r1));
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getCriticalExtensionOIDs() {
        String[] r0 = NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 1);
        if (r0.length != 0) goto L9;
        if (NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 0).length != 0) goto L9;
        return null;
    L9:
        return new HashSet(Arrays.asList(r0));
    }

    @Override // java.security.cert.X509CRLEntry
    public byte[] getEncoded() throws CRLException {
        return NativeCrypto.i2d_X509_REVOKED(this.mContext);
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String r3) {
        return NativeCrypto.X509_REVOKED_get_ext_oid(this.mContext, r3);
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getNonCriticalExtensionOIDs() {
        String[] r0 = NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 0);
        if (r0.length != 0) goto L9;
        if (NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 1).length != 0) goto L9;
        return null;
    L9:
        return new HashSet(Arrays.asList(r0));
    }

    @Override // java.security.cert.X509CRLEntry
    public Date getRevocationDate() {
        return (Date) this.revocationDate.clone();
    }

    @Override // java.security.cert.X509CRLEntry
    public BigInteger getSerialNumber() {
        return new BigInteger(NativeCrypto.X509_REVOKED_get_serialNumber(this.mContext));
    }

    @Override // java.security.cert.X509CRLEntry
    public boolean hasExtensions() {
        if (NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 0).length == 0) goto L5;
    L6:
        return true;
    L5:
        if (NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 1).length != 0) goto L6;
        return false;
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        String[] r0 = NativeCrypto.get_X509_REVOKED_ext_oids(this.mContext, 1);
        int r1 = r0.length;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L8;
        String r5 = r0[r4];
        if (NativeCrypto.X509_supported_extension(NativeCrypto.X509_REVOKED_get_ext(this.mContext, r5)) != 1) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L8:
        return false;
    }

    @Override // java.security.cert.X509CRLEntry
    public String toString() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        long r1 = NativeCrypto.create_BIO_OutputStream(r0);
        NativeCrypto.X509_REVOKED_print(r1, this.mContext);     // Catch: Throwable -> L6
        String r2 = r0.toString();     // Catch: Throwable -> L6
        NativeCrypto.BIO_free_all(r1);
        return r2;
    L6:
        th = move-exception;
        NativeCrypto.BIO_free_all(r1);
        throw th;
    }
}
