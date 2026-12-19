package org.conscrypt;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
public class IvParameters extends AlgorithmParametersSpi {
    private byte[] iv;

    public static class AES extends IvParameters {
        public AES() {
        }
    }

    public static class ChaCha20 extends IvParameters {
        public ChaCha20() {
        }
    }

    public static class DESEDE extends IvParameters {
        public DESEDE() {
        }
    }

    public IvParameters() {
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded() throws IOException {
        long r0 = 0;
        r0 = NativeCrypto.asn1_write_init();     // Catch: Throwable -> L6 IOException -> L8
        NativeCrypto.asn1_write_octetstring(r0, this.iv);     // Catch: Throwable -> L6 IOException -> L8
        byte[] r2 = NativeCrypto.asn1_write_finish(r0);     // Catch: Throwable -> L6 IOException -> L8
        NativeCrypto.asn1_write_free(r0);
        return r2;
    L6:
        th = move-exception;
        NativeCrypto.asn1_write_free(r0);
        throw th;
    L8:
        e = move-exception;
        NativeCrypto.asn1_write_cleanup(r0);     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded(String r4) throws IOException {
        if (r4 == null) goto L13;
        if (r4.equals("ASN.1") == true) goto L13;
        if (r4.equals("RAW") == false) goto L11;
        return (byte[]) this.iv.clone();
    L11:
        throw new IOException("Unsupported format: " + r4);
    L13:
        return engineGetEncoded();
    }

    @Override // java.security.AlgorithmParametersSpi
    protected <T extends AlgorithmParameterSpec> T engineGetParameterSpec(Class<T> r4) throws InvalidParameterSpecException {
        if (r4 != IvParameterSpec.class) goto L7;
        return new IvParameterSpec(this.iv);
    L7:
        throw new InvalidParameterSpecException("Incompatible AlgorithmParametersSpec class: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(AlgorithmParameterSpec r2) throws InvalidParameterSpecException {
        if ((r2 instanceof IvParameterSpec) == false) goto L7;
        this.iv = (byte[]) ((IvParameterSpec) r2).getIV().clone();
        return;
    L7:
        throw new InvalidParameterSpecException("Only IvParameterSpec is supported");
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r4) throws IOException {
        long r0 = NativeCrypto.asn1_read_init(r4);     // Catch: Throwable -> L12
        byte[] r5 = NativeCrypto.asn1_read_octetstring(r0);     // Catch: Throwable -> L10
        if (NativeCrypto.asn1_read_is_empty(r0) == false) goto L9;
        this.iv = r5;     // Catch: Throwable -> L10
        NativeCrypto.asn1_read_free(r0);
        return;
    L9:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L10
    L10:
        th = th;
    L14:
        NativeCrypto.asn1_read_free(r0);
        throw th;
    L12:
        th = th;
        r0 = 0;
        goto L14
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r3, String r4) throws IOException {
        if (r4 != null) goto L4;
    L11:
        engineInit(r3);
        return;
    L4:
        if (r4.equals("ASN.1") == true) goto L11;
        if (r4.equals("RAW") == false) goto L10;
        this.iv = (byte[]) r3.clone();
        return;
    L10:
        throw new IOException("Unsupported format: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected String engineToString() {
        return "Conscrypt IV AlgorithmParameters";
    }
}
