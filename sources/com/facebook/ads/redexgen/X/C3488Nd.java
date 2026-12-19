package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3488Nd extends WebViewClient {
    public static byte[] A0B;
    public static String[] A0C;
    public Date A00;
    public boolean A01;
    public final C3780Yn A02;
    public final WeakReference<C3659Ts> A03;
    public final WeakReference<InterfaceC3486Nb> A04;
    public final WeakReference<AtomicBoolean> A05;
    public final WeakReference<C3439Lg> A06;
    public final WeakReference<RE> A07;
    public final AtomicInteger A08;
    public final AtomicReference<String> A09;
    public final boolean A0A;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 74);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0B = new byte[]{92, 126, 124, 119, 122, 50, 92, 112, 113, 107, 109, 112, 115, 83, 114, 121, 126, 114, 115, 55, 4, 19, 30, 7, 19, 6, 27, 28, 21, 82, 39, 32, 59, 82, 34, 19, 6, 26, 82, 20, 29, 0, 82, 52, 27, 30, 23, 82, 51, 17, 17, 23, 1, 1, 82, 71, 122, 118, 112, 99, 34, 102, 99, 118, 99, 56, 34, 53, 41, 41, 45, 93, 56, 15, 15, 18, 15, 53, 14, 19, 1, 6, 5, 64, 50, 5, 17, 21, 5, 19, 20, 64, 6, 15, 18, 64, 38, 9, 12, 5, 64, 33, 3, 3, 5, 19, 19, 64, 49, 10, 23, 5, 2, 1, 68, 54, 1, 21, 17, 1, 23, 16, 68, 2, 11, 22, 68, 34, 13, 8, 1, 68, 37, 7, 7, 1, 23, 23, 68, 0, 1, 10, 13, 1, 0, 98, 99, 104, 111, 99, 98, 89, 115, 116, 111, 89, 118, 103, 114, 110, 33, 54, 54, 43, 54, 27, 39, 43, 32, 33, 16, 7, 7, 26, 7, 42, 17, 16, 6, 22, 7, 28, 5, 1, 28, 26, 27, 40, 47, 56, 39, 45, 33, 32, 96, 39, 45, 33, 126, 113, 116, 125, 99, 121, 85, 125, 111, 104, 85, 120, 111, 121, 101, 127, 120, 105, 111, 85, 111, 120, 120, 101, 120, 102, 101, 107, 110, 99, 100, 109, 85, 126, 99, 103, 111, 85, 99, 100, 85, 103, 99, 102, 102, 99, 121, 18, 25, 8, 70, 70, 57, 46, 46, 35, 57, 49, 44, 40, 37, 35, 46, 57, 47, 44, 51, 50, 47, 57, 2, 3, 65, 31, 24, 3, 30, 9, 58, 45, 57, 61, 45, 59, 60, 23, 33, 44, 29, 12, 17, 29, 70, 25, 5, 8, 0, 7, 6, 17, 28, 25, 20, 47, 0, 17, 4, 24, 29, 15, 8, 53, 28, 3, 15, 29};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0A(String r2, List<String> r3) {
        String r4 = r2.toLowerCase(Locale.getDefault());
        Iterator<String> r1 = r3.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        if (r4.startsWith(r1.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    static {
        A0C = new String[]{"dutFbLT0SJ7F8tp2omMpyLiOAYVHs", "eQZAVGISCoayl61p0XGnY6zF77MwgQ", "oGFUl4XXjxY0ysGh9uHTM5Bs0jmGzYfS", "nw1FzUJk4sGWtK2y2h7dLK31U1IoYOTN", "MQohGS04hBsrr", "rz5lEB2hDVgjaI0SM6Y5mQ12Lmz2ba", "Gakm8d7sZsS0Gn2hVSl3GYNL92Z8TRo6", "Ty7sQNcmLenaFb4R0BQbvtPuiVx7Fgst"};
        A02();
    }

    public C3488Nd(C3780Yn r2, WeakReference<InterfaceC3486Nb> r3, WeakReference<RE> r4, WeakReference<C3439Lg> r5, WeakReference<AtomicBoolean> checkAssetsByJavascriptBridge, WeakReference<C3659Ts> r7, AtomicInteger r8, AtomicReference<String> requestId, boolean r10) {
        this.A01 = false;
        this.A02 = r2;
        this.A04 = r3;
        this.A07 = r4;
        this.A06 = r5;
        this.A05 = checkAssetsByJavascriptBridge;
        this.A03 = r7;
        this.A08 = r8;
        this.A09 = requestId;
        this.A0A = r10;
    }

    private WebResourceResponse A00() {
        return new WebResourceResponse(A01(286, 10, 35), StandardCharsets.UTF_8.name(), 403, A01(13, 6, 93), Collections.singletonMap(A01(0, 13, 85), A01(268, 8, 38)), new ByteArrayInputStream(A01(13, 6, 93).getBytes()));
    }

    private void A03(int r9, CharSequence r10, long r11) {
        JSONObject r2 = new JSONObject();
        if (r10 == null) goto L5;
        boolean r4 = true;
    L10:
        r2.put(A01(160, 10, 14), r9);     // Catch: JSONException -> L9
        r2.put(A01(170, 17, 63), r10);     // Catch: JSONException -> L9
        r2.put(A01(202, 21, 64), r4);     // Catch: JSONException -> L9
        r2.put(A01(223, 22, 64), r11);     // Catch: JSONException -> L9
        r2.put(A01(276, 10, 2), this.A09.get());     // Catch: JSONException -> L9
    L7:
        this.A02.A07().A9a(A01(306, 8, 32), C8A.A2d, new C8B(AdErrorType.WEB_VIEW_FAILED_TO_LOAD.getDefaultErrorMessage(), A01(55, 12, 72) + r2.toString()));
        return;
    L5:
        r4 = false;
        goto L10
    }

    private void A04(int r5, String r6) {
        if (A01(245, 23, 54).equals(r6) == false) goto L6;
        this.A02.A0E().AH5();
        return;
    L6:
        this.A02.A0E().AH6(r5, r6);
        Date finishTime = new Date();
        long r2 = finishTime.getTime();
        Date finishTime2 = this.A00;
        A03(r5, r6, r2 - finishTime2.getTime());
        if (this.A04.get() == null) goto L10;
        this.A04.get().ABW(r5, r6);
        return;
    }

    private final void A05(WebResourceRequest r6, WebResourceResponse r7) {
        if (r6.getUrl().toString().toLowerCase(Locale.US).contains(A01(187, 11, 4)) == false) goto L5;
        return;
    L5:
        this.A02.A0E().AHA(r7.getStatusCode(), LH.A01(r7.getStatusCode(), A01(67, 10, 55), A01(0, 0, 49) + r6.getUrl()));
    }

    public static /* synthetic */ void A06(C3488Nd r0, int r1, String r2) {
        r0.A04(r1, r2);
    }

    private void A07(String r9, String r10) {
        JSONObject r7 = new JSONObject();
        r7.put(A01(145, 15, 76), r9);     // Catch: JSONException -> L8
        r7.put(A01(296, 10, 58), r10);     // Catch: JSONException -> L8
        r7.put(A01(276, 10, 2), this.A09.get());     // Catch: JSONException -> L8
    L4:
        C3780Yn r0 = this.A02;
        if (r0 == null) goto L11;
        r0.A07().A9a(A01(306, 8, 32), C8A.A2a, new C8B(AdErrorType.WEB_VIEW_CACHE_FILE_WAS_DENIED.getDefaultErrorMessage(), A01(55, 12, 72) + r7.toString()));
        return;
    }

    private boolean A08(Uri r8) {
        String r4 = r8.getPath();
        String r5 = r8.getScheme();
        if (r4 == null) goto L19;
        if (r5 == null) goto L19;
        String r3 = A01(198, 4, 82);
        String path = A0C[4];
        if (path.length() == 8) goto L24;
        A0C[6] = "e0NZ0IpncKNbspdHVbaE77hYKi1pXgCT";
        if (r5.equals(r3) == false) goto L19;
        if (BuildConfigApi.isDebug() == false) goto L12;
        StringBuilder r6 = new StringBuilder();
        String path2 = A01(19, 36, 56);
        r6.append(path2).append(r4).toString();
    L12:
        List<String> r7 = C30856c.A09(this.A02);
        boolean r9 = A0A(r4, r7);
        if (r9 == false) goto L15;
    L18:
        return r9;
    L15:
        if (BuildConfigApi.isDebug() == false) goto L17;
        StringBuilder r10 = new StringBuilder();
        String path3 = A01(77, 31, 42);
        r10.append(path3).append(r4).toString();
    L17:
        String r11 = C3659Ts.A03();
        String path4 = A01(108, 37, 46);
        Log.w(r11, path4);
        String path5 = r7.toString();
        A07(r4, path5);
    L24:
        throw new RuntimeException();
    L19:
        String scheme = A0C[7];
        if (scheme.charAt(29) == 'S') goto L24;
        A0C[2] = "yXDUwGubOAV6buqiBYARa4GXiUTiAdtJ";
        return true;
    }

    public static /* synthetic */ boolean A09(C3488Nd r0) {
        return r0.A01;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r4, String r5) {
        C0S r2 = this.A02.A0E();
        if (this.A03.get() == null) goto L14;
        boolean r0 = true;
    L5:
        r2.AH7(r0);
        if (this.A03.get() != null) goto L8;
    L12:
        this.A01 = true;
        return;
    L8:
        if (this.A05.get() == null) goto L12;
        if (this.A05.get().get() == true) goto L12;
        this.A03.get().A0F();
        goto L12
    L14:
        r0 = false;
        goto L5
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r5, String r6, Bitmap r7) {
        super.onPageStarted(r5, r6, r7);
        this.A02.A0E().AH8();
        this.A00 = new Date();
        new Handler().postDelayed(new C3660Tt(this), this.A08.get());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r2, int r3, String r4, String r5) {
        this.A01 = true;
        A04(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r6, WebResourceRequest r7, WebResourceError r8) {
        boolean r3 = C3369Ih.A0u(this.A02);
        String r4 = A01(0, 0, 49);
        if (r3 == false) goto L5;
    L6:
        this.A01 = true;
        A04(r8.getErrorCode(), r4 + r8.getDescription());
        return;
    L5:
        if (r7.isForMainFrame() == true) goto L6;
        this.A02.A0E().AH9(LH.A01(r8.getErrorCode(), r4 + r8.getDescription(), r4 + r7.getUrl()));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView r1, WebResourceRequest r2, WebResourceResponse r3) {
        super.onReceivedHttpError(r1, r2, r3);
        A05(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView r2, SslErrorHandler r3, SslError r4) {
        this.A02.A0E().AHB();
        r3.cancel();
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        NY.A02(C8A.A2Z);
        InterfaceC3486Nb adWebViewListener = this.A04.get();
        if (adWebViewListener == null) goto L7;
        adWebViewListener.ADj();
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        Uri r1 = r4.getUrl();
        if (this.A0A == false) goto L9;
        if (A08(r1) == true) goto L9;
        WebResourceResponse r0 = A00();
        A05(r4, r0);
        return r0;
    L9:
        return super.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r4, String r5) {
        if (this.A04.get() == null) goto L7;
        this.A04.get().AB4(r5, new C3493Ni().A03(this.A07.get()).A02(this.A06.get()).A05());
        return true;
    L7:
        return true;
    }
}
