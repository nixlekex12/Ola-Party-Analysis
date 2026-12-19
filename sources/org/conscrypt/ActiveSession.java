package org.conscrypt;

import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSessionContext;

/* JADX INFO: loaded from: classes12.dex */
final class ActiveSession implements ConscryptSession {
    private String applicationProtocol;
    private long creationTime;
    private byte[] id;
    private long lastAccessedTime;
    private X509Certificate[] localCertificates;
    private volatile javax.security.cert.X509Certificate[] peerCertificateChain;
    private byte[] peerCertificateOcspData;
    private X509Certificate[] peerCertificates;
    private String peerHost;
    private int peerPort;
    private byte[] peerTlsSctData;
    private String protocol;
    private AbstractSessionContext sessionContext;
    private final NativeSsl ssl;

    ActiveSession(NativeSsl r2, AbstractSessionContext r3) {
        this.peerPort = -1;
        this.ssl = (NativeSsl) Preconditions.checkNotNull(r2, "ssl");
        this.sessionContext = (AbstractSessionContext) Preconditions.checkNotNull(r3, "sessionContext");
    }

    private void checkPeerCertificatesPresent() throws SSLPeerUnverifiedException {
        X509Certificate[] r0 = this.peerCertificates;
        if (r0 == null) goto L8;
        if (r0.length == 0) goto L8;
        return;
    L8:
        throw new SSLPeerUnverifiedException("No peer certificates");
    }

    private void configurePeer(String r1, int r2, X509Certificate[] r3) {
        this.peerHost = r1;
        this.peerPort = r2;
        this.peerCertificates = r3;
        NativeSsl r4 = this.ssl;
        monitor-enter(r4);
        this.peerCertificateOcspData = this.ssl.getPeerCertificateOcspData();     // Catch: Throwable -> L7
        this.peerTlsSctData = this.ssl.getPeerTlsSctData();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLSession
    public int getApplicationBufferSize() {
        return 16384;
    }

    @Override // org.conscrypt.ConscryptSession
    public String getApplicationProtocol() {
        String r0 = this.applicationProtocol;
        if (r0 != null) goto L12;
        NativeSsl r1 = this.ssl;
        monitor-enter(r1);
        r0 = SSLUtils.toProtocolString(this.ssl.getApplicationProtocol());     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
        this.applicationProtocol = r0;
    L9:
        th = move-exception;
        throw th;
    L12:
        return r0;
    }

    @Override // javax.net.ssl.SSLSession
    public String getCipherSuite() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        String r1 = this.ssl.getCipherSuite();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 != null) goto L14;
        return "SSL_NULL_WITH_NULL_NULL";
    L14:
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLSession
    public long getCreationTime() {
        if (this.creationTime != 0) goto L13;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        this.creationTime = this.ssl.getTime();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return this.creationTime;
    }

    @Override // javax.net.ssl.SSLSession
    public byte[] getId() {
        if (this.id != null) goto L12;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        this.id = this.ssl.getSessionId();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L12:
        byte[] r1 = this.id;
        if (r1 == null) goto L16;
        return (byte[]) r1.clone();
    L16:
        return EmptyArray.BYTE;
    }

    @Override // javax.net.ssl.SSLSession
    public long getLastAccessedTime() {
        long r0 = this.lastAccessedTime;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return getCreationTime();
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getLocalCertificates() {
        if (this.localCertificates != null) goto L12;
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        this.localCertificates = this.ssl.getLocalCertificates();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L12:
        X509Certificate[] r1 = this.localCertificates;
        if (r1 != null) goto L16;
        return null;
    L16:
        return (X509Certificate[]) r1.clone();
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getLocalPrincipal() {
        X509Certificate[] r0 = (X509Certificate[]) getLocalCertificates();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.length > 0) goto L7;
        return null;
    L7:
        return r0[0].getSubjectX500Principal();
    }

    @Override // javax.net.ssl.SSLSession
    public int getPacketBufferSize() {
        return 16709;
    }

    @Override // javax.net.ssl.SSLSession
    public javax.security.cert.X509Certificate[] getPeerCertificateChain() throws SSLPeerUnverifiedException {
        checkPeerCertificatesPresent();
        javax.security.cert.X509Certificate[] r0 = this.peerCertificateChain;
        if (r0 != null) goto L6;
        javax.security.cert.X509Certificate[] r1 = SSLUtils.toCertificateChain(this.peerCertificates);
        this.peerCertificateChain = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // javax.net.ssl.SSLSession
    public /* bridge */ /* synthetic */ Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
        return getPeerCertificates();
    }

    @Override // org.conscrypt.ConscryptSession, javax.net.ssl.SSLSession
    public X509Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
        checkPeerCertificatesPresent();
        return (X509Certificate[]) this.peerCertificates.clone();
    }

