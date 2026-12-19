package com.iab.omid.library.tradplus.adsession;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.webkit.WebViewFeature;
import androidx.webkit.c;
import com.iab.omid.library.tradplus.internal.e;
import com.iab.omid.library.tradplus.internal.f;
import com.iab.omid.library.tradplus.utils.g;
import com.iab.omid.library.tradplus.utils.i;
import com.yy.base.taskexecutor.hook.h;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class JavaScriptSessionService {
    private static String JS_MESSAGE_DATA_AD_SESSION_ID = "adSessionId";
    private static String JS_MESSAGE_KEY_DATA = "data";
    private static String JS_MESSAGE_KEY_METHOD = "method";
    private static String JS_MESSAGE_LISTENER_JS_SESSION_SERVICE = "omidJsSessionService";
    private static String JS_MESSAGE_METHOD_FINISH_SESSION = "finishSession";
    private static String JS_MESSAGE_METHOD_START_SESSION = "startSession";
    private static i webViewUtil;
    private final HashMap<String, AdSession> adSessions;
    private final f friendlyObstructions;
    private final boolean isHtmlAdView;
    private final Partner partner;
    private com.iab.omid.library.tradplus.weakreference.a weakAdView;
    private final WebView webView;

    public interface TearDownHandler {
        void onTearDown(boolean r1);
    }

    static {
        webViewUtil = new i();
    }

    private JavaScriptSessionService(Partner r2, WebView r3, boolean r4) {
        this.adSessions = new HashMap();
        this.friendlyObstructions = new f();
        g.a();
        g.a(r2, "Partner is null");
        g.a(r3, "WebView is null");
        this.partner = r2;
        this.webView = r3;
        this.isHtmlAdView = r4;
        addWebViewListener();
    }

    static /* synthetic */ void access$000(JavaScriptSessionService r0) {
        r0.removeWebViewListener();
    }

    static /* synthetic */ String access$100() {
        return JS_MESSAGE_KEY_METHOD;
    }

    static /* synthetic */ String access$200() {
        return JS_MESSAGE_KEY_DATA;
    }

    static /* synthetic */ String access$300() {
        return JS_MESSAGE_DATA_AD_SESSION_ID;
    }

    static /* synthetic */ String access$400() {
        return JS_MESSAGE_METHOD_START_SESSION;
    }

    static /* synthetic */ void access$500(JavaScriptSessionService r0, String r1) {
        r0.startSession(r1);
    }

    static /* synthetic */ String access$600() {
        return JS_MESSAGE_METHOD_FINISH_SESSION;
    }

    static /* synthetic */ void access$700(JavaScriptSessionService r0, String r1) {
        r0.finishSession(r1);
    }

    private void addWebViewListener() {
        if (WebViewFeature.a("WEB_MESSAGE_LISTENER") == false) goto L7;
        removeWebViewListener();
        c.a r0 = new AnonymousClass2(this);
        webViewUtil.a(this.webView, JS_MESSAGE_LISTENER_JS_SESSION_SERVICE, new HashSet(Arrays.asList(new String[]{"*"})), r0);
        return;
    L7:
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }

    public static JavaScriptSessionService create(Partner r1, WebView r2, boolean r3) {
        return new JavaScriptSessionService(r1, r2, r3);
    }

    private AdSessionConfiguration createAdSessionConfiguration() {
        CreativeType r0 = CreativeType.DEFINED_BY_JAVASCRIPT;
        ImpressionType r1 = ImpressionType.DEFINED_BY_JAVASCRIPT;
        Owner r2 = Owner.JAVASCRIPT;
        return AdSessionConfiguration.createAdSessionConfiguration(r0, r1, r2, r2, false);
    }

    private AdSessionContext createAdSessionContext() {
        if (this.isHtmlAdView == false) goto L7;
        return AdSessionContext.createHtmlAdSessionContext(this.partner, this.webView, null, null);
    L7:
        return AdSessionContext.createJavascriptAdSessionContext(this.partner, this.webView, null, null);
    }

    private void finishSession(String r2) {
        AdSession r0 = this.adSessions.get(r2);
        if (r0 == null) goto L6;
        r0.finish();
        this.adSessions.remove(r2);
        return;
    }

    private void removeWebViewListener() {
        webViewUtil.a(this.webView, JS_MESSAGE_LISTENER_JS_SESSION_SERVICE);
    }

    private void startSession(String r5) {
        a r0 = new a(createAdSessionConfiguration(), createAdSessionContext(), r5);
        this.adSessions.put(r5, r0);
        if (this.isHtmlAdView == false) goto L5;
        View r6 = this.webView;
    L6:
        r0.registerAdView(r6);
        Iterator<e> r7 = this.friendlyObstructions.a().iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        e r1 = r7.next();
        r0.addFriendlyObstruction(r1.c().get(), r1.b(), r1.a());
        goto L8
    L10:
        r0.start();
        return;
    L5:
        r6 = getAdView();
        goto L6
    }

    public void addFriendlyObstruction(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        Iterator<AdSession> r0 = this.adSessions.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().addFriendlyObstruction(r3, r4, r5);
        goto L4
    L6:
        this.friendlyObstructions.a(r3, r4, r5);
    }

    @Nullable
    View getAdView() {
        com.iab.omid.library.tradplus.weakreference.a r0 = this.weakAdView;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public void removeAllFriendlyObstructions() {
        Iterator<AdSession> r0 = this.adSessions.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().removeAllFriendlyObstructions();
        goto L4
    L6:
        this.friendlyObstructions.b();
    }

    public void removeFriendlyObstruction(View r3) {
        Iterator<AdSession> r0 = this.adSessions.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().removeFriendlyObstruction(r3);
        goto L4
    L6:
        this.friendlyObstructions.c(r3);
    }

    public void setAdView(View r3) {
        if (this.isHtmlAdView == true) goto L5;
        Iterator<AdSession> r0 = this.adSessions.values().iterator();
    L11:
        if (r0.hasNext() == false) goto L13;
        r0.next().registerAdView(r3);
        goto L11
    L13:
        this.weakAdView = new com.iab.omid.library.tradplus.weakreference.a(r3);
        return;
    L5:
        if (r3 != this.webView) goto L8;
        return;
    L8:
        throw new UnsupportedOperationException("For HTML-rendered ads, the ad view is automatically set to the web view and cannot be changed.");
    }

    public void tearDown(final TearDownHandler r5) {
        Iterator<AdSession> r0 = this.adSessions.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().finish();
        goto L4
    L6:
        final h r1 = new h("\u200bcom.iab.omid.library.tradplus.adsession.JavaScriptSessionService", "com.iab.omid.library.tradplus.adsession.JavaScriptSessionService#tearDown");
        r1.schedule(new AnonymousClass1(this, r5, r1), 1000);
    }
}
