package com.bytedance.sdk.component.pvs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public class dyT extends pvs {
    static final /* synthetic */ boolean Wyp = true;
    protected WebView Mxy;
    protected String so;

    static {
    }

    public dyT() {
    }

    private void pvs(String r2, final String r3) {
        if (this.sUS == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return;
    L8:
        Runnable r4 = new AnonymousClass1(this, r3);
        if (Looper.myLooper() == Looper.getMainLooper()) goto L12;
        this.Jd.post(r4);
        return;
    L12:
        r4.run();
    }

    protected void Jd() {
        this.Mxy.removeJavascriptInterface(this.so);
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    protected void icD() {
        super.icD();
        Jd();
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    protected void icD(Wyp r2) {
        this.Mxy = r2.pvs;
        this.so = r2.vG;
        if (r2.IP == true) goto L6;
        vG();
        return;
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    @JavascriptInterface
    public void invokeMethod(String r1) {
        super.invokeMethod(r1);
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    protected Context pvs(Wyp r2) {
        Context r0 = r2.NB;
        if (r0 == null) goto L5;
        return r0;
    L5:
        WebView r3 = r2.pvs;
        if (r3 == null) goto L10;
        return r3.getContext();
    L10:
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    protected String pvs() {
        return this.Mxy.getUrl();
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    protected void pvs(String r3) {
        pvs(r3, "javascript:" + this.so + "._handleMessageFromToutiao(" + r3 + ")");
    }

    @Override // com.bytedance.sdk.component.pvs.pvs
    protected void pvs(String r6, mnm r7) {
        if (r7 != null) goto L4;
    L7:
        super.pvs(r6, r7);
        return;
    L4:
        if (TextUtils.isEmpty(r7.so) == true) goto L7;
        String r8 = r7.so;
        String r0 = Base64.encodeToString(r8.getBytes(), 2);
        pvs(r6, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", new Object[]{Base64.encodeToString(String.format("iframe[src=\"%s\"", new Object[]{r8}).getBytes(), 2), r6, r0}));
    }

    @SuppressLint({"AddJavascriptInterface"})
    protected void vG() {
        if (Wyp == false) goto L5;
    L9:
        this.Mxy.addJavascriptInterface(this, this.so);
        return;
    L5:
        if (this.Mxy != null) goto L9;
        throw new AssertionError();
    }
}
