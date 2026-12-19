package org.chromium.net.impl;

import android.content.Context;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class j extends CronetEngineBuilderImpl {
    public j(Context r1) {
        super(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l addPublicKeyPins(String r1, Set r2, boolean r3, Date r4) {
        return super.addPublicKeyPins(r1, r2, r3, r4);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l addQuicHint(String r1, int r2, int r3) {
        return super.addQuicHint(r1, r2, r3);
    }

    @Override // org.chromium.net.l
    public org.chromium.net.g build() {
        if (getUserAgent() != null) goto L5;
        setUserAgent(getDefaultUserAgent());
    L5:
        CronetUrlRequestContext r0 = new CronetUrlRequestContext(this);
        this.mMockCertVerifier = 0;
        return r0;
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableBrotli(boolean r1) {
        return super.enableBrotli(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableHttp2(boolean r1) {
        return super.enableHttp2(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableHttpCache(int r1, long r2) {
        return super.enableHttpCache(r1, r2);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableNetworkQualityEstimator(boolean r1) {
        return super.enableNetworkQualityEstimator(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r1) {
        return super.enablePublicKeyPinningBypassForLocalTrustAnchors(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableQuic(boolean r1) {
        return super.enableQuic(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableSdch(boolean r1) {
        return super.enableSdch(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l hostResolver(org.chromium.net.i r1) {
        return super.hostResolver(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l logLevel(int r1) {
        return super.logLevel(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setConnectTimeout(int r1) {
        return super.setConnectTimeout(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setExperimentalOptions(String r1) {
        return super.setExperimentalOptions(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setStoragePath(String r1) {
        return super.setStoragePath(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setThreadPriority(int r1) {
        return super.setThreadPriority(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setTrustVerifier(org.chromium.net.j r1) {
        return super.setTrustVerifier(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setUserAgent(String r1) {
        return super.setUserAgent(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setWebSocketBuffer(int r1) {
        return super.setWebSocketBuffer(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l trustAllCert(boolean r1) {
        return super.trustAllCert(r1);
    }
}
