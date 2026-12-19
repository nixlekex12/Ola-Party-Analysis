package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NV extends WebViewClient {
    public static byte[] A05;
    public NR A00;
    public WeakReference<NT> A01;
    public final WeakReference<C3780Yn> A02;
    public final WeakReference<NS> A03;
    public final WeakReference<NO> A04;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 97);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{54, 55, 68, 74, 73, 15, 55, 65, 54, 67, 64, 39, 52, 37, 39, 41, 58, 47, 60, 47, 58, Utf8.REPLACEMENT_BYTE, 51, 64, 54, 68, 65, 59, 54, 0, 59, 64, 70, 55, 64, 70, 0, 51, 53, 70, 59, 65, 64, 0, 40, 27, 23, 41, 9, 22, 12, 26, 23, 17, 12, -42, 17, 22, 28, 13, 22, 28, -42, 11, 9, 28, 13, 15, 23, 26, 33, -42, -22, -6, -9, -1, -5, -23, -22, -12, -19, 7, 23, 20, 28, 24, 10, 23, 4, 11, 6, 17, 17, 7, 6, 8, 16, 4, 26, 23, 17, -54, -57, -38, -57, 49, 54, 60, 45, 54, 60, -36, -39, -45, -95, -121, -30, -48, -51, -54, -31, -44, -48, -30};
    }

    public NV(WeakReference<C3780Yn> r3, WeakReference<NS> r4, WeakReference<NO> r5) {
        this.A00 = new U2();
        this.A02 = r3;
        this.A03 = r4;
        this.A04 = r5;
        this.A01 = new WeakReference(null);
    }

    private void A02(String r7, C3780Yn r8) {
        r8.A07().A9a(A00(11, 11, 101), C8A.A09, new C8B(A00(111, 5, 6) + r7));
    }

    private boolean A03(WebView r14, String r15) {
        String r4 = A00(116, 8, 10);
        C3780Yn r5 = this.A02.get();
        if (r5 != null) goto L6;
        return false;
    L6:
        if (U1.A0B() == false) goto L13;
        if (TextUtils.isEmpty(r15) == false) goto L10;
    L11:
        return true;
    L10:
        if (A00(0, 11, 116).equals(r15) == true) goto L11;
    L13:
        if (this.A00.A9D(r15) == true) goto L72;
        return true;
    L72:
        Uri uri = AbstractC3431Ky.A00(r15);     // Catch: SecurityException -> L69
        String r2 = uri.getScheme();
        boolean r11 = C3369Ih.A0w(r5);     // Catch: Exception -> L66
        String r10 = A00(48, 33, 71);
        String r1 = A00(22, 26, 113);
        String r8 = A00(LocationRequest.PRIORITY_NO_POWER, 6, 103);
        if (r11 == false) goto L49;
        if (U1.A06().contains(r2) == false) goto L23;
    L47:
        return false;
    L23:
        if (A00(101, 4, 5).equals(r2) == true) goto L47;
        if (r8.equalsIgnoreCase(r2) == false) goto L31;
        Intent r7 = Intent.parseUri(r15, 1);     // Catch: Exception -> L66
        r7.setComponent(null);     // Catch: Exception -> L66
        r7.setSelector(null);     // Catch: Exception -> L66
    L28:
        r7.addCategory(r10);     // Catch: Exception -> L66
        if (Build.VERSION.SDK_INT < 30) goto L32;
        r7.setFlags(268436480);     // Catch: Exception -> L66
    L75:
        if (C3418Kj.A0C(r5, r7) == true) goto L36;
        A02(r15, r5);     // Catch: C3416Kh -> L37 Exception -> L66
    L36:
        return true;
    L38:
        if (r8.equals(r2) == false) goto L45;
        String r3 = r7.getStringExtra(A00(81, 20, 68));     // Catch: Exception -> L66
        if (TextUtils.isEmpty(r3) == true) goto L45;
        if (C3418Kj.A0C(r5, new Intent(r1, AbstractC3431Ky.A00(r3))) == true) goto L44;
        A02(r15, r5);     // Catch: Exception -> L66
    L44:
        return true;
    L45:
        C8B r6 = new C8B(A00(111, 5, 6) + r15);     // Catch: Exception -> L66
        r6.A05(1);     // Catch: Exception -> L66
        r5.A07().A9b(A00(11, 11, 101), C8A.A06, r6);     // Catch: Exception -> L66
        return true;
    L32:
        r7.setFlags(268435456);     // Catch: Exception -> L66
        goto L75
    L31:
        r7 = new Intent(r1, uri);     // Catch: Exception -> L66
        goto L28
    L49:
        if (U1.A0B() == false) goto L59;
        if (r8.equalsIgnoreCase(r2) == false) goto L59;
        Intent r9 = Intent.parseUri(r15, 1);     // Catch: Exception -> L66
        r9.addCategory(r10);     // Catch: Exception -> L66
        r9.setComponent(null);     // Catch: Exception -> L66
        r9.setSelector(null);     // Catch: Exception -> L66
        if (r5.getPackageManager().resolveActivity(r9, 65536) != null) goto L55;
    L68:
        return false;
    L55:
        if (C3418Kj.A0C(r5, r9) == false) goto L68;
        r14.goBack();     // Catch: Exception -> L66
        return true;
    L59:
        if (U1.A0B() == false) goto L63;
        if (LH.A04(r15) == false) goto L63;
    L65:
        return C3418Kj.A0C(r5, new Intent(r1, uri));
    L63:
        if (U1.A06().contains(r2) == true) goto L68;
    L66:
        e = move-exception;
        r5.A07().A9b(r4, C8A.A2b, new C8B(e));
        r5.A0E().A8k(e.toString());
    L69:
        e = move-exception;
        r5.A07().A9b(r4, C8A.A2b, new C8B(e));
        return true;
    }

    public static /* synthetic */ boolean A04(String r0) {
        return true;
    }

    public final void A05(NR r1) {
        this.A00 = r1;
    }

    public final void A06(WeakReference<NT> r1) {
        this.A01 = r1;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r3, String r4) {
        super.onPageFinished(r3, r4);
        NO timingLogger = this.A04.get();
        if (timingLogger == null) goto L5;
        timingLogger.A03();
    L5:
        NS r0 = this.A03.get();
        if (r0 == null) goto L8;
        r0.ACT(r4);
    L8:
        NT r1 = this.A01.get();
        if (r1 == null) goto L12;
        r1.AAv(r3.canGoBack());
        r1.ABZ(r3.canGoForward());
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r2, String r3, Bitmap r4) {
        super.onPageStarted(r2, r3, r4);
        NS listener = this.A03.get();
        if (listener == null) goto L6;
        listener.ACV(r3);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r6, int r7, String r8, String r9) {
        super.onReceivedError(r6, r7, r8, r9);
        C3780Yn r3 = this.A02.get();
        if (r3 == null) goto L6;
        StringBuilder r4 = new StringBuilder();
        String r2 = A00(0, 0, 27);
        String errorMessage = LH.A01(r7, r4.append(r2).append(r8).toString(), r2 + r9);
        r3.A0E().A8h(errorMessage);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r8, WebResourceRequest r9, WebResourceError r10) {
        super.onReceivedError(r8, r9, r10);
        C3780Yn r4 = this.A02.get();
        if (r4 == null) goto L6;
        int r5 = r10.getErrorCode();
        StringBuilder r6 = new StringBuilder();
        String r3 = A00(0, 0, 27);
        String errorMessage = LH.A01(r5, r6.append(r3).append(r10.getDescription()).toString(), r3 + r9.getUrl());
        r4.A0E().A8h(errorMessage);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView r2, WebResourceRequest r3, WebResourceResponse r4) {
        super.onReceivedHttpError(r2, r3, r4);
        C3780Yn context = this.A02.get();
        if (context == null) goto L6;
        context.A0E().A8i();
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView r2, SslErrorHandler r3, SslError r4) {
        super.onReceivedSslError(r2, r3, r4);
        C3780Yn context = this.A02.get();
        if (context == null) goto L6;
        context.A0E().A8j();
        return;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        NY.A02(C8A.A2c);
        NS listener = this.A03.get();
        if (listener == null) goto L7;
        listener.ACs();
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r2, WebResourceRequest r3) {
        return A03(r2, r3.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r2, String r3) {
        return A03(r2, r3);
    }
}
