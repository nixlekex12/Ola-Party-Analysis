package org.conscrypt;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLServerSocket;

/* JADX INFO: loaded from: classes12.dex */
final class ConscryptServerSocket extends SSLServerSocket {
    private boolean channelIdEnabled;
    private final SSLParametersImpl sslParameters;
    private boolean useEngineSocket;

    ConscryptServerSocket(int r1, int r2, InetAddress r3, SSLParametersImpl r4) throws IOException {
        super(r1, r2, r3);
        this.sslParameters = r4;
    }

    ConscryptServerSocket(int r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2);
        this.sslParameters = r3;
    }

    ConscryptServerSocket(int r1, SSLParametersImpl r2) throws IOException {
        super(r1);
        this.sslParameters = r2;
    }

    ConscryptServerSocket(SSLParametersImpl r1) throws IOException {
        this.sslParameters = r1;
    }

    @Override // java.net.ServerSocket
    public Socket accept() throws IOException {
        if (this.useEngineSocket == false) goto L5;
        AbstractConscryptSocket r0 = Platform.createEngineSocket(this.sslParameters);
    L6:
        r0.setChannelIdEnabled(this.channelIdEnabled);
        implAccept(r0);
        return r0;
    L5:
        r0 = Platform.createFileDescriptorSocket(this.sslParameters);
        goto L6
    }

    @Override // javax.net.ssl.SSLServerSocket
    public boolean getEnableSessionCreation() {
        return this.sslParameters.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public String[] getEnabledCipherSuites() {
        return this.sslParameters.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public String[] getEnabledProtocols() {
        return this.sslParameters.getEnabledProtocols();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public boolean getNeedClientAuth() {
        return this.sslParameters.getNeedClientAuth();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public String[] getSupportedCipherSuites() {
        return NativeCrypto.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public String[] getSupportedProtocols() {
        return NativeCrypto.getSupportedProtocols();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public boolean getUseClientMode() {
        return this.sslParameters.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLServerSocket
    public boolean getWantClientAuth() {
        return this.sslParameters.getWantClientAuth();
    }

    boolean isChannelIdEnabled() {
        return this.channelIdEnabled;
    }

    void setChannelIdEnabled(boolean r1) {
        this.channelIdEnabled = r1;
    }

    @Override // javax.net.ssl.SSLServerSocket
    public void setEnableSessionCreation(boolean r2) {
        this.sslParameters.setEnableSessionCreation(r2);
    }

    @Override // javax.net.ssl.SSLServerSocket
    public void setEnabledCipherSuites(String[] r2) {
        this.sslParameters.setEnabledCipherSuites(r2);
    }

    @Override // javax.net.ssl.SSLServerSocket
    public void setEnabledProtocols(String[] r2) {
        this.sslParameters.setEnabledProtocols(r2);
    }

    @Override // javax.net.ssl.SSLServerSocket
    public void setNeedClientAuth(boolean r2) {
        this.sslParameters.setNeedClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLServerSocket
    public void setUseClientMode(boolean r2) {
        this.sslParameters.setUseClientMode(r2);
    }

    ConscryptServerSocket setUseEngineSocket(boolean r1) {
        this.useEngineSocket = r1;
        return this;
    }

    @Override // javax.net.ssl.SSLServerSocket
    public void setWantClientAuth(boolean r2) {
        this.sslParameters.setWantClientAuth(r2);
    }
}
