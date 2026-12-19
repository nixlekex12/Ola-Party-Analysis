package com.yy.appbase.web;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes5.dex */
public interface k {
    public static final JsMethod.Builder a = null;
    public static final JsMethod b = null;
    public static final JsMethod c = null;
    public static final JsMethod d = null;
    public static final JsMethod e = null;
    public static final JsMethod f = null;
    public static final JsMethod g = null;

    static {
        JsMethod.Builder r0 = JsMethod.newBuilder(RemoteMessageConst.DATA);
        a = r0;
        b = r0.build("isLogined");
        c = r0.build("myUid");
        d = r0.build("getUserInfo");
        e = r0.build("webTicket");
        f = r0.build("getUserActionLog");
        g = r0.build("getLocale");
    }
}
