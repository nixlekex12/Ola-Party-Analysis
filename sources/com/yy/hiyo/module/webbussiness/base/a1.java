package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import ikxd.through.KxdThrough;
import ikxd.through.Uri;
import ikxd.through.WebMessageNotify;
import ikxd.through.WebMessageReq;
import ikxd.through.WebMessageRes;
import okio.ByteString;

/* JADX INFO: loaded from: classes8.dex */
class a1 implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ a1 d;

        a(a1 r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            a1.a(this.d, this.a, this.b, this.c);
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<KxdThrough> {
        final /* synthetic */ IJsEventCallback d;
        final /* synthetic */ a1 f;

        b(a1 r1, IJsEventCallback r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            com.yy.base.logger.m.d("SocketJsEvent", "send data error, code: %s, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            if (this.d == null) goto L5;
            this.d.callJs(BaseJsParam.errorParam(-2, r4));
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("SocketJsEvent", "send data timeout", new Object[0]);
            if (this.d == null) goto L5;
            BaseJsParam r0 = BaseJsParam.errorParam(-1, "send data timeout");
            this.d.callJs(r0);
        L5:
            return false;
        }

        public void m(@Nullable KxdThrough r3) {
            if (this.d != null) goto L5;
            return;
        L5:
            if (r3 != null) goto L9;
            BaseJsParam r4 = BaseJsParam.errorParam(-10, "parse data from service error");
        L7:
            this.d.callJs(r4);
            return;
        L9:
            if (r3.uri != Uri.kUriWebMessageRes) goto L12;
            WebMessageRes r5 = r3.web_message_res;
            r4 = BaseJsParam.dataParam(com.yy.base.utils.json.a.o(e.a(r5.service, r5.name, r5.data.utf8())));
            goto L7
        }
    }

    class c implements com.yy.hiyo.proto.callback.f<KxdThrough> {
        final /* synthetic */ a1 a;

        class a implements Runnable {
            final /* synthetic */ WebMessageNotify a;
            final /* synthetic */ c b;

            a(c r1, WebMessageNotify r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                WebMessageNotify r0 = this.a;
                e r1 = e.a(r0.service, r0.name, r0.data.utf8());
                a1.b(this.b.a, r1, this.a.web_id);
            }
        }

        c(a1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull KxdThrough r3) {
            if (r3.uri != Uri.kUriWebMessageNotify) goto L6;
            com.yy.base.taskexecutor.u.q(new a(this, r3.web_message_notify));
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_through_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;
        final /* synthetic */ String c;
        final /* synthetic */ a1 d;

        d(a1 r1, String r2, e r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("SocketJsEvent", "onNotifySocketData webId: %s, param: %s", new Object[]{this.a, this.b});
            ((com.yy.appbase.service.h0) a1.c(this.d).getService().U(com.yy.appbase.service.h0.class)).Ih(this.a, com.yy.appbase.web.h.h, this.c);
        }
    }

    static class e {

        @SerializedName("service")
        public String a;

        @SerializedName("name")
        public String b;

        @SerializedName(RemoteMessageConst.DATA)
        public String c;

        e() {
            this.a = "";
            this.b = "";
            this.c = "";
        }

        static e a(String r1, String r2, String r3) {
            e r0 = new e();
            r0.a = r1;
            r0.b = r2;
            r0.c = r3;
            return r0;
        }

        public String toString() {
            return "SocketDataParam{service='" + this.a + "', name='" + this.b + "', data='" + this.c + "'}";
        }
    }

    a1(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
        d();
    }

    static /* synthetic */ void a(a1 r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.f(r1, r2, r3);
    }

    static /* synthetic */ void b(a1 r0, e r1, String r2) {
        r0.e(r1, r2);
    }

    static /* synthetic */ com.yy.appbase.web.b c(a1 r0) {
        return r0.a;
    }

    private void d() {
        com.yy.hiyo.proto.r.o().B(new c(this));
    }

    private void e(e r3, String r4) {
        com.yy.base.taskexecutor.u.W(new d(this, r4, r3, com.yy.base.utils.json.a.o(r3)));
    }

    private void f(IWebBusinessHandler r4, String r5, @Nullable IJsEventCallback r6) {
        com.yy.base.logger.m.l("SocketJsEvent", "sendSocketData paramJson: %s, callback: %s", new Object[]{r5, r6});
        e r7 = (e) com.yy.base.utils.json.a.j(r5, e.class);     // Catch: Exception -> L18
        if (r7 != null) goto L6;
    L14:
        com.yy.base.logger.m.d("SocketJsEvent", "sendSocketData paramJson is illegality", new Object[0]);
        if (r6 == null) goto L25;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    L25:
        return;
    L6:
        if (TextUtils.isEmpty(r7.a) == true) goto L14;
        if (TextUtils.isEmpty(r7.b) == true) goto L14;
        if (TextUtils.isEmpty(r7.c) == true) goto L14;
        com.yy.hiyo.proto.r.o().G(new KxdThrough.Builder().header(com.yy.hiyo.proto.r.o().l("ikxd_through_d")).uri(Uri.kUriWebMessageReq).web_message_req(new WebMessageReq.Builder().service(r7.a).name(r7.b).data(ByteString.encodeUtf8(r7.c)).build()).build(), new b(this, r6));
        return;
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("SocketJsEvent", e);
        if (r6 == null) goto L26;
        r6.callJs(BaseJsParam.errorParam(0, "parse paramJson failed, exception: " + e));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        com.yy.base.taskexecutor.u.q(new a(this, r2, r3, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.g;
    }
}
