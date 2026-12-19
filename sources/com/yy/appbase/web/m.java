package com.yy.appbase.web;

import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes5.dex */
public interface m {
    public static final JsMethod.Builder a = null;
    public static final JsMethod b = null;
    public static final JsMethod c = null;
    public static final JsMethod d = null;
    public static final JsMethod e = null;
    public static final JsMethod f = null;
    public static final JsMethod g = null;
    public static final JsMethod h = null;
    public static final JsMethod i = null;
    public static final JsMethod j = null;
    public static final JsMethod k = null;

    static {
        JsMethod.Builder r0 = JsMethod.newBuilder("ui");
        a = r0;
        b = r0.build("showLoginDialog");
        c = r0.build("openCameraOrAlbum");
        d = r0.build("setNavigationBar");
        e = r0.build("popViewController");
        f = r0.build("showBackBtn");
        g = r0.build("hideBackBtn");
        h = r0.build("setPullRefreshEnable");
        i = r0.build("reportFeedback");
        j = r0.build("showFeedbackIcon");
        k = r0.build("gotoBrowser");
    }
}
