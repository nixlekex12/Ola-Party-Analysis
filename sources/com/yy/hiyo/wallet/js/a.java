package com.yy.hiyo.wallet.js;

import android.app.Activity;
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
import com.yy.hiyo.wallet.prop.buy.proto.res.ConsumeConfirmBroInfo;
import com.yy.hiyo.wallet.prop.buy.proto.res.GiftBagAcquireBroInfo;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;

/* JADX INFO: loaded from: classes9.dex */
public class a implements JsEvent {
    private IWebBusinessHandler a;
    private com.yy.hiyo.wallet.prop.buy.b b;
    private com.yy.framework.core.ui.dialog.frame.h c;
    private WebBusinessHandlerCallback d;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.js.a$a, reason: collision with other inner class name */
    class RunnableC2486a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ a c;

        RunnableC2486a(a r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.c, this.a, this.b);
        }
    }

    class b extends WebBusinessHandlerCallback {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
            super.onWebViewDestroy();
            a.c(this.a, null);
            if (a.d(this.a) == null) goto L5;
            a.d(this.a).f();
            a.e(this.a, null);
        L5:
            a.f(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ Activity b;
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.param.a c;
        final /* synthetic */ IJsEventCallback d;
        final /* synthetic */ a f;

        c(a r1, String r2, Activity r3, com.yy.hiyo.wallet.prop.buy.proto.param.a r4, IJsEventCallback r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("FTPayBuyGiftBagJsEvent", "bugGiftBag js param json: %s", new Object[]{this.a});
            a.g(this.f, this.b, this.c, this.d);
        }
    }

    class d implements com.yy.hiyo.wallet.prop.buy.b.k {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.prop.buy.b.k
        public Activity getActivity() {
            IWebBusinessHandler r0 = a.b(this.a);
            if (r0 != null) goto L5;
            return null;
        L5:
            if ((r0.getContext() instanceof Activity) == true) goto L7;
            return null;
        L7:
            return (Activity) r0.getContext();
        }
    }

    class e implements com.yy.hiyo.wallet.prop.buy.proto.callback.a {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ a b;

        e(a r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void a(ConsumeConfirmBroInfo r3) {
            m.l("FTPayBuyGiftBagJsEvent", "buyProp onConsumeConfirmBro info: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void b(GiftBagAcquireBroInfo r4) {
            m.l("FTPayBuyGiftBagJsEvent", "buyProp onAcquireGiftBagBro info: %s", new Object[]{r4});
            a.i(this.b, r4, this.a);
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void c(com.yy.hiyo.wallet.base.pay.bean.c r3) {
            m.l("FTPayBuyGiftBagJsEvent", "buyProp onRechargeSuccess data: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void d(com.yy.hiyo.wallet.base.revenue.prop.bean.d r3) {
            m.l("FTPayBuyGiftBagJsEvent", "buyProp onBuyPropResponse result: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void onFail(int r4, String r5) {
            m.d("FTPayBuyGiftBagJsEvent", "buyProp onFail code: %d, msg: %s", new Object[]{Integer.valueOf(r4), r5});
            a.h(this.b, r4, r5, this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ GiftBagAcquireBroInfo b;
        final /* synthetic */ a c;

        f(a r1, IJsEventCallback r2, GiftBagAcquireBroInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.j(this.c, this.a, this.b);
        }
    }

    public a() {
        this.d = new b(this);
    }

    static /* synthetic */ void a(a r0, String r1, IJsEventCallback r2) {
        r0.l(r1, r2);
    }

    static /* synthetic */ IWebBusinessHandler b(a r0) {
        return r0.a;
    }

    static /* synthetic */ IWebBusinessHandler c(a r0, IWebBusinessHandler r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.buy.b d(a r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.buy.b e(a r0, com.yy.hiyo.wallet.prop.buy.b r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void f(a r0) {
        r0.o();
    }

    static /* synthetic */ void g(a r0, Activity r1, com.yy.hiyo.wallet.prop.buy.proto.param.a r2, IJsEventCallback r3) {
        r0.k(r1, r2, r3);
    }

    static /* synthetic */ void h(a r0, int r1, String r2, IJsEventCallback r3) {
        r0.m(r1, r2, r3);
    }

    static /* synthetic */ void i(a r0, GiftBagAcquireBroInfo r1, IJsEventCallback r2) {
        r0.n(r1, r2);
    }

    static /* synthetic */ void j(a r0, IJsEventCallback r1, GiftBagAcquireBroInfo r2) {
        r0.p(r1, r2);
    }

    private void k(Activity r2, com.yy.hiyo.wallet.prop.buy.proto.param.a r3, @Nullable IJsEventCallback r4) {
        q(r2);
        com.yy.hiyo.wallet.prop.buy.b r5 = new com.yy.hiyo.wallet.prop.buy.b(new d(this));
        this.b = r5;
        r5.e(r3, new e(this, r4));
    }

    private void l(String r17, @Nullable IJsEventCallback r18) {
        com.yy.hiyo.wallet.prop.buy.proto.param.a r4 = null;
        com.yy.hiyo.wallet.prop.buy.proto.param.a r5 = (com.yy.hiyo.wallet.prop.buy.proto.param.a) com.yy.base.utils.json.a.j(r17, com.yy.hiyo.wallet.prop.buy.proto.param.a.class);     // Catch: Exception -> L13
        if (r5 != null) goto L48;
    L15:
        if (r5 != null) goto L20;
        m.d("FTPayBuyGiftBagJsEvent", "checkParam paramJson is illegal: %s", new Object[]{r17});
        if (r18 == null) goto L50;
        r18.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    L50:
        return;
    L20:
        r5.e = 2;
        if (r5.c() == null) goto L35;
        r5.c().A(101);
        r5.c().B(false);
        String r0 = l.l();
        if (TextUtils.isEmpty(r0) == true) goto L29;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L29;
        com.yy.hiyo.channel.base.service.j r8 = r7.tm(r0);
        if (r8 == null) goto L29;
        int r6 = r8.R2().yf().mode;
        String r9 = r8.R2().yf().getPluginId();
        int r12 = r6;
        boolean r13 = r8.T2().W8();
        String r14 = r9;
    L30:
        com.yy.hiyo.wallet.base.pay.bean.d r10 = r5.c();
        if (r0 != null) goto L33;
        String r15 = "";
    L34:
        r10.c(101, r12, r13, r14, r15);
        goto L35
    L33:
        r15 = r0;
    L29:
        r14 = "";
        r12 = -1;
        r13 = false;
    L35:
        IWebBusinessHandler r1 = this.a;
        if (r1 != null) goto L38;
    L42:
        m.d("FTPayBuyGiftBagJsEvent", "error with null activity", new Object[0]);
        if (r18 == null) goto L51;
        r18.callJs(BaseJsParam.errorParam(0, "error with null activity"));
        return;
    L51:
        return;
    L38:
        if ((r1.getContext() instanceof Activity) == false) goto L42;
        u.W(new c(this, r17, (Activity) r1.getContext(), r5, r18));
        return;
    L48:
    L11:
        e = e;
        r4 = r5;
    L14:
        m.c("FTPayBuyGiftBagJsEvent", r17, e, new Object[0]);
        r5 = r4;
        goto L15
    L6:
        if (r5.b() == null) goto L15;
        if (r5.b().f() <= 0) goto L15;
        r5.c().a("giftBagId", Integer.valueOf(r5.b().f()));     // Catch: Exception -> L11
        r5.c().a("giftBagName", r5.b().e());     // Catch: Exception -> L11
    L13:
        e = e;
        goto L14
    }

    private void m(int r5, String r6, @Nullable IJsEventCallback r7) {
        com.yy.hiyo.wallet.prop.buy.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.f();
    L5:
        o();
        if (r7 != null) goto L9;
        return;
    L9:
        if (r5 != 20001) goto L11;
    L19:
        int r1 = 2;
        StringBuilder r2 = new StringBuilder();
        String r3 = "cancel by user. code: ";
    L20:
        r2.append(r3);
        r2.append(r5);
        r2.append("; errorMsg: ");
        r2.append(r6);
        BaseJsParam r8 = BaseJsParam.errorParam(r1, r2.toString());
    L21:
        r7.callJs(r8);
        return;
    L11:
        if (r5 == 20101) goto L19;
        if (r5 == 10006) goto L19;
        if (r5 != 20982) goto L18;
        r8 = BaseJsParam.errorParam(-18, r6);
        goto L21
    L18:
        r1 = 0;
        r2 = new StringBuilder();
        r3 = "code: ";
        goto L20
    }

    private void n(GiftBagAcquireBroInfo r2, @Nullable IJsEventCallback r3) {
        com.yy.hiyo.wallet.prop.buy.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.f();
    L5:
        o();
        if (r3 != null) goto L8;
        return;
    L8:
        u.q(new f(this, r3, r2));
    }

    private void o() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
        this.c = null;
        return;
    }

    private void p(IJsEventCallback r2, GiftBagAcquireBroInfo r3) {
        r2.callJs(BaseJsParam.dataParam(com.yy.base.utils.json.a.o(r3)));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("FTPayBuyGiftBagJsEvent", e);
        r2.callJs(BaseJsParam.errorParam(0, "parse data to json error"));
    }

    private void q(Activity r2) {
        this.c = new com.yy.framework.core.ui.dialog.frame.h(r2);
        m0 r3 = new m0();
        r3.h(false);
        this.c.x(r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        this.a = r4;
        if (TextUtils.isEmpty(r5) == false) goto L9;
        m.d("FTPayBuyGiftBagJsEvent", "param is empty", new Object[0]);
        if (r6 == null) goto L16;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L16:
        return;
    L9:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L14;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        m.d("FTPayBuyGiftBagJsEvent", "network unavailable", new Object[0]);
        if (r6 == null) goto L17;
        r6.callJs(BaseJsParam.errorParam(0, "network unavailable"));
        return;
    L17:
        return;
    L14:
        r4.addWebViewListener(this.d);
        u.q(new RunnableC2486a(this, r5, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.i.d;
    }
}
