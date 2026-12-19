package com.yy.im.web;

import com.yy.framework.core.m;
import com.yy.webservice.event.JsEvent;

/* JADX INFO: loaded from: classes9.dex */
public class a extends com.yy.appbase.web.a {
    public a(m r1) {
        super(r1);
    }

    public JsEvent[] tO() {
        return new JsEvent[]{new d(this), new SendDressupInviteJsEvent(), new SendImageMsgJsEvent(), new b(this)};
    }
}
