package com.yy.appbase.web;

import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes5.dex */
public interface f {
    public static final JsMethod.Builder a = null;
    public static final JsMethod b = null;
    public static final JsMethod c = null;
    public static final JsMethod d = null;
    public static final JsMethod e = null;

    static {
        JsMethod.Builder r0 = JsMethod.newBuilder("im");
        a = r0;
        b = r0.build("sendIMLikeMessage");
        c = r0.build("sendIMDressupInviteMessage");
        d = r0.build("sendIMImageMessage");
        e = r0.build("sendImMsg");
    }
}
