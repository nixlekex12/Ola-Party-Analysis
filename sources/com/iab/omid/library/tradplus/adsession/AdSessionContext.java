package com.iab.omid.library.tradplus.adsession;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.iab.omid.library.tradplus.utils.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class AdSessionContext {
    private final AdSessionContextType adSessionContextType;

    @Nullable
    private final String contentUrl;

    @Nullable
    private final String customReferenceData;
    private final Map<String, VerificationScriptResource> injectedResourcesMap;
    private final String omidJsScriptContent;
    private final Partner partner;
    private final List<VerificationScriptResource> verificationScriptResources;
    private final WebView webView;

    private AdSessionContext(Partner r3, WebView r4, String r5, List<VerificationScriptResource> r6, @Nullable String r7, @Nullable String r8, AdSessionContextType r9) {
        ArrayList r0 = new ArrayList();
        this.verificationScriptResources = r0;
        this.injectedResourcesMap = new HashMap();
        this.partner = r3;
        this.webView = r4;
        this.omidJsScriptContent = r5;
        this.adSessionContextType = r9;
        if (r6 == null) goto L8;
        r0.addAll(r6);
        Iterator<VerificationScriptResource> r10 = r6.iterator();
    L6:
        if (r10.hasNext() == false) goto L8;
        VerificationScriptResource r11 = r10.next();
        String r12 = UUID.randomUUID().toString();
        this.injectedResourcesMap.put(r12, r11);
    L8:
        this.contentUrl = r7;
        this.customReferenceData = r8;
    }

    public static AdSessionContext createHtmlAdSessionContext(Partner r10, WebView r11, @Nullable String r12, @Nullable String r13) {
        g.a(r10, "Partner is null");
        g.a(r11, "WebView is null");
        if (r13 == null) goto L6;
        g.a(r13, 256, "CustomReferenceData is greater than 256 characters");
    L6:
        return new AdSessionContext(r10, r11, null, null, r12, r13, AdSessionContextType.HTML);
    }

    public static AdSessionContext createJavascriptAdSessionContext(Partner r10, WebView r11, @Nullable String r12, @Nullable String r13) {
        g.a(r10, "Partner is null");
        g.a(r11, "WebView is null");
        if (r13 == null) goto L6;
        g.a(r13, 256, "CustomReferenceData is greater than 256 characters");
    L6:
        return new AdSessionContext(r10, r11, null, null, r12, r13, AdSessionContextType.JAVASCRIPT);
    }

    public static AdSessionContext createNativeAdSessionContext(Partner r10, String r11, List<VerificationScriptResource> r12, @Nullable String r13, @Nullable String r14) {
        g.a(r10, "Partner is null");
        g.a(r11, "OM SDK JS script content is null");
        g.a(r12, "VerificationScriptResources is null");
        if (r14 == null) goto L6;
        g.a(r14, 256, "CustomReferenceData is greater than 256 characters");
    L6:
        return new AdSessionContext(r10, null, r11, r12, r13, r14, AdSessionContextType.NATIVE);
    }

    public AdSessionContextType getAdSessionContextType() {
        return this.adSessionContextType;
    }

    @Nullable
    public String getContentUrl() {
        return this.contentUrl;
    }

    @Nullable
    public String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public Map<String, VerificationScriptResource> getInjectedResourcesMap() {
        return Collections.unmodifiableMap(this.injectedResourcesMap);
    }

    public String getOmidJsScriptContent() {
        return this.omidJsScriptContent;
    }

    public Partner getPartner() {
        return this.partner;
    }

    public List<VerificationScriptResource> getVerificationScriptResources() {
        return Collections.unmodifiableList(this.verificationScriptResources);
    }

    public WebView getWebView() {
        return this.webView;
    }
}
