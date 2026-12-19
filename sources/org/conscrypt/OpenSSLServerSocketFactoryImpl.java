package org.conscrypt;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.security.KeyManagementException;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLServerSocketFactory;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLServerSocketFactoryImpl extends SSLServerSocketFactory {
    private static boolean useEngineSocketByDefault;
    private IOException instantiationException;
    private SSLParametersImpl sslParameters;
    private boolean useEngineSocket;

    static {
        useEngineSocketByDefault = SSLUtils.USE_ENGINE_SOCKET_BY_DEFAULT;
    }

    OpenSSLServerSocketFactoryImpl() {
        this.useEngineSocket = useEngineSocketByDefault;
        SSLParametersImpl r0 = SSLParametersImpl.getDefault();     // Catch: KeyManagementException -> L5
        this.sslParameters = r0;     // Catch: KeyManagementException -> L5
        r0.setUseClientMode(false);     // Catch: KeyManagementException -> L5
        return;
    L5:
        e = move-exception;
        IOException r1 = new IOException("Delayed instantiation exception:");
        this.instantiationException = r1;
        r1.initCause(e);
    }

    OpenSSLServerSocketFactoryImpl(SSLParametersImpl r2) {
        this.useEngineSocket = useEngineSocketByDefault;
        SSLParametersImpl r3 = (SSLParametersImpl) r2.clone();
        this.sslParameters = r3;
        r3.setUseClientMode(false);
    }

    static void setUseEngineSocketByDefault(boolean r2) {
        useEngineSocketByDefault = r2;
        ServerSocketFactory r0 = SSLServerSocketFactory.getDefault();
        if ((r0 instanceof OpenSSLServerSocketFactoryImpl) == false) goto L6;
        ((OpenSSLServerSocketFactoryImpl) r0).setUseEngineSocket(r2);
        return;
    }

    @Override // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket() throws IOException {
        return new ConscryptServerSocket((SSLParametersImpl) this.sslParameters.clone()).setUseEngineSocket(this.useEngineSocket);
    }

    @Override // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket(int r3) throws IOException {
        return new ConscryptServerSocket(r3, (SSLParametersImpl) this.sslParameters.clone()).setUseEngineSocket(this.useEngineSocket);
    }

    @Override // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket(int r3, int r4) throws IOException {
        return new ConscryptServerSocket(r3, r4, (SSLParametersImpl) this.sslParameters.clone()).setUseEngineSocket(this.useEngineSocket);
    }

    @Override // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket(int r3, int r4, InetAddress r5) throws IOException {
        return new ConscryptServerSocket(r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone()).setUseEngineSocket(this.useEngineSocket);
    }

    @Override // javax.net.ssl.SSLServerSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.sslParameters.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLServerSocketFactory
    public String[] getSupportedCipherSuites() {
        return NativeCrypto.getSupportedCipherSuites();
    }

    void setUseEngineSocket(boolean r1) {
        this.useEngineSocket = r1;
    }
}
