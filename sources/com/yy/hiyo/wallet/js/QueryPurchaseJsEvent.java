package com.yy.hiyo.wallet.js;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class QueryPurchaseJsEvent implements JsEvent {

    @NotNull
    public static final a b = null;

    @NotNull
    private final kotlin.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.pay.callback.a<List<? extends com.yy.billing.base.a>> {
        final /* synthetic */ QueryPurchaseJsEvent a;
        final /* synthetic */ ProductType b;
        final /* synthetic */ e c;
        final /* synthetic */ IJsEventCallback d;

        b(QueryPurchaseJsEvent r1, ProductType r2, e r3, IJsEventCallback r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void d(QueryPurchaseJsEvent r0, e r1, List r2, IJsEventCallback r3) {
            f(r0, r1, r2, r3);
        }

        private static final void f(QueryPurchaseJsEvent r1, e r2, List r3, IJsEventCallback r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$param");
            List<String> r5 = r2.b();
            Intrinsics.e(r5);
            QueryPurchaseJsEvent.d(r1, r5, r3, r4);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(List<? extends com.yy.billing.base.a> r1) {
            e(r1);
        }

        public void e(@Nullable final List<? extends com.yy.billing.base.a> r5) {
            m.l("QueryPurchaseJsEvent", "queryUnConsumeProduct onSucceed data.size: %d", new Object[]{Integer.valueOf(r.t(r5))});
            QueryPurchaseJsEvent.c(this.a, this.b, r5);
            final QueryPurchaseJsEvent r0 = this.a;
            final e r1 = this.c;
            final IJsEventCallback r2 = this.d;
            u.q(new h(r0, r1, r5, r2));
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            m.d("QueryPurchaseJsEvent", "queryUnConsumeProduct onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r4), r5});
            IJsEventCallback r0 = this.d;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.errorParam(r4, r5));
            return;
        }
    }

    static {
        b = new a(null);
    }

    public QueryPurchaseJsEvent() {
        this.a = kotlin.k.b(QueryPurchaseJsEvent$rechargeHandler$2.INSTANCE);
    }

    public static /* synthetic */ void a(QueryPurchaseJsEvent r0, e r1, IJsEventCallback r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void b(QueryPurchaseJsEvent r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        g(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void c(QueryPurchaseJsEvent r0, ProductType r1, List r2) {
        r0.e(r1, r2);
    }

    public static final /* synthetic */ void d(QueryPurchaseJsEvent r0, List r1, List r2, IJsEventCallback r3) {
        r0.k(r1, r2, r3);
    }

    private final void e(ProductType r1, List<? extends com.yy.billing.base.a> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).NE();
    }

    private final n f() {
        return ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Ym(PayUtils.v());
    }

    private static final void g(QueryPurchaseJsEvent r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$webHandler");
        Intrinsics.checkNotNullParameter(r3, "$param");
        r1.h(r2, r3, r4);
    }

    private final void h(IWebBusinessHandler r6, String r7, final IJsEventCallback r8) {
        final e r9 = (e) com.yy.base.utils.json.a.j(r7, e.class);
        e r10 = null;
        if (r9 != null) goto L5;
        e r0 = null;
    L7:
        if (r0 == null) goto L24;
        List<String> r2 = r0.b();
        boolean r3 = true;
        if (r2 == null) goto L11;
        boolean r4 = !r2.isEmpty();
    L12:
        if (r4 == true) goto L15;
        r0 = null;
    L15:
        if (r0 == null) goto L24;
        if (ProductType.Companion.a(r0.a()) != null) goto L20;
        r3 = false;
    L20:
        if (r3 == false) goto L22;
        r10 = r0;
    L22:
        if (r10 == null) goto L24;
        u.W(new g(this, r9, r8));
        return;
    L11:
        r4 = false;
    L24:
        if (r8 == null) goto L28;
        r8.callJs(BaseJsParam.errorParam(0, "param illegal"));
        return;
    L28:
        return;
    L5:
        r0 = r9;
        goto L7
    }

    private static final void i(QueryPurchaseJsEvent r1, e r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.MessageBody.PARAM);
        r1.j(r2, r3);
    }

    private final void j(e r5, IJsEventCallback r6) {
        m.l("QueryPurchaseJsEvent", "queryPurchase %s", new Object[]{r5});
        ProductType r0 = ProductType.SUBS;
        n r2 = f();
        if (r2 == null) goto L5;
        r2.g(r0, new b(this, r0, r5, r6));
        return;
    L5:
        if (r6 == null) goto L9;
        r6.callJs(BaseJsParam.errorParam(0, "google service invalid"));
        return;
    }

    private final void k(List<String> r5, List<? extends com.yy.billing.base.a> r6, IJsEventCallback r7) {
        if (r6 != null) goto L4;
    L20:
        if (r7 == null) goto L30;
        r7.callJs(BaseJsParam.dataParam("[]"));
        return;
    L30:
        return;
    L4:
        if (r6.isEmpty() == true) goto L20;
        JSONArray r0 = new JSONArray();
        ArrayList r1 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L12;
        Object r2 = r8.next();
        if (r5.contains(((com.yy.billing.base.a) r2).d()) == false) goto L8;
        r1.add(r2);
        goto L8
    L12:
        Iterator r9 = r1.iterator();
    L14:
        if (r9.hasNext() == false) goto L16;
        com.yy.billing.base.a r10 = (com.yy.billing.base.a) r9.next();
        JSONObject r3 = com.yy.base.utils.json.a.e();
        r3.put("productId", r10.d());
        r3.put("purchase", r10.a());
        r0.put(r3);
        goto L14
    L16:
        String r11 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "array.toString()");
        m.l("QueryPurchaseJsEvent", "querySuccess result: %s", new Object[]{r11});
        if (r7 == null) goto L29;
        r7.callJs(BaseJsParam.dataParam(r11));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull final IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r4) == false) goto L9;
        m.d("QueryPurchaseJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L16;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L16:
        return;
    L9:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L14;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        if (r5 == null) goto L17;
        r5.callJs(BaseJsParam.errorParam(0, "network unavailable"));
        return;
    L17:
        return;
    L14:
        u.q(new f(this, r3, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.i.e;
        Intrinsics.checkNotNullExpressionValue(r0, "queryPurchase");
        return r0;
    }
}
