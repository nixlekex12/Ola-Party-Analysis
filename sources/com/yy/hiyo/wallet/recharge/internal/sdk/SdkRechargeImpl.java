package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.revenuesdk.RevenueSdkProxy;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.GetChargeOrderStatusResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SdkRechargeImpl implements com.yy.hiyo.wallet.base.revenue.internal.c<com.yy.hiyo.wallet.pay.proto.bean.a> {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    public static final class a implements com.yy.hiyo.wallet.recharge.internal.sdk.d.b {
        final /* synthetic */ SdkRechargeImpl a;

        a(SdkRechargeImpl r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.recharge.internal.sdk.d.b
        @NotNull
        public IAppPayService a() {
            IAppPayService r0 = SdkRechargeImpl.i(this.a);
            Intrinsics.checkNotNullExpressionValue(r0, "sdkService");
            return r0;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GetChargeOrderStatusResult.OrderStatus.values().length];
            r0[GetChargeOrderStatusResult.OrderStatus.DELIVERED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r0[GetChargeOrderStatusResult.OrderStatus.PAY_CANCEL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r0[GetChargeOrderStatusResult.OrderStatus.PAY_PENDING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[GetChargeOrderStatusResult.OrderStatus.ORDER_FAILED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[GetChargeOrderStatusResult.OrderStatus.RISK_INTERCEPTION.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r0[GetChargeOrderStatusResult.OrderStatus.PAY_FAILED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            a = r0;
        }
    }

    public static final class c implements com.yy.mobile.framework.revenuesdk.baseapi.a<GetChargeOrderStatusResult> {
        final /* synthetic */ String a;
        final /* synthetic */ Function2<Integer, String, Unit> b;
        final /* synthetic */ SdkRechargeImpl c;

        /* JADX WARN: Multi-variable type inference failed */
        c(String r1, Function2<? super Integer, ? super String, Unit> r2, SdkRechargeImpl r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(GetChargeOrderStatusResult r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r4, @Nullable String r5, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            Object[] r0 = new Object[4];
            r0[0] = Integer.valueOf(r4);
            r0[1] = r5;
            r0[2] = this.a;
            if (r6 == null) goto L5;
            String r7 = com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r6);
        L6:
            r0[3] = r7;
            m.d("FTPay.SDK", "checkOrderState onFail code: %d result: %s, orderId: %s, callbackOrderId: %s", r0);
            if (r4 != 0) goto L9;
            r4 = 1000;
        L9:
            Function2<Integer, String, Unit> r8 = this.b;
            if (r8 == null) goto L13;
            r8.invoke(Integer.valueOf(r4), this.a);
            return;
        L13:
            return;
        L5:
            r7 = null;
            goto L6
        }

        public void e(@Nullable GetChargeOrderStatusResult r7, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r8) {
            Object[] r0 = new Object[3];
            if (r7 == null) goto L5;
            GetChargeOrderStatusResult.OrderStatus r2 = r7.a();
        L6:
            r0[0] = r2;
            if (r8 == null) goto L9;
            String r9 = com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r8);
        L10:
            r0[1] = r9;
            r0[2] = this.a;
            m.l("FTPay.SDK", "checkOrderState onSuccess result: %s, orderId: %s, callbackOrderId: %s", r0);
            if (r7 == null) goto L18;
            String r10 = this.a;
            SdkRechargeImpl r1 = this.c;
            LinkedHashMap r3 = new LinkedHashMap();
            r3.put("purchase_state", "2");
            if (r7.a() != GetChargeOrderStatusResult.OrderStatus.PAY_PENDING) goto L15;
            PayUtils.H(r10, null, 0, r3);
            goto L18
        L15:
            int r11 = SdkRechargeImpl.k(r1, r7.a());
            if (r11 == 0) goto L18;
            PayUtils.H(r10, null, r11, r3);
        L18:
            Function2<Integer, String, Unit> r12 = this.b;
            if (r12 == null) goto L22;
            r12.invoke(0, this.a);
            return;
        L22:
            return;
        L9:
            r9 = null;
            goto L10
        L5:
            r2 = null;
            goto L6
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.pay.callback.a<List<? extends ProductItemInfo>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> a;
        final /* synthetic */ SdkRechargeImpl b;

        d(com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r1, SdkRechargeImpl r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(List<? extends ProductItemInfo> r1) {
            d(r1);
        }

        public void d(@Nullable List<? extends ProductItemInfo> r2) {
            com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r0 = this.a;
            if (r0 == null) goto L5;
            r0.b(r2);
        L5:
            if (r2 != null) goto L7;
            return;
        L7:
            if ((!r2.isEmpty()) == false) goto L11;
            SdkRechargeImpl.j(this.b).f(r2);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r2, @Nullable String r3) {
            com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFailed(r2, r3);
            return;
        }
    }

    public static final class e implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
        final /* synthetic */ String a;

        e(String r1) {
            this.a = r1;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r13, @Nullable String r14, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r15) {
            Object[] r0 = new Object[4];
            r0[0] = Integer.valueOf(r13);
            r0[1] = r14;
            r0[2] = this.a;
            if (r15 == null) goto L5;
            String r16 = com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r15);
        L6:
            r0[3] = r16;
            m.d("FTPay.SDK", "retryUpdateState onFail code: %d result: %s, orderId: %s, callbackOrderId: %s", r0);
            if (r13 != (-20)) goto L9;
            PayUtils.I(this.a, null, 2, null, 8, null);
            return;
        L9:
            PayUtils.I(this.a, null, 21, null, 8, null);
            return;
        L5:
            r16 = null;
            goto L6
        }

        public void e(@Nullable String r7, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r8) {
            Object[] r0 = new Object[3];
            r0[0] = r7;
            if (r8 == null) goto L5;
            String r9 = com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r8);
        L6:
            r0[1] = r9;
            r0[2] = this.a;
            m.l("FTPay.SDK", "retryUpdateState result: %s, orderId: %s, , callbackOrderId: %s", r0);
            if (r8 != null) goto L9;
            return;
        L9:
            if (com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r8) == null) goto L13;
            PayUtils.I(this.a, null, 2, null, 8, null);
            return;
        L13:
            return;
        L5:
            r9 = null;
            goto L6
        }
    }

    public SdkRechargeImpl() {
        this.a = kotlin.k.b(SdkRechargeImpl$sdkService$2.INSTANCE);
        com.yy.hiyo.wallet.recharge.internal.sdk.d.a.b(new a(this));
        this.b = kotlin.k.b(SdkRechargeImpl$storage$2.INSTANCE);
        this.c = kotlin.k.b(SdkRechargeImpl$crystalStorage$2.INSTANCE);
        this.d = kotlin.k.b(new SdkRechargeImpl$couponRepository$2(this));
    }

    public static /* synthetic */ void h(SdkRechargeImpl r0, com.yy.hiyo.wallet.base.pay.callback.b r1, List r2) {
        m(r0, r1, r2);
    }

    public static final /* synthetic */ IAppPayService i(SdkRechargeImpl r0) {
        return r0.n();
    }

    public static final /* synthetic */ i j(SdkRechargeImpl r0) {
        return r0.o();
    }

    public static final /* synthetic */ int k(SdkRechargeImpl r0, GetChargeOrderStatusResult.OrderStatus r1) {
        return r0.p(r1);
    }

    private final i l() {
        return (i) this.c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    private static final void m(SdkRechargeImpl r3, final com.yy.hiyo.wallet.base.pay.callback.b r4, List r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        T r1 = 0;
        r1 = 0;
        r1 = 0;
        if (r5 != null) goto L5;
    L12:
        r0.element = r1;
        com.yy.weight.extensions.k.w(r3, new SdkRechargeImpl$getRecentPay$1$1(r4, r0));
        return;
    L5:
        if ((!r5.isEmpty()) == true) goto L8;
        r5 = null;
    L8:
        if (r5 == null) goto L12;
        com.yy.mobile.framework.revenuesdk.payapi.e r6 = (com.yy.mobile.framework.revenuesdk.payapi.e) r5.get(0);
        if (r6 == null) goto L12;
        r1 = r6.b();
        goto L12
    }

    private final IAppPayService n() {
        return (IAppPayService) this.a.getValue();
    }

    private final i o() {
        return (i) this.b.getValue();
    }

    private final int p(GetChargeOrderStatusResult.OrderStatus r2) {
        switch(b.a[r2.ordinal()]) {
            case 1: goto L6;
            case 2: goto L8;
            case 3: goto L8;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return 0;
    L5:
        return 12;
    L6:
        return 2;
    L8:
        return 10;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void Y0(@Nullable final com.yy.hiyo.wallet.base.pay.callback.b r6) {
        n().getPaidProducts(com.yy.base.g.b, com.yy.appbase.account.b.n(), new h(this, r6));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    @NotNull
    public String a() {
        String r0 = RevenueSdkProxy.h().k().a();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().revenue.generatePageId()");
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void b(@NotNull com.yy.hiyo.wallet.base.pay.bean.c r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r0 = new com.yy.mobile.framework.revenuesdk.baseapi.deliver.a();
        r0.f(r6.b());
        r0.g(r6.c());
        r0.h(r6.d());
        r0.j(r6.g());
        r0.k(r6.h());
        String r1 = r6.i();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L6:
        r0.l(r1);
        String r3 = r6.j();
        if (r3 != null) goto L9;
        r3 = "";
    L10:
        r0.m(r3);
        r0.n(r6.s());
        String r4 = r6.e();
        if (r4 != null) goto L13;
        r4 = "";
    L14:
        r0.i(r4);
        String r5 = r6.l();
        if (r5 != null) goto L17;
        r5 = "";
    L18:
        r0.p(r5);
        String r7 = r6.m();
        if (r7 != null) goto L21;
        r7 = "";
    L22:
        r0.q(r7);
        r0.r(r6.n());
        r0.t(r6.p());
        r0.u(r6.q());
        String r8 = r6.k();
        if (r8 != null) goto L25;
        r8 = "";
    L26:
        r0.o(r8);
        String r9 = r6.o();
        if (r9 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue(r9, "info.traceId ?: \"\"");
        r2 = r9;
    L30:
        r0.s(r2);
        RevenueSdkProxy.h().k().onDeliverResult(true, 0, r0);
        if (PayPlatform.isLocalPayChannel(r6.l()) == false) goto L37;
        LinkedHashMap r10 = new LinkedHashMap();
        if (r6.r() == false) goto L35;
        r10.put("currencyAmount", String.valueOf(r6.g()));
        r10.put("isConvert", "true");
    L35:
        PayUtils.H(r6.e(), r6.j(), 2, r10);
        return;
    L37:
        return;
    L25:
        Intrinsics.checkNotNullExpressionValue(r8, "info.pageId ?: \"\"");
        goto L26
    L21:
        Intrinsics.checkNotNullExpressionValue(r7, "info.payMethod ?: \"\"");
        goto L22
    L17:
        Intrinsics.checkNotNullExpressionValue(r5, "info.payChannel ?: \"\"");
        goto L18
    L13:
        Intrinsics.checkNotNullExpressionValue(r4, "info.chOrderId ?: \"\"");
        goto L14
    L9:
        Intrinsics.checkNotNullExpressionValue(r3, "info.gpOrder ?: \"\"");
        goto L10
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "info.expand ?: \"\"");
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    @NotNull
    public com.yy.hiyo.wallet.base.revenue.pay.b c(@NotNull PayPlatform r4, @NotNull Function1<? super com.yy.hiyo.wallet.base.revenue.pay.b, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "platform");
        Intrinsics.checkNotNullParameter(r5, "onFinish");
        IAppPayService r1 = n();
        Intrinsics.checkNotNullExpressionValue(r1, "sdkService");
        return new SdkRechargeHandler(r1, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    @NotNull
    public com.yy.hiyo.wallet.base.revenue.internal.d d(int r2) {
        if (r2 != 1826) goto L7;
        return l();
    L7:
        return o();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void e(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        if ((r2 instanceof com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a) == false) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0 = (com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a) r2;
    L6:
        if (r0 == null) goto L9;
        RevenueSdkProxy.h().k().g((com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a) r2);
        return;
    L9:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void f() {
        m.l("FTPay.SDK", "checkHangJob", new Object[0]);
        SdkHangJob.a r0 = SdkHangJob.b;
        IAppPayService r1 = n();
        Intrinsics.checkNotNullExpressionValue(r1, "sdkService");
        SdkHangJob.c(r0.a(r1), null, 1, null);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void f1(@NotNull String r4, @Nullable Function2<? super Integer, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "orderId");
        m.l("FTPay.SDK", "checkOrderState orderId: " + r4, new Object[0]);
        com.yy.mobile.framework.revenuesdk.payapi.request.d r0 = new com.yy.mobile.framework.revenuesdk.payapi.request.d(r4, null, 2, null);
        r0.v(com.yy.base.g.b);
        r0.G(com.yy.appbase.account.b.n());
        n().getChargeOrderStatus(r0, new c(r4, r5, this));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void g(int r8, int r9, @NotNull String r10, @Nullable Map<String, ? extends Object> r11, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r12) {
        Intrinsics.checkNotNullParameter(r10, "pageId");
        IAppPayService r0 = n();
        Intrinsics.checkNotNullExpressionValue(r0, "sdkService");
        new j(r0).c(r8, r9, r10, r11, new d(r12, this));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.c
    public void r1(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "orderId");
        n().doReportPurchase(com.yy.base.g.b, com.yy.appbase.account.b.n(), r9, PayType.GOOGLE_PLAY, new e(r9));
    }
}
