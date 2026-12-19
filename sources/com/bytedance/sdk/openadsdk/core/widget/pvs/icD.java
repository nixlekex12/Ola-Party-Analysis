package com.bytedance.sdk.openadsdk.core.widget.pvs;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.bNS;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements pvs {
    private boolean Jd;
    private SSWebView icD;
    CvL pvs;
    private AtomicInteger vG;

    public icD() {
    }

    private void pvs(SSWebView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getWebView() == null) goto L14;
        vG.pvs(mnm.pvs()).pvs(false).pvs(r5.getWebView());     // Catch: Exception -> L8
        r5.setVerticalScrollBarEnabled(false);     // Catch: Exception -> L8
        r5.setHorizontalScrollBarEnabled(false);     // Catch: Exception -> L8
        r5.pvs(true);     // Catch: Exception -> L8
        r5.Wyp();     // Catch: Exception -> L8
        r5.setUserAgentString(bNS.pvs(r5.getWebView(), BuildConfig.VERSION_CODE));     // Catch: Exception -> L8
        r5.setMixedContentMode(0);     // Catch: Exception -> L8
        r5.setJavaScriptEnabled(true);     // Catch: Exception -> L8
        r5.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Exception -> L8
        r5.setDomStorageEnabled(true);     // Catch: Exception -> L8
        r5.setDatabaseEnabled(true);     // Catch: Exception -> L8
        r5.setAppCacheEnabled(true);     // Catch: Exception -> L8
        r5.setAllowFileAccess(false);     // Catch: Exception -> L8
        r5.setSupportZoom(true);     // Catch: Exception -> L8
        r5.setBuiltInZoomControls(true);     // Catch: Exception -> L8
        r5.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);     // Catch: Exception -> L8
        r5.setUseWideViewPort(true);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Ju.pvs("WebViewPool", e.toString());
        return;
    }

    public void icD() {
        AtomicInteger r0 = this.vG;
        if (r0 != null) goto L5;
    L30:
        this.vG.get();     // Catch: Exception -> L9
    L10:
        String r1 = com.bytedance.sdk.component.adexpress.pvs.icD.icD.Jd(null);
        if (this.Jd == false) goto L19;
        String r2 = com.bytedance.sdk.component.adexpress.pvs.icD.icD.Jd("v3");
        if (r1 != null) goto L15;
    L17:
        r1 = r2;
        goto L19
    L15:
        if (r1.equals(r2) == false) goto L17;
        return;
    L19:
        if (TextUtils.isEmpty(r1) == false) goto L28;
        return;
    L28:
        SSWebView r3 = new SSWebView(new MutableContextWrapper(mnm.pvs()));     // Catch: Exception -> L27
        this.icD = r3;     // Catch: Exception -> L27
        if (r3.getWebView() != null) goto L25;
        return;
    L25:
        this.icD.setWebViewClient(new AnonymousClass1(this));
        pvs(this.icD);
        Uri r4 = Uri.parse(r1).buildUpon().appendQueryParameter("isPreLoad", "1").build();
        CvL r5 = new CvL(this.icD.getContext());
        this.pvs = r5;
        r5.icD(this.icD).pvs(this).pvs(this.icD);
        com.bytedance.sdk.component.adexpress.NB.NB.pvs().pvs(this.icD, this.pvs);
        this.icD.a_(r4.toString());
        return;
    L32:
        return;
    L5:
        if (r0.get() > 0) goto L30;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.pvs.pvs
    public void pvs() {
        if (this.Jd == false) goto L5;
        com.bytedance.sdk.component.adexpress.NB.NB.pvs().icD(this.icD);
    L6:
        AtomicInteger r0 = this.vG;
        if (r0 == null) goto L12;
        r0.get();
        this.vG.decrementAndGet();
        if (this.vG.get() <= 0) goto L13;
        icD();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        com.bytedance.sdk.component.adexpress.NB.NB.pvs().vG(this.icD);
        goto L6
    }

    public void pvs(boolean r2) {
        this.Jd = r2;
        if (r2 == false) goto L7;
        AtomicInteger r3 = new AtomicInteger(mnm.Jd().Cwg());
    L5:
        this.vG = r3;
        return;
    L7:
        r3 = new AtomicInteger(mnm.Jd().rW());
        goto L5
    }
}
