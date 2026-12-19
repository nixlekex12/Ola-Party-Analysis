package org.conscrypt;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLECKeyPairGenerator extends KeyPairGenerator {
    private static final Map<Integer, String> SIZE_TO_CURVE_NAME = null;
    private OpenSSLECGroupContext group;

    static {
        HashMap r0 = new HashMap();
        SIZE_TO_CURVE_NAME = r0;
        r0.put(224, "secp224r1");
        r0.put(256, "prime256v1");
        r0.put(384, "secp384r1");
        r0.put(521, "secp521r1");
    }

    public OpenSSLECKeyPairGenerator() {
        super("EC");
    }

    public static void assertCurvesAreValid() {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = SIZE_TO_CURVE_NAME.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        if (OpenSSLECGroupContext.getCurveByName(r2) != null) goto L4;
        r0.add(r2);
        goto L4
    L9:
        if (r0.size() > 0) goto L12;
        return;
    L12:
        throw new AssertionError("Invalid curve names: " + Arrays.toString(r0.toArray()));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        if (this.group != null) goto L9;
        String r0 = SIZE_TO_CURVE_NAME.get(256);
        OpenSSLECGroupContext r1 = OpenSSLECGroupContext.getCurveByName(r0);
        this.group = r1;
        if (r1 != null) goto L9;
        throw new RuntimeException("Curve not recognized: " + r0);
    L9:
        OpenSSLKey r2 = new OpenSSLKey(NativeCrypto.EC_KEY_generate_key(this.group.getNativeRef()));
        return new KeyPair(new OpenSSLECPublicKey(this.group, r2), new OpenSSLECPrivateKey(this.group, r2));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int r3, SecureRandom r4) {
        String r5 = SIZE_TO_CURVE_NAME.get(Integer.valueOf(r3));
        if (r5 == null) goto L11;
        OpenSSLECGroupContext r6 = OpenSSLECGroupContext.getCurveByName(r5);
        if (r6 == null) goto L9;
        this.group = r6;
        return;
    L9:
        throw new InvalidParameterException("unknown curve " + r5);
    L11:
        throw new InvalidParameterException("unknown key size " + r3);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec r3, SecureRandom r4) throws InvalidAlgorithmParameterException {
        if ((r3 instanceof ECParameterSpec) == false) goto L6;
        this.group = OpenSSLECGroupContext.getInstance((ECParameterSpec) r3);
        return;
    L6:
        if ((r3 instanceof ECGenParameterSpec) == false) goto L14;
        String r5 = ((ECGenParameterSpec) r3).getName();
        OpenSSLECGroupContext r6 = OpenSSLECGroupContext.getCurveByName(r5);
        if (r6 == null) goto L12;
        this.group = r6;
        return;
    L12:
        throw new InvalidAlgorithmParameterException("unknown curve name: " + r5);
    L14:
        throw new InvalidAlgorithmParameterException("parameter must be ECParameterSpec or ECGenParameterSpec");
    }
}
