package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ts, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3659Ts extends NY {
    public static byte[] A0F;
    public static String[] A0G;
    public static final String A0H = null;
    public float A00;
    public C3439Lg A01;
    public RD A02;
    public RE A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Path A07;
    public final RectF A08;
    public final C3780Yn A09;
    public final WeakReference<InterfaceC3486Nb> A0A;
    public final AtomicBoolean A0B;
    public final AtomicBoolean A0C;
    public final AtomicInteger A0D;
    public final AtomicReference<String> A0E;

    public static String A04(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0F, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0G;
        if (r2[7].length() != r2[6].length()) goto L6;
        A0G[1] = "qkBM5EbEKD4bLDmS2";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 94);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A06() {
        A0F = new byte[]{0, 35, 2, 46, 45, 51, 49, 46, 43};
    }

    static {
        A0G = new String[]{"8gq0YClbFfezV7VWazRrkmUo5IqHlAe0", "DZEC2fF8R1zbFaxtc", "FhN1N87P5UC3PnJCVDWnxEC", "JmSzPmcyjiRof3lizahs2qZ", "A3Evrr3LcR4BJzz79LIh", "2a6NLKfKqYFtWGCWoigE8lnPrM", "Nz12Z6hGfXPsqa2uThDzH9TN", "eI6gTMB0yvKckA2LC3VZ0zYV"};
        A06();
        A0H = C3659Ts.class.getSimpleName();
    }

    public C3659Ts(C3780Yn r6, WeakReference<InterfaceC3486Nb> r7, int r8, String r9) {
        this(r6, r7, r8, false);
        if (C3369Ih.A1W(r6) == false) goto L9;
        JE r3 = r6.A01().A0A();
        if (r9 != null) goto L7;
        r9 = A04(0, 0, 74);
    L7:
        r3.AGw(this, r9, false, true);
        this.A06 = true;
        return;
    }

    public C3659Ts(C3780Yn r11, WeakReference<InterfaceC3486Nb> r12, int r13, boolean r14) {
        super(r11);
        AtomicBoolean r7 = new AtomicBoolean();
        this.A0B = r7;
        AtomicBoolean r8 = new AtomicBoolean(true);
        this.A0C = r8;
        this.A07 = new Path();
        this.A08 = new RectF();
        this.A0D = new AtomicInteger(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.A0E = new AtomicReference();
        this.A01 = new C3439Lg();
        this.A05 = true;
        this.A06 = false;
        this.A09 = r11;
        this.A04 = r14;
        this.A0A = r12;
        this.A02 = new C3663Tw(this);
        this.A03 = new RE(this, r13, new WeakReference(this.A02), r11);
        setWebChromeClient(A0D());
        setWebViewClient(A0E());
        getSettings().setSupportZoom(false);
        getSettings().setCacheMode(1);
        if (Build.VERSION.SDK_INT <= 16) goto L6;
        addJavascriptInterface(new C3485Na(this, r12.get(), this.A03, r7, r8, r11), A04(0, 9, 97));
        return;
    }

    public static /* synthetic */ C3439Lg A01(C3659Ts r0) {
        return r0.A01;
    }

    public static /* synthetic */ String A03() {
        return A0H;
    }

    public static /* synthetic */ WeakReference A05(C3659Ts r0) {
        return r0.A0A;
    }

    private final boolean A07() {
        return this.A0B.get();
    }

    public static /* synthetic */ boolean A08(C3659Ts r0) {
        return r0.A05;
    }

    @Override // com.facebook.ads.redexgen.X.NY
    public final WebChromeClient A0D() {
        return new C3487Nc();
    }

    @Override // com.facebook.ads.redexgen.X.NY
    public final WebViewClient A0E() {
        return new C3488Nd(this.A09, this.A0A, new WeakReference(this.A03), new WeakReference(this.A01), new WeakReference(this.A0C), new WeakReference(this), this.A0D, this.A0E, this.A04);
    }

    public final void A0F() {
        this.A09.A0E().AGy();
        this.A0B.set(true);
        new Handler(Looper.getMainLooper()).post(new C3661Tu(this.A03));
    }

    public final void A0G(int r2, int r3) {
        RE r0 = this.A03;
        if (r0 == null) goto L6;
        r0.A0W(r2);
        this.A03.A0X(r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.NY, android.webkit.WebView
    public final void destroy() {
        if (this.A06 == false) goto L5;
        this.A09.A01().A0A().AGk(this);
    L5:
        RE r1 = this.A03;
        if (r1 == null) goto L8;
        r1.A0V();
        this.A03 = null;
    L8:
        AbstractC3447Lo.A0J(this);
        this.A02 = null;
        this.A01 = null;
        AbstractC3489Ne.A03(this);
        super.destroy();
    }

    public C3439Lg getTouchDataRecorder() {
        return this.A01;
    }

    public RE getViewabilityChecker() {
        return this.A03;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas r5) {
        if (this.A00 <= 0.0f) goto L5;
        this.A08.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A07.reset();
        Path r3 = this.A07;
        RectF r2 = this.A08;
        float r1 = this.A00;
        r3.addRoundRect(r2, r1, r1, Path.Direction.CW);
        r5.clipPath(this.A07);
    L5:
        super.onDraw(r5);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent r3) {
        this.A01.A06(this.A09, r3, this, this);
        return super.onTouchEvent(r3);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int r4) {
        super.onWindowVisibilityChanged(r4);
        if (this.A0A.get() == null) goto L6;
        this.A0A.get();
    L6:
        if (this.A03 != null) goto L8;
        return;
    L8:
        this.A09.A0E().AHC(r4);
        if (A0G[1].length() != 17) goto L11;
        String[] r2 = A0G;
        r2[7] = "DtJWCHxLbH6gtxJRxIB1oyEG";
        r2[6] = "cIpyg99BbIZ2paT5Gicx86FT";
        if (r4 != 0) goto L19;
        if (A07() == false) goto L19;
        this.A03.A0U();
        return;
    L19:
        if (r4 != 8) goto L21;
        this.A03.A0V();
        return;
    L21:
        return;
    L11:
        throw new RuntimeException();
    }

    public void setBlockLocalFileAccessOutsideCache(boolean r1) {
        this.A04 = r1;
    }

    public void setCheckAssetsByJavascriptBridge(boolean r2) {
        this.A0C.set(r2);
    }

    public void setCornerRadius(float r1) {
        this.A00 = r1;
        invalidate();
    }

    public void setLogMultipleImpressions(boolean r1) {
        this.A05 = r1;
    }

    public void setRequestId(String r2) {
        this.A0E.set(r2);
    }

    public void setWebViewTimeoutInMillis(int r2) {
        if (r2 < 0) goto L5;
        this.A0D.set(r2);
        return;
    }
}
