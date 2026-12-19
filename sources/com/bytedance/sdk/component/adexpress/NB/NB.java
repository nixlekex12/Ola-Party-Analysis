package com.bytedance.sdk.component.adexpress.NB;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.pvs.dyT;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private static volatile NB Mxy = null;
    private static final byte[] NB = null;
    private static int sUS = 10;
    private static int so = 10;
    private Map<Integer, Jd> Jd;
    private List<SSWebView> icD;
    private List<SSWebView> pvs;
    private Map<Integer, vG> vG;
    private final AtomicBoolean yiw;

    static {
        NB = new byte[0];
    }

    private NB() {
        this.yiw = new AtomicBoolean(false);
        this.pvs = new ArrayList();
        this.icD = new ArrayList();
        this.vG = new HashMap();
        this.Jd = new HashMap();
        com.bytedance.sdk.component.adexpress.pvs.pvs.vG r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG();
        if (r0 == null) goto L6;
        sUS = r0.Wyp();
        so = r0.qh();
        return;
    }

    public static NB pvs() {
        if (Mxy != null) goto L15;
        monitor-enter(NB.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (Mxy != null) goto L9;
        Mxy = new NB();     // Catch: Throwable -> L11
    L9:
        monitor-exit(NB.class);     // Catch: Throwable -> L11
    L15:
        return Mxy;
    }

    private void yiw(SSWebView r3) {
        r3.removeAllViews();
        r3.vG();
        r3.setWebChromeClient(null);
        r3.setWebViewClient(null);
        r3.setDownloadListener(null);
        r3.setJavaScriptEnabled(true);
        r3.setAppCacheEnabled(false);
        r3.setSupportZoom(false);
        r3.setUseWideViewPort(true);
        r3.setJavaScriptCanOpenWindowsAutomatically(true);
        r3.setDomStorageEnabled(true);
        r3.setBuiltInZoomControls(false);
        r3.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        r3.setLoadWithOverviewMode(false);
        r3.setDefaultTextEncodingName("UTF-8");
        r3.setDefaultFontSize(16);
    }

    public int Jd() {
        return this.icD.size();
    }

    public void Jd(SSWebView r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.pvs.size() < sUS) goto L15;
        Context r0 = r3.getContext();     // Catch: Throwable -> L11
        if ((r0 instanceof MutableContextWrapper) == false) goto L9;
        ((MutableContextWrapper) r0).setBaseContext(r0.getApplicationContext());     // Catch: Throwable -> L11
    L9:
        r3.kj();     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        th.getMessage();
        return;
    L15:
        if (this.pvs.contains(r3) == true) goto L28;
        Context r1 = r3.getContext();     // Catch: Throwable -> L20
        if ((r1 instanceof MutableContextWrapper) == false) goto L27;
        ((MutableContextWrapper) r1).setBaseContext(r1.getApplicationContext());     // Catch: Throwable -> L20
        r3.setRecycler(true);     // Catch: Throwable -> L20
        this.pvs.add(r3);     // Catch: Throwable -> L20
        vG();     // Catch: Throwable -> L20
        return;
    L27:
        return;
    L20:
        th = move-exception;
        vG();
        th.getMessage();
        return;
    }

    public boolean NB(SSWebView r3) {
        if (r3 != null) goto L14;
        return false;
    L14:
        Context r0 = r3.getContext();     // Catch: Throwable -> L10
        if ((r0 instanceof MutableContextWrapper) == false) goto L8;
        ((MutableContextWrapper) r0).setBaseContext(r0.getApplicationContext());     // Catch: Throwable -> L10
    L8:
        r3.kj();     // Catch: Throwable -> L10
        return true;
    L10:
        th = move-exception;
        th.getMessage();
        return true;
    }

    public SSWebView icD(Context r5, String r6) {
        if (vG() > 0) goto L6;
        return null;
    L6:
        if (com.bytedance.sdk.component.adexpress.Jd.Jd.pvs(r6) == true) goto L8;
    L11:
        SSWebView r7 = this.pvs.remove(0);
        if (r7 != null) goto L20;
        return null;
    L20:
        Context r2 = r7.getContext();     // Catch: Throwable -> L18
        if ((r2 instanceof MutableContextWrapper) == false) goto L17;
        ((MutableContextWrapper) r2).setBaseContext(r5.getApplicationContext());     // Catch: Throwable -> L18
        r7.setRecycler(false);     // Catch: Throwable -> L18
        vG();     // Catch: Throwable -> L18
    L17:
        return r7;
    L18:
        vG();
        return null;
    L8:
        if (vG() > 1) goto L11;
        vG();
        return null;
    }

    public void icD() {
        Iterator<SSWebView> r0 = this.pvs.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        SSWebView r1 = r0.next();
        if (r1 == null) goto L4;
        Context r2 = r1.getContext();     // Catch: Throwable -> L12
        if ((r2 instanceof MutableContextWrapper) == false) goto L10;
        ((MutableContextWrapper) r2).setBaseContext(r2.getApplicationContext());     // Catch: Throwable -> L12
    L10:
        r1.kj();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        th.getMessage();
        goto L4
    L14:
        this.pvs.clear();
        Iterator<SSWebView> r3 = this.icD.iterator();
    L16:
        if (r3.hasNext() == false) goto L26;
        SSWebView r4 = r3.next();
        if (r4 == null) goto L16;
        Context r5 = r4.getContext();     // Catch: Throwable -> L24
        if ((r5 instanceof MutableContextWrapper) == false) goto L22;
        ((MutableContextWrapper) r5).setBaseContext(r5.getApplicationContext());     // Catch: Throwable -> L24
    L22:
        r4.kj();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        th.getMessage();
        goto L16
    L26:
        this.icD.clear();
    }

    public void icD(int r2) {
        byte[] r0 = NB;
        monitor-enter(r0);
        so = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @UiThread
    public void icD(SSWebView r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        yiw(r2);
        r2.b_("SDK_INJECT_GLOBAL");
        sUS(r2);
        pvs(r2);
    }

    public SSWebView pvs(Context r5, String r6) {
        if (Jd() > 0) goto L6;
        return null;
    L6:
        if (com.bytedance.sdk.component.adexpress.Jd.Jd.pvs(r6) == true) goto L8;
    L11:
        SSWebView r7 = this.icD.remove(0);
        if (r7 != null) goto L20;
        return null;
    L20:
        Context r2 = r7.getContext();     // Catch: Throwable -> L18
        if ((r2 instanceof MutableContextWrapper) == false) goto L17;
        ((MutableContextWrapper) r2).setBaseContext(r5.getApplicationContext());     // Catch: Throwable -> L18
        r7.setRecycler(false);     // Catch: Throwable -> L18
        Jd();     // Catch: Throwable -> L18
    L17:
        return r7;
    L18:
        Jd();
        return null;
    L8:
        if (Jd() > 1) goto L11;
        Jd();
        return null;
    }

    public void pvs(int r2) {
        byte[] r0 = NB;
        monitor-enter(r0);
        sUS = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"JavascriptInterface"})
    public void pvs(WebView r3, dyT r4, String r5) {
        if (r3 == null) goto L13;
        if (r4 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        Jd r0 = this.Jd.get(Integer.valueOf(r3.hashCode()));
        if (r0 == null) goto L10;
        r0.pvs(r4);
    L11:
        r3.addJavascriptInterface(r0, r5);
        return;
    L10:
        r0 = new Jd(r4);
        this.Jd.put(Integer.valueOf(r3.hashCode()), r0);
        goto L11
    L15:
        return;
    }

    public void pvs(WebView r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        Jd r0 = this.Jd.get(Integer.valueOf(r3.hashCode()));
        if (r0 == null) goto L9;
        r0.pvs(null);
    L9:
        r3.removeJavascriptInterface(r4);
        return;
    }

    public void pvs(SSWebView r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.icD.size() < so) goto L15;
        Context r0 = r3.getContext();     // Catch: Throwable -> L11
        if ((r0 instanceof MutableContextWrapper) == false) goto L9;
        ((MutableContextWrapper) r0).setBaseContext(r0.getApplicationContext());     // Catch: Throwable -> L11
    L9:
        r3.kj();     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        th.getMessage();
        return;
    L15:
        if (this.icD.contains(r3) == true) goto L28;
        Context r1 = r3.getContext();     // Catch: Throwable -> L20
        if ((r1 instanceof MutableContextWrapper) == false) goto L27;
        ((MutableContextWrapper) r1).setBaseContext(r1.getApplicationContext());     // Catch: Throwable -> L20
        r3.setRecycler(true);     // Catch: Throwable -> L20
        this.icD.add(r3);     // Catch: Throwable -> L20
        Jd();     // Catch: Throwable -> L20
        return;
    L27:
        return;
    L20:
        th = move-exception;
        Jd();
        th.getMessage();
        return;
    }

    @SuppressLint({"JavascriptInterface"})
    public void pvs(SSWebView r3, icD r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L12;
        vG r0 = this.vG.get(Integer.valueOf(r3.hashCode()));
        if (r0 == null) goto L8;
        r0.pvs(r4);
    L9:
        r3.pvs(r0, "SDK_INJECT_GLOBAL");
        return;
    L8:
        r0 = new vG(r4);
        this.vG.put(Integer.valueOf(r3.hashCode()), r0);
        goto L9
    L12:
        return;
    }

    public void sUS(SSWebView r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        vG r0 = this.vG.get(Integer.valueOf(r3.hashCode()));
        if (r0 == null) goto L7;
        r0.pvs(null);
    L7:
        r3.b_("SDK_INJECT_GLOBAL");
    }

    public int vG() {
        return this.pvs.size();
    }

    @UiThread
    public void vG(SSWebView r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        yiw(r2);
        r2.b_("SDK_INJECT_GLOBAL");
        sUS(r2);
        Jd(r2);
    }
}
