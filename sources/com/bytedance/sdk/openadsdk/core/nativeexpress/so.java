package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class so extends com.bytedance.sdk.openadsdk.core.widget.pvs.NB {
    private final cR icD;
    public ArrayList<Integer> pvs;

    public so(Context r7, CvL r8, cR r9, com.bytedance.sdk.openadsdk.icD.qh r10) {
        super(r7, r8, r9.neB(), r10, false);
        this.pvs = new ArrayList();
        this.icD = r9;
    }

    private WebResourceResponse pvs(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L12;
        return null;
    L12:
        InputStream r6 = com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r4, r5);     // Catch: Throwable -> L9
        if (r6 == null) goto L14;
        return new WebResourceResponse(com.bytedance.sdk.component.adexpress.Jd.so.pvs.Jd.pvs(), "utf-8", r6);
    L14:
        return null;
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ExpressClient", "get image WebResourceResponse error", th);
        return null;
    }

    private com.bytedance.sdk.component.adexpress.pvs.icD.pvs pvs(WebView r8, String r9) {
        com.bytedance.sdk.openadsdk.core.model.bNS r0 = null;
        if (TextUtils.isEmpty(r9) == false) goto L5;
        return null;
    L5:
        com.bytedance.sdk.component.adexpress.Jd.so.pvs r10 = com.bytedance.sdk.component.adexpress.Jd.so.pvs(r9);
        if (r10 == com.bytedance.sdk.component.adexpress.Jd.so.pvs.Jd) goto L25;
        Iterator<com.bytedance.sdk.openadsdk.core.model.bNS> r1 = this.icD.BSi().iterator();
    L9:
        if (r1.hasNext() == false) goto L25;
        com.bytedance.sdk.openadsdk.core.model.bNS r2 = r1.next();
        if (TextUtils.isEmpty(r2.pvs()) == true) goto L9;
        if (TextUtils.isEmpty(r9) == true) goto L9;
        String r3 = r2.pvs();
        if (r3.startsWith("https") == false) goto L18;
        r3 = r3.replaceFirst("https", "http");
    L18:
        if (r9.startsWith("https") == false) goto L20;
        String r4 = r9.replaceFirst("https", "http");
    L22:
        if (r4.equals(r3) == false) goto L9;
        r0 = r2;
        goto L25
    L20:
        r4 = r9;
    L25:
        if (r10 == com.bytedance.sdk.component.adexpress.Jd.so.pvs.Jd) goto L30;
        if (r0 != null) goto L30;
        return com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs(r9, r10, "", vG());
    L30:
        com.bytedance.sdk.component.adexpress.pvs.icD.pvs r11 = new com.bytedance.sdk.component.adexpress.pvs.icD.pvs();
        r11.pvs(5);
        r11.pvs(pvs(r9, com.bytedance.sdk.openadsdk.core.nativeexpress.pvs.icD.pvs(this.icD, r9)));
        return r11;
    }

    private void pvs(long r9, long r11, String r13, int r14) {
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.sUS;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.icD() == null) goto L17;
        com.bytedance.sdk.component.adexpress.Jd.so.pvs r1 = com.bytedance.sdk.component.adexpress.Jd.so.pvs(r13);
        if (r1 != com.bytedance.sdk.component.adexpress.Jd.so.pvs.pvs) goto L12;
        this.sUS.icD().pvs(r13, r9, r11, r14);
        return;
    L12:
        if (r1 != com.bytedance.sdk.component.adexpress.Jd.so.pvs.vG) goto L16;
        this.sUS.icD().icD(r13, r9, r11, r14);
        return;
    L16:
        return;
    }

    private String vG() {
        cR r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.gSd() != null) goto L7;
        return null;
    L7:
        return this.icD.gSd().kj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.pvs.NB, android.webkit.WebViewClient
    public void onPageFinished(WebView r2, String r3) {
        this.yiw = false;
        super.onPageFinished(r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.pvs.NB, android.webkit.WebViewClient
    public void onPageStarted(WebView r2, String r3, Bitmap r4) {
        this.so = false;
        super.onPageStarted(r2, r3, r4);
    }

    public int pvs() {
        Iterator<Integer> r0 = this.pvs.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        Integer r1 = r0.next();
        if (r1.intValue() == 3) goto L12;
        if (r1.intValue() == 2) goto L12;
        if (r1.intValue() != (-1)) goto L4;
    L12:
        return r1.intValue();
    L14:
        if (TextUtils.isEmpty(vG()) == false) goto L16;
        return -1;
    L16:
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.pvs.NB, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView r4, WebResourceRequest r5) {
        return shouldInterceptRequest(r4, r5.getUrl().toString());
    L4:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ExpressClient", "shouldInterceptRequest error1", th);
        return super.shouldInterceptRequest(r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.pvs.NB, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r9, String r10) {
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L18
        com.bytedance.sdk.component.adexpress.pvs.icD.pvs r7 = pvs(r9, r10);     // Catch: Throwable -> L18
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L18
        if (r7 != null) goto L5;
    L7:
        int r6 = 2;
    L8:
        pvs(r1, r3, r10, r6);     // Catch: Throwable -> L18
        if (r7 != null) goto L11;
    L13:
        if (r7 == null) goto L21;
        if (r7.pvs() == null) goto L21;
        return r7.pvs();
    L21:
        return super.shouldInterceptRequest(r9, r10);
    L11:
        if (r7.icD() == 5) goto L13;
        r7.icD();     // Catch: Throwable -> L18
        this.pvs.add(Integer.valueOf(r7.icD()));     // Catch: Throwable -> L18
        goto L13
    L5:
        if (r7.pvs() == null) goto L7;
        r6 = 1;
    L18:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ExpressClient", "shouldInterceptRequest error2", th);
        goto L21
    }
}
