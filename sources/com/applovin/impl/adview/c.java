package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.bq;
import com.applovin.impl.eq;
import com.applovin.impl.nq;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.up;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinAdSize;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.applovin.impl.sdk.x {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final a c;

    public c(a r1, com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r2.L();
        this.c = r1;
    }

    private void a() {
        this.c.y();
    }

    private void a(Uri r3) {
        boolean r0 = r3.getBooleanQueryParameter("success", false);
        String r4 = r3.getQueryParameter("type");
        if (r0 == false) goto L5;
        StringBuilder r1 = new StringBuilder();
        String r2 = "Tracked event: ";
    L6:
        r1.append(r2);
        r1.append(r4);
        zp.a(r1.toString(), com.applovin.impl.sdk.k.k());
        return;
    L5:
        r1 = new StringBuilder();
        r2 = "Failed to track event: ";
        goto L6
    }

    private void a(MotionEvent r2) {
        this.c.a(r2);
    }

    private void a(b r2, Uri r3) {
        a(r2, r3, null);
    }

    private void a(b r7, Uri r8, Bundle r9) {
        com.applovin.impl.sdk.ad.b r1 = r7.getCurrentAd();
        AppLovinAdView r2 = this.c.k();
        if (r2 == null) goto L10;
        if (r1 == null) goto L10;
        if ((r1 instanceof bq) == false) goto L8;
        ((bq) r1).getAdEventTracker().v();
    L8:
        this.c.a(r1, r2, r8, r7.getAndClearLastClickEvent(), r9);
        return;
    L10:
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.b.b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + r8);
        return;
    }

    private void a(bq r2, b r3) {
        a(r2, r3, null);
    }

    private void a(bq r3, b r4, Bundle r5) {
        eq r6 = r3.e1();
        if (r6 == null) goto L6;
        nq.a(r6.a(), this.c.l());
        a(r4, r6.b(), r5);
        return;
    }

    private void b() {
        this.c.a();
    }

    protected boolean a(WebView r12, String r13) {
        if (this.c != null) goto L6;
        return true;
    L6:
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.b.d("AdWebView", "Processing click on ad URL \"" + r13 + "\"");
    L8:
        if (r13 != null) goto L10;
    L158:
        return true;
    L10:
        if ((r12 instanceof b) == false) goto L158;
        Uri r0 = Uri.parse(r13);
        b r14 = (b) r12;
        String r3 = r0.getScheme();
        String r4 = r0.getHost();
        String r5 = r0.getPath();
        com.applovin.impl.sdk.ad.b r6 = this.c.i();
        if (r6 == null) goto L14;
        Iterator r7 = r6.c0().iterator();
    L18:
        boolean r9 = false;
        if (r7.hasNext() == false) goto L25;
        String r8 = (String) r7.next();
        if (StringUtils.isValidString(r5) == false) goto L18;
        if (r5.contains(r8) == false) goto L18;
        boolean r10 = false;
    L26:
        boolean r11 = r14.a();
        if (r6.U0() == false) goto L30;
        if (r11 == true) goto L30;
    L32:
        if ("applovin".equals(r3) == true) goto L34;
    L139:
        if (r9 == false) goto L158;
        List r15 = r6.w0();
        List r16 = r6.v0();
        if (r15.isEmpty() == true) goto L145;
        if (r15.contains(r3) == true) goto L145;
    L150:
        if (com.applovin.impl.sdk.t.a() == false) goto L158;
        this.b.b("AdWebView", "URL is not whitelisted - bypassing click");
    L145:
        if (r16.isEmpty() == true) goto L153;
        if (r16.contains(r4) == false) goto L150;
    L153:
        if ((r6 instanceof bq) == false) goto L157;
        bq r17 = (bq) r6;
        if (r17.v1() == false) goto L157;
    L156:
        a(r17, r14);
    L157:
        a(r14, r0);
        goto L158
    L34:
        if ("com.applovin.sdk".equals(r4) == false) goto L139;
        if ("/adservice/close_ad".equals(r5) == false) goto L44;
        String r18 = this.a.g0().getExtraParameters().get("enable_close_URL_ad_value");
        if (StringUtils.isValidString(r18) == true) goto L40;
    L42:
        a();
        goto L158
    L40:
        if (Boolean.parseBoolean(r18) == false) goto L42;
        r6.setMaxAdValue("close_url", r13);
        goto L42
    L44:
        if ("/adservice/expand_ad".equals(r5) == false) goto L54;
        if (r6.V0() == false) goto L52;
        if (r11 == true) goto L52;
        if (com.applovin.impl.sdk.t.a() == false) goto L51;
        this.b.b("AdWebView", "Skipping expand command without user interaction");
    L51:
        return true;
    L52:
        a(r14.getLastClickEvent());
        goto L158
    L54:
        if ("/adservice/contract_ad".equals(r5) == false) goto L57;
        b();
        goto L158
    L57:
        if ("/adservice/no_op".equals(r5) == false) goto L60;
        return true;
    L60:
        if ("/adservice/load_url".equals(r5) == false) goto L70;
        if (r6.V0() == false) goto L68;
        if (r11 == true) goto L68;
        if (com.applovin.impl.sdk.t.a() == false) goto L67;
        this.b.b("AdWebView", "Skipping URL load command without user interaction");
    L67:
        return true;
    L68:
        up.a(r0, this.c, this.a);
        goto L158
    L70:
        if ("/adservice/track_click_now".equals(r5) == false) goto L83;
        if (r6.V0() == false) goto L79;
        if (r11 == true) goto L79;
        if (com.applovin.impl.sdk.t.a() == false) goto L77;
        this.b.b("AdWebView", "Skipping click tracking command without user interaction");
    L77:
        return true;
    L79:
        if ((r6 instanceof bq) == false) goto L81;
        r17 = (bq) r6;
        goto L156
    L81:
        a(r14, Uri.parse("/adservice/track_click_now"));
        goto L158
    L83:
        if ("/adservice/deeplink".equals(r5) == false) goto L97;
        if (r6.V0() == false) goto L92;
        if (r11 == true) goto L92;
        if (com.applovin.impl.sdk.t.a() == false) goto L90;
        this.b.b("AdWebView", "Skipping deep link plus command without user interaction");
    L90:
        return true;
    L92:
        if ((r6 instanceof bq) == false) goto L157;
        r17 = (bq) r6;
        if (r17.v1() == false) goto L157;
    L97:
        if ("/adservice/postback".equals(r5) == false) goto L100;
        up.a(r0, r6, this.a);
        goto L158
    L100:
        if ("/playable_event".equals(r5) == false) goto L103;
        a(r0);
        goto L158
    L103:
        if ("/adservice/direct_download".equals(r5) == false) goto L111;
        Bundle r19 = up.a(r0);
        if ((r6 instanceof bq) == false) goto L109;
        bq r1 = (bq) r6;
        if (r1.v1() == false) goto L109;
        a(r1, r14, r19);
    L109:
        a(r14, r6.j(), r19);
        goto L158
    L111:
        if ("/template_error".equals(r5) == false) goto L114;
        up.b(r0, r6, this.a);
        goto L158
    L114:
        if (this.c.h() == null) goto L131;
        if ("/video_began".equals(r5) == false) goto L119;
        this.c.h().b(zp.a(r0.getQueryParameter("duration"), 0.0d));
        goto L158
    L119:
        if ("/video_completed".equals(r5) == false) goto L122;
        this.c.h().e();
        goto L158
    L122:
        if ("/video_progress".equals(r5) == false) goto L125;
        this.c.h().a(zp.a(r0.getQueryParameter("percent_viewed"), 0.0d));
        goto L158
    L125:
        if ("/video_waiting".equals(r5) == false) goto L128;
        this.c.h().a();
        goto L158
    L128:
        if ("/video_resumed".equals(r5) == false) goto L158;
        this.c.h().d();
        goto L158
    L131:
        if ("/adservice/fully_watched".equals(r5) == false) goto L134;
        this.c.z();
        goto L158
    L134:
        if (com.applovin.impl.sdk.t.a() == false) goto L137;
        this.b.k("AdWebView", "Unknown URL: " + r13);
    L137:
        if (com.applovin.impl.sdk.t.a() == false) goto L158;
        this.b.k("AdWebView", "Path: " + r5);
    L30:
        r9 = r10;
        goto L32
    L25:
        r10 = true;
        goto L26
    L14:
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.b.b("AdWebView", "Unable to process click, ad not found!");
    L16:
        return true;
    }

    protected a c() {
        return this.c;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView r3, String r4) {
        super.onLoadResource(r3, r4);
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.d("AdWebView", "Loaded resource: " + r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r4, String r5) {
        super.onPageFinished(r4, r5);
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.d("AdWebView", "Loaded URL: " + r5);
    L5:
        a r0 = this.c;
        if (r0 == null) goto L9;
        r0.a(r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        super.onReceivedError(r3, r4, r5, r6);
        a r7 = this.c;
        if (r7 == null) goto L8;
        com.applovin.impl.sdk.ad.b r8 = r7.i();
        String r9 = "Received error with error code: " + r4 + " with description \\'" + r5 + "\\' for URL: " + r6;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.b.b("AdWebView", r9 + " for ad: " + r8);
    L8:
        if (zp.c(r6) == false) goto L11;
        this.a.B().a("adWebViewReceivedError", r6, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r2, WebResourceRequest r3, WebResourceError r4) {
        super.onReceivedError(r2, r3, r4);
        onReceivedError(r2, g0.a(r4), h0.a(r4).toString(), r3.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView r4, WebResourceRequest r5, WebResourceResponse r6) {
        super.onReceivedHttpError(r4, r5, r6);
        a r7 = this.c;
        if (r7 == null) goto L8;
        com.applovin.impl.sdk.ad.b r8 = r7.i();
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.b.b("AdWebView", "Received HTTP error: " + r6 + "for url: " + r5.getUrl() + " and ad: " + r8);
    L8:
        if (zp.c(r5.getUrl().toString()) == false) goto L11;
        this.a.B().a("adWebViewReceivedHttpError", r5.getUrl().toString(), r6.getStatusCode());
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r2, SslErrorHandler r3, SslError r4) {
        super.onReceivedSslError(r2, r3, r4);
        a r5 = this.c;
        if (r5 == null) goto L8;
        com.applovin.impl.sdk.ad.b r6 = r5.i();
        String r7 = "Received SSL error: " + r4;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.b.b("AdWebView", r7 + " for ad: " + r6);
        return;
    L9:
        return;
    }

    @Override // com.applovin.impl.sdk.x, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r5, RenderProcessGoneDetail r6) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        if (this.c != null) goto L6;
        return true;
    L6:
        com.applovin.impl.sdk.t.h("AdWebView", "Render process gone for ad: " + this.c.i() + ". Process did crash: " + f0.a(r6));
        com.applovin.impl.sdk.ad.b r0 = this.c.i();
        if (r0 == null) goto L17;
        HashMap<String, String> r1 = CollectionUtils.hashMap("top_main_method", "onRenderProcessGone");
        CollectionUtils.putStringIfValid("ad_size", r0.getSize().toString(), r1);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(r0.getAdIdNumber()), r1);
        CollectionUtils.putStringIfValid("dsp_name", r0.getDspName(), r1);
        if (x3.i() == true) goto L11;
    L15:
        this.a.B().a(com.applovin.impl.sdk.o.b.s, r1);
        goto L17
    L11:
        if (f0.a(r6) == false) goto L13;
        String r2 = CrashHianalyticsData.EVENT_ID_CRASH;
    L14:
        r1.put("source", r2);
        goto L15
    L13:
        r2 = "non_crash";
    L17:
        if (((Boolean) this.a.a(oj.N5)).booleanValue() == false) goto L34;
        if (f0.a(r6) == true) goto L21;
    L27:
        if (r5 == null) goto L34;
        if (r5.equals(this.c.g()) == false) goto L34;
        this.c.b();
        AppLovinAdSize r3 = this.c.m();
        if (zp.a(r3) == false) goto L34;
        this.c.a(r3);
        this.c.G();
        goto L34
    L21:
        if (((Boolean) this.a.a(oj.Q5)).booleanValue() == false) goto L27;
        if (r0 == null) goto L24;
        String r7 = String.valueOf(r0.getAdIdNumber());
    L26:
        throw new RuntimeException("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: " + r7);
    L24:
        r7 = "null";
    L34:
        return super.onRenderProcessGone(r5, r6);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r2, WebResourceRequest r3) {
        Uri r4 = r3.getUrl();
        if (r4 == null) goto L7;
        return a(r2, r4.toString());
    L7:
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.b.b("AdWebView", "No url found for request");
        return false;
    L11:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
        return a(r1, r2);
    }
}
