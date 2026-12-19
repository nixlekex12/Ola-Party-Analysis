package org.conscrypt;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionContext;

/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractSessionContext implements SSLSessionContext {
    private volatile int maximumSize;
    private final Map<ByteArray, NativeSslSession> sessions;
    final long sslCtxNativePointer;
    private volatile int timeout;

    AbstractSessionContext(int r3) {
        this.timeout = 28800;
        this.sslCtxNativePointer = NativeCrypto.SSL_CTX_new();
        this.sessions = new AnonymousClass1(this);
        this.maximumSize = r3;
    }

    static /* synthetic */ int access$000(AbstractSessionContext r0) {
        return r0.maximumSize;
    }

    private void trimToSize() {
        Map<ByteArray, NativeSslSession> r0 = this.sessions;
        monitor-enter(r0);
        int r1 = this.sessions.size();     // Catch: Throwable -> L12
        if (r1 <= this.maximumSize) goto L10;
        int r2 = r1 - this.maximumSize;     // Catch: Throwable -> L12
        Iterator<NativeSslSession> r3 = this.sessions.values().iterator();     // Catch: Throwable -> L12
    L7:
        int r4 = r2 - 1;     // Catch: Throwable -> L12
        if (r2 <= 0) goto L10;
        onBeforeRemoveSession(r3.next());     // Catch: Throwable -> L12
        r3.remove();     // Catch: Throwable -> L12
        r2 = r4;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    final void cacheSession(NativeSslSession r4) {
        byte[] r0 = r4.getId();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L21;
        Map<ByteArray, NativeSslSession> r1 = this.sessions;
        monitor-enter(r1);
        ByteArray r2 = new ByteArray(r0);     // Catch: Throwable -> L15
        if (this.sessions.containsKey(r2) == false) goto L12;
        removeSession(this.sessions.get(r2));     // Catch: Throwable -> L15
    L12:
        onBeforeAddSession(r4);     // Catch: Throwable -> L15
        this.sessions.put(r2, r4);     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    protected void finalize() throws Throwable {
        NativeCrypto.SSL_CTX_free(this.sslCtxNativePointer, this);     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // javax.net.ssl.SSLSessionContext
    public final Enumeration<byte[]> getIds() {
        Map<ByteArray, NativeSslSession> r0 = this.sessions;
        monitor-enter(r0);
        final Iterator r1 = Arrays.asList(this.sessions.values().toArray(new NativeSslSession[this.sessions.size()])).iterator();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return new AnonymousClass2(this, r1);
    L8:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLSessionContext
    public final SSLSession getSession(byte[] r3) {
        if (r3 == null) goto L18;
        ByteArray r0 = new ByteArray(r3);
        Map<ByteArray, NativeSslSession> r4 = this.sessions;
        monitor-enter(r4);
        NativeSslSession r1 = this.sessions.get(r0);     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
        if (r1 != null) goto L9;
        return null;
    L9:
        if (r1.isValid() == true) goto L11;
        return null;
    L11:
        return r1.toSSLSession();
    L14:
        th = move-exception;
        throw th;
    L18:
        throw new NullPointerException("sessionId");
    }

    @Override // javax.net.ssl.SSLSessionContext
    public final int getSessionCacheSize() {
        return this.maximumSize;
    }

    final NativeSslSession getSessionFromCache(byte[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Map<ByteArray, NativeSslSession> r0 = this.sessions;
        monitor-enter(r0);
        NativeSslSession r1 = this.sessions.get(new ByteArray(r4));     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        if (r1 == null) goto L17;
        if (r1.isValid() == false) goto L17;
        if (r1.isSingleUse() == false) goto L15;
        removeSession(r1);
    L15:
        return r1;
    L17:
        return getSessionFromPersistentCache(r4);
    L18:
        th = move-exception;
        throw th;
    }

    abstract NativeSslSession getSessionFromPersistentCache(byte[] r1);

    @Override // javax.net.ssl.SSLSessionContext
    public final int getSessionTimeout() {
        return this.timeout;
    }

    abstract void onBeforeAddSession(NativeSslSession r1);

    abstract void onBeforeRemoveSession(NativeSslSession r1);

    final void removeSession(NativeSslSession r3) {
        byte[] r0 = r3.getId();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L18;
        onBeforeRemoveSession(r3);
        ByteArray r4 = new ByteArray(r0);
        Map<ByteArray, NativeSslSession> r1 = this.sessions;
        monitor-enter(r1);
        this.sessions.remove(r4);     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLSessionContext
    public final void setSessionCacheSize(int r2) throws IllegalArgumentException {
        if (r2 < 0) goto L8;
        int r0 = this.maximumSize;
        this.maximumSize = r2;
        if (r2 >= r0) goto L9;
        trimToSize();
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("size < 0");
    }

    @Override // javax.net.ssl.SSLSessionContext
    public final void setSessionTimeout(int r6) throws IllegalArgumentException {
        if (r6 < 0) goto L21;
        Map<ByteArray, NativeSslSession> r0 = this.sessions;
        monitor-enter(r0);
        this.timeout = r6;     // Catch: Throwable -> L17
        if (r6 <= 0) goto L8;
        NativeCrypto.SSL_CTX_set_timeout(this.sslCtxNativePointer, this, r6);     // Catch: Throwable -> L17
    L9:
        Iterator<NativeSslSession> r7 = this.sessions.values().iterator();     // Catch: Throwable -> L17
    L11:
        if (r7.hasNext() == false) goto L15;
        NativeSslSession r1 = r7.next();     // Catch: Throwable -> L17
        if (r1.isValid() == true) goto L11;
        onBeforeRemoveSession(r1);     // Catch: Throwable -> L17
        r7.remove();     // Catch: Throwable -> L17
        goto L11
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L8:
        NativeCrypto.SSL_CTX_set_timeout(this.sslCtxNativePointer, this, 2147483647L);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L21:
        throw new IllegalArgumentException("seconds < 0");
    }
}
