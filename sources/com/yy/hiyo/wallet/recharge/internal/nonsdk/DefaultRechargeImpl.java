package com.yy.hiyo.wallet.recharge.internal.nonsdk;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.RechargeDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.sku.SkuDetailManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class DefaultRechargeImpl implements com.yy.hiyo.wallet.base.revenue.internal.c<com.yy.hiyo.wallet.pay.proto.bean.a> {

    @NotNull
    private final SkuDetailManager a;

    @NotNull
    private final f.b b;

    @NotNull
    private final f.b c;

    @NotNull
    private final f d;

    @NotNull
    private final kotlin.j e;

    public static final class a implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> {
        final /* synthetic */ RechargeDbBean a;
        final /* synthetic */ com.yy.appbase.data.j<RechargeDbBean> b;

        a(RechargeDbBean r1, com.yy.appbase.data.j<RechargeDbBean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.pay.bean.c r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r4) {
            m.l("FTPay.RechargeService.Default", "reportRecharge onSucceed data: %s, bean: %s", new Object[]{r4, this.a});
            if (r4 == null) goto L5;
            this.a.z(r4.g());
        L5:
            PayUtils.K(this.a, 20, this.b);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            m.d("FTPay.RechargeService.Default", "reportRecharge onFailed code: %d, msg: %s, bean: %s", new Object[]{Integer.valueOf(r5), r6, this.a});
            if (r5 != 50980) goto L5;
            m.l("FTPay.RechargeService.Default", "return -20 order had finish", new Object[0]);
            PayUtils.K(this.a, 2, this.b);
            return;
        L5:
            this.a.t();
            this.b.U(this.a, false);
        }
    }

    public DefaultRechargeImpl(@NotNull SkuDetailManager r2) {
        Intrinsics.checkNotNullParameter(r2, "skuDetailManager");
        this.a = r2;
        this.b = new f.b(1805);
        this.c = new f.b(1826);
        this.d = new f();
        this.e = k.b(DefaultRechargeImpl$couponRequest$2.INSTANCE);
    }

    public static /* synthetic */ void h(com.yy.hiyo.wallet.base.pay.callback.b r0, ArrayList r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void i(Function1 r0, com.yy.hiyo.wallet.base.revenue.internal.b r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void j(com.yy.hiyo.wallet.base.pay.bean.c r0, com.yy.appbase.data.j r1, ArrayList r2) {
        t(r0, r1, r2);
    }

    public static /* synthetic */ void k(DefaultRechargeImpl r0, com.yy.appbase.data.j r1, ArrayList r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void l(com.yy.hiyo.wallet.base.revenue.internal.b r0) {
        o(r0);
    }

    private final void m(String r3) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        final com.yy.appbase.data.j r1 = ((o) r0.U(o.class)).Pk(RechargeDbBean.class);
        if ((r1 instanceof com.yy.appbase.data.j) == true) goto L6;
        r1 = null;
    L6:
        if (r1 == null) goto L9;
        r1.H(r3, new b(this, r1));
        return;
    }

    private static final void n(DefaultRechargeImpl r2, com.yy.appbase.data.j r3, ArrayList r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$db");
        RechargeDbBean r0 = null;
        if (r4 != null) goto L5;
    L10:
        Object r5 = null;
    L12:
        if ((r5 instanceof RechargeDbBean) == false) goto L14;
        r0 = (RechargeDbBean) r5;
    L14:
        if (r0 == null) goto L17;
        r2.r(r3, r0);
        return;
    L17:
        return;
    L5:
        if ((!r4.isEmpty()) == true) goto L8;
        r4 = null;
    L8:
        if (r4 == null) goto L10;
        r5 = r4.get(0);
        goto L12
    }

    private static final void o(com.yy.hiyo.wallet.base.revenue.internal.b r3) {
        m.l("FTPay.RechargeService.Default", "checkHangJob finished", new Object[0]);
        r3.destroy();
    }

    private static final void p(com.yy.hiyo.wallet.base.pay.callback.b r1, ArrayList r2) {
        if (r.f(r2) == false) goto L7;
        if (r1 == null) goto L11;
        r1.a("");
        return;
    L11:
        return;
    L7:
        RechargeDbBean r3 = (RechargeDbBean) r2.get(0);
        if (r1 == null) goto L12;
        r1.a(r3.j());
        return;
    }

    private static final void q(Function1 r1, com.yy.hiyo.wallet.base.revenue.internal.b r2) {
        Intrinsics.checkNotNullParameter(r1, "$onFinish");
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.revenue.pay.IRechargeHandler");
        r1.invoke((com.yy.hiyo.wallet.base.revenue.pay.b) r2);
    }

    private final void r(com.yy.appbase.data.j<RechargeDbBean> r11, RechargeDbBean r12) {
        String r5 = r12.h();
        if (TextUtils.isEmpty(r12.l()) == false) goto L6;
        m.l("FTPay.RechargeService.Default", "reportRecharge purchaseData is empty, payload: %s", new Object[]{r5});
        f();
        return;
    L6:
        c(PayUtils.v(), DefaultRechargeImpl$reportRecharge$1.INSTANCE).a(null, com.yy.hiyo.wallet.base.pay.bean.d.q(r12), com.yy.hiyo.wallet.base.pay.bean.d.p(r12), r12.f(), r5, false, false, 2, new a(r12, r11));
    }

    private final void s(final com.yy.hiyo.wallet.base.pay.bean.c r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        c0 r0 = ServiceManagerProxy.d();
        final com.yy.appbase.data.j r1 = null;
        if (r0 == null) goto L9;
        o r2 = (o) r0.U(o.class);
        if (r2 == null) goto L9;
        com.yy.appbase.data.j r3 = r2.Pk(RechargeDbBean.class);
    L11:
        if ((r3 instanceof com.yy.appbase.data.j) == false) goto L13;
        r1 = r3;
    L13:
        if (r1 != null) goto L15;
        return;
    L15:
        r1.H(r4.e(), new d(r4, r1));
        return;
    L9:
        r3 = null;
        goto L11
    }

    private static final void t(com.yy.hiyo.wallet.base.pay.bean.c r20, com.yy.appbase.data.j r21, ArrayList r22) {
        Intrinsics.checkNotNullParameter(r21, "$box");
        if (r.f(r22) == true) goto L5;
        PayUtils.K((RechargeDbBean) r22.get(0), 2, r21);
        return;
    L5:
        if (PayPlatform.isLocalPayChannel(r20.l()) == true) goto L7;
        return;
    L7:
        PayUtils.L(new RechargeDbBean(r20.e(), "", r20.b(), r20.g(), "", 0, r20.q(), "", 0, r20.e(), true, r20.s(), r20.h(), r20.l()), 2, r21, true);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void Y0(@Nullable final com.yy.hiyo.wallet.base.pay.callback.b r4) {
        if (ServiceManagerProxy.d() == null) goto L17;
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.U(o.class) == null) goto L17;
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        com.yy.appbase.data.j r0 = ((o) r2.U(o.class)).Pk(RechargeDbBean.class);
        if ((r0 instanceof com.yy.appbase.data.j) == true) goto L11;
        r0 = null;
    L11:
        if (r0 != null) goto L15;
        if (r4 == null) goto L20;
        r4.a("");
        return;
    L20:
        return;
    L15:
        r0.K(new e(r4), 1);
        return;
    L17:
        if (r4 == null) goto L21;
        r4.a("");
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    @NotNull
    public String a() {
        String r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.h.a();
        Intrinsics.checkNotNullExpressionValue(r0, "getUUID()");
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void b(@NotNull com.yy.hiyo.wallet.base.pay.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        s(r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    @NotNull
    public com.yy.hiyo.wallet.base.revenue.pay.b c(@NotNull PayPlatform r4, @NotNull final Function1<? super com.yy.hiyo.wallet.base.revenue.pay.b, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "platform");
        Intrinsics.checkNotNullParameter(r5, "onFinish");
        return new com.yy.hiyo.wallet.pay.handler.f(this, r4, this.a, new com.yy.hiyo.wallet.recharge.internal.nonsdk.a(r5));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    @NotNull
    public com.yy.hiyo.wallet.base.revenue.internal.d d(int r2) {
        if (r2 != 1826) goto L7;
        return this.c;
    L7:
        return this.b;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void e(@NotNull Object r1) {
        com.yy.hiyo.wallet.base.revenue.internal.c.a.a(this, r1);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void f() {
        com.yy.hiyo.wallet.base.m r0 = (com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.wallet.pay.PayService");
        new com.yy.hiyo.wallet.pay.handler.b((com.yy.hiyo.wallet.pay.f) r0, new c());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void f1(@NotNull String r1, @Nullable Function2<? super Integer, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "orderId");
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void g(int r8, int r9, @NotNull String r10, @Nullable Map<String, ? extends Object> r11, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r12) {
        Intrinsics.checkNotNullParameter(r10, "pageId");
        f r1 = this.d;
        com.yy.hiyo.wallet.base.revenue.internal.d r13 = d(r9);
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.wallet.recharge.internal.nonsdk.RemoteProductList.Storage");
        r1.e(r8, r9, r11, r12, (f.b) r13);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void r1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "orderId");
        m(r2);
    }
}
