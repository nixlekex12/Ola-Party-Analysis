package org.conscrypt;

import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.SocketChannel;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
public class PreKitKatPlatformOpenSSLSocketImplAdapter extends org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl {
    private final AbstractConscryptSocket delegate;

    public PreKitKatPlatformOpenSSLSocketImplAdapter(AbstractConscryptSocket r2) throws IOException {
        super(null);
        this.delegate = r2;
    }

    public void addHandshakeCompletedListener(HandshakeCompletedListener r2) {
        this.delegate.addHandshakeCompletedListener(r2);
    }

    public void bind(SocketAddress r2) throws IOException {
        this.delegate.bind(r2);
    }

    public void clientCertificateRequested(byte[] r1, byte[][] r2) throws CertificateEncodingException, SSLException {
        throw new RuntimeException("Shouldn't be here!");
    }

    public void close() throws IOException {
        this.delegate.close();
    }

    public void connect(SocketAddress r2) throws IOException {
        this.delegate.connect(r2);
    }

    public void connect(SocketAddress r2, int r3) throws IOException {
        this.delegate.connect(r2, r3);
    }

    public byte[] getAlpnSelectedProtocol() {
        return this.delegate.getAlpnSelectedProtocol();
    }

    public SocketChannel getChannel() {
        return this.delegate.getChannel();
    }

    public byte[] getChannelId() throws SSLException {
        return this.delegate.getChannelId();
    }

    public boolean getEnableSessionCreation() {
        return this.delegate.getEnableSessionCreation();
    }

    public String[] getEnabledCipherSuites() {
        return this.delegate.getEnabledCipherSuites();
    }

    public String[] getEnabledProtocols() {
        return this.delegate.getEnabledProtocols();
    }

    public FileDescriptor getFileDescriptor$() {
        return this.delegate.getFileDescriptor$();
    }

    public InetAddress getInetAddress() {
        return this.delegate.getInetAddress();
    }

    public InputStream getInputStream() throws IOException {
        return this.delegate.getInputStream();
    }

    public boolean getKeepAlive() throws SocketException {
        return this.delegate.getKeepAlive();
    }

    public InetAddress getLocalAddress() {
        return this.delegate.getLocalAddress();
    }

    public int getLocalPort() {
        return this.delegate.getLocalPort();
    }

    public SocketAddress getLocalSocketAddress() {
        return this.delegate.getLocalSocketAddress();
    }

    public boolean getNeedClientAuth() {
        return this.delegate.getNeedClientAuth();
    }

    public byte[] getNpnSelectedProtocol() {
        return this.delegate.getNpnSelectedProtocol();
    }

    public boolean getOOBInline() throws SocketException {
        return this.delegate.getOOBInline();
    }

    public OutputStream getOutputStream() throws IOException {
        return this.delegate.getOutputStream();
    }

    public int getPort() {
        return this.delegate.getPort();
    }

    public int getReceiveBufferSize() throws SocketException {
        return this.delegate.getReceiveBufferSize();
    }

    public SocketAddress getRemoteSocketAddress() {
        return this.delegate.getRemoteSocketAddress();
    }

    public boolean getReuseAddress() throws SocketException {
        return this.delegate.getReuseAddress();
    }

    public SSLParameters getSSLParameters() {
        return this.delegate.getSSLParameters();
    }

    public int getSendBufferSize() throws SocketException {
        return this.delegate.getSendBufferSize();
    }

    public SSLSession getSession() {
        return this.delegate.getSession();
    }

    public int getSoLinger() throws SocketException {
        return this.delegate.getSoLinger();
    }

    public int getSoTimeout() throws SocketException {
        return this.delegate.getSoTimeout();
    }

    public int getSoWriteTimeout() throws SocketException {
        return this.delegate.getSoWriteTimeout();
    }

