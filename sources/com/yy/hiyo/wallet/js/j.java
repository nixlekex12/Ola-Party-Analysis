package com.yy.hiyo.wallet.js;

import com.yy.framework.core.m;
import com.yy.webservice.event.JsEvent;

/* JADX INFO: loaded from: classes9.dex */
public class j extends com.yy.appbase.web.a {
    public j(m r1) {
        super(r1);
    }

    public JsEvent[] tO() {
        return new JsEvent[]{new d(), new i(), new a(), new QueryPurchaseJsEvent(), new c(), new SendGiftJsEvent(), new ShowRechargeFAQDialogJsEvent()};
    }
}