    @Override // javax.net.ssl.SSLSession
    public String getPeerHost() {
        return this.peerHost;
    }

    @Override // javax.net.ssl.SSLSession
    public int getPeerPort() {
        return this.peerPort;
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        checkPeerCertificatesPresent();
        return this.peerCertificates[0].getSubjectX500Principal();
    }

    @Override // org.conscrypt.ConscryptSession
    public byte[] getPeerSignedCertificateTimestamp() {
        byte[] r0 = this.peerTlsSctData;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (byte[]) r0.clone();
    }

    @Override // javax.net.ssl.SSLSession
    public String getProtocol() {
        String r0 = this.protocol;
        if (r0 != null) goto L12;
        NativeSsl r1 = this.ssl;
        monitor-enter(r1);
        r0 = this.ssl.getVersion();     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
        this.protocol = r0;
    L9:
        th = move-exception;
        throw th;
    L12:
        return r0;
    }

    @Override // org.conscrypt.ConscryptSession
    public String getRequestedServerName() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        String r1 = this.ssl.getRequestedServerName();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLSession
    public SSLSessionContext getSessionContext() {
        if (isValid() == true) goto L7;
        return null;
    L7:
        return this.sessionContext;
    }

    @Override // org.conscrypt.ConscryptSession
    public List<byte[]> getStatusResponses() {
        byte[] r0 = this.peerCertificateOcspData;
        if (r0 != null) goto L7;
        return Collections.emptyList();
    L7:
        return Collections.singletonList(r0.clone());
    }

    @Override // javax.net.ssl.SSLSession
    public Object getValue(String r2) {
        throw new UnsupportedOperationException("All calls to this method should be intercepted by ExternalSession.");
    }

    @Override // javax.net.ssl.SSLSession
    public String[] getValueNames() {
        throw new UnsupportedOperationException("All calls to this method should be intercepted by ExternalSession.");
    }

    @Override // javax.net.ssl.SSLSession
    public void invalidate() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        this.ssl.setTimeout(0);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // javax.net.ssl.SSLSession
    public boolean isValid() {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        long r1 = this.ssl.getTime();     // Catch: Throwable -> L10
        long r3 = this.ssl.getTimeout();     // Catch: Throwable -> L10
        if ((System.currentTimeMillis() - r3) >= r1) goto L7;
        boolean r2 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    L7:
        r2 = false;
    L10:
        th = move-exception;
        throw th;
    }

    void onPeerCertificateAvailable(String r3, int r4) throws CertificateException {
        NativeSsl r0 = this.ssl;
        monitor-enter(r0);
        this.id = null;     // Catch: Throwable -> L13
        if (this.localCertificates != null) goto L9;
        this.localCertificates = this.ssl.getLocalCertificates();     // Catch: Throwable -> L13
    L9:
        if (this.peerCertificates != null) goto L11;
        configurePeer(r3, r4, this.ssl.getPeerCertificates());     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    void onPeerCertificatesReceived(String r1, int r2, X509Certificate[] r3) {
        configurePeer(r1, r2, r3);
    }

    @Override // javax.net.ssl.SSLSession
    public void putValue(String r1, Object r2) {
        throw new UnsupportedOperationException("All calls to this method should be intercepted by ExternalSession.");
    }

    @Override // javax.net.ssl.SSLSession
    public void removeValue(String r2) {
        throw new UnsupportedOperationException("All calls to this method should be intercepted by ExternalSession.");
    }

    void setLastAccessedTime(long r1) {
        this.lastAccessedTime = r1;
    }
}
