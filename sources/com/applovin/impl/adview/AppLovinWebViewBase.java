package com.applovin.impl.adview;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.x3;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinWebViewBase extends WebView {
    public AppLovinWebViewBase(Context r1) {
        super(r1);
    }

    protected void applySettings(com.applovin.impl.sdk.ad.b r3) {
        loadUrl("about:blank");
        int r0 = r3.t0();
        if (r0 < 0) goto L6;
        setLayerType(r0, null);
    L6:
        if (x3.d() == false) goto L9;
        boolean r1 = r3.G();
        getSettings().setMediaPlaybackRequiresUserGesture(r1);
    L9:
        if (x3.e() == true) goto L11;
    L13:
        m r4 = r3.u0();
        if (r4 == null) goto L73;
        WebSettings r2 = getSettings();
        WebSettings.PluginState r5 = r4.b();
        if (r5 == null) goto L18;
        r2.setPluginState(r5);
    L18:
        Boolean r6 = r4.e();
        if (r6 == null) goto L21;
        r2.setAllowFileAccess(r6.booleanValue());
    L21:
        Boolean r7 = r4.i();
        if (r7 == null) goto L24;
        r2.setLoadWithOverviewMode(r7.booleanValue());
    L24:
        Boolean r8 = r4.q();
        if (r8 == null) goto L27;
        r2.setUseWideViewPort(r8.booleanValue());
    L27:
        Boolean r9 = r4.d();
        if (r9 == null) goto L30;
        r2.setAllowContentAccess(r9.booleanValue());
    L30:
        Boolean r10 = r4.p();
        if (r10 == null) goto L33;
        r2.setBuiltInZoomControls(r10.booleanValue());
    L33:
        Boolean r11 = r4.h();
        if (r11 == null) goto L36;
        r2.setDisplayZoomControls(r11.booleanValue());
    L36:
        Boolean r12 = r4.l();
        if (r12 == null) goto L39;
        r2.setSaveFormData(r12.booleanValue());
    L39:
        Boolean r13 = r4.c();
        if (r13 == null) goto L42;
        r2.setGeolocationEnabled(r13.booleanValue());
    L42:
        Boolean r14 = r4.j();
        if (r14 == null) goto L45;
        r2.setNeedInitialFocus(r14.booleanValue());
    L45:
        Boolean r15 = r4.f();
        if (r15 == null) goto L48;
        r2.setAllowFileAccessFromFileURLs(r15.booleanValue());
    L48:
        Boolean r16 = r4.g();
        if (r16 == null) goto L51;
        r2.setAllowUniversalAccessFromFileURLs(r16.booleanValue());
    L51:
        Boolean r17 = r4.o();
        if (r17 == null) goto L54;
        r2.setLoadsImagesAutomatically(r17.booleanValue());
    L54:
        Boolean r18 = r4.n();
        if (r18 == null) goto L58;
        r2.setBlockNetworkImage(r18.booleanValue());
    L58:
        if (x3.f() == false) goto L74;
        Integer r19 = r4.a();
        if (r19 == null) goto L63;
        r2.setMixedContentMode(r19.intValue());
    L63:
        if (x3.g() == false) goto L75;
        Boolean r20 = r4.k();
        if (r20 == null) goto L68;
        o.a(r2, r20.booleanValue());
    L68:
        if (x3.l() == false) goto L76;
        Boolean r21 = r4.m();
        if (r21 == null) goto L77;
        r2.setAlgorithmicDarkeningAllowed(r21.booleanValue());
        return;
    L77:
        return;
    L76:
        return;
    L75:
        return;
    L74:
        return;
    L73:
        return;
    L11:
        if (r3.H0() == false) goto L13;
        WebView.setWebContentsDebuggingEnabled(true);
        goto L13
    }
}
