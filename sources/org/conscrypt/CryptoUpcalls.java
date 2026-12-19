package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes12.dex */
final class CryptoUpcalls {
    private static final Logger logger = null;

    static {
        logger = Logger.getLogger(CryptoUpcalls.class.getName());
    }

    private CryptoUpcalls() {
    }

    static byte[] ecSignDigestWithPrivateKey(PrivateKey r2, byte[] r3) {
        if ("EC".equals(r2.getAlgorithm()) == false) goto L7;
        return signDigestWithPrivateKey(r2, r3, "NONEwithECDSA");
    L7:
        throw new RuntimeException("Unexpected key type: " + r2.toString());
    }

    private static ArrayList<Provider> getExternalProviders(String r6) {
        ArrayList<Provider> r0 = new ArrayList(1);
        Provider[] r1 = Security.getProviders(r6);
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L9;
        Provider r4 = r1[r3];
        if (Conscrypt.isConscrypt(r4) == true) goto L7;
        r0.add(r4);
    L7:
        r3 = r3 + 1;
        goto L3
    L9:
        if (r0.isEmpty() == false) goto L11;
        logger.warning("Could not find external provider for algorithm: " + r6);
    L11:
        return r0;
    }

    static byte[] rsaDecryptWithPrivateKey(PrivateKey r1, int r2, byte[] r3) {
        return rsaOpWithPrivateKey(r1, r2, 2, r3);
    }

    private static byte[] rsaOpWithPrivateKey(PrivateKey r5, int r6, int r7, byte[] r8) {
        String r1 = r5.getAlgorithm();
        if ("RSA".equals(r1) == true) goto L7;
        logger.warning("Unexpected key type: " + r1);
        return null;
    L7:
        if (r6 != 1) goto L9;
        String r9 = "PKCS1Padding";
    L17:
        String r10 = "RSA/ECB/" + r9;
        Cipher r2 = Cipher.getInstance(r10);     // Catch: InvalidKeyException -> L21 NoSuchPaddingException -> L40 NoSuchAlgorithmException -> L42
        r2.init(r7, r5);     // Catch: InvalidKeyException -> L21 NoSuchPaddingException -> L40 NoSuchAlgorithmException -> L42
        if (Conscrypt.isConscrypt(r2.getProvider()) == true) goto L23;
    L24:
        if (r2 != null) goto L44;
        Iterator<Provider> r0 = getExternalProviders("Cipher." + r10).iterator();
    L27:
        if (r0.hasNext() == false) goto L32;
        r2 = Cipher.getInstance(r10, r0.next());     // Catch: Throwable -> L31
        r2.init(r7, r5);     // Catch: Throwable -> L31
    L31:
        r2 = null;
    L32:
        if (r2 != null) goto L44;
        logger.warning("Could not find provider for algorithm: " + r10);
        return null;
    L44:
        return r2.doFinal(r8);
    L37:
        e = move-exception;
        logger.log(Level.WARNING, "Exception while decrypting message with " + r5.getAlgorithm() + " private key using " + r10 + ":", e);
        return null;
    L23:
        r2 = null;
        goto L24
    L21:
        e = move-exception;
        logger.log(Level.WARNING, "Preferred provider doesn't support key:", e);
    L42:
        logger.warning("Unsupported cipher algorithm: " + r10);
        return null;
    L40:
        logger.warning("Unsupported cipher algorithm: " + r10);
        return null;
    L9:
        if (r6 != 3) goto L11;
        r9 = "NoPadding";
        goto L17
    L11:
        if (r6 == 4) goto L14;
        logger.warning("Unsupported OpenSSL/BoringSSL padding: " + r6);
        return null;
    L14:
        r9 = "OAEPPadding";
        goto L17
    }

    static byte[] rsaSignDigestWithPrivateKey(PrivateKey r1, int r2, byte[] r3) {
        return rsaOpWithPrivateKey(r1, r2, 1, r3);
    }

    private static byte[] signDigestWithPrivateKey(PrivateKey r5, byte[] r6, String r7) {
        Signature r1 = Signature.getInstance(r7);     // Catch: InvalidKeyException -> L6 NoSuchAlgorithmException -> L31
        r1.initSign(r5);     // Catch: InvalidKeyException -> L6 NoSuchAlgorithmException -> L31
        if (Conscrypt.isConscrypt(r1.getProvider()) == true) goto L8;
    L9:
        if (r1 != null) goto L33;
        Iterator<Provider> r2 = getExternalProviders("Signature." + r7).iterator();
        RuntimeException r3 = null;
    L12:
        if (r2.hasNext() == false) goto L21;
        r1 = Signature.getInstance(r7, r2.next());     // Catch: RuntimeException -> L16 Throwable -> L19
        r1.initSign(r5);     // Catch: RuntimeException -> L16 Throwable -> L19
    L16:
        e = move-exception;
        if (r3 != null) goto L20;
        r3 = e;
    L20:
        r1 = null;
    L21:
        if (r1 != null) goto L33;
        if (r3 != null) goto L25;
        logger.warning("Could not find provider for algorithm: " + r7);
        return null;
    L25:
        throw r3;
    L33:
        r1.update(r6);     // Catch: Exception -> L28
        return r1.sign();
    L28:
        e = move-exception;
        logger.log(Level.WARNING, "Exception while signing message with " + r5.getAlgorithm() + " private key:", e);
        return null;
    L8:
        r1 = null;
        goto L9
    L6:
        e = move-exception;
        logger.warning("Preferred provider doesn't support key:");
        e.printStackTrace();
    L31:
        logger.warning("Unsupported signature algorithm: " + r7);
        return null;
    }
}
