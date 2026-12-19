package com.yy.appbase.web;

import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes5.dex */
public interface i {
    public static final JsMethod.Builder a = null;
    public static final JsMethod b = null;
    public static final JsMethod c = null;
    public static final JsMethod d = null;
    public static final JsMethod e = null;
    public static final JsMethod f = null;
    public static final JsMethod g = null;

    static {
        JsMethod.Builder r0 = JsMethod.newBuilder("revenue");
        a = r0;
        b = r0.build("packageChangedNotification");
        c = r0.build("recharge");
        d = r0.build("buyGiftBag");
        e = r0.build("queryPurchase");
        f = r0.build("sendGift");
        g = r0.build("showRechargeFAQDialog");
    }
}
