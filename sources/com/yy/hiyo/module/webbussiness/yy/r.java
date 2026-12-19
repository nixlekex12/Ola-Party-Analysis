package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class r implements JsEvent {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private com.yy.hiyo.login.base.e b;
    private com.yy.hiyo.login.base.h c;

    class a implements com.yy.hiyo.login.base.e {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.e
        public void onSuccess() {
        }
    }

    class b implements com.yy.hiyo.login.base.h {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.h
        public void a() {
        }

        @Override // com.yy.hiyo.login.base.h
        public void b() {
        }

        @Override // com.yy.hiyo.login.base.h
        public /* synthetic */ void c() {
            com.yy.hiyo.login.base.g.b(this);
        }

        @Override // com.yy.hiyo.login.base.h
        public /* synthetic */ void f2() {
            com.yy.hiyo.login.base.g.a(this);
        }
    }

    public r(com.yy.framework.core.ui.dialog.frame.h r2) {
        this.b = new a(this);
        this.c = new b(this);
        this.a = r2;
    }

    private void a() {
        com.yy.hiyo.login.base.utils.a.e(7);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js showLoginDialog and param: %s", new Object[]{r2});
        a();
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.b;
    }
}
