package com.bytedance.sdk.openadsdk.core.widget.pvs;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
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
import androidx.annotation.RequiresApi;
import com.applovin.impl.adview.g0;
import com.applovin.impl.adview.h0;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.Wyp;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.mnm;
import com.bytedance.sdk.openadsdk.icD.qh;
import com.bytedance.sdk.openadsdk.utils.bNS;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends SSWebView.pvs {
    private static final HashSet<String> mnm = null;
    private JSONObject IP;
    protected final Context Jd;
    private com.bytedance.sdk.openadsdk.common.icD Ju;
    protected boolean Mxy;
    protected final String NB;
    private Wyp Wyp;
    private cR bNS;
    private String icD;
    private boolean kj;
    private final boolean pvs;
    private Map<String, Object> qh;
    protected qh sUS;
    protected boolean so;
    protected final CvL vG;
    protected boolean yiw;

    static {
        HashSet<String> r0 = new HashSet();
        mnm = r0;
        r0.add("png");
        r0.add("ico");
        r0.add("jpg");
        r0.add("gif");
        r0.add("svg");
        r0.add("jpeg");
    }

    public NB(Context r7, CvL r8, String r9, com.bytedance.sdk.openadsdk.common.icD r10, qh r11, boolean r12) {
        this(r7, r8, r9, r11, r12);
        this.Ju = r10;
    }

    public NB(Context r2, CvL r3, String r4, qh r5, boolean r6) {
        this.yiw = true;
        this.so = true;
        this.Jd = r2;
        this.vG = r3;
        this.NB = r4;
        this.sUS = r5;
        this.pvs = r6;
    }

    protected static String Jd(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r1 = r3.lastIndexOf(46);
        if (r1 >= 0) goto L8;
    L17:
        return null;
    L8:
        if (r1 == (r3.length() - 1)) goto L17;
        String r4 = r3.substring(r1);
        if (r4 != null) goto L14;
        return null;
    L14:
        if (mnm.contains(r4.toLowerCase(Locale.getDefault())) == false) goto L17;
        return "image/".concat(r4);
    }

    private boolean NB(String r2) {
        if (mnm.yiw(this.bNS) == true) goto L7;
        return false;
    L7:
        return TextUtils.equals(this.bNS.zn(), r2);
    }

    private void pvs(String r2, String r3) {
        if (NB(r2) == true) goto L7;
        if ("market".equals(r2) == true) goto L7;
    L13:
        this.Wyp = null;
        this.IP = null;
        return;
    L7:
        if (this.Wyp != null) goto L11;
        if (this.IP == null) goto L13;
    L11:
        if (icD(r3) == false) goto L13;
        icD();
        goto L13
    }

    public void icD() {
        if (TextUtils.isEmpty(this.icD) == false) goto L5;
        return;
    L5:
        if (mnm.sUS(this.bNS) == true) goto L7;
        return;
    L7:
        if (this.kj == true) goto L20;
        Wyp r3 = this.Wyp;
        if (r3 == null) goto L13;
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click", this.bNS, r3, this.icD, true, this.qh, 1);
        this.kj = true;
        return;
    L13:
        JSONObject r1 = this.IP;
        if (r1 == null) goto L19;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.bNS, this.icD, "click", r1);
        this.kj = true;
        return;
    L19:
        return;
    }

    public boolean icD(String r8) {
        if (this.Jd != null) goto L5;
        return false;
    L5:
        cR r0 = this.bNS;
        String r2 = "";
        if (r0 != null) goto L8;
    L10:
        String r1 = "";
    L12:
        if (com.com.bytedance.overseas.sdk.pvs.pvs.pvs(r8, this.Jd, this.icD, this.bNS, null) == false) goto L14;
        return true;
    L14:
        if (com.com.bytedance.overseas.sdk.pvs.pvs.pvs(this.bNS, r2, this.Jd, this.icD, null) == false) goto L16;
        return true;
    L16:
        if (com.com.bytedance.overseas.sdk.pvs.icD.pvs(this.Jd, r1, r2, this.icD, this.bNS) == true) goto L22;
        return false;
    L22:
        return true;
    L8:
        if (r0.Ca() == null) goto L10;
        r2 = this.bNS.Ca().vG();
        r1 = this.bNS.Ca().pvs();
        goto L12
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView r1, String r2) {
        super.onLoadResource(r1, r2);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r3, String r4) {
        qh r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, this.pvs);
    L5:
        com.bytedance.sdk.openadsdk.common.icD r1 = this.Ju;
        if (r1 == null) goto L8;
        r1.icD(r3, r4, this.pvs);
    L8:
        super.onPageFinished(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        super.onPageStarted(r3, r4, r5);
        qh r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, r5, this.pvs);
    L5:
        com.bytedance.sdk.openadsdk.common.icD r6 = this.Ju;
        if (r6 == null) goto L9;
        r6.vG(r3, r4, this.pvs);
    L9:
        if (this.so == true) goto L11;
        return;
    L11:
        if (this.Mxy == true) goto L15;
        this.Mxy = true;
        vG.pvs(this.Jd).pvs(true).icD(r3.getSettings().getBuiltInZoomControls()).pvs(r3);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r9, int r10, String r11, String r12) {
        super.onReceivedError(r9, r10, r11, r12);
        if (Build.VERSION.SDK_INT < 23) goto L6;
        return;
    L6:
        if (this.sUS == null) goto L15;
        if (r9 == null) goto L12;
        if (r12 == null) goto L12;
        if (r12.equals(r9.getUrl()) == false) goto L12;
        boolean r7 = true;
    L13:
        this.sUS.pvs(r9, r10, r11, r12, Jd(r12), r7);
        return;
    L12:
        r7 = false;
        goto L13
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView r10, WebResourceRequest r11, WebResourceError r12) {
        super.onReceivedError(r10, r11, r12);
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        return;
    L6:
        if (this.sUS == null) goto L21;
        if (r12 == null) goto L22;
        Uri r0 = r11.getUrl();
        String r1 = "";
        if (r0 == null) goto L11;
        String r6 = r0.toString();
    L12:
        Map<String, String> r2 = r11.getRequestHeaders();
        if (r2.containsKey("accept") == false) goto L15;
        r1 = r2.get("accept");
    L15:
        String r7 = r1;
        if (r11.isForMainFrame() == false) goto L18;
        boolean r8 = true;
    L19:
        this.sUS.pvs(r10, g0.a(r12), String.valueOf(h0.a(r12)), r6, r7, r8);
        return;
    L18:
        r8 = false;
        goto L19
    L11:
        r6 = "";
        goto L12
    L22:
        return;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView r10, WebResourceRequest r11, WebResourceResponse r12) {
        super.onReceivedHttpError(r10, r11, r12);
        if (this.sUS == null) goto L18;
        if (r12 == null) goto L19;
        Uri r0 = r11.getUrl();
        String r1 = "";
        if (r0 == null) goto L8;
        String r6 = r0.toString();
    L9:
        Map<String, String> r2 = r11.getRequestHeaders();
        if (r2.containsKey("accept") == false) goto L12;
        r1 = r2.get("accept");
    L12:
        String r7 = r1;
        if (r11.isForMainFrame() == false) goto L15;
        boolean r8 = true;
    L16:
        this.sUS.pvs(r10, r12.getStatusCode(), String.valueOf(r12.getReasonPhrase()), r6, r7, r8);
        return;
    L15:
        r8 = false;
        goto L16
    L8:
        r6 = "";
        goto L9
    L19:
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r10, SslErrorHandler r11, SslError r12) {
        if (r11 == null) goto L7;
        r11.cancel();     // Catch: Throwable -> L5
    L7:
        if (this.sUS == null) goto L19;
        int r13 = 0;
        String r0 = "SslError: unknown";
        String r1 = null;
        if (r12 != null) goto L15;
    L12:
        String r6 = r1;
        qh r2 = this.sUS;
        r2.pvs(r10, r13, r0, r6, Jd(r6), true);
        return;
    L15:
        r13 = r12.getPrimaryError();     // Catch: Throwable -> L14
        r0 = "SslError: ".concat(String.valueOf(r12));     // Catch: Throwable -> L14
        r1 = r12.getUrl();     // Catch: Throwable -> L14
        goto L12
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView.pvs, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        com.bytedance.sdk.component.adexpress.NB.NB.pvs().icD();     // Catch: Exception -> L5
    L4:
        return super.onRenderProcessGone(r2, r3);
    }

    public void pvs(Wyp r1) {
        this.Wyp = r1;
    }

    public void pvs(cR r1) {
        this.bNS = r1;
    }

    public void pvs(String r1) {
        this.icD = r1;
    }

    public void pvs(Map<String, Object> r1) {
        this.qh = r1;
    }

    public void pvs(JSONObject r1) {
        this.IP = r1;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public WebResourceResponse shouldInterceptRequest(WebView r1, WebResourceRequest r2) {
        return super.shouldInterceptRequest(r1, r2);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r3, String r4) {
        qh r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.icD(r3, r4, this.pvs);
    L5:
        com.bytedance.sdk.openadsdk.common.icD r1 = this.Ju;
        if (r1 == null) goto L9;
        r1.pvs(r3, r4);
    L9:
        return super.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r5, String r6) {
        qh r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs(r6, this.pvs);
    L5:
        com.bytedance.sdk.openadsdk.common.icD r1 = this.Ju;
        if (r1 == null) goto L34;
        r1.pvs(r5, r6, this.pvs);
    L34:
        Uri r2 = Uri.parse(r6);     // Catch: Throwable -> L24
        String r3 = r2.getScheme().toLowerCase();     // Catch: Throwable -> L24
        if ("bytedance".equals(r3) == false) goto L14;
        bNS.pvs(r2, this.vG);     // Catch: Throwable -> L24
        return true;
    L14:
        if (vG(r6) == false) goto L17;
        return true;
    L17:
        if (com.bytedance.sdk.component.utils.mnm.pvs(r6) == true) goto L30;
        if (mnm.yiw(this.bNS) == false) goto L32;
        pvs(r3, r6);     // Catch: Throwable -> L24
        return true;
    L32:
        Intent r7 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L31
        r7.setData(r2);     // Catch: Throwable -> L31
        r7.addFlags(268435456);     // Catch: Throwable -> L31
        this.Jd.startActivity(r7);     // Catch: Throwable -> L31
    L23:
        return true;
    L30:
        return super.shouldOverrideUrlLoading(r5, r6);
    L24:
        CvL r4 = this.vG;
        if (r4 == null) goto L30;
        if (r4.Jd() == false) goto L30;
        return true;
    }

    public boolean vG(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L21;
        return false;
    L21:
        Uri r6 = Uri.parse(r5);     // Catch: Throwable -> L20
        if ("play.google.com".equals(r6.getHost()) == false) goto L19;
        if (mnm.yiw(this.bNS) == true) goto L10;
    L14:
        Intent r0 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L20
        if ((this.Jd instanceof Activity) == true) goto L17;
        r0.addFlags(268435456);     // Catch: Throwable -> L20
    L17:
        r0.setData(r6);     // Catch: Throwable -> L20
        r0.setPackage("com.android.vending");     // Catch: Throwable -> L20
        this.Jd.startActivity(r0);     // Catch: Throwable -> L20
        icD();     // Catch: Throwable -> L20
        this.IP = null;     // Catch: Throwable -> L20
        this.Wyp = null;     // Catch: Throwable -> L20
        return true;
    L10:
        if (this.IP != null) goto L14;
        if (this.Wyp != null) goto L14;
        return true;
    L19:
        return false;
    }
}
