package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C29721r extends WebViewClient {
    public boolean A00;
    public final C29571c A01;
    public final InterfaceC29711q A02;
    public final boolean A03;

    public C29721r(C29571c r2, InterfaceC29711q r3, boolean r4) {
        this.A00 = false;
        this.A01 = r2;
        this.A02 = r3;
        this.A03 = r4;
    }

    private void A00() {
        if (this.A03 == false) goto L6;
        this.A02.ACZ(AdError.CACHE_ERROR);
        return;
    L6:
        A01();
    }

    private void A01() {
        InterfaceC29711q r0 = this.A02;
        if (r0 == null) goto L6;
        r0.ACa();
        return;
    }

    private void A02() {
        A00();
    }

    public static /* synthetic */ void A03(C29721r r0) {
        r0.A02();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r2, String r3) {
        this.A00 = true;
        A01();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r5, String r6, Bitmap r7) {
        super.onPageStarted(r5, r6, r7);
        new Handler().postDelayed(new C3869ar(this), this.A01.A08());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r2, WebResourceRequest r3, WebResourceError r4) {
        this.A00 = true;
        A02();
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        NY.A02(C8A.A2e);
        A00();
        return true;
    }
}
