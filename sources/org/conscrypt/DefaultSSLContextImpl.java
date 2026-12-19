package org.conscrypt;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultSSLContextImpl extends OpenSSLContextImpl {
    private static KeyManager[] KEY_MANAGERS;
    private static TrustManager[] TRUST_MANAGERS;

    /* JADX INFO: renamed from: org.conscrypt.DefaultSSLContextImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class TLSv12 extends DefaultSSLContextImpl {
        public TLSv12() throws GeneralSecurityException, IOException {
            super(NativeCrypto.TLSV12_PROTOCOLS, null);
        }
    }

    public static final class TLSv13 extends DefaultSSLContextImpl {
        public TLSv13() throws GeneralSecurityException, IOException {
            super(NativeCrypto.TLSV13_PROTOCOLS, null);
        }
    }

    private DefaultSSLContextImpl(String[] r2) throws GeneralSecurityException, IOException {
        super(r2, true);
    }

    /* synthetic */ DefaultSSLContextImpl(String[] r1, AnonymousClass1 r2) throws GeneralSecurityException, IOException {
        this(r1);
    }

    @Override // org.conscrypt.OpenSSLContextImpl, javax.net.ssl.SSLContextSpi
    public void engineInit(KeyManager[] r1, TrustManager[] r2, SecureRandom r3) throws KeyManagementException {
        throw new KeyManagementException("Do not init() the default SSLContext ");
    }

    KeyManager[] getKeyManagers() throws GeneralSecurityException, IOException {
        KeyManager[] r0 = KEY_MANAGERS;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = System.getProperty("javax.net.ssl.keyStore");
        BufferedInputStream r2 = null;
        if (r1 != null) goto L8;
        return null;
    L8:
        String r3 = System.getProperty("javax.net.ssl.keyStorePassword");
        if (r3 != null) goto L11;
        char[] r4 = null;
    L12:
        KeyStore r5 = KeyStore.getInstance(KeyStore.getDefaultType());
        BufferedInputStream r6 = new BufferedInputStream(new FileInputStream(r1));     // Catch: Throwable -> L19
        r5.load(r6, r4);     // Catch: Throwable -> L17
        r6.close();
        KeyManagerFactory r7 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        r7.init(r5, r4);
        KeyManager[] r8 = r7.getKeyManagers();
        KEY_MANAGERS = r8;
        return r8;
    L17:
        th = th;
        r2 = r6;
    L20:
        if (r2 == null) goto L22;
        r2.close();
    L22:
        throw th;
    L19:
        th = th;
        goto L20
    L11:
        r4 = r3.toCharArray();
        goto L12
    }

    TrustManager[] getTrustManagers() throws GeneralSecurityException, IOException {
        TrustManager[] r0 = TRUST_MANAGERS;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = System.getProperty("javax.net.ssl.trustStore");
        BufferedInputStream r2 = null;
        if (r1 != null) goto L8;
        return null;
    L8:
        String r3 = System.getProperty("javax.net.ssl.trustStorePassword");
        if (r3 != null) goto L11;
        char[] r4 = null;
    L12:
        KeyStore r5 = KeyStore.getInstance(KeyStore.getDefaultType());
        BufferedInputStream r6 = new BufferedInputStream(new FileInputStream(r1));     // Catch: Throwable -> L19
        r5.load(r6, r4);     // Catch: Throwable -> L17
        r6.close();
        TrustManagerFactory r7 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r7.init(r5);
        TrustManager[] r8 = r7.getTrustManagers();
        TRUST_MANAGERS = r8;
        return r8;
    L17:
        th = th;
        r2 = r6;
    L20:
        if (r2 == null) goto L22;
        r2.close();
    L22:
        throw th;
    L19:
        th = th;
        goto L20
    L11:
        r4 = r3.toCharArray();
        goto L12
    }
}
