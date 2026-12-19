package org.conscrypt;

import java.nio.ByteBuffer;
import java.security.PrivateKey;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractConscryptEngine extends SSLEngine {
    AbstractConscryptEngine() {
    }

    abstract byte[] exportKeyingMaterial(String r1, byte[] r2, int r3) throws SSLException;

    @Override // javax.net.ssl.SSLEngine
    public abstract String getApplicationProtocol();

    abstract String[] getApplicationProtocols();

    abstract byte[] getChannelId() throws SSLException;

    @Override // javax.net.ssl.SSLEngine
    public abstract String getHandshakeApplicationProtocol();

    @Override // javax.net.ssl.SSLEngine
    public final SSLSession getHandshakeSession() {
        return handshakeSession();
    }

    abstract String getHostname();

    @Override // javax.net.ssl.SSLEngine
    public abstract String getPeerHost();

    @Override // javax.net.ssl.SSLEngine
    public abstract int getPeerPort();

    abstract byte[] getTlsUnique();

    abstract SSLSession handshakeSession();

    abstract int maxSealOverhead();

    abstract void setApplicationProtocolSelector(ApplicationProtocolSelector r1);

    abstract void setApplicationProtocols(String[] r1);

    abstract void setBufferAllocator(BufferAllocator r1);

    abstract void setChannelIdEnabled(boolean r1);

    abstract void setChannelIdPrivateKey(PrivateKey r1);

    abstract void setHandshakeListener(HandshakeListener r1);

    abstract void setHostname(String r1);

    abstract void setUseSessionTickets(boolean r1);

    @Override // javax.net.ssl.SSLEngine
    public abstract SSLEngineResult unwrap(ByteBuffer r1, ByteBuffer r2) throws SSLException;

    @Override // javax.net.ssl.SSLEngine
    public abstract SSLEngineResult unwrap(ByteBuffer r1, ByteBuffer[] r2) throws SSLException;

    @Override // javax.net.ssl.SSLEngine
    public abstract SSLEngineResult unwrap(ByteBuffer r1, ByteBuffer[] r2, int r3, int r4) throws SSLException;

    abstract SSLEngineResult unwrap(ByteBuffer[] r1, int r2, int r3, ByteBuffer[] r4, int r5, int r6) throws SSLException;

    abstract SSLEngineResult unwrap(ByteBuffer[] r1, ByteBuffer[] r2) throws SSLException;

    @Override // javax.net.ssl.SSLEngine
    public abstract SSLEngineResult wrap(ByteBuffer r1, ByteBuffer r2) throws SSLException;

    @Override // javax.net.ssl.SSLEngine
    public abstract SSLEngineResult wrap(ByteBuffer[] r1, int r2, int r3, ByteBuffer r4) throws SSLException;
}
