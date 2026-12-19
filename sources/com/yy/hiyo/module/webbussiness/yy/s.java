package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class s implements JsEvent {

    class a implements IJsParam {
        final /* synthetic */ s a;

        a(s r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.event.parqam.IJsParam
        public String toJson() {
            return "'" + CommonHttpHeader.getAuthToken() + "'";
        }
    }

    public s() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js webTicket and param: %s", new Object[]{r3});
        if (r4 == null) goto L6;
        r4.callJs(new a(this));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.k.e;
    }
}
