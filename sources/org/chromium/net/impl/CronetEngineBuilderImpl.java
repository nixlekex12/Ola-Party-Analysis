package org.chromium.net.impl;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.IDN;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CronetEngineBuilderImpl extends org.chromium.net.l {
    private static final Pattern INVALID_PKP_HOST_NAME = null;
    private final Context mApplicationContext;
    private boolean mBrotiEnabled;
    private int mConnectTimeout;
    private boolean mDisableCache;
    private String mExperimentalOptions;
    private org.chromium.net.i mHostResolver;
    private boolean mHttp2Enabled;
    private long mHttpCacheMaxSize;
    private int mHttpCacheMode;
    private int mLogLevel;
    protected long mMockCertVerifier;
    private boolean mNetworkQualityEstimatorEnabled;
    private final List<a> mPkps;
    private boolean mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
    private boolean mQuicEnabled;
    private final List<b> mQuicHints;
    private String mStoragePath;
    private int mThreadPriority;
    private boolean mTrustAllCert;
    private org.chromium.net.j mTrustHostVerifier;
    private String mUserAgent;
    private int mWebSocketBuffer;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpCacheSetting {
    }

    public static class a {
        final String a;
        final byte[][] b;
        final boolean c;
        final Date d;

        a(String r1, byte[][] r2, boolean r3, Date r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    public static class b {
        final String a;
        final int b;
        final int c;

        b(String r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    static {
        INVALID_PKP_HOST_NAME = Pattern.compile("^[0-9\\.]*$");
    }

    public CronetEngineBuilderImpl(Context r4) {
        this.mQuicHints = new LinkedList();
        this.mPkps = new LinkedList();
        this.mThreadPriority = 20;
        this.mLogLevel = 3;
        this.mWebSocketBuffer = 4194304;
        this.mConnectTimeout = 0;
        this.mApplicationContext = r4.getApplicationContext();
        enableQuic(true);
        enableHttp2(true);
        enableBrotli(false);
        enableHttpCache(0, 0);
        enableNetworkQualityEstimator(false);
        enablePublicKeyPinningBypassForLocalTrustAnchors(true);
    }

    private static String validateHostNameForPinningAndConvert(String r3) throws IllegalArgumentException {
        if (INVALID_PKP_HOST_NAME.matcher(r3).matches() == true) goto L14;
        if (r3.length() > 255) goto L12;
        return IDN.toASCII(r3, 2);
    L10:
        throw new IllegalArgumentException("Hostname " + r3 + " is illegal. The name of the host does not comply with RFC 1122 and RFC 1123.");
    L12:
        throw new IllegalArgumentException("Hostname " + r3 + " is too long. The name of the host does not comply with RFC 1122 and RFC 1123.");
    L14:
        throw new IllegalArgumentException("Hostname " + r3 + " is illegal. A hostname should not consist of digits and/or dots only.");
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl addPublicKeyPins(String r5, Set<byte[]> r6, boolean r7, Date r8) {
        if (r5 == null) goto L22;
        if (r6 == null) goto L20;
        if (r8 == null) goto L18;
        String r9 = validateHostNameForPinningAndConvert(r5);
        HashMap r0 = new HashMap();
        Iterator<byte[]> r10 = r6.iterator();
    L7:
        if (r10.hasNext() == false) goto L15;
        byte[] r1 = r10.next();
        if (r1 == null) goto L14;
        if (r1.length != 32) goto L14;
        r0.put(Base64.encodeToString(r1, 0), r1);
    L14:
        throw new IllegalArgumentException("Public key pin is invalid");
    L15:
        this.mPkps.add(new a(r9, (byte[][]) r0.values().toArray(new byte[r0.size()][]), r7, r8));
        return this;
    L18:
        throw new NullPointerException("The pin expiration date cannot be null");
    L20:
        throw new NullPointerException("The set of SHA256 pins cannot be null");
    L22:
        throw new NullPointerException("The hostname cannot be null");
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l addPublicKeyPins(String r1, Set r2, boolean r3, Date r4) {
        return addPublicKeyPins(r1, r2, r3, r4);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl addQuicHint(String r3, int r4, int r5) {
        if (r3.contains("/") == true) goto L7;
        this.mQuicHints.add(new b(r3, r4, r5));
        return this;
    L7:
        throw new IllegalArgumentException("Illegal QUIC Hint Host: " + r3);
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l addQuicHint(String r1, int r2, int r3) {
        return addQuicHint(r1, r2, r3);
    }

    boolean brotliEnabled() {
        return this.mBrotiEnabled;
    }

    boolean cacheDisabled() {
        return this.mDisableCache;
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enableBrotli(boolean r1) {
        this.mBrotiEnabled = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableBrotli(boolean r1) {
        return enableBrotli(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enableHttp2(boolean r1) {
        this.mHttp2Enabled = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableHttp2(boolean r1) {
        return enableHttp2(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enableHttpCache(int r6, long r7) {
        if (r6 == 3) goto L12;
        if (r6 == 2) goto L12;
        if (storagePath() == null) goto L14;
        throw new IllegalArgumentException("Storage path must not be set");
    L14:
        if (r6 == 0) goto L18;
        if (r6 == 2) goto L18;
        boolean r4 = false;
    L19:
        this.mDisableCache = r4;
        this.mHttpCacheMaxSize = r7;
        if (r6 == 0) goto L29;
        if (r6 == 1) goto L28;
        if (r6 == 2) goto L27;
        if (r6 == 3) goto L27;
        throw new IllegalArgumentException("Unknown cache mode");
    L27:
        this.mHttpCacheMode = 1;
    L30:
        return this;
    L28:
        this.mHttpCacheMode = 2;
        goto L30
    L29:
        this.mHttpCacheMode = 0;
    L18:
        r4 = true;
    L12:
        if (storagePath() != null) goto L14;
        throw new IllegalArgumentException("Storage path must be set");
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableHttpCache(int r1, long r2) {
        return enableHttpCache(r1, r2);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enableNetworkQualityEstimator(boolean r1) {
        this.mNetworkQualityEstimatorEnabled = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableNetworkQualityEstimator(boolean r1) {
        return enableNetworkQualityEstimator(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r1) {
        this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r1) {
        return enablePublicKeyPinningBypassForLocalTrustAnchors(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enableQuic(boolean r1) {
        this.mQuicEnabled = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableQuic(boolean r1) {
        return enableQuic(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl enableSdch(boolean r1) {
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l enableSdch(boolean r1) {
        return enableSdch(r1);
    }

    public String experimentalOptions() {
        return this.mExperimentalOptions;
    }

    int getConnectTimeout() {
        return this.mConnectTimeout;
    }

    Context getContext() {
        return this.mApplicationContext;
    }

    String getDefaultQuicUserAgentId() {
        if (this.mQuicEnabled == true) goto L7;
        return "";
    L7:
        return o.c(this.mApplicationContext);
    }

    @Override // org.chromium.net.l
    public String getDefaultUserAgent() {
        return o.b(this.mApplicationContext);
    }

    public org.chromium.net.i getHostResolver() {
        return this.mHostResolver;
    }

    public int getLogLevel() {
        return this.mLogLevel;
    }

    org.chromium.net.j getTrustHostVerifier() {
        return this.mTrustHostVerifier;
    }

    String getUserAgent() {
        return this.mUserAgent;
    }

    int getWebSocketBuffer() {
        return this.mWebSocketBuffer;
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl hostResolver(org.chromium.net.i r1) {
        this.mHostResolver = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l hostResolver(org.chromium.net.i r1) {
        return hostResolver(r1);
    }

    boolean http2Enabled() {
        return this.mHttp2Enabled;
    }

    long httpCacheMaxSize() {
        return this.mHttpCacheMaxSize;
    }

    int httpCacheMode() {
        return this.mHttpCacheMode;
    }

    boolean isTrustAllCert() {
        return this.mTrustAllCert;
    }

    r libraryLoader() {
        return null;
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl logLevel(int r1) {
        this.mLogLevel = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l logLevel(int r1) {
        return logLevel(r1);
    }

    long mockCertVerifier() {
        return this.mMockCertVerifier;
    }

    boolean networkQualityEstimatorEnabled() {
        return this.mNetworkQualityEstimatorEnabled;
    }

    boolean publicKeyPinningBypassForLocalTrustAnchorsEnabled() {
        return this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
    }

    List<a> publicKeyPins() {
        return this.mPkps;
    }

    boolean quicEnabled() {
        return this.mQuicEnabled;
    }

    List<b> quicHints() {
        return this.mQuicHints;
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setConnectTimeout(int r1) {
        if (r1 < 0) goto L4;
        this.mConnectTimeout = r1;
    L4:
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setConnectTimeout(int r1) {
        return setConnectTimeout(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setExperimentalOptions(String r1) {
        this.mExperimentalOptions = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setExperimentalOptions(String r1) {
        return setExperimentalOptions(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setLibraryLoader(org.chromium.net.d.a.b r1) {
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setLibraryLoader(org.chromium.net.d.a.b r1) {
        return setLibraryLoader(r1);
    }

    @VisibleForTesting
    public CronetEngineBuilderImpl setMockCertVerifierForTesting(long r1) {
        this.mMockCertVerifier = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setStoragePath(String r2) {
        if (new File(r2).isDirectory() == false) goto L7;
        this.mStoragePath = r2;
        return this;
    L7:
        throw new IllegalArgumentException("Storage path must be set to existing directory");
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setStoragePath(String r1) {
        return setStoragePath(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setThreadPriority(int r2) {
        if (r2 > 19) goto L9;
        if (r2 < (-20)) goto L9;
        this.mThreadPriority = r2;
        return this;
    L9:
        throw new IllegalArgumentException("Thread priority invalid");
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setThreadPriority(int r1) {
        return setThreadPriority(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setTrustVerifier(org.chromium.net.j r1) {
        this.mTrustHostVerifier = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setTrustVerifier(org.chromium.net.j r1) {
        return setTrustVerifier(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setUserAgent(String r1) {
        this.mUserAgent = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setUserAgent(String r1) {
        return setUserAgent(r1);
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl setWebSocketBuffer(int r1) {
        this.mWebSocketBuffer = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setWebSocketBuffer(int r1) {
        return setWebSocketBuffer(r1);
    }

    String storagePath() {
        return this.mStoragePath;
    }

    int threadPriority(int r3) {
        int r0 = this.mThreadPriority;
        if (r0 != 20) goto L6;
        return r3;
    L6:
        return r0;
    }

    @Override // org.chromium.net.l
    public CronetEngineBuilderImpl trustAllCert(boolean r1) {
        this.mTrustAllCert = r1;
        return this;
    }

    @Override // org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l trustAllCert(boolean r1) {
        return trustAllCert(r1);
    }
}
