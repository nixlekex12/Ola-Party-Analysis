package com.bytedance.sdk.openadsdk.core.widget.pvs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.Ju;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private final boolean Jd;
    private final boolean NB;
    private boolean icD;
    private final WeakReference<Context> pvs;
    private final boolean sUS;
    private final boolean vG;
    private boolean yiw;

    private vG(Context r2) {
        this.icD = true;
        this.vG = true;
        this.Jd = true;
        this.sUS = true;
        this.yiw = true;
        this.pvs = new WeakReference(r2);
    }

    public static void icD(WebView r1) {
        r1.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Throwable -> L4
        r1.removeJavascriptInterface("accessibility");     // Catch: Throwable -> L4
        r1.removeJavascriptInterface("accessibilityTraversal");     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Ju.icD(th.toString());
    }

    public static vG pvs(Context r1) {
        return new vG(r1);
    }

    private void pvs(WebSettings r2) {
        r2.setMediaPlaybackRequiresUserGesture(false);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Ju.icD(th.toString());
    }

    public vG icD(boolean r1) {
        this.icD = r1;
        return this;
    }

    public vG pvs(boolean r1) {
        this.yiw = r1;
        return this;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void pvs(WebView r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (this.pvs.get() == null) goto L40;
        icD(r6);
        WebSettings r1 = r6.getSettings();
        pvs(r1);
        if (r1 != null) goto L33;
        return;
    L33:
        r1.setJavaScriptEnabled(true);     // Catch: Exception -> L13
    L36:
    L21:
        th = move-exception;
        Ju.pvs("SSWebSettings", th.getMessage());
    L23:
        r1.setLoadWithOverviewMode(true);
        r1.setUseWideViewPort(true);
        r1.setDomStorageEnabled(true);
        r1.setAllowFileAccess(false);
        r1.setBlockNetworkImage(false);
        r1.setSavePassword(false);
    L30:
        th = move-exception;
        Ju.pvs("SSWebSettings", th.getMessage());
        return;
    L25:
        if (this.yiw == false) goto L28;
        r6.setLayerType(2, null);     // Catch: Throwable -> L30
        return;
    L28:
        r6.setLayerType(0, null);     // Catch: Throwable -> L30
        return;
    L17:
        if (this.icD == false) goto L19;
        r1.setSupportZoom(true);     // Catch: Throwable -> L21
        r1.setBuiltInZoomControls(true);     // Catch: Throwable -> L21
    L35:
        goto L23
    L19:
        r1.setSupportZoom(false);     // Catch: Throwable -> L21
    L13:
        e = move-exception;
        Ju.pvs("SSWebSettings", e.getMessage());
        goto L36
    }
}
