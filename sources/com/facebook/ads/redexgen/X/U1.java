package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class U1 extends NY {
    public static ValueCallback A08;
    public static boolean A09;
    public static boolean A0A;
    public static byte[] A0B;
    public static final String A0C = null;
    public static final Set<String> A0D = null;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C3780Yn A04;
    public NO A05;
    public NS A06;
    public NV A07;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0B = new byte[]{83, 79, 79, 75, 49, 45, 45, 41, 42};
    }

    static {
        A08();
        A0C = U1.class.getSimpleName();
        HashSet r3 = new HashSet(2);
        A0D = r3;
        A09 = false;
        A0A = false;
        r3.add(A05(0, 4, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        r3.add(A05(4, 5, 4));
    }

    public U1(C3780Yn r3, Activity r4, NS r5) {
        super(r4, r3);
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        this.A01 = -1;
        A0A(r3, r5);
    }

    public U1(C3780Yn r3, NS r4) {
        super(r3);
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        this.A01 = -1;
        A0A(r3, r4);
    }

    public static /* synthetic */ ValueCallback A01() {
        return A08;
    }

    public static /* synthetic */ ValueCallback A03(ValueCallback r0) {
        A08 = r0;
        return r0;
    }

    private final NV A04() {
        return new NV(new WeakReference(this.A04), new WeakReference(this.A06), new WeakReference(this.A05));
    }

    public static /* synthetic */ Set A06() {
        return A0D;
    }

    private void A07() {
        if (this.A02 > (-1)) goto L5;
        return;
    L5:
        if (this.A00 > (-1)) goto L7;
        return;
    L7:
        if (this.A01 <= (-1)) goto L12;
        this.A05.A05(false);
        return;
    }

    public static void A09(int r1, int r2, Intent r3) {
        if (A08 != null) goto L6;
        return;
    L6:
        if (r1 == 1001) goto L8;
        return;
    L8:
        if (Build.VERSION.SDK_INT < 21) goto L12;
        A08.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r2, r3));
    L10:
        A08 = null;
        return;
    L12:
        A08.onReceiveValue(r3.getData());
        goto L10
    }

    private void A0A(C3780Yn r4, NS r5) {
        this.A04 = r4;
        this.A06 = r5;
        this.A05 = new NO(this);
        A09 = AbstractC3370Ii.A03(this.A04);
        A0A = AbstractC3370Ii.A04(this.A04);
        WebSettings r2 = getSettings();
        r2.setSupportZoom(true);
        r2.setBuiltInZoomControls(true);
        r2.setDisplayZoomControls(false);
        r2.setLoadWithOverviewMode(true);
        r2.setUseWideViewPort(true);
        r2.setAllowContentAccess(false);
        r2.setAllowFileAccessFromFileURLs(false);
        r2.setAllowUniversalAccessFromFileURLs(false);
        r2.setAllowFileAccess(false);
        setWebChromeClient(A0D());
        NV r0 = A04();
        this.A07 = r0;
        setWebViewClient(r0);
    }

    public static /* synthetic */ boolean A0B() {
        return A0A;
    }

    public static /* synthetic */ boolean A0C() {
        return A09;
    }

    @Override // com.facebook.ads.redexgen.X.NY
    public final WebChromeClient A0D() {
        return new NU(new WeakReference(this.A04), new WeakReference(this.A06), new WeakReference(this.A05));
    }

    @Override // com.facebook.ads.redexgen.X.NY
    public final /* bridge */ /* synthetic */ WebViewClient A0E() {
        return A04();
    }

    public final void A0F(long r6) {
        if (this.A00 >= 0) goto L5;
        this.A00 = r6;
    L5:
        A07();
    }

    public final void A0G(long r6) {
        if (this.A01 >= 0) goto L5;
        this.A01 = r6;
    L5:
        A07();
    }

    public final void A0H(long r6) {
        if (this.A02 >= 0) goto L5;
        this.A02 = r6;
    L5:
        A07();
    }

    @Override // com.facebook.ads.redexgen.X.NY, android.webkit.WebView
    public final void destroy() {
        this.A06 = null;
        AbstractC3489Ne.A03(this);
        super.destroy();
    }

    public long getDomContentLoadedMs() {
        return this.A00;
    }

    public String getFirstUrl() {
        WebBackForwardList r1 = copyBackForwardList();
        if (r1.getSize() <= 0) goto L7;
        return r1.getItemAtIndex(0).getUrl();
    L7:
        return getUrl();
    }

    public long getLoadFinishMs() {
        return this.A01;
    }

    public long getResponseEndMs() {
        return this.A02;
    }

    public long getScrollReadyMs() {
        return this.A03;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas r6) {
        super.onDraw(r6);
        if (this.A03 < 0) goto L5;
        return;
    L5:
        if (computeVerticalScrollRange() <= getHeight()) goto L9;
        this.A03 = System.currentTimeMillis();
        return;
    }

    public void setBrowserNavigationListener(NT r3) {
        this.A07.A06(new WeakReference(r3));
    }

    public void setInterceptRedirectRequest(NR r2) {
        this.A07.A05(r2);
    }
}
