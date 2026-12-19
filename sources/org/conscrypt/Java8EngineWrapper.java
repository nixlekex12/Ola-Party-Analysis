package org.conscrypt;

import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
final class Java8EngineWrapper extends AbstractConscryptEngine {
    private final ConscryptEngine delegate;
    private BiFunction<SSLEngine, List<String>, String> selector;

    Java8EngineWrapper(ConscryptEngine r2) {
        this.delegate = (ConscryptEngine) Preconditions.checkNotNull(r2, "delegate");
    }

    static SSLEngine getDelegate(SSLEngine r1) {
        if ((r1 instanceof Java8EngineWrapper) == true) goto L5;
        return r1;
    L5:
        return ((Java8EngineWrapper) r1).delegate;
    }

    private static ApplicationProtocolSelector toApplicationProtocolSelector(final BiFunction<SSLEngine, List<String>, String> r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        return new AnonymousClass1(r1);
    }

    @Override // javax.net.ssl.SSLEngine
    public void beginHandshake() throws SSLException {
        this.delegate.beginHandshake();
    }

    @Override // javax.net.ssl.SSLEngine
    public void closeInbound() throws SSLException {
        this.delegate.closeInbound();
    }

    @Override // javax.net.ssl.SSLEngine
    public void closeOutbound() {
        this.delegate.closeOutbound();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    byte[] exportKeyingMaterial(String r2, byte[] r3, int r4) throws SSLException {
        return this.delegate.exportKeyingMaterial(r2, r3, r4);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public String getApplicationProtocol() {
        return this.delegate.getApplicationProtocol();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    String[] getApplicationProtocols() {
        return this.delegate.getApplicationProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    byte[] getChannelId() throws SSLException {
        return this.delegate.getChannelId();
    }

    @Override // javax.net.ssl.SSLEngine
    public Runnable getDelegatedTask() {
        return this.delegate.getDelegatedTask();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getEnableSessionCreation() {
        return this.delegate.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getEnabledCipherSuites() {
        return this.delegate.getEnabledCipherSuites();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getEnabledProtocols() {
        return this.delegate.getEnabledProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public String getHandshakeApplicationProtocol() {
        return this.delegate.getHandshakeApplicationProtocol();
    }

    @Override // javax.net.ssl.SSLEngine
    public BiFunction<SSLEngine, List<String>, String> getHandshakeApplicationProtocolSelector() {
        return this.selector;
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLEngineResult.HandshakeStatus getHandshakeStatus() {
        return this.delegate.getHandshakeStatus();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    String getHostname() {
        return this.delegate.getHostname();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getNeedClientAuth() {
        return this.delegate.getNeedClientAuth();
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public String getPeerHost() {
        return this.delegate.getPeerHost();
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public int getPeerPort() {
        return this.delegate.getPeerPort();
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLParameters getSSLParameters() {
        return this.delegate.getSSLParameters();
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLSession getSession() {
        return this.delegate.getSession();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLEngine
    public String[] getSupportedProtocols() {
        return this.delegate.getSupportedProtocols();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    byte[] getTlsUnique() {
        return this.delegate.getTlsUnique();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getUseClientMode() {
        return this.delegate.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean getWantClientAuth() {
        return this.delegate.getWantClientAuth();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    SSLSession handshakeSession() {
        return this.delegate.handshakeSession();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean isInboundDone() {
        return this.delegate.isInboundDone();
    }

    @Override // javax.net.ssl.SSLEngine
    public boolean isOutboundDone() {
        return this.delegate.isOutboundDone();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    int maxSealOverhead() {
        return this.delegate.maxSealOverhead();
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setApplicationProtocolSelector(ApplicationProtocolSelector r3) {
        ConscryptEngine r0 = this.delegate;
        if (r3 != null) goto L5;
        ApplicationProtocolSelectorAdapter r4 = null;
    L6:
        r0.setApplicationProtocolSelector(r4);
        return;
    L5:
        r4 = new ApplicationProtocolSelectorAdapter(this, r3);
        goto L6
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setApplicationProtocols(String[] r2) {
        this.delegate.setApplicationProtocols(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setBufferAllocator(BufferAllocator r2) {
        this.delegate.setBufferAllocator(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setChannelIdEnabled(boolean r2) {
        this.delegate.setChannelIdEnabled(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setChannelIdPrivateKey(PrivateKey r2) {
        this.delegate.setChannelIdPrivateKey(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setEnableSessionCreation(boolean r2) {
        this.delegate.setEnableSessionCreation(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setEnabledCipherSuites(String[] r2) {
        this.delegate.setEnabledCipherSuites(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setEnabledProtocols(String[] r2) {
        this.delegate.setEnabledProtocols(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setHandshakeApplicationProtocolSelector(BiFunction<SSLEngine, List<String>, String> r1) {
        this.selector = r1;
        setApplicationProtocolSelector(toApplicationProtocolSelector(r1));
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setHandshakeListener(HandshakeListener r2) {
        this.delegate.setHandshakeListener(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setHostname(String r2) {
        this.delegate.setHostname(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setNeedClientAuth(boolean r2) {
        this.delegate.setNeedClientAuth(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setSSLParameters(SSLParameters r2) {
        this.delegate.setSSLParameters(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setUseClientMode(boolean r2) {
        this.delegate.setUseClientMode(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    void setUseSessionTickets(boolean r2) {
        this.delegate.setUseSessionTickets(r2);
    }

    @Override // javax.net.ssl.SSLEngine
    public void setWantClientAuth(boolean r2) {
        this.delegate.setWantClientAuth(r2);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer r2, ByteBuffer r3) throws SSLException {
        return this.delegate.unwrap(r2, r3);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer r2, ByteBuffer[] r3) throws SSLException {
        return this.delegate.unwrap(r2, r3);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer r2, ByteBuffer[] r3, int r4, int r5) throws SSLException {
        return this.delegate.unwrap(r2, r3, r4, r5);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    SSLEngineResult unwrap(ByteBuffer[] r8, int r9, int r10, ByteBuffer[] r11, int r12, int r13) throws SSLException {
        return this.delegate.unwrap(r8, r9, r10, r11, r12, r13);
    }

    @Override // org.conscrypt.AbstractConscryptEngine
    SSLEngineResult unwrap(ByteBuffer[] r2, ByteBuffer[] r3) throws SSLException {
        return this.delegate.unwrap(r2, r3);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer r2, ByteBuffer r3) throws SSLException {
        return this.delegate.wrap(r2, r3);
    }

    @Override // org.conscrypt.AbstractConscryptEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer[] r2, int r3, int r4, ByteBuffer r5) throws SSLException {
        return this.delegate.wrap(r2, r3, r4, r5);
    }

    @Override // javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer[] r2, ByteBuffer r3) throws SSLException {
        return this.delegate.wrap(r2, r3);
    }
}
