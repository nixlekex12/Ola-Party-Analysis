package org.chromium.net;

import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public abstract class l {
    public l() {
    }

    public abstract l addPublicKeyPins(String r1, Set<byte[]> r2, boolean r3, Date r4);

    public abstract l addQuicHint(String r1, int r2, int r3);

    public abstract g build();

    public l enableBrotli(boolean r1) {
        return this;
    }

    public abstract l enableHttp2(boolean r1);

    public abstract l enableHttpCache(int r1, long r2);

    public l enableNetworkQualityEstimator(boolean r1) {
        return this;
    }

    public abstract l enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r1);

    public abstract l enableQuic(boolean r1);

    public abstract l enableSdch(boolean r1);

    public abstract String getDefaultUserAgent();

    public abstract l hostResolver(i r1);

    public l logLevel(int r1) {
        return this;
    }

    public l setConnectTimeout(int r1) {
        return this;
    }

    public abstract l setExperimentalOptions(String r1);

    public abstract l setLibraryLoader(d.a.b r1);

    public abstract l setStoragePath(String r1);

    public l setThreadPriority(int r1) {
        return this;
    }

    public l setTrustVerifier(j r1) {
        return this;
    }

    public abstract l setUserAgent(String r1);

    public l setWebSocketBuffer(int r1) {
        return this;
    }

    public l trustAllCert(boolean r1) {
        return this;
    }
}
