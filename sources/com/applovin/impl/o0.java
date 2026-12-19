package com.applovin.impl;

import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o0 implements DTBAdCallback {
    private final MaxAdFormat a;
    private final a b;
    private DTBAdRequest c;

    public interface a {
        void onAdLoadFailed(AdError r1, MaxAdFormat r2);

        void onAdResponseLoaded(DTBAdResponse r1, MaxAdFormat r2);
    }

    public o0(p0 r3, MaxAdFormat r4, a r5) {
        this(Arrays.asList(new DTBAdSize[]{r3.a()}), r4, r5);
    }

    public o0(List r3, MaxAdFormat r4, a r5) {
        this.a = r4;
        this.b = r5;
        DTBAdSize[] r6 = new DTBAdSize[r3.size()];     // Catch: Throwable -> L12
        int r7 = 0;
    L5:
        if (r7 >= r3.size()) goto L10;
        Object r0 = r3.get(r7);     // Catch: Throwable -> L12
        if ((r0 instanceof DTBAdSize) == false) goto L9;
        r6[r7] = (DTBAdSize) r0;     // Catch: Throwable -> L12
    L9:
        r7 = r7 + 1;     // Catch: Throwable -> L12
        goto L5
    L10:
        DTBAdRequest r8 = new DTBAdRequest();     // Catch: Throwable -> L12
        this.c = r8;     // Catch: Throwable -> L12
        r8.setSizes(r6);     // Catch: Throwable -> L12
        return;
    }

    public void a() {
        DTBAdRequest r0 = this.c;
        if (r0 != null) goto L6;
        this.b.onAdLoadFailed(null, this.a);
        return;
    L6:
        r0.loadAd(this);
    }

    public void onFailure(AdError r3) {
        this.b.onAdLoadFailed(r3, this.a);
    }

    public void onSuccess(DTBAdResponse r3) {
        this.b.onAdResponseLoaded(r3, this.a);
    }
}
