package org.conscrypt;

/* JADX INFO: loaded from: classes12.dex */
public final class ServerSessionContext extends AbstractSessionContext {
    private SSLServerSessionCache persistentCache;

    ServerSessionContext() {
        super(100);
        NativeCrypto.SSL_CTX_set_session_id_context(this.sslCtxNativePointer, this, new byte[]{32});
    }

    @Override // org.conscrypt.AbstractSessionContext
    NativeSslSession getSessionFromPersistentCache(byte[] r3) {
        SSLServerSessionCache r0 = this.persistentCache;
        if (r0 == null) goto L12;
        byte[] r4 = r0.getSessionData(r3);
        if (r4 == null) goto L12;
        NativeSslSession r5 = NativeSslSession.newInstance(this, r4, null, -1);
        if (r5 == null) goto L12;
        if (r5.isValid() == false) goto L12;
        cacheSession(r5);
        return r5;
    L12:
        return null;
    }

    @Override // org.conscrypt.AbstractSessionContext
    void onBeforeAddSession(NativeSslSession r3) {
        if (this.persistentCache == null) goto L8;
        byte[] r0 = r3.toBytes();
        if (r0 == null) goto L9;
        this.persistentCache.putSessionData(r3.toSSLSession(), r0);
        return;
    L9:
        return;
    }

    @Override // org.conscrypt.AbstractSessionContext
    void onBeforeRemoveSession(NativeSslSession r1) {
    }

    public void setPersistentCache(SSLServerSessionCache r1) {
        this.persistentCache = r1;
    }
}
