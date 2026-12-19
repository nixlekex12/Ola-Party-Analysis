package com.tp.ads.adx.utils;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.tradplus.Omid;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.AdSessionConfiguration;
import com.iab.omid.library.tradplus.adsession.AdSessionContext;
import com.iab.omid.library.tradplus.adsession.CreativeType;
import com.iab.omid.library.tradplus.adsession.ImpressionType;
import com.iab.omid.library.tradplus.adsession.Owner;
import com.iab.omid.library.tradplus.adsession.Partner;
import com.iab.omid.library.tradplus.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AdSessionUtil {
    public AdSessionUtil() {
    }

    private static void ensureOmidActivated(Context r0) {
        Omid.activate(r0.getApplicationContext());
    }

    public static AdSession getHtmlAdSession(Context r3, WebView r4, String r5, CreativeType r6) {
        ensureOmidActivated(r3);
        ImpressionType r7 = ImpressionType.BEGIN_TO_RENDER;
        Owner r0 = Owner.JAVASCRIPT;
        if (r6 != CreativeType.HTML_DISPLAY) goto L5;
    L8:
        Owner r1 = Owner.NONE;
    L9:
        AdSession r8 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r6, r7, r0, r1, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner("Tradplus", "40.12.3.0.1"), r4, null, r5));
        r8.registerAdView(r4);
        return r8;
    L5:
        if (r6 == CreativeType.DEFINED_BY_JAVASCRIPT) goto L8;
        r1 = Owner.NATIVE;
        goto L9
    }

    public static AdSession getJsAdSession(Context r3, WebView r4, String r5, CreativeType r6) {
        ensureOmidActivated(r3);
        ImpressionType r7 = ImpressionType.VIEWABLE;
        Owner r0 = Owner.NATIVE;
        if (r6 != CreativeType.NATIVE_DISPLAY) goto L5;
        Owner r1 = Owner.NONE;
    L7:
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r6, r7, r0, r1, false), AdSessionContext.createJavascriptAdSessionContext(Partner.createPartner("Tradplus", "40.12.3.0.1"), r4, null, r5));
    L5:
        r1 = r0;
        goto L7
    }

    public static AdSession getNativeAdSession(Context r5, URL r6, String r7, String r8, String r9, CreativeType r10) {
        if (r6 != null) goto L5;
        return null;
    L5:
        ensureOmidActivated(r5);
        if (r10 != CreativeType.AUDIO) goto L8;
        ImpressionType r1 = ImpressionType.AUDIBLE;
    L9:
        Owner r2 = Owner.NATIVE;
        if (r10 != CreativeType.HTML_DISPLAY) goto L12;
    L15:
        Owner r3 = Owner.NONE;
    L17:
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r10, r1, r2, r3, false), AdSessionContext.createNativeAdSessionContext(Partner.createPartner("Tradplus", "40.12.3.0.1"), OmidJsLoader.getOmidJs(r5), getVerificationScriptResources(r6, r7, r8), null, r9));
    L12:
        if (r10 == CreativeType.NATIVE_DISPLAY) goto L15;
        r3 = r2;
        goto L17
    L8:
        r1 = ImpressionType.VIEWABLE;
        goto L9
    }

    private static List<VerificationScriptResource> getVerificationScriptResources(URL r0, String r1, String r2) {
        if (r1 != null) goto L4;
        VerificationScriptResource r3 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r0);
    L6:
        return Collections.singletonList(r3);
    L4:
        r3 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r2, r0, r1);
        goto L6
    }
}
