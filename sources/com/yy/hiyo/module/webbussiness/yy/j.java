package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class j implements JsEvent {

    class a implements IJsParam {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.event.parqam.IJsParam
        public String toJson() {
            int r1 = 0;
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L11;
            if (com.yy.base.utils.network.g.G(com.yy.base.g.b) != 1) goto L7;
            r1 = 1;
        L7:
            if (r1 == 0) goto L9;
            r1 = 1;
            goto L11
        L9:
            r1 = 2;
        L11:
            return String.valueOf(r1);
        }
    }

    public j() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js networkStatus and param: %s", new Object[]{r3});
        if (r4 == null) goto L6;
        r4.callJs(new a(this));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.l.b;
    }
}
