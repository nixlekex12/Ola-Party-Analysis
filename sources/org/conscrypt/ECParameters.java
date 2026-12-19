package org.conscrypt;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;

/* JADX INFO: loaded from: classes12.dex */
public class ECParameters extends AlgorithmParametersSpi {
    private OpenSSLECGroupContext curve;

    public ECParameters() {
    }

    @Override // java.security.AlgorithmParametersSpi
    protected byte[] engineGetEncoded() throws IOException {
        return NativeCrypto.EC_KEY_marshal_curve_name(this.curve.getNativeRef());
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
        if (r4 != ECParameterSpec.class) goto L7;
        return this.curve.getECParameterSpec();
    L7:
        if (r4 != ECGenParameterSpec.class) goto L11;
        return new ECGenParameterSpec(this.curve.getCurveName());
    L11:
        throw new InvalidParameterSpecException("Unsupported class: " + r4);
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(AlgorithmParameterSpec r4) throws InvalidParameterSpecException {
        if ((r4 instanceof ECGenParameterSpec) == false) goto L10;
        String r5 = ((ECGenParameterSpec) r4).getName();
        OpenSSLECGroupContext r0 = OpenSSLECGroupContext.getCurveByName(r5);
        if (r0 == null) goto L8;
        this.curve = r0;
        return;
    L8:
        throw new InvalidParameterSpecException("Unknown EC curve name: " + r5);
    L10:
        if ((r4 instanceof ECParameterSpec) == false) goto L22;
        ECParameterSpec r6 = (ECParameterSpec) r4;
        OpenSSLECGroupContext r1 = OpenSSLECGroupContext.getInstance(r6);     // Catch: InvalidAlgorithmParameterException -> L18
        if (r1 == null) goto L17;
        this.curve = r1;     // Catch: InvalidAlgorithmParameterException -> L18
        return;
    L17:
        throw new InvalidParameterSpecException("Unknown EC curve: " + r6);     // Catch: InvalidAlgorithmParameterException -> L18
    L18:
        e = move-exception;
        throw new InvalidParameterSpecException(e.getMessage());
    L22:
        throw new InvalidParameterSpecException("Only ECParameterSpec and ECGenParameterSpec are supported");
    }

    @Override // java.security.AlgorithmParametersSpi
    protected void engineInit(byte[] r5) throws IOException {
        long r0 = NativeCrypto.EC_KEY_parse_curve_name(r5);
        if (r0 == 0) goto L7;
        this.curve = new OpenSSLECGroupContext(new NativeRef.EC_GROUP(r0));
        return;
    L7:
        throw new IOException("Error reading ASN.1 encoding");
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
        return "Conscrypt EC AlgorithmParameters";
    }
}
