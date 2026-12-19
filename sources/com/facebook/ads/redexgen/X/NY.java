package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class NY extends WebView {
    public static byte[] A01;
    public static String[] A02;
    public static final String A03 = null;
    public boolean A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ LocationRequest.PRIORITY_NO_POWER);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{87, 112, 120, 125, 116, 117, 49, 101, 126, 49, 120, 127, 120, 101, 120, 112, 125, 120, 107, 116, 49, 82, 126, 126, 122, 120, 116, 92, 112, 127, 112, 118, 116, 99, Utf8.REPLACEMENT_BYTE, 92, 93, 43, 104, 121, 106, 120, 99, 110, 111, 27, 16, 7, 16, 2, 18, 3, 24, 1, 5, 75, 82, 64, 71, 122, 83, 76, 64, 82};
    }

    public abstract WebChromeClient A0D();

    public abstract WebViewClient A0E();

    static {
        A02 = new String[]{"wCfyxoFTZ1jJ20JoleL2PfrggSS6BF65", "Rc2rUHoB5tN3gwl7phNiRTFEm74RUGaD", "k3E8g92vqjz0P264LqfNkGJlcmiFj3XN", "5IFC", "4VKGug1amLvDa4cy8fz1MnlZuIkeI9i2", "ilhy", "oZlIL0UAu4uBBRacqgrbUbhUTaUcQiCc", "IlF4AsfZVSat8w0D1JV7TLHsmvDiF9Hf"};
        A01();
        A03 = NY.class.getSimpleName();
    }

    public NY(Activity r1, C3780Yn r2) {
        super(r1);
        A03(r2);
    }

    public NY(C3780Yn r1) {
        super(r1);
        A03(r1);
    }

    public static void A02(int r5) {
        C3779Ym context = AbstractC31077e.A00();
        if (context == null) goto L6;
        AnonymousClass89 r4 = context.A07();
        C8B r3 = new C8B(A00(35, 10, 98));
        r4.A9a(A00(56, 8, 76), r5, r3);
        return;
    }

    private void A03(C31087f r7) {
        setWebChromeClient(A0D());
        setWebViewClient(A0E());
        AbstractC3489Ne.A04(this);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT < 17) goto L10;
        WebSettings r5 = getSettings();
        String[] r2 = A02;
        String r1 = r2[5];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L7;
        String[] r3 = A02;
        r3[5] = "3VK0";
        r3[3] = "3PNm";
        r5.setMediaPlaybackRequiresUserGesture(false);
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (r7.A04().A8z() == true) goto L12;
    L14:
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        if (Build.VERSION.SDK_INT < 21) goto L21;
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);     // Catch: Exception -> L17
        return;
    L17:
        Log.w(A03, A00(0, 35, 120));
        return;
    L21:
        return;
    L12:
        if (Build.VERSION.SDK_INT < 19) goto L14;
        setWebContentsDebuggingEnabled(true);
        goto L14
    }

    private void A04(String r5) {
        loadUrl(A00(45, 11, 24) + r5);
    }

    public final void A05(String r3) {
    L6:
        A04(r3);
        return;
    L3:
        if (Build.VERSION.SDK_INT < 19) goto L5;
        evaluateJavascript(r3, null);     // Catch: IllegalStateException -> L6
    L8:
        return;
    L5:
        A04(r3);     // Catch: IllegalStateException -> L6
        goto L8
    }

    public final boolean A06() {
        return this.A00;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.A00 = true;
        super.destroy();
    }
}
