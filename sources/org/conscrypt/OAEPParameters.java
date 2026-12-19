package org.conscrypt;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* JADX INFO: loaded from: classes12.dex */
public class OAEPParameters extends AlgorithmParametersSpi {
    private static final Map<String, String> NAME_TO_OID = null;
    private static final Map<String, String> OID_TO_NAME = null;
    private OAEPParameterSpec spec;

    static {
        HashMap r0 = new HashMap();
        OID_TO_NAME = r0;
        NAME_TO_OID = new HashMap();
        r0.put("1.3.14.3.2.26", "SHA-1");
        r0.put("2.16.840.1.101.3.4.2.4", "SHA-224");
        r0.put("2.16.840.1.101.3.4.2.1", "SHA-256");
        r0.put("2.16.840.1.101.3.4.2.2", "SHA-384");
        r0.put("2.16.840.1.101.3.4.2.3", "SHA-512");
        Iterator r1 = r0.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Map.Entry r2 = (Map.Entry) r1.next();
        Map<String, String> r3 = NAME_TO_OID;
        Object r4 = r2.getValue();
        r3.put((String) r4, (String) r2.getKey());
        goto L4
    }

    public OAEPParameters() {
        this.spec = OAEPParameterSpec.DEFAULT;
    }

    private static String getHashName(long r3) throws IOException {
        long r4 = NativeCrypto.asn1_read_sequence(r3);     // Catch: Throwable -> L17
        String r0 = NativeCrypto.asn1_read_oid(r4);     // Catch: Throwable -> L15
        if (NativeCrypto.asn1_read_is_empty(r4) == true) goto L7;
        NativeCrypto.asn1_read_null(r4);     // Catch: Throwable -> L15
    L7:
        if (NativeCrypto.asn1_read_is_empty(r4) == false) goto L14;
        Map<String, String> r1 = OID_TO_NAME;     // Catch: Throwable -> L15
        if (r1.containsKey(r0) == false) goto L14;
        String r2 = r1.get(r0);     // Catch: Throwable -> L15
        NativeCrypto.asn1_read_free(r4);
        return r2;
    L14:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L15
    L15:
        th = th;
    L19:
        NativeCrypto.asn1_read_free(r4);
        throw th;
    L17:
        th = th;
        r4 = 0;
        goto L19
    }

    static String readHash(long r2) throws IOException {
        if (NativeCrypto.asn1_read_next_tag_is(r2, 0) == false) goto L11;
        long r0 = 0;
        r0 = NativeCrypto.asn1_read_tagged(r2);     // Catch: Throwable -> L8
        String r3 = getHashName(r0);     // Catch: Throwable -> L8
        NativeCrypto.asn1_read_free(r0);
        return r3;
    L8:
        th = move-exception;
        NativeCrypto.asn1_read_free(r0);
        throw th;
    L11:
        return "SHA-1";
    }

    static String readMgfHash(long r5) throws IOException {
        if (NativeCrypto.asn1_read_next_tag_is(r5, 1) == true) goto L26;
        return "SHA-1";
    L26:
        long r6 = NativeCrypto.asn1_read_tagged(r5);     // Catch: Throwable -> L19
        long r0 = NativeCrypto.asn1_read_sequence(r6);     // Catch: Throwable -> L17
        if (NativeCrypto.asn1_read_oid(r0).equals("1.2.840.113549.1.1.8") == false) goto L16;
        String r2 = getHashName(r0);     // Catch: Throwable -> L17
        if (NativeCrypto.asn1_read_is_empty(r0) == false) goto L14;
        NativeCrypto.asn1_read_free(r0);
        NativeCrypto.asn1_read_free(r6);
        return r2;
    L14:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L17
    L16:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L17
    L17:
        th = th;
    L21:
        NativeCrypto.asn1_read_free(0);
        NativeCrypto.asn1_read_free(r6);
        throw th;
    L19:
        th = th;
        r6 = 0;
        goto L21
    }

    private static long writeAlgorithmIdentifier(long r0, String r2) throws IOException {
        long r1 = NativeCrypto.asn1_write_sequence(r0);     // Catch: IOException -> L7
        NativeCrypto.asn1_write_oid(r1, r2);     // Catch: IOException -> L5
        return r1;
    L5:
        e = e;
    L9:
        NativeCrypto.asn1_write_free(r1);
        throw e;
    L7:
        e = e;
        r1 = 0;
        goto L9
    }

