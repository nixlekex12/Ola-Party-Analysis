package com.applovin.impl;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ee extends ie implements h8 {
    private final AtomicBoolean v;
    private final AtomicBoolean w;

    public ee(int r8, Map r9, JSONObject r10, JSONObject r11, com.applovin.impl.sdk.k r12) {
        super(r8, r9, r10, r11, null, r12);
        this.v = new AtomicBoolean();
        this.w = new AtomicBoolean();
    }

    private ee(ee r8, com.applovin.impl.mediation.g r9) {
        super(r8.I(), r8.i(), r8.a(), r8.g(), r9, r8.a);
        this.v = new AtomicBoolean();
        this.w = new AtomicBoolean();
    }

    private long k0() {
        long r1 = a("ad_expiration_ms", -1);
        if (r1 < 0) goto L5;
        return r1;
    L5:
        return b("ad_expiration_ms", ((Long) this.a.a(qe.l7)).longValue());
    }

    @Override // com.applovin.impl.be
    public be a(com.applovin.impl.mediation.g r2) {
        return new ee(this, r2);
    }

    public void a(ViewGroup r2) {
        this.o.a(r2);
    }

    public void a(MaxNativeAdView r2) {
        this.o.a(r2);
    }

    @Override // com.applovin.impl.h8
    public long getTimeToLiveMillis() {
        long r0 = SystemClock.elapsedRealtime() - J();
        return k0() - r0;
    }

    public MaxNativeAdView l0() {
        return this.o.f();
    }

    public ViewGroup m0() {
        return this.o.h();
    }

    public AtomicBoolean n0() {
        return this.v;
    }

    public String o0() {
        return BundleUtils.getString("template", "", l());
    }

    public AtomicBoolean p0() {
        return this.w;
    }

    public boolean q0() {
        return a("inacc", (Boolean) this.a.a(qe.D7)).booleanValue();
    }

    public boolean r0() {
        if (this.o != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.h8
    public void setExpired() {
        MaxNativeAd r0 = getNativeAd();
        if (r0 == null) goto L6;
        r0.setExpired();
        return;
    }
}
