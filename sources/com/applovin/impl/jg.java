package com.applovin.impl;

import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;

/* JADX INFO: loaded from: classes.dex */
public class jg extends ig {
    public jg(com.applovin.impl.sdk.ad.a r1) {
        super(r1);
    }

    @Override // com.applovin.impl.ig
    protected AdSessionConfiguration a() {
        return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.LOADED, Owner.NATIVE, Owner.NONE, false);
    L4:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.d, "Failed to create ad session configuration", th);
    L8:
        return null;
    }

    @Override // com.applovin.impl.ig
    protected AdSessionContext a(WebView r5) {
    L7:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.a(this.d, "Failed to create ad session context", th);
    L11:
        return null;
    L3:
        if (this.a.getOpenMeasurementVerificationScriptResources().size() <= 0) goto L5;
        AdSessionContext r6 = AdSessionContext.createNativeAdSessionContext(this.b.Y().b(), this.b.Y().a(), this.a.getOpenMeasurementVerificationScriptResources(), this.a.getOpenMeasurementContentUrl(), this.a.getOpenMeasurementCustomReferenceData());     // Catch: Throwable -> L7
    L13:
        return r6;
    L5:
        r6 = AdSessionContext.createHtmlAdSessionContext(this.b.Y().b(), r5, this.a.getOpenMeasurementContentUrl(), this.a.getOpenMeasurementCustomReferenceData());     // Catch: Throwable -> L7
        goto L13
    }
}
