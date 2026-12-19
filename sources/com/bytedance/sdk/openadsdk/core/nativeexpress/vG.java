package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static int icD;
    private static volatile vG vG;
    private final List<DspHtmlWebView> pvs;

    static {
    }

    public vG() {
        this.pvs = new ArrayList();
    }

    public static vG pvs() {
        if (vG != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (vG != null) goto L9;
        vG = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return vG;
    }

    @Nullable
    public DspHtmlWebView icD() {
        if (vG() > 0) goto L5;
        return null;
    L5:
        DspHtmlWebView r0 = this.pvs.remove(0);
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0;
    }

    public void icD(DspHtmlWebView r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.pvs.size() < icD) goto L8;
        r3.kj();
        return;
    L8:
        if (this.pvs.contains(r3) == true) goto L12;
        vG(r3);
        this.pvs.add(r3);
        return;
    }

    @UiThread
    public void pvs(DspHtmlWebView r1) {
        if (r1 == null) goto L5;
        icD(r1);
        return;
    }

    public int vG() {
        return this.pvs.size();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void vG(DspHtmlWebView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getWebView() != null) goto L7;
        return;
    L7:
        if (r5.getParent() == null) goto L12;
        ((ViewGroup) r5.getParent()).removeView(r5);
    L12:
        r5.removeAllViews();     // Catch: Exception -> L11
        r5.vG();     // Catch: Exception -> L11
        r5.setWebChromeClient(null);     // Catch: Exception -> L11
        r5.setWebViewClient(null);     // Catch: Exception -> L11
        r5.setDownloadListener(null);     // Catch: Exception -> L11
        r5.setDefaultTextEncodingName("UTF-8");     // Catch: Exception -> L11
        r5.setAllowFileAccess(false);     // Catch: Exception -> L11
        r5.setJavaScriptEnabled(true);     // Catch: Exception -> L11
        r5.setAppCacheEnabled(true);     // Catch: Exception -> L11
        r5.setDatabaseEnabled(true);     // Catch: Exception -> L11
        r5.setSupportZoom(false);     // Catch: Exception -> L11
        r5.getWebView().setLayerType(0, null);     // Catch: Exception -> L11
        r5.setBackgroundColor(0);     // Catch: Exception -> L11
        r5.getWebView().setHorizontalScrollBarEnabled(false);     // Catch: Exception -> L11
        r5.getWebView().setHorizontalScrollbarOverlay(false);     // Catch: Exception -> L11
        r5.getWebView().setVerticalScrollBarEnabled(false);     // Catch: Exception -> L11
        r5.getWebView().setVerticalScrollbarOverlay(false);     // Catch: Exception -> L11
        r5.pvs(true);     // Catch: Exception -> L11
        r5.Wyp();     // Catch: Exception -> L11
        r5.setMixedContentMode(0);     // Catch: Exception -> L11
        return;
    }
}
