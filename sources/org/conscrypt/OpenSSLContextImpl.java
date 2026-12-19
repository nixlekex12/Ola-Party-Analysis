package org.conscrypt;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContextSpi;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLContextImpl extends SSLContextSpi {
    private static DefaultSSLContextImpl defaultSslContextImpl;
    private final ClientSessionContext clientSessionContext;
    private final String[] protocols;
    private final ServerSessionContext serverSessionContext;
    SSLParametersImpl sslParameters;

    public static final class TLSv1 extends OpenSSLContextImpl {
        public TLSv1() {
            super(NativeCrypto.TLSV1_PROTOCOLS);
        }
    }

    public static final class TLSv11 extends OpenSSLContextImpl {
        public TLSv11() {
            super(NativeCrypto.TLSV11_PROTOCOLS);
        }
    }

    public static final class TLSv12 extends OpenSSLContextImpl {
        public TLSv12() {
            super(NativeCrypto.TLSV12_PROTOCOLS);
        }
    }

    public static final class TLSv13 extends OpenSSLContextImpl {
        public TLSv13() {
            super(NativeCrypto.TLSV13_PROTOCOLS);
        }
    }

    OpenSSLContextImpl(String[] r1) {
        this.protocols = r1;
        this.clientSessionContext = new ClientSessionContext();
        this.serverSessionContext = new ServerSessionContext();
    }

    OpenSSLContextImpl(String[] r9, boolean r10) throws GeneralSecurityException, IOException {
        monitor-enter(DefaultSSLContextImpl.class);
        DefaultSSLContextImpl r0 = defaultSslContextImpl;     // Catch: Throwable -> L11
        if (r0 != null) goto L7;
        this.clientSessionContext = new ClientSessionContext();     // Catch: Throwable -> L11
        this.serverSessionContext = new ServerSessionContext();     // Catch: Throwable -> L11
        defaultSslContextImpl = (DefaultSSLContextImpl) this;     // Catch: Throwable -> L11
    L8:
        this.sslParameters = new SSLParametersImpl(defaultSslContextImpl.getKeyManagers(), defaultSslContextImpl.getTrustManagers(), null, this.clientSessionContext, this.serverSessionContext, r9);     // Catch: Throwable -> L11
        monitor-exit(DefaultSSLContextImpl.class);     // Catch: Throwable -> L11
        return;
    L7:
        this.clientSessionContext = (ClientSessionContext) r0.engineGetClientSessionContext();     // Catch: Throwable -> L11
        this.serverSessionContext = (ServerSessionContext) defaultSslContextImpl.engineGetServerSessionContext();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    static OpenSSLContextImpl getPreferred() {
        return new TLSv13();
    }

    @Override // javax.net.ssl.SSLContextSpi
    public SSLEngine engineCreateSSLEngine() {
        SSLParametersImpl r0 = this.sslParameters;
        if (r0 == null) goto L7;
        SSLParametersImpl r1 = (SSLParametersImpl) r0.clone();
        r1.setUseClientMode(false);
        return Platform.wrapEngine(new ConscryptEngine(r1));
    L7:
        throw new IllegalStateException("SSLContext is not initialized.");
    }

    @Override // javax.net.ssl.SSLContextSpi
    public SSLEngine engineCreateSSLEngine(String r3, int r4) {
        SSLParametersImpl r0 = this.sslParameters;
        if (r0 == null) goto L7;
        SSLParametersImpl r1 = (SSLParametersImpl) r0.clone();
        r1.setUseClientMode(false);
        return Platform.wrapEngine(new ConscryptEngine(r3, r4, r1));
    L7:
        throw new IllegalStateException("SSLContext is not initialized.");
    }

    @Override // javax.net.ssl.SSLContextSpi
    public SSLSessionContext engineGetClientSessionContext() {
        return this.clientSessionContext;
    }

    @Override // javax.net.ssl.SSLContextSpi
    public SSLSessionContext engineGetServerSessionContext() {
        return this.serverSessionContext;
    }

    @Override // javax.net.ssl.SSLContextSpi
    public SSLServerSocketFactory engineGetServerSocketFactory() {
        if (this.sslParameters == null) goto L7;
        return new OpenSSLServerSocketFactoryImpl(this.sslParameters);
    L7:
        throw new IllegalStateException("SSLContext is not initialized.");
    }

    @Override // javax.net.ssl.SSLContextSpi
    public SSLSocketFactory engineGetSocketFactory() {
        if (this.sslParameters == null) goto L7;
        return Platform.wrapSocketFactoryIfNeeded(new OpenSSLSocketFactoryImpl(this.sslParameters));
    L7:
        throw new IllegalStateException("SSLContext is not initialized.");
    }

    @Override // javax.net.ssl.SSLContextSpi
    public void engineInit(KeyManager[] r9, TrustManager[] r10, SecureRandom r11) throws KeyManagementException {
        this.sslParameters = new SSLParametersImpl(r9, r10, r11, this.clientSessionContext, this.serverSessionContext, this.protocols);
    }
}
