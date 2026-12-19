package org.conscrypt;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

/* JADX INFO: loaded from: classes12.dex */
public final class GCMParameters extends AlgorithmParametersSpi {
    private byte[] iv;
    private int tLen;

    public GCMParameters() {
    }

    GCMParameters(int r1, byte[] r2) {
        this.tLen = r1;
        this.iv = r2;
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded() throws IOException {
        long r0 = 0;
        long r2 = NativeCrypto.asn1_write_init();     // Catch: Throwable -> L14 IOException -> L16
        r0 = NativeCrypto.asn1_write_sequence(r2);     // Catch: Throwable -> L10 IOException -> L12
        NativeCrypto.asn1_write_octetstring(r0, this.iv);     // Catch: Throwable -> L10 IOException -> L12
        int r4 = this.tLen;     // Catch: Throwable -> L10 IOException -> L12
        if (r4 == 96) goto L7;
        NativeCrypto.asn1_write_uint64(r0, r4 / 8);     // Catch: Throwable -> L10 IOException -> L12
    L7:
        byte[] r5 = NativeCrypto.asn1_write_finish(r2);     // Catch: Throwable -> L10 IOException -> L12
        NativeCrypto.asn1_write_free(r0);
        NativeCrypto.asn1_write_free(r2);
        return r5;
    L12:
        e = e;
        long r6 = r0;
        r0 = r2;
        long r3 = r6;
    L24:
        NativeCrypto.asn1_write_cleanup(r0);     // Catch: Throwable -> L20
        throw e;     // Catch: Throwable -> L20
    L20:
        th = th;
        long r7 = r0;
        r0 = r3;
        r2 = r7;
    L22:
        NativeCrypto.asn1_write_free(r0);
        NativeCrypto.asn1_write_free(r2);
        throw th;
    L10:
        th = th;
        goto L22
    L16:
        e = e;
        r3 = 0;
    L14:
        th = th;
        r2 = 0;
        goto L22
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded(String r4) throws IOException {
        if (r4 == null) goto L9;
        if (r4.equals("ASN.1") == true) goto L9;
        throw new IOException("Unsupported format: " + r4);
    L9:
        return engineGetEncoded();
    }

    @Override // java.security.AlgorithmParametersSpi
    protected <T extends AlgorithmParameterSpec> T engineGetParameterSpec(Class<T> r4) throws InvalidParameterSpecException {
        if (r4 == null) goto L8;
        if (r4.getName().equals("javax.crypto.spec.GCMParameterSpec") == false) goto L8;
        return r4.cast(Platform.toGCMParameterSpec(this.tLen, this.iv));
    L8:
        throw new InvalidParameterSpecException("Unsupported class: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(AlgorithmParameterSpec r2) throws InvalidParameterSpecException {
        GCMParameters r3 = Platform.fromGCMParameterSpec(r2);
        if (r3 == null) goto L7;
        this.tLen = r3.tLen;
        this.iv = r3.iv;
        return;
    L7:
        throw new InvalidParameterSpecException("Only GCMParameterSpec is supported");
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r7) throws IOException {
        long r2 = NativeCrypto.asn1_read_init(r7);     // Catch: Throwable -> L18
        long r0 = NativeCrypto.asn1_read_sequence(r2);     // Catch: Throwable -> L16
        byte[] r8 = NativeCrypto.asn1_read_octetstring(r0);     // Catch: Throwable -> L16
        int r4 = 96;
        if (NativeCrypto.asn1_read_is_empty(r0) == true) goto L8;
        r4 = ((int) NativeCrypto.asn1_read_uint64(r0)) * 8;     // Catch: Throwable -> L16
    L8:
        if (NativeCrypto.asn1_read_is_empty(r0) == false) goto L15;
        if (NativeCrypto.asn1_read_is_empty(r2) == false) goto L15;
        this.iv = r8;     // Catch: Throwable -> L16
        this.tLen = r4;     // Catch: Throwable -> L16
        NativeCrypto.asn1_read_free(r0);
        NativeCrypto.asn1_read_free(r2);
        return;
    L15:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L16
    L16:
        th = th;
    L20:
        NativeCrypto.asn1_read_free(0);
        NativeCrypto.asn1_read_free(r2);
        throw th;
    L18:
        th = th;
        r2 = 0;
        goto L20
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r3, String r4) throws IOException {
        if (r4 != null) goto L4;
    L8:
        engineInit(r3);
        return;
    L4:
        if (r4.equals("ASN.1") == true) goto L8;
        throw new IOException("Unsupported format: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected String engineToString() {
        return "Conscrypt GCM AlgorithmParameters";
    }

    byte[] getIV() {
        return this.iv;
    }

    int getTLen() {
        return this.tLen;
    }
}
