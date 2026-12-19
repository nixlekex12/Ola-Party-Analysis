package org.conscrypt;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactorySpi;
import javax.net.ssl.ManagerFactoryParameters;
import org.conscrypt.io.IoUtils;

/* JADX INFO: loaded from: classes12.dex */
public class KeyManagerFactoryImpl extends KeyManagerFactorySpi {
    private KeyStore keyStore;
    private char[] pwd;

    public KeyManagerFactoryImpl() {
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    protected KeyManager[] engineGetKeyManagers() {
        if (this.keyStore == null) goto L7;
        return new KeyManager[]{new KeyManagerImpl(this.keyStore, this.pwd)};
    L7:
        throw new IllegalStateException("KeyManagerFactory is not initialized");
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    protected void engineInit(KeyStore r3, char[] r4) throws KeyStoreException, NoSuchAlgorithmException, UnrecoverableKeyException {
        if (r3 == null) goto L7;
        this.keyStore = r3;
        if (r4 == null) goto L6;
        this.pwd = (char[]) r4.clone();
        return;
    L6:
        this.pwd = EmptyArray.CHAR;
        return;
    L7:
        this.keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        String r5 = System.getProperty("javax.net.ssl.keyStore");
        FileInputStream r6 = null;
        if (r5 != null) goto L10;
    L51:
        this.keyStore.load(null, null);     // Catch: CertificateException -> L44 IOException -> L47
        return;
    L47:
        e = move-exception;
        throw new KeyStoreException(e);
    L44:
        e = move-exception;
        throw new KeyStoreException(e);
    L10:
        if (r5.equalsIgnoreCase("NONE") == true) goto L51;
        if (r5.isEmpty() == true) goto L51;
        String r0 = System.getProperty("javax.net.ssl.keyStorePassword");
        if (r0 != null) goto L17;
        this.pwd = EmptyArray.CHAR;
    L50:
        FileInputStream r1 = new FileInputStream(new File(r5));     // Catch: Throwable -> L29 CertificateException -> L31 IOException -> L34 FileNotFoundException -> L37
    L54:
        this.keyStore.load(r1, this.pwd);     // Catch: Throwable -> L21 CertificateException -> L23 IOException -> L25 FileNotFoundException -> L27
        IoUtils.closeQuietly(r1);
        return;
    L27:
        e = e;
    L39:
        throw new KeyStoreException(e);     // Catch: Throwable -> L29
    L25:
        e = e;
    L36:
        throw new KeyStoreException(e);     // Catch: Throwable -> L29
    L23:
        e = e;
    L33:
        throw new KeyStoreException(e);     // Catch: Throwable -> L29
    L21:
        th = th;
        r6 = r1;
    L40:
        IoUtils.closeQuietly(r6);
        throw th;
    L29:
        th = th;
    L37:
        e = e;
    L34:
        e = e;
    L31:
        e = e;
        goto L33
    L17:
        this.pwd = r0.toCharArray();
        goto L50
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    protected void engineInit(ManagerFactoryParameters r2) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("ManagerFactoryParameters not supported");
    }
}
