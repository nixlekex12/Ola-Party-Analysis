package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TE extends NY {
    public static byte[] A01;
    public final /* synthetic */ PB A00;

    static {
        A04();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 114);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A01 = new byte[]{5, 24, 15, 0, 12, 8, 2, 62, 18, 5, 10, 62, 13, 0, 24, 4, 19, 62, 2, 14, 15, 21, 4, 15, 21, 62, 9, 4, 8, 6, 9, 21, 12, 17, 6, 9, 5, 1, 11, 55, 27, 12, 3, 55, 4, 9, 17, 13, 26, 55, 11, 7, 6, 28, 13, 6, 28, 55, 31, 1, 12, 28, 0};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int r12, int r13) {
        int r7 = getDynamicWebViewWidth();
        int r4 = getDynamicWebViewHeight();
        if (r7 <= 0) goto L5;
        if (r4 <= 0) goto L5;
        float r5 = r7 / r4;
        int r2 = View.MeasureSpec.getMode(r12);
        int r1 = View.MeasureSpec.getMode(r13);
        boolean r10 = true;
        if (r2 == 1073741824) goto L34;
        boolean r9 = true;
    L10:
        if (r1 == 1073741824) goto L33;
    L11:
        int r3 = getResources().getDisplayMetrics().widthPixels;
        int r6 = getResources().getDisplayMetrics().heightPixels;
        ViewGroup r8 = (ViewGroup) getParent();
        if (r8 == null) goto L19;
        r6 = Integer.MAX_VALUE;
        if (r8.getWidth() == 0) goto L32;
        r3 = r8.getWidth();
    L17:
        if (r8.getHeight() == 0) goto L19;
        r6 = r8.getHeight();
        goto L19
    L32:
        r3 = Integer.MAX_VALUE;
    L19:
        int r11 = A01(r7, r3, r12);
        int r14 = A01(r4, r6, r13);
        if (r10 == true) goto L23;
        if (r9 == true) goto L23;
    L30:
        setMeasuredDimension(r11, r14);
        return;
    L23:
        if (Math.abs((r11 / r14) - r5) <= 1.0E-7d) goto L30;
        boolean r0 = false;
        if (r10 == false) goto L27;
        r14 = (int) (r11 / r5);
        r0 = true;
    L27:
        if (r0 == true) goto L30;
        if (r9 == false) goto L30;
        r11 = (int) (r14 * r5);
        goto L30
    L33:
        r10 = false;
        goto L11
    L34:
        r9 = false;
    L5:
        super.onMeasure(r12, r13);
    }

    public TE(PB r3, C3780Yn r4) {
        this.A00 = r3;
        super(r4);
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    private int A01(int r3, int r4, int r5) {
        int specMode = View.MeasureSpec.getMode(r5);
        int result = View.MeasureSpec.getSize(r5);
        switch(specMode) {
            case -2147483648: goto L10;
            case 0: goto L9;
            case 1073741824: goto L8;
            default: goto L4;
        };
    L4:
        return r3;
    L8:
        return result;
    L9:
        return Math.min(r3, r4);
    L10:
        return Math.min(Math.min(r3, result), r4);
    }

    @Override // com.facebook.ads.redexgen.X.NY
    public final WebChromeClient A0D() {
        return new P6(this.A00, null);
    }

    @Override // com.facebook.ads.redexgen.X.NY
    public final WebViewClient A0E() {
        return new P7(this.A00, null);
    }

    private int getDynamicWebViewHeight() {
        return PB.A01(this.A00).A0V().optInt(A03(0, 32, 19));
    }

    private int getDynamicWebViewWidth() {
        return PB.A01(this.A00).A0V().optInt(A03(32, 31, 26));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent r2) {
        if (PB.A06(this.A00) == null) goto L6;
        PB.A06(this.A00).ADL(this, r2);
    L6:
        return super.onTouchEvent(r2);
    }
}