    public String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }

    public String[] getSupportedProtocols() {
        return this.delegate.getSupportedProtocols();
    }

    public boolean getTcpNoDelay() throws SocketException {
        return this.delegate.getTcpNoDelay();
    }

    public int getTrafficClass() throws SocketException {
        return this.delegate.getTrafficClass();
    }

    public boolean getUseClientMode() {
        return this.delegate.getUseClientMode();
    }

    public boolean getWantClientAuth() {
        return this.delegate.getWantClientAuth();
    }

    public void handshakeCompleted() {
        throw new RuntimeException("Shouldn't be here!");
    }

    public boolean isBound() {
        return this.delegate.isBound();
    }

    public boolean isClosed() {
        return this.delegate.isClosed();
    }

    public boolean isConnected() {
        return this.delegate.isConnected();
    }

    public boolean isInputShutdown() {
        return this.delegate.isInputShutdown();
    }

    public boolean isOutputShutdown() {
        return this.delegate.isOutputShutdown();
    }

    public void removeHandshakeCompletedListener(HandshakeCompletedListener r2) {
        this.delegate.removeHandshakeCompletedListener(r2);
    }

    public void sendUrgentData(int r2) throws IOException {
        this.delegate.sendUrgentData(r2);
    }

    public void setAlpnProtocols(byte[] r2) {
        this.delegate.setAlpnProtocols(r2);
    }

    public void setChannelIdEnabled(boolean r2) {
        this.delegate.setChannelIdEnabled(r2);
    }

    public void setChannelIdPrivateKey(PrivateKey r2) {
        this.delegate.setChannelIdPrivateKey(r2);
    }

    public void setEnableSessionCreation(boolean r2) {
        this.delegate.setEnableSessionCreation(r2);
    }

    public void setEnabledCipherSuites(String[] r2) {
        this.delegate.setEnabledCipherSuites(r2);
    }

    public void setEnabledProtocols(String[] r2) {
        this.delegate.setEnabledProtocols(r2);
    }

    public void setHandshakeTimeout(int r2) throws SocketException {
        this.delegate.setHandshakeTimeout(r2);
    }

    public void setHostname(String r2) {
        this.delegate.setHostname(r2);
    }

    public void setKeepAlive(boolean r2) throws SocketException {
        this.delegate.setKeepAlive(r2);
    }

    public void setNeedClientAuth(boolean r2) {
        this.delegate.setNeedClientAuth(r2);
    }

    public void setNpnProtocols(byte[] r2) {
        this.delegate.setNpnProtocols(r2);
    }

    public void setOOBInline(boolean r2) throws SocketException {
        this.delegate.setOOBInline(r2);
    }

    public void setPerformancePreferences(int r2, int r3, int r4) {
        this.delegate.setPerformancePreferences(r2, r3, r4);
    }

    public void setReceiveBufferSize(int r2) throws SocketException {
        this.delegate.setReceiveBufferSize(r2);
    }

    public void setReuseAddress(boolean r2) throws SocketException {
        this.delegate.setReuseAddress(r2);
    }

    public void setSSLParameters(SSLParameters r2) {
        this.delegate.setSSLParameters(r2);
    }

    public void setSendBufferSize(int r2) throws SocketException {
        this.delegate.setSendBufferSize(r2);
    }

    public void setSoLinger(boolean r2, int r3) throws SocketException {
        this.delegate.setSoLinger(r2, r3);
    }

    public void setSoTimeout(int r2) throws SocketException {
        this.delegate.setSoTimeout(r2);
    }

    public void setSoWriteTimeout(int r2) throws SocketException {
        this.delegate.setSoWriteTimeout(r2);
    }

    public void setTcpNoDelay(boolean r2) throws SocketException {
        this.delegate.setTcpNoDelay(r2);
    }

    public void setTrafficClass(int r2) throws SocketException {
        this.delegate.setTrafficClass(r2);
    }

    public void setUseClientMode(boolean r2) {
        this.delegate.setUseClientMode(r2);
    }

    public void setUseSessionTickets(boolean r2) {
        this.delegate.setUseSessionTickets(r2);
    }

    public void setWantClientAuth(boolean r2) {
        this.delegate.setWantClientAuth(r2);
    }

    public void shutdownInput() throws IOException {
        this.delegate.shutdownInput();
    }

    public void shutdownOutput() throws IOException {
        this.delegate.shutdownOutput();
    }

    public void startHandshake() throws IOException {
        this.delegate.startHandshake();
    }

    public String toString() {
        return this.delegate.toString();
    }

    public void verifyCertificateChain(byte[][] r1, String r2) throws CertificateException {
        throw new RuntimeException("Shouldn't be here!");
    }
}
