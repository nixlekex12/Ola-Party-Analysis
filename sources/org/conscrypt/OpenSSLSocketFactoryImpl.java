package org.conscrypt;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLSocketFactoryImpl extends SSLSocketFactory {
    private static boolean useEngineSocketByDefault;
    private final IOException instantiationException;
    private final SSLParametersImpl sslParameters;
    private boolean useEngineSocket;

    static {
        useEngineSocketByDefault = SSLUtils.USE_ENGINE_SOCKET_BY_DEFAULT;
    }

    OpenSSLSocketFactoryImpl() {
        this.useEngineSocket = useEngineSocketByDefault;
        SSLParametersImpl r0 = null;
        IOException r2 = null;
        r0 = SSLParametersImpl.getDefault();     // Catch: KeyManagementException -> L5
    L7:
        this.sslParameters = r0;
        this.instantiationException = r2;
        return;
    L5:
        e = move-exception;
        r2 = new IOException("Delayed instantiation exception:", e);
        goto L7
    }

    OpenSSLSocketFactoryImpl(SSLParametersImpl r2) {
        this.useEngineSocket = useEngineSocketByDefault;
        this.sslParameters = r2;
    }

    private boolean hasFileDescriptor(Socket r1) {
        Platform.getFileDescriptor(r1);     // Catch: RuntimeException -> L5
        return true;
    L5:
        return false;
    }

    static void setUseEngineSocketByDefault(boolean r2) {
        useEngineSocketByDefault = r2;
        SocketFactory r0 = SSLSocketFactory.getDefault();
        if ((r0 instanceof OpenSSLSocketFactoryImpl) == false) goto L6;
        ((OpenSSLSocketFactoryImpl) r0).setUseEngineSocket(r2);
        return;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        IOException r0 = this.instantiationException;
        if (r0 == null) goto L5;
        throw r0;
    L5:
        if (this.useEngineSocket == false) goto L9;
        return Platform.createEngineSocket((SSLParametersImpl) this.sslParameters.clone());
    L9:
        return Platform.createFileDescriptorSocket((SSLParametersImpl) this.sslParameters.clone());
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3) throws IOException, UnknownHostException {
        if (this.useEngineSocket == false) goto L7;
        return Platform.createEngineSocket(r2, r3, (SSLParametersImpl) this.sslParameters.clone());
    L7:
        return Platform.createFileDescriptorSocket(r2, r3, (SSLParametersImpl) this.sslParameters.clone());
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String r2, int r3, InetAddress r4, int r5) throws IOException, UnknownHostException {
        if (this.useEngineSocket == false) goto L7;
        return Platform.createEngineSocket(r2, r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone());
    L7:
        return Platform.createFileDescriptorSocket(r2, r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone());
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r2, int r3) throws IOException {
        if (this.useEngineSocket == false) goto L7;
        return Platform.createEngineSocket(r2, r3, (SSLParametersImpl) this.sslParameters.clone());
    L7:
        return Platform.createFileDescriptorSocket(r2, r3, (SSLParametersImpl) this.sslParameters.clone());
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress r2, int r3, InetAddress r4, int r5) throws IOException {
        if (this.useEngineSocket == false) goto L7;
        return Platform.createEngineSocket(r2, r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone());
    L7:
        return Platform.createFileDescriptorSocket(r2, r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket r2, String r3, int r4, boolean r5) throws IOException {
        Preconditions.checkNotNull(r2, "socket");
        if (r2.isConnected() == false) goto L13;
        if (this.useEngineSocket == true) goto L11;
        if (hasFileDescriptor(r2) == false) goto L11;
        return Platform.createFileDescriptorSocket(r2, r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone());
    L11:
        return Platform.createEngineSocket(r2, r3, r4, r5, (SSLParametersImpl) this.sslParameters.clone());
    L13:
        throw new SocketException("Socket is not connected.");
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.sslParameters.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return NativeCrypto.getSupportedCipherSuites();
    }

    void setUseEngineSocket(boolean r1) {
        this.useEngineSocket = r1;
    }
}
