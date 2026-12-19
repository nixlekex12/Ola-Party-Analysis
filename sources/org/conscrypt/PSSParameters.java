package org.conscrypt;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
public class PSSParameters extends AlgorithmParametersSpi {
    private PSSParameterSpec spec;

    public PSSParameters() {
        this.spec = PSSParameterSpec.DEFAULT;
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded() throws IOException {
        long r0 = 0;
        long r2 = NativeCrypto.asn1_write_init();     // Catch: Throwable -> L23 IOException -> L25
        long r4 = NativeCrypto.asn1_write_sequence(r2);     // Catch: Throwable -> L19 IOException -> L21
        OAEPParameters.writeHashAndMgfHash(r4, this.spec.getDigestAlgorithm(), (MGF1ParameterSpec) this.spec.getMGFParameters());     // Catch: IOException -> L17 Throwable -> L29
        if (this.spec.getSaltLength() != 20) goto L33;
    L14:
        byte[] r1 = NativeCrypto.asn1_write_finish(r2);     // Catch: IOException -> L17 Throwable -> L29
        NativeCrypto.asn1_write_free(r4);
        NativeCrypto.asn1_write_free(r2);
        return r1;
    L33:
        r0 = NativeCrypto.asn1_write_tag(r4, 2);     // Catch: Throwable -> L11
        NativeCrypto.asn1_write_uint64(r0, this.spec.getSaltLength());     // Catch: Throwable -> L11
        NativeCrypto.asn1_write_flush(r4);     // Catch: IOException -> L17 Throwable -> L29
        NativeCrypto.asn1_write_free(r0);     // Catch: IOException -> L17 Throwable -> L29
    L11:
        th = move-exception;
        NativeCrypto.asn1_write_flush(r4);     // Catch: IOException -> L17 Throwable -> L29
        NativeCrypto.asn1_write_free(r0);     // Catch: IOException -> L17 Throwable -> L29
        throw th;     // Catch: IOException -> L17 Throwable -> L29
    L17:
        IOException e = e;
    L27:
        NativeCrypto.asn1_write_cleanup(r2);     // Catch: Throwable -> L29
        throw e;     // Catch: Throwable -> L29
    L21:
        e = move-exception;
        e = e;
    L19:
        th = move-exception;
        Throwable th = th;
        long r5 = 0;
    L30:
        NativeCrypto.asn1_write_free(r5);
        NativeCrypto.asn1_write_free(r2);
        throw th;
    L29:
        th = th;
    L25:
        e = move-exception;
        e = e;
        r2 = 0;
    L23:
        th = move-exception;
        r5 = 0;
        th = th;
        r2 = 0;
        goto L30
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded(String r4) throws IOException {
        if (r4 == null) goto L11;
        if (r4.equals("ASN.1") == true) goto L11;
        if (r4.equals("X.509") == true) goto L11;
        throw new IOException("Unsupported format: " + r4);
    L11:
        return engineGetEncoded();
    }

    @Override // java.security.AlgorithmParametersSpi
    protected <T extends AlgorithmParameterSpec> T engineGetParameterSpec(Class<T> r4) throws InvalidParameterSpecException {
        if (r4 == null) goto L8;
        if (r4 != PSSParameterSpec.class) goto L8;
        return this.spec;
    L8:
        throw new InvalidParameterSpecException("Unsupported class: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(AlgorithmParameterSpec r2) throws InvalidParameterSpecException {
        if ((r2 instanceof PSSParameterSpec) == false) goto L7;
        this.spec = (PSSParameterSpec) r2;
        return;
    L7:
        throw new InvalidParameterSpecException("Only PSSParameterSpec is supported");
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r14) throws IOException {
        long r0 = 0;
        long r2 = NativeCrypto.asn1_read_init(r14);     // Catch: Throwable -> L44
        long r4 = NativeCrypto.asn1_read_sequence(r2);     // Catch: Throwable -> L42
        String r7 = OAEPParameters.readHash(r4);     // Catch: Throwable -> L40
        String r6 = OAEPParameters.readMgfHash(r4);     // Catch: Throwable -> L40
        if (NativeCrypto.asn1_read_next_tag_is(r4, 2) == true) goto L57;
        int r10 = 20;
    L20:
        if (NativeCrypto.asn1_read_next_tag_is(r4, 3) == false) goto L32;
        r0 = NativeCrypto.asn1_read_tagged(r4);     // Catch: Throwable -> L28
        long r11 = (int) NativeCrypto.asn1_read_uint64(r0);
        NativeCrypto.asn1_read_free(r0);     // Catch: Throwable -> L40
        if (r11 == 1) goto L32;
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L40
    L28:
        th = move-exception;
        NativeCrypto.asn1_read_free(r0);     // Catch: Throwable -> L40
        throw th;     // Catch: Throwable -> L40
    L32:
        if (NativeCrypto.asn1_read_is_empty(r4) == false) goto L39;
        if (NativeCrypto.asn1_read_is_empty(r2) == false) goto L39;
        this.spec = new PSSParameterSpec(r7, "MGF1", new MGF1ParameterSpec(r6), r10, 1);     // Catch: Throwable -> L40
        NativeCrypto.asn1_read_free(r4);
        NativeCrypto.asn1_read_free(r2);
        return;
    L39:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L40
    L57:
        long r8 = NativeCrypto.asn1_read_tagged(r4);     // Catch: Throwable -> L14
        int r15 = (int) NativeCrypto.asn1_read_uint64(r8);
        NativeCrypto.asn1_read_free(r8);     // Catch: Throwable -> L40
        r10 = r15;
    L12:
        th = th;
        r0 = r8;
    L15:
        NativeCrypto.asn1_read_free(r0);     // Catch: Throwable -> L40
        throw th;     // Catch: Throwable -> L40
    L14:
        th = th;
    L40:
        th = th;
        r0 = r4;
    L46:
        NativeCrypto.asn1_read_free(r0);
        NativeCrypto.asn1_read_free(r2);
        throw th;
    L42:
        th = th;
    L44:
        th = th;
        r2 = 0;
        goto L46
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r3, String r4) throws IOException {
        if (r4 != null) goto L4;
    L10:
        engineInit(r3);
        return;
    L4:
        if (r4.equals("ASN.1") == true) goto L10;
        if (r4.equals("X.509") == true) goto L10;
        throw new IOException("Unsupported format: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected String engineToString() {
        return "Conscrypt PSS AlgorithmParameters";
    }
}
