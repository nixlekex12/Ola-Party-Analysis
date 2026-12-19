package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import com.applovin.impl.bq;
import com.applovin.impl.eq;
import com.applovin.impl.h3;
import com.applovin.impl.jq;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.ur;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends h3 {
    private final com.applovin.impl.sdk.t c;
    private final com.applovin.impl.sdk.k d;
    private com.applovin.impl.sdk.ad.b f;
    private boolean g;
    private boolean h;
    private final List i;
    private final Object j;

    public b(com.applovin.impl.sdk.k r3, Context r4) {
        super(r4);
        this.i = new ArrayList();
        this.j = new Object();
        if (r3 == null) goto L12;
        this.d = r3;
        this.c = r3.L();
        setBackgroundColor(0);
        WebSettings r0 = getSettings();
        r0.setSupportMultipleWindows(false);
        r0.setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (x3.k() == true) goto L7;
    L9:
        setOnTouchListener(new d0());
        setOnLongClickListener(new e0(this));
        return;
    L7:
        if (((Boolean) r3.a(oj.R5)).booleanValue() == false) goto L9;
        androidx.webkit.internal.r.a(this, new d(r3).a());
        goto L9
    L12:
        throw new IllegalArgumentException("No sdk specified.");
    }

    private String a(String r2, String r3) {
        if (StringUtils.isValidString(r2) == true) goto L5;
        return null;
    L5:
        return r2.replace("{SOURCE}", r3);
    }

    private void a(String r9, String r10, String r11, com.applovin.impl.sdk.k r12, bq r13) {
        String r2 = a(r11, r9);
        if (StringUtils.isValidString(r2) == true) goto L5;
        String r14 = a((String) r12.a(oj.O4), r9);
        if (StringUtils.isValidString(r14) == false) goto L20;
        if (r13.w1() == true) goto L13;
    L15:
        String r4 = r14;
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a("AdWebView", "Rendering webview for VAST ad with resourceContents : " + r4);
    L18:
        loadDataWithBaseURL(r10, r4, "text/html", null, "");
        return;
    L13:
        if (r13.isOpenMeasurementEnabled() == false) goto L15;
        r14 = r12.Y().a(r14);
        goto L15
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.c.a("AdWebView", "Rendering webview for VAST ad with resourceURL : " + r9);
    L22:
        loadUrl(r9);
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("AdWebView", "Rendering webview for VAST ad with resourceContents : " + r2);
    L7:
        loadDataWithBaseURL(r10, r2, "text/html", null, "");
    }

    private /* synthetic */ boolean a(View r3) {
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("AdWebView", "Received a LongClick event.");
        return true;
    L7:
        return true;
    }

    private static /* synthetic */ boolean a(View r0, MotionEvent r1) {
        if (r0.hasFocus() == true) goto L7;
        r0.requestFocus();
        return false;
    L7:
        return false;
    }

    private void b() {
        Object r0 = this.j;
        monitor-enter(r0);
        Iterator r1 = this.i.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        ur.a(this, (String) r1.next(), "AdWebView", this.d);     // Catch: Throwable -> L11
        goto L6
    L8:
        this.i.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ boolean b(View r0, MotionEvent r1) {
        return a(r0, r1);
    }

    public static /* synthetic */ boolean c(b r0, View r1) {
        return r0.a(r1);
    }

    public void a(c r3) {
        if (((Boolean) this.d.a(oj.F1)).booleanValue() == false) goto L5;
        loadUrl("about:blank");
        clearView();
    L5:
        if (r3 == null) goto L7;
        com.applovin.impl.sdk.x r0 = r3;
    L8:
        setWebViewClient(r0);
        if (r3 == null) goto L11;
        a r4 = r3.c();
    L12:
        setWebChromeClient(new com.applovin.impl.f0(r4, this.d));
        List r5 = this.i;
        monitor-enter(r5);
        this.i.clear();     // Catch: Throwable -> L18
        monitor-exit(r5);     // Catch: Throwable -> L18
        onResume();
        return;
    L18:
        th = move-exception;
        throw th;
    L11:
        r4 = null;
        goto L12
    L7:
        r0 = new com.applovin.impl.sdk.x();
        goto L8
    }

    public void a(com.applovin.impl.sdk.ad.b r11) {
        if (this.g == true) goto L96;
        this.f = r11;
        applySettings(r11);     // Catch: Throwable -> L90
        if (zp.a(r11.getSize()) == false) goto L9;
        setVisibility(0);     // Catch: Throwable -> L90
    L9:
        if ((r11 instanceof com.applovin.impl.sdk.ad.a) == false) goto L15;
        loadDataWithBaseURL(r11.h(), ((com.applovin.impl.sdk.ad.a) r11).e1(), "text/html", null, "");     // Catch: Throwable -> L90
        if (com.applovin.impl.sdk.t.a() == false) goto L99;
        com.applovin.impl.sdk.t r0 = this.c;     // Catch: Throwable -> L90
        String r2 = "AppLovinAd rendered";
    L13:
        r0.a("AdWebView", r2);     // Catch: Throwable -> L90
        return;
    L99:
        return;
    L15:
        if ((r11 instanceof bq) == false) goto L101;
        bq r7 = (bq) r11;     // Catch: Throwable -> L90
        eq r1 = r7.e1();     // Catch: Throwable -> L90
        if (r1 == null) goto L87;
        jq r3 = r1.d();     // Catch: Throwable -> L90
        Uri r4 = r3.b();     // Catch: Throwable -> L90
        if (r4 == null) goto L22;
        String r5 = r4.toString();     // Catch: Throwable -> L90
    L21:
        String r6 = r5;
        String r8 = r3.a();     // Catch: Throwable -> L90
        String r9 = r7.g1();     // Catch: Throwable -> L90
        if (StringUtils.isValidString(r6) == true) goto L33;
        if (StringUtils.isValidString(r8) == true) goto L33;
        if (com.applovin.impl.sdk.t.a() == false) goto L102;
        com.applovin.impl.sdk.t r10 = this.c;     // Catch: Throwable -> L90
        String r12 = "Unable to load companion ad. No resources provided.";
    L31:
        r10.b("AdWebView", r12);     // Catch: Throwable -> L90
        return;
    L102:
        return;
    L33:
        if (r3.c() != jq.a.b) goto L46;
        if (com.applovin.impl.sdk.t.a() == false) goto L37;
        this.c.a("AdWebView", "Rendering WebView for static VAST ad");     // Catch: Throwable -> L90
    L37:
        String r13 = a((String) this.d.a(oj.N4), r6);     // Catch: Throwable -> L90
        if (r7.w1() == true) goto L40;
    L44:
        loadDataWithBaseURL(r11.h(), r13, "text/html", null, "");     // Catch: Throwable -> L90
        return;
    L40:
        if (r7.isOpenMeasurementEnabled() == false) goto L44;
        if (r7.x1() == false) goto L44;
        r13 = this.d.Y().a(r13);     // Catch: Throwable -> L90
        goto L44
    L46:
        if (r3.c() != jq.a.d) goto L66;
        if (StringUtils.isValidString(r8) == false) goto L59;
        String r14 = a(r9, r8);     // Catch: Throwable -> L90
        if (StringUtils.isValidString(r14) == false) goto L52;
        String r15 = r14;
    L54:
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        this.c.a("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + r15);     // Catch: Throwable -> L90
    L56:
        String r16 = r11.h();     // Catch: Throwable -> L90
        String r17 = "text/html";
        String r18 = null;
        String r19 = "";
    L57:
        loadDataWithBaseURL(r16, r15, r17, r18, r19);     // Catch: Throwable -> L90
        return;
    L52:
        r15 = r8;
        goto L54
    L59:
        if (StringUtils.isValidString(r6) == true) goto L61;
        return;
    L61:
        if (com.applovin.impl.sdk.t.a() == false) goto L63;
        this.c.a("AdWebView", "Preparing to load HTML VAST ad resourceUri");     // Catch: Throwable -> L90
    L63:
        String r20 = r11.h();     // Catch: Throwable -> L90
        com.applovin.impl.sdk.k r21 = this.d;     // Catch: Throwable -> L90
    L64:
        a(r6, r20, r9, r21, r7);     // Catch: Throwable -> L90
        return;
    L66:
        if (r3.c() != jq.a.c) goto L84;
        if (StringUtils.isValidString(r6) == false) goto L74;
        if (com.applovin.impl.sdk.t.a() == false) goto L72;
        this.c.a("AdWebView", "Preparing to load iFrame VAST ad resourceUri");     // Catch: Throwable -> L90
    L72:
        r20 = r11.h();     // Catch: Throwable -> L90
        r21 = this.d;     // Catch: Throwable -> L90
        goto L64
    L74:
        if (StringUtils.isValidString(r8) == false) goto L108;
        String r22 = a(r9, r8);     // Catch: Throwable -> L90
        if (StringUtils.isValidString(r22) == false) goto L78;
        r15 = r22;
    L80:
        if (com.applovin.impl.sdk.t.a() == false) goto L82;
        this.c.a("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + r15);     // Catch: Throwable -> L90
    L82:
        r16 = r11.h();     // Catch: Throwable -> L90
        r17 = "text/html";
        r18 = null;
        r19 = "";
        goto L57
    L78:
        r15 = r8;
        goto L80
    L108:
        return;
    L84:
        if (com.applovin.impl.sdk.t.a() == false) goto L109;
        r10 = this.c;     // Catch: Throwable -> L90
        r12 = "Failed to render VAST companion ad of invalid type";
        goto L31
    L109:
        return;
    L22:
        r5 = "";
        goto L21
    L87:
        if (com.applovin.impl.sdk.t.a() == false) goto L110;
        r0 = this.c;     // Catch: Throwable -> L90
        r2 = "No companion ad provided.";
        goto L13
    L110:
        return;
    L101:
        return;
    L90:
        th = move-exception;
        if (r11 == null) goto L93;
        String r110 = String.valueOf(r11.getAdIdNumber());
    L95:
        throw new RuntimeException("Unable to render AppLovin ad (" + r110 + ") - " + th);
    L93:
        r110 = "null";
        goto L95
    L96:
        com.applovin.impl.sdk.t.h("AdWebView", "Ad can not be loaded in a destroyed webview");
    }

    public void a(String r3) {
        if (((Boolean) this.d.a(oj.m6)).booleanValue() == true) goto L5;
    L15:
        ur.a(this, r3, "AdWebView", this.d);
        return;
    L5:
        if (this.h == true) goto L15;
        List r0 = this.i;
        monitor-enter(r0);
        this.i.add(r3);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.g = true;
        this.h = false;
        super.destroy();
    }

    com.applovin.impl.sdk.ad.b getCurrentAd() {
        return this.f;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int r1, int r2, int r3, int r4) {
    }

    @Override // android.view.View
    public void scrollTo(int r1, int r2) {
    }

    public void setAdHtmlLoaded(boolean r2) {
        this.h = r2;
        if (r2 == true) goto L5;
        return;
    L5:
        if (((Boolean) this.d.a(oj.m6)).booleanValue() == false) goto L9;
        b();
        return;
    }
}
