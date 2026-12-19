package com.yy.appbase.web;

import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes5.dex */
public interface l {
    public static final JsMethod.Builder a = null;
    public static final JsMethod b = null;
    public static final JsMethod c = null;

    static {
        JsMethod.Builder r0 = JsMethod.newBuilder("device");
        a = r0;
        b = r0.build("networkStatus");
        c = r0.build("deviceInfo");
    }
}
