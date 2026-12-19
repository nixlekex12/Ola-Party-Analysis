package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    private SSWebView Jd;
    private ImageView NB;
    private RelativeLayout icD;
    private final cR pvs;
    private final String sUS;
    private Mxy so;
    private final Context vG;
    private qh yiw;

    public so(Context r1, cR r2, String r3) {
        this.vG = r1;
        this.pvs = r2;
        this.sUS = r3;
        sUS();
    }

    private static RelativeLayout pvs(Context r6) {
        RelativeLayout r0 = new RelativeLayout(r6);
        r0.setBackgroundColor(-1);
        r0.addView(new LandingPageBrowserNewTitleBar(r6));
        SSWebView r2 = new SSWebView(r6);
        r2.setId(kj.sq);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        r3.addRule(12);
        r3.addRule(3, kj.Ca);
        r0.addView(r2, r3);
        LandingPageBrowserNewBottomBar r4 = new LandingPageBrowserNewBottomBar(r6);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r4.getLayoutParams());
        r7.addRule(12);
        r0.addView(r4, r7);
        return r0;
    }

    private void sUS() {
        RelativeLayout r0 = pvs(this.vG);
        this.icD = r0;
        this.Jd = (SSWebView) r0.findViewById(kj.sq);
        RelativeLayout r1 = (RelativeLayout) this.icD.findViewById(kj.Ca);
        qh r2 = new qh(this.vG, r1, this.pvs);
        this.yiw = r2;
        this.NB = r2.vG();
        LinearLayout r3 = (LinearLayout) this.icD.findViewById(kj.tQ);
        this.so = new Mxy(this.vG, r3, this.Jd, this.pvs, this.sUS);
    }

    public SSWebView Jd() {
        return this.Jd;
    }

    public View NB() {
        return this.icD;
    }

    public void icD() {
        qh r0 = this.yiw;
        if (r0 == null) goto L5;
        r0.icD();
    L5:
        Mxy r1 = this.so;
        if (r1 == null) goto L9;
        r1.icD();
        return;
    }

    public void pvs() {
        qh r0 = this.yiw;
        if (r0 == null) goto L5;
        r0.pvs();
    L5:
        Mxy r1 = this.so;
        if (r1 == null) goto L9;
        r1.pvs();
        return;
    }

    public void pvs(WebView r2, int r3, com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs r4) {
        qh r0 = this.yiw;
        if (r0 == null) goto L5;
        r0.pvs(r3);
    L5:
        Mxy r5 = this.so;
        if (r5 == null) goto L9;
        r5.pvs(r2, r4);
        return;
    }

    public ImageView vG() {
        return this.NB;
    }
}
