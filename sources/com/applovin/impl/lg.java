package com.applovin.impl;

import android.webkit.WebView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;

/* JADX INFO: loaded from: classes.dex */
public class lg extends ig {
    public lg(AppLovinNativeAdImpl r1) {
        super(r1);
    }

    @Override // com.applovin.impl.ig
    protected AdSessionConfiguration a() {
        return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
    L4:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.d, "Failed to create ad session configuration", th);
    L8:
        return null;
    }

    @Override // com.applovin.impl.ig
    protected AdSessionContext a(WebView r5) {
        return AdSessionContext.createNativeAdSessionContext(this.b.Y().b(), this.b.Y().a(), this.a.getOpenMeasurementVerificationScriptResources(), this.a.getOpenMeasurementContentUrl(), this.a.getOpenMeasurementCustomReferenceData());
    L4:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.d, "Failed to create ad session context", th);
    L8:
        return null;
    }
}