    static void writeHashAndMgfHash(long r8, String r10, MGF1ParameterSpec r11) throws IOException {
        long r2 = 0;
        if (r10.equals("SHA-1") == true) goto L18;
        long r4 = NativeCrypto.asn1_write_tag(r8, 0);     // Catch: Throwable -> L13
        long r6 = writeAlgorithmIdentifier(r4, NAME_TO_OID.get(r10));     // Catch: Throwable -> L11
        NativeCrypto.asn1_write_null(r6);     // Catch: Throwable -> L9
        NativeCrypto.asn1_write_flush(r8);
        NativeCrypto.asn1_write_free(r6);
        NativeCrypto.asn1_write_free(r4);
    L9:
        th = th;
        r2 = r6;
    L15:
        NativeCrypto.asn1_write_flush(r8);
        NativeCrypto.asn1_write_free(r2);
        NativeCrypto.asn1_write_free(r4);
        throw th;
    L11:
        th = th;
    L13:
        th = th;
        r4 = 0;
    L18:
        if (r11.getDigestAlgorithm().equals("SHA-1") == false) goto L35;
        return;
    L35:
        long r0 = NativeCrypto.asn1_write_tag(r8, 1);     // Catch: Throwable -> L28
        long r5 = writeAlgorithmIdentifier(r0, "1.2.840.113549.1.1.8");     // Catch: Throwable -> L26
        r2 = writeAlgorithmIdentifier(r5, NAME_TO_OID.get(r11.getDigestAlgorithm()));     // Catch: Throwable -> L24
        NativeCrypto.asn1_write_null(r2);     // Catch: Throwable -> L24
        NativeCrypto.asn1_write_flush(r8);
        NativeCrypto.asn1_write_free(r2);
        NativeCrypto.asn1_write_free(r5);
        NativeCrypto.asn1_write_free(r0);
        return;
    L24:
        th = th;
    L30:
        NativeCrypto.asn1_write_flush(r8);
        NativeCrypto.asn1_write_free(r2);
        NativeCrypto.asn1_write_free(r5);
        NativeCrypto.asn1_write_free(r0);
        throw th;
    L26:
        th = th;
        r5 = 0;
    L28:
        th = th;
        r0 = 0;
        r5 = 0;
        goto L30
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded() throws IOException {
        long r0 = 0;
        long r2 = NativeCrypto.asn1_write_init();     // Catch: Throwable -> L26 IOException -> L28
        long r4 = NativeCrypto.asn1_write_sequence(r2);     // Catch: Throwable -> L22 IOException -> L24
        writeHashAndMgfHash(r4, this.spec.getDigestAlgorithm(), (MGF1ParameterSpec) this.spec.getMGFParameters());     // Catch: IOException -> L20 Throwable -> L32
        PSource.PSpecified r6 = (PSource.PSpecified) this.spec.getPSource();     // Catch: IOException -> L20 Throwable -> L32
        if (r6.getValue().length != 0) goto L37;
    L17:
        byte[] r1 = NativeCrypto.asn1_write_finish(r2);     // Catch: IOException -> L20 Throwable -> L32
        NativeCrypto.asn1_write_free(r4);
        NativeCrypto.asn1_write_free(r2);
        return r1;
    L37:
        long r7 = NativeCrypto.asn1_write_tag(r4, 2);     // Catch: Throwable -> L13
        r0 = writeAlgorithmIdentifier(r7, "1.2.840.113549.1.1.9");     // Catch: Throwable -> L11
        NativeCrypto.asn1_write_octetstring(r0, r6.getValue());     // Catch: Throwable -> L11
        NativeCrypto.asn1_write_flush(r4);     // Catch: IOException -> L20 Throwable -> L32
        NativeCrypto.asn1_write_free(r0);     // Catch: IOException -> L20 Throwable -> L32
        NativeCrypto.asn1_write_free(r7);     // Catch: IOException -> L20 Throwable -> L32
    L11:
        th = th;
    L15:
        NativeCrypto.asn1_write_flush(r4);     // Catch: IOException -> L20 Throwable -> L32
        NativeCrypto.asn1_write_free(r0);     // Catch: IOException -> L20 Throwable -> L32
        NativeCrypto.asn1_write_free(r7);     // Catch: IOException -> L20 Throwable -> L32
        throw th;     // Catch: IOException -> L20 Throwable -> L32
    L13:
        th = th;
        r7 = 0;
    L20:
        IOException e = e;
    L30:
        NativeCrypto.asn1_write_cleanup(r2);     // Catch: Throwable -> L32
        throw e;     // Catch: Throwable -> L32
    L24:
        e = move-exception;
        e = e;
    L22:
        th = move-exception;
        Throwable th = th;
        long r5 = 0;
    L33:
        NativeCrypto.asn1_write_free(r5);
        NativeCrypto.asn1_write_free(r2);
        throw th;
    L32:
        th = th;
    L28:
        e = move-exception;
        e = e;
        r2 = 0;
    L26:
        th = move-exception;
        r5 = 0;
        th = th;
        r2 = 0;
        goto L33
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
        if (r4 != OAEPParameterSpec.class) goto L8;
        return this.spec;
    L8:
        throw new InvalidParameterSpecException("Unsupported class: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(AlgorithmParameterSpec r2) throws InvalidParameterSpecException {
        if ((r2 instanceof OAEPParameterSpec) == false) goto L7;
        this.spec = (OAEPParameterSpec) r2;
        return;
    L7:
        throw new InvalidParameterSpecException("Only OAEPParameterSpec is supported");
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r13) throws IOException {
        long r0 = 0;
        long r2 = NativeCrypto.asn1_read_init(r13);     // Catch: Throwable -> L38
        long r4 = NativeCrypto.asn1_read_sequence(r2);     // Catch: Throwable -> L36
        PSource.PSpecified r14 = PSource.PSpecified.DEFAULT;     // Catch: Throwable -> L34
        String r6 = readHash(r4);     // Catch: Throwable -> L34
        String r7 = readMgfHash(r4);     // Catch: Throwable -> L34
        if (NativeCrypto.asn1_read_next_tag_is(r4, 2) == false) goto L26;
        long r10 = NativeCrypto.asn1_read_tagged(r4);     // Catch: Throwable -> L21
        long r1 = NativeCrypto.asn1_read_sequence(r10);     // Catch: Throwable -> L19
        if (NativeCrypto.asn1_read_oid(r1).equals("1.2.840.113549.1.1.9") == false) goto L18;
        r14 = new PSource.PSpecified(NativeCrypto.asn1_read_octetstring(r1));     // Catch: Throwable -> L19
        if (NativeCrypto.asn1_read_is_empty(r1) == false) goto L16;
        NativeCrypto.asn1_read_free(r1);     // Catch: Throwable -> L34
        NativeCrypto.asn1_read_free(r10);     // Catch: Throwable -> L34
        goto L26
    L16:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L19
    L18:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L19
    L19:
        th = th;
    L23:
        NativeCrypto.asn1_read_free(0);     // Catch: Throwable -> L34
        NativeCrypto.asn1_read_free(r10);     // Catch: Throwable -> L34
        throw th;     // Catch: Throwable -> L34
    L21:
        th = th;
        r10 = 0;
    L26:
        if (NativeCrypto.asn1_read_is_empty(r4) == false) goto L33;
        if (NativeCrypto.asn1_read_is_empty(r2) == false) goto L33;
        this.spec = new OAEPParameterSpec(r6, "MGF1", new MGF1ParameterSpec(r7), r14);     // Catch: Throwable -> L34
        NativeCrypto.asn1_read_free(r4);
        NativeCrypto.asn1_read_free(r2);
        return;
    L33:
        throw new IOException("Error reading ASN.1 encoding");     // Catch: Throwable -> L34
    L34:
        th = th;
        r0 = r4;
    L40:
        NativeCrypto.asn1_read_free(r0);
        NativeCrypto.asn1_read_free(r2);
        throw th;
    L36:
        th = th;
    L38:
        th = th;
        r2 = 0;
        goto L40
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
        return "Conscrypt OAEP AlgorithmParameters";
    }
}
