package com.yy.hiyo.wallet.js;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class i implements JsEvent {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private com.yy.hiyo.wallet.base.revenue.pay.b b;
    private WebBusinessHandlerCallback c;

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ i d;

        a(i r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.a(this.d, this.a, this.b, this.c);
        }
    }

    class b extends WebBusinessHandlerCallback {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
            super.onWebViewDestroy();
            if (i.b(this.a) == null) goto L5;
            i.b(this.a).c();
            i.c(this.a, null);
        L5:
            i.d(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d b;
        final /* synthetic */ Activity c;
        final /* synthetic */ IJsEventCallback d;
        final /* synthetic */ i f;

        c(i r1, String r2, com.yy.hiyo.wallet.base.pay.bean.d r3, Activity r4, IJsEventCallback r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("FTPayRechargeJsEvent", " recharge js param json: %s", new Object[]{this.a});
            i.e(this.f, this.b, this.c, this.d);
        }
    }

    class d extends com.yy.hiyo.wallet.base.pay.callback.d {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ i b;

        d(i r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            e(r1);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.c
        public int c() {
            return 3;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d
        public void e(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r6) {
            m.l("FTPayRechargeJsEvent", "rechargeAsync onSucceed data: %s", new Object[]{r6});
            i.d(this.b);
            if (this.a != null) goto L5;
            return;
        L5:
            if (r6 != null) goto L8;
            this.a.callJs(BaseJsParam.errorParam(0, "recharge success but data is null"));
            return;
        L8:
            this.a.callJs(BaseJsParam.codeParam(1, BaseJsParam.builder().put("currencyType", Integer.valueOf(r6.h())).put("unitPrice", Double.valueOf(r6.b())).put("currencyAmount", Long.valueOf(r6.g())).put("bonusCurrencyAmount", Long.valueOf(r6.d())).put("orderId", r6.e()).jsonData()));
            ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Yo(false, null);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r6, String r7) {
            super.onFailed(r6, r7);
            m.d("FTPayRechargeJsEvent", "rechargeAsync onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r6), r7});
            i.d(this.b);
            if (this.a != null) goto L6;
            return;
        L6:
            if (r6 != 20001) goto L8;
        L16:
            BaseJsParam r8 = BaseJsParam.errorParam(2, "cancel by user. code: " + r6 + "; errorMsg: " + r7);
        L17:
            this.a.callJs(r8);
            return;
        L8:
            if (r6 == 20101) goto L16;
            if (r6 == 10006) goto L16;
            if (r6 != 40982) goto L15;
            r8 = BaseJsParam.errorParam(-18, r7);
            goto L17
        L15:
            r8 = BaseJsParam.errorParam(0, "code: " + r6 + "; errorMsg: " + r7);
            goto L17
        }
    }

    public i() {
        this.c = new b(this);
    }

    static /* synthetic */ void a(i r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.h(r1, r2, r3);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.pay.b b(i r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.pay.b c(i r0, com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void d(i r0) {
        r0.f();
    }

    static /* synthetic */ void e(i r0, com.yy.hiyo.wallet.base.pay.bean.d r1, Activity r2, IJsEventCallback r3) {
        r0.g(r1, r2, r3);
    }

    private void f() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        this.a = null;
        return;
    }

    private void g(com.yy.hiyo.wallet.base.pay.bean.d r4, Activity r5, @Nullable IJsEventCallback r6) {
        i(r5);
        m.l("FTPayRechargeJsEvent", "recharge msg intercept: %b, %s", new Object[]{Boolean.valueOf(r4.y()), r4});
        this.b = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class)).Vd(PayUtils.v(), r5, r4, new d(this, r6));
    }

    private void h(@NonNull IWebBusinessHandler r11, String r12, @Nullable IJsEventCallback r13) {
        com.yy.hiyo.wallet.base.pay.bean.d r2 = (com.yy.hiyo.wallet.base.pay.bean.d) com.yy.base.utils.json.a.j(r12, com.yy.hiyo.wallet.base.pay.bean.d.class);     // Catch: Exception -> L5
    L8:
        if (r2 != null) goto L13;
        m.d("FTPayRechargeJsEvent", "rechargeAsync json: %s", new Object[]{r12});
        if (r13 == null) goto L41;
        r13.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    L41:
        return;
    L13:
        String r3 = r2.j();
        if (TextUtils.isEmpty(r3) == false) goto L35;
    L21:
        r2.A(100);
        r2.c(100, -1, false, "", "");
        String r0 = l.l();
        if (r0 != null) goto L24;
        r0 = "";
    L24:
        r2.a("cid", r0);
        r2.B(true);
        Context r1 = r11.getContext();
        if ((r1 instanceof Activity) == true) goto L33;
        if (r13 == null) goto L29;
        r13.callJs(BaseJsParam.errorParam(0, "error with null activity"));
    L29:
        if (com.yy.base.utils.g.e() == true) goto L32;
        return;
    L32:
        throw new IllegalArgumentException("activity is null " + r1);
    L33:
        u.W(new c(this, r12, r2, (Activity) r11.getContext(), r13));
        return;
    L35:
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L20
        Iterator<String> r5 = r4.keys();     // Catch: JSONException -> L20
    L17:
        if (r5.hasNext() == false) goto L21;
        String r6 = r5.next();     // Catch: JSONException -> L20
        r2.a(r6, r4.opt(r6));     // Catch: JSONException -> L20
    L20:
        m.d("FTPayRechargeJsEvent", "rechargeAsync expand json: %s", new Object[]{r3});
    L5:
        e = move-exception;
        m.c("FTPayRechargeJsEvent", r12, e, new Object[0]);
        r2 = null;
        goto L8
    }

    private void i(Activity r2) {
        this.a = new com.yy.framework.core.ui.dialog.frame.h(r2);
        m0 r3 = new m0();
        r3.h(false);
        this.a.x(r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        if (TextUtils.isEmpty(r5) == false) goto L9;
        m.d("FTPayRechargeJsEvent", "param is empty", new Object[0]);
        if (r6 == null) goto L16;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L16:
        return;
    L9:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L14;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        m.d("FTPayRechargeJsEvent", "network unavailable", new Object[0]);
        if (r6 == null) goto L17;
        r6.callJs(BaseJsParam.errorParam(0, "network unavailable"));
        return;
    L17:
        return;
    L14:
        r4.addWebViewListener(this.c);
        u.q(new a(this, r4, r5, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.i.c;
    }
}
