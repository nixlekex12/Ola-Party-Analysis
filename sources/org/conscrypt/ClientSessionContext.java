package org.conscrypt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class ClientSessionContext extends AbstractSessionContext {
    private SSLClientSessionCache persistentCache;
    private final Map<HostAndPort, List<NativeSslSession>> sessionsByHostAndPort;

    private static final class HostAndPort {
        final String host;
        final int port;

        HostAndPort(String r1, int r2) {
            this.host = r1;
            this.port = r2;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof HostAndPort) == true) goto L5;
            return false;
        L5:
            HostAndPort r5 = (HostAndPort) r4;
            if (this.host.equals(r5.host) == true) goto L8;
            return false;
        L8:
            if (this.port != r5.port) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return (this.host.hashCode() * 31) + this.port;
        }
    }

    ClientSessionContext() {
        super(10);
        this.sessionsByHostAndPort = new HashMap();
    }

    private NativeSslSession getSession(String r6, int r7) {
        if (r6 != null) goto L5;
        return null;
    L5:
        HostAndPort r1 = new HostAndPort(r6, r7);
        Map<HostAndPort, List<NativeSslSession>> r2 = this.sessionsByHostAndPort;
        monitor-enter(r2);
        List<NativeSslSession> r3 = this.sessionsByHostAndPort.get(r1);     // Catch: Throwable -> L29
        if (r3 != null) goto L10;
    L12:
        NativeSslSession r4 = null;
    L13:
        monitor-exit(r2);     // Catch: Throwable -> L29
        if (r4 != null) goto L16;
    L18:
        SSLClientSessionCache r5 = this.persistentCache;
        if (r5 == null) goto L28;
        byte[] r8 = r5.getSessionData(r6, r7);
        if (r8 == null) goto L28;
        NativeSslSession r9 = NativeSslSession.newInstance(this, r8, r6, r7);
        if (r9 == null) goto L28;
        if (r9.isValid() == false) goto L28;
        putSession(r1, r9);
        return r9;
    L28:
        return null;
    L16:
        if (r4.isValid() == false) goto L18;
        return r4;
    L10:
        if (r3.size() <= 0) goto L12;
        r4 = r3.get(0);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    private void putSession(HostAndPort r6, NativeSslSession r7) {
        Map<HostAndPort, List<NativeSslSession>> r0 = this.sessionsByHostAndPort;
        monitor-enter(r0);
        List<NativeSslSession> r1 = this.sessionsByHostAndPort.get(r6);     // Catch: Throwable -> L18
        if (r1 != null) goto L8;
        r1 = new ArrayList();     // Catch: Throwable -> L18
        this.sessionsByHostAndPort.put(r6, r1);     // Catch: Throwable -> L18
    L8:
        if (r1.size() > 0) goto L10;
    L15:
        r1.add(r7);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L10:
        if (r1.get(0).isSingleUse() == r7.isSingleUse()) goto L15;
    L12:
        if (r1.isEmpty() == true) goto L14;
        removeSession(r1.get(0));     // Catch: Throwable -> L18
        goto L12
    L14:
        this.sessionsByHostAndPort.put(r6, r1);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    private void removeSession(HostAndPort r3, NativeSslSession r4) {
        Map<HostAndPort, List<NativeSslSession>> r0 = this.sessionsByHostAndPort;
        monitor-enter(r0);
        List<NativeSslSession> r1 = this.sessionsByHostAndPort.get(r3);     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        r1.remove(r4);     // Catch: Throwable -> L11
        if (r1.isEmpty() == false) goto L9;
        this.sessionsByHostAndPort.remove(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    synchronized NativeSslSession getCachedSession(String r8, int r9, SSLParametersImpl r10) {
        monitor-enter(this);
        if (r8 != null) goto L39;
        monitor-exit(this);
        return null;
    L39:
        NativeSslSession r11 = getSession(r8, r9);     // Catch: Throwable -> L36
        if (r11 != null) goto L11;
        monitor-exit(this);
        return null;
    L11:
        String r12 = r11.getProtocol();     // Catch: Throwable -> L36
        String[] r1 = r10.enabledProtocols;     // Catch: Throwable -> L36
        int r2 = r1.length;     // Catch: Throwable -> L36
        boolean r3 = false;
        int r4 = 0;
    L13:
        if (r4 >= r2) goto L18;
        if (r12.equals(r1[r4]) == true) goto L16;
        r4 = r4 + 1;
        goto L13
    L16:
        boolean r13 = true;
    L19:
        if (r13 == true) goto L22;
        monitor-exit(this);
        return null;
    L22:
        String r14 = r11.getCipherSuite();     // Catch: Throwable -> L36
        String[] r15 = r10.getEnabledCipherSuites();     // Catch: Throwable -> L36
        int r5 = r15.length;     // Catch: Throwable -> L36
        int r6 = 0;
    L23:
        if (r6 >= r5) goto L28;
        if (r14.equals(r15[r6]) == true) goto L26;
        r6 = r6 + 1;
        goto L23
    L26:
        r3 = true;
    L28:
        if (r3 == true) goto L32;
        monitor-exit(this);
        return null;
    L32:
        if (r11.isSingleUse() == false) goto L34;
        removeSession(r11);     // Catch: Throwable -> L36
    L34:
        monitor-exit(this);
        return r11;
    L18:
        r13 = false;
    L36:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.AbstractSessionContext
    NativeSslSession getSessionFromPersistentCache(byte[] r1) {
        return null;
    }

    @Override // org.conscrypt.AbstractSessionContext
    void onBeforeAddSession(NativeSslSession r4) {
        String r0 = r4.getPeerHost();
        int r1 = r4.getPeerPort();
        if (r0 != null) goto L5;
        return;
    L5:
        putSession(new HostAndPort(r0, r1), r4);
        if (this.persistentCache != null) goto L8;
        return;
    L8:
        if (r4.isSingleUse() == true) goto L14;
        byte[] r2 = r4.toBytes();
        if (r2 == null) goto L15;
        this.persistentCache.putSessionData(r4.toSSLSession(), r2);
        return;
    L15:
        return;
    }

    @Override // org.conscrypt.AbstractSessionContext
    void onBeforeRemoveSession(NativeSslSession r4) {
        String r0 = r4.getPeerHost();
        if (r0 != null) goto L5;
        return;
    L5:
        removeSession(new HostAndPort(r0, r4.getPeerPort()), r4);
    }

    public void setPersistentCache(SSLClientSessionCache r1) {
        this.persistentCache = r1;
    }

    int size() {
        Map<HostAndPort, List<NativeSslSession>> r0 = this.sessionsByHostAndPort;
        monitor-enter(r0);
        Iterator<List<NativeSslSession>> r1 = this.sessionsByHostAndPort.values().iterator();     // Catch: Throwable -> L10
        int r2 = 0;
    L6:
        if (r1.hasNext() == false) goto L8;
        r2 = r2 + r1.next().size();     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    L10:
        th = move-exception;
        throw th;
    }
}
