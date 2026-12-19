package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class P7 extends WebViewClient {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ PB A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{3, 4, 18, 2, 17, 8, 15, 19, 8, 14, 13, -11, -6, -11, -44, 3, -14, 4, -7, 13, 26, 26, 23, 26, -21, 23, 12, 13, 48, 43, 64, 51, 45, 57, 56, -8, 51, 45, 57, 39, 51, 51, 47, 30, 36, 49, 49, 46, 49, 71, 73, 64, 70, 73, 64, 75, 80, -4, -7, -13};
    }

    static {
        A02 = new String[]{"hfMJ0frXuRQdVVGg5HhbkedMp84qvG2m", "353suYezQm1X4xGGmKd", "JSegO1TQToLz4SD5sG2", "wzs2neDsiDlXGMSMfb3", "O6PuLNBrYuNMqKQgURK12L6N", "9iUPqfJGnhoj94eJuJeS1Wm6njk1Rmvr", "BdwoSzPq3MvWa04biSMwYNzp8DFOBLqT", "enVVpEgx3aC4K8YdK2hdvlOQVko"};
        A01();
    }

    public P7(PB r1) {
        this.A00 = r1;
    }

    public /* synthetic */ P7(PB r1, P4 r2) {
        this(r1);
    }

    private void A02(int r5, String r6, String r7, boolean r8) {
        if (r8 == false) goto L4;
        this.A00.A0S();
    L4:
        PB.A04(this.A00).A04(J9.A0Q, null);
        JSONObject r3 = new JSONObject();
        r3.put(A00(19, 9, 44), r5);     // Catch: JSONException -> L8
        r3.put(A00(0, 11, 35), r6);     // Catch: JSONException -> L8
        r3.put(A00(57, 3, 11), r7);     // Catch: JSONException -> L8
    L6:
        String r2 = r3.toString();
        PB.A03(this.A00).A0E().A5P(r2);
        PB.A05(this.A00).A04(C8A.A16, r2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r4, String r5) {
        PB.A04(this.A00).A04(J9.A0R, null);
        PB.A03(this.A00).A0E().A5Q(C3438Lf.A01(PB.A00(this.A00)));
        this.A00.A0S();
        PB.A0J(this.A00, true);
        PB.A0G(this.A00);
        if (PB.A07(this.A00) == null) goto L6;
        PB.A07(this.A00).ADk();
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, int r4, String r5, String r6) {
        super.onReceivedError(r3, r4, r5, r6);
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        A02(r4, r5, r6, true);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r7, WebResourceRequest r8, WebResourceError r9) {
        super.onReceivedError(r7, r8, r9);
        int r4 = r9.getErrorCode();
        StringBuilder r5 = new StringBuilder();
        String r3 = A00(0, 0, 48);
        A02(r4, r5.append(r3).append(r9.getDescription()).toString(), r3 + r8.getUrl(), true);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView r7, WebResourceRequest r8, WebResourceResponse r9) {
        super.onReceivedHttpError(r7, r8, r9);
        if (r8.getUrl().toString().toLowerCase(Locale.US).contains(A00(28, 11, 78)) == false) goto L5;
        return;
    L5:
        if (r9 == null) goto L9;
        int r5 = r9.getStatusCode();
    L7:
        A02(r5, A00(39, 10, 67), A00(0, 0, 48) + r8.getUrl(), false);
        return;
    L9:
        r5 = -1;
        goto L7
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r5, RenderProcessGoneDetail r6) {
        JSONObject r3 = new JSONObject();
        r3.put(A00(11, 8, 21), r6.didCrash());     // Catch: JSONException -> L13
        r3.put(A00(49, 8, 91), r6.rendererPriorityAtExit());     // Catch: JSONException -> L13
    L4:
        String message = r3.toString();
        PB.A03(this.A00).A0E().A5L(message);
        PC.A04(PB.A01(this.A00).A0S());
        if (PB.A08(this.A00) == null) goto L16;
        PA r4 = PB.A08(this.A00);
        String[] r2 = A02;
        String message2 = r2[1];
        String r0 = r2[2];
        if (message2.length() != r0.length()) goto L9;
        A02[0] = "kv0KfCNN1XAdbICEJBZwu3dTiw7XNBbg";
        r4.ACl();
        return true;
    L9:
        throw new RuntimeException();
    L16:
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView r5, WebResourceRequest r6) {
        return PP.A00(PB.A03(this.A00), PB.A02(this.A00), r6, PB.A09(this.A00), PB.A01(this.A00).A0f());
    }
}
