package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class mnm implements com.bytedance.sdk.openadsdk.Mxy.yiw {
    private ImageView Jd;
    private final pvs Mxy;
    private boolean NB;
    private int Wyp;
    private final cR icD;
    private final Activity pvs;
    private com.bytedance.sdk.openadsdk.core.icD.yiw sUS;
    private volatile boolean so;
    private SSWebView vG;
    private boolean yiw;

    public mnm(pvs r2) {
        this.Mxy = r2;
        this.icD = r2.icD;
        this.pvs = r2.od;
    }

    private void Jd() {
        pvs(Integer.MAX_VALUE, null);
    }

    private void NB() {
        this.vG.g_();
        pvs(this.vG);
        this.vG.setDisplayZoomControls(false);
        this.vG.setWebChromeClient(new AnonymousClass4(this));
        this.vG.setWebViewClient(new AnonymousClass5(this));
    }

    static /* synthetic */ void icD(mnm r0) {
        r0.Jd();
    }

    static /* synthetic */ ImageView pvs(mnm r0) {
        return r0.Jd;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void pvs(int r4, int r5) {
        if (r4 == 0) goto L13;
        if (r5 != 0) goto L5;
        return;
    L5:
        if (this.Jd == null) goto L15;
        int r0 = Pj.vG(this.pvs);
        int r1 = Pj.Jd(this.pvs);
        float r6 = r4 / r5;
        float r7 = r0;
        if (r6 > (r7 / r1)) goto L10;
        r0 = (int) Math.ceil(r7 * r6);
    L11:
        FrameLayout.LayoutParams r8 = (FrameLayout.LayoutParams) this.Jd.getLayoutParams();
        r8.width = r0;
        r8.height = r1;
        r8.gravity = 17;
        this.Jd.setLayoutParams(r8);
        this.Jd.setOnClickListener(this.sUS);
        this.Jd.setOnTouchListener(this.sUS);
        return;
    L10:
        r1 = (int) Math.ceil(r7 / r6);
        goto L11
    L15:
        return;
    }

    private void pvs(final int r8, final String r9) {
        if (this.so == false) goto L5;
        return;
    L5:
        this.so = true;
        if (this.icD.ig() == null) goto L8;
        String r0 = this.icD.ig().qh();
    L9:
        final String r6 = r0;
        if (r8 != Integer.MAX_VALUE) goto L13;
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.icD, r6, "load_vast_endcard_success", null);
        return;
    L13:
        final String r3 = "load_vast_endcard_fail";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass3(this, r3, r8, r9, r6));
        return;
    L8:
        r0 = "";
        goto L9
    }

    private void pvs(SSWebView r3) {
        r3.setVerticalScrollBarEnabled(false);
        r3.setHorizontalScrollBarEnabled(false);
        r3.setMixedContentMode(0);
        r3.setJavaScriptEnabled(true);
        r3.setJavaScriptCanOpenWindowsAutomatically(true);
        r3.setDomStorageEnabled(true);
        r3.setDatabaseEnabled(true);
        r3.setAppCacheEnabled(true);
        r3.setAllowFileAccess(false);
        r3.setSupportZoom(true);
        r3.setBuiltInZoomControls(true);
        r3.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        r3.setUseWideViewPort(true);
    }

    static /* synthetic */ void pvs(mnm r0, int r1, String r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ boolean pvs(mnm r0, String r1) {
        return r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(mnm r0, boolean r1) {
        r0.yiw = r1;
        return r1;
    }

    private boolean pvs(String r2) {
        if (r2 == null) goto L12;
        cR r0 = this.icD;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.ig() != null) goto L8;
        return false;
    L8:
        if (this.sUS == null) goto L16;
        this.icD.ig().yiw(r2);
        this.sUS.onClick(this.vG);
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    static /* synthetic */ cR vG(mnm r0) {
        return r0.icD;
    }

    public void icD() {
        DeviceUtils.AudioInfoReceiver.icD(this);
        SSWebView r0 = this.vG;
        if (r0 == null) goto L6;
        gA.pvs(r0.getWebView());
        return;
    }

    public void pvs() {
        DeviceUtils.AudioInfoReceiver.pvs(this);
        this.Wyp = DeviceUtils.yiw();
        if (this.icD.ig() == null) goto L25;
        final com.bytedance.sdk.openadsdk.core.yiw.pvs r1 = this.icD.ig();
        final String r2 = "VAST_END_CARD";
        this.sUS = new AnonymousClass1(this, r2, r1);
        com.bytedance.sdk.openadsdk.core.yiw.vG r0 = this.icD.ig().vG();
        if (r0 == null) goto L26;
        final String r3 = r0.NB();
        if (TextUtils.isEmpty(r3) == true) goto L10;
        this.NB = true;
        this.Jd = (ImageView) this.Mxy.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.so);
        pvs(r0.icD(), r0.vG());
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r3).pvs(r0.icD()).icD(r0.vG()).NB(Pj.Jd(com.bytedance.sdk.openadsdk.core.mnm.pvs())).Jd(Pj.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs())).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(this.icD, r3, new AnonymousClass2(this, r3)));
        return;
    L10:
        SSWebView r4 = (SSWebView) this.Mxy.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.Mxy);
        this.vG = r4;
        if (r4 != null) goto L13;
        return;
    L13:
        NB();
        String r5 = r0.Jd();
        if (r5 == null) goto L27;
        this.NB = true;
        if (r5.startsWith("http") == false) goto L19;
        this.vG.a_(r5);
        return;
    L19:
        String r6 = com.bytedance.sdk.openadsdk.core.yiw.NB.pvs(r5);
        if (TextUtils.isEmpty(r6) == false) goto L22;
        String r7 = r5;
    L23:
        this.vG.setDefaultTextEncodingName("UTF -8");
        this.vG.pvs(null, r7, "text/html", "UTF-8", null);
        return;
    L22:
        r7 = r6;
        goto L23
    L27:
        return;
    L26:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.Mxy.yiw
    public void pvs(int r4) {
        int r0 = this.Wyp;
        if (r0 != 0) goto L6;
        if (r4 <= 0) goto L6;
        this.icD.ig().pvs().Mxy(this.Mxy.ny.yiw());
    L9:
        this.Wyp = r4;
        return;
    L6:
        if (r0 <= 0) goto L9;
        if (r4 != 0) goto L9;
        this.icD.ig().pvs().so(this.Mxy.ny.yiw());
        goto L9
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.icD.NB r2) {
        com.bytedance.sdk.openadsdk.core.icD.yiw r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean pvs(IP r4) {
        if (this.NB == true) goto L5;
        return false;
    L5:
        ImageView r0 = this.Jd;
        if (r0 != null) goto L8;
    L10:
        SSWebView r1 = this.vG;
        if (r1 == null) goto L15;
        r1.setVisibility(0);
        if (this.vG.getWebView() == null) goto L15;
        this.vG.getWebView().setOnTouchListener(this.sUS);
    L15:
        cR r2 = this.icD;
        if (r2 != null) goto L18;
        return true;
    L18:
        if (r2.ig() == null) goto L28;
        com.bytedance.sdk.openadsdk.core.yiw.vG r3 = this.icD.ig().vG();
        if (r3 == null) goto L29;
        if (r4 == null) goto L23;
        long r5 = r4.yiw();
    L24:
        r3.icD(r5);
        return true;
    L23:
        r5 = -1;
        goto L24
    L29:
        return true;
    L28:
        return true;
    L8:
        if (this.yiw == false) goto L10;
        r0.setVisibility(0);
        goto L15
    }

    public boolean vG() {
        if (this.NB == true) goto L5;
        return false;
    L5:
        ImageView r0 = this.Jd;
        if (r0 == null) goto L9;
        r0.performClick();
        return true;
    L9:
        SSWebView r1 = this.vG;
        if (r1 == null) goto L13;
        this.sUS.onClick(r1);
        return true;
    L13:
        return false;
    }
}
