package com.yy.hiyo.wallet.recharge.internal.sdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.u;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
public final class SdkRechargeHandler implements com.yy.hiyo.wallet.base.revenue.pay.b, com.yy.hiyo.wallet.base.revenue.internal.b {

    @NotNull
    private final IAppPayService a;

    @NotNull
    private final PayPlatform b;

    @NotNull
    private final Function1<com.yy.hiyo.wallet.base.revenue.pay.b, Unit> c;

    @Nullable
    private com.yy.hiyo.wallet.pay.handler.h d;

    @NotNull
    private final com.yy.hiyo.wallet.pay.monitor.a f;

    public static final class a implements com.yy.mobile.framework.revenuesdk.payapi.callback.a {
        final /* synthetic */ n<Integer, String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> a;
        final /* synthetic */ Function2<PurchaseStatus, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> b;
        final /* synthetic */ Function2<String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        a(n<? super Integer, ? super String, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r1, Function2<? super PurchaseStatus, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r2, Function2<? super String, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(Object r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e((String) r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r2, @Nullable String r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            this.a.invoke(Integer.valueOf(r2), r3, r4);
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void c() {
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void d(@Nullable PurchaseStatus r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            this.b.invoke(r2, r3);
        }

        public void e(@Nullable String r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            this.c.invoke(r2, r3);
        }
    }

    public static final class b implements com.yy.mobile.framework.revenuesdk.payapi.c<String> {
        final /* synthetic */ n<Integer, String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> a;
        final /* synthetic */ Function2<PurchaseStatus, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> b;
        final /* synthetic */ Function2<String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        b(n<? super Integer, ? super String, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r1, Function2<? super PurchaseStatus, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r2, Function2<? super String, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(Object r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e((String) r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r2, @Nullable String r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            this.a.invoke(Integer.valueOf(r2), r3, r4);
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void c() {
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void d(@Nullable PurchaseStatus r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            this.b.invoke(r2, r3);
        }

        public void e(@Nullable String r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            this.c.invoke(r2, r3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SdkRechargeHandler(@NotNull IAppPayService r2, @NotNull PayPlatform r3, @NotNull Function1<? super com.yy.hiyo.wallet.base.revenue.pay.b, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "sdkService");
        Intrinsics.checkNotNullParameter(r3, "platform");
        Intrinsics.checkNotNullParameter(r4, "onFinish");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = new com.yy.hiyo.wallet.pay.monitor.a();
    }

    public static /* synthetic */ void e(com.yy.mobile.framework.revenuesdk.baseapi.c r0, SdkRechargeHandler r1, Activity r2, com.yy.hiyo.wallet.base.pay.bean.d r3, com.yy.hiyo.wallet.base.pay.callback.c r4, int r5, String r6, String r7, boolean r8) {
        q(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void f(Function0 r0, com.yy.hiyo.wallet.base.revenue.internal.b r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void g(SdkRechargeHandler r0, boolean r1) {
        p(r0, r1);
    }

    public static final /* synthetic */ void h(SdkRechargeHandler r0, Activity r1, com.yy.hiyo.wallet.base.pay.bean.d r2, int r3, String r4, com.yy.mobile.framework.revenuesdk.baseapi.c r5, long r6, com.yy.hiyo.wallet.base.pay.callback.c r8, String r9) {
        r0.o(r1, r2, r3, r4, r5, r6, r8, r9);
    }

    public static final /* synthetic */ String i(SdkRechargeHandler r0, com.yy.mobile.framework.revenuesdk.baseapi.c r1, String r2) {
        return r0.r(r1, r2);
    }

    public static final /* synthetic */ Function1 j(SdkRechargeHandler r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.pay.monitor.a k(SdkRechargeHandler r0) {
        return r0.f;
    }

    public static final /* synthetic */ PayPlatform l(SdkRechargeHandler r0) {
        return r0.b;
    }

    private final void m(Activity r3, int r4, String r5, final Function0<Unit> r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.b;
        r0.arg1 = r4;
        r0.obj = r5;
        v.r().v(r0);
        new com.yy.hiyo.wallet.pay.question.c().u(r3, new g(r6));
    }

    private static final void n(Function0 r0, com.yy.hiyo.wallet.base.revenue.internal.b r1) {
        Intrinsics.checkNotNullParameter(r0, "$onFinish");
        r0.invoke();
    }

    private final void o(final Activity r19, final com.yy.hiyo.wallet.base.pay.bean.d r20, int r21, String r22, final com.yy.mobile.framework.revenuesdk.baseapi.c r23, long r24, final com.yy.hiyo.wallet.base.pay.callback.c r26, final String r27) {
        final int r12 = com.yy.hiyo.wallet.recharge.internal.sdk.b.c(r23, r21, r20);
        final String r14 = "sdkCode " + r21 + ", hagoCode " + r12 + ", failReason " + r22 + ", chOrderId " + r27 + ", " + r20;
        m.d("FTPay.SDK.SdkRechargeHandler", "checkRetry " + r14, new Object[0]);
        if (r23.l() != PurchaseStatus.REPORT_FAIL) goto L6;
        PayUtils.i(r26, r12, r14);
        t(r20, r12, r14, r27, r26);
        s(r19).r(new e(this), r23.f(), r20.e());
        return;
    L6:
        if (r23.l() != PurchaseStatus.PAY_FAIL) goto L11;
        if (s(r19).j(r20, com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r23), r12, r14, new f(r23, this, r19, r20, r26, r12, r14, r27)) == true) goto L30;
    L9:
        PayUtils.i(r26, r12, r14);
        t(r20, r12, r14, r27, r26);
        this.c.invoke(this);
        return;
    L30:
        return;
    L11:
        if (r23.l() != PurchaseStatus.ORDER_FAIL) goto L23;
        switch(r21) {
            case -714: goto L14;
            case -713: goto L14;
            case -712: goto L14;
            case -711: goto L14;
            default: goto L15;
        };
    L14:
        u.a.d(r21 + 710);
    L15:
        PayUtils.i(r26, r12, r14);
        t(r20, r12, r14, r27, r26);
        this.c.invoke(this);
        if (r12 == 40982) goto L18;
        new l().b(r12, r19);
        return;
    L18:
        if (TextUtils.isEmpty(r22) == true) goto L20;
        ToastUtils.q(com.yy.base.g.b, r22, 1);
        return;
    L20:
        m.d("FTPay.SDK.SdkRechargeHandler", "message tips is empty", new Object[0]);
        return;
    L23:
        if (r23.l() != PurchaseStatus.PAY_CANCEL) goto L9;
        PayUtils.i(r26, r12, r14);
        t(r20, r12, r14, r27, r26);
        if ((System.currentTimeMillis() - r24) <= 5000) goto L27;
        m(r19, 20001, r14, new SdkRechargeHandler$checkRetry$2(this));
        return;
    L27:
        this.c.invoke(this);
    }

    private static final void p(SdkRechargeHandler r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        SdkHangJob.c(new SdkHangJob(new k(r3.a, null, 2, null)), null, 1, null);
    }

    private static final void q(com.yy.mobile.framework.revenuesdk.baseapi.c r6, SdkRechargeHandler r7, Activity r8, com.yy.hiyo.wallet.base.pay.bean.d r9, com.yy.hiyo.wallet.base.pay.callback.c r10, int r11, String r12, String r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r6, "$bean");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$activity");
        Intrinsics.checkNotNullParameter(r9, "$info");
        Intrinsics.checkNotNullParameter(r12, "$msg");
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r14)) == true) goto L5;
    L9:
        PayUtils.i(r10, r11, r12);
        r7.t(r9, r11, r12, r13, r10);
        r7.c.invoke(r7);
        return;
    L5:
        if (CommonExtensionsKt.k(com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r6)) == false) goto L9;
        if (r6.l() != PurchaseStatus.PAY_FAIL) goto L9;
        r7.v(r6, r8, r9, r10);
    }

    private final String r(com.yy.mobile.framework.revenuesdk.baseapi.c r2, String r3) {
        if (r2 == null) goto L4;
        String r0 = com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r2);
    L5:
        if (r0 != null) goto L7;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == true) goto L14;
        r3 = com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r2);
    L14:
        if (r3 != null) goto L17;
        return "";
    L17:
        return r3;
    L7:
        if (r0.length() == 0) goto L10;
        r1 = false;
        goto L11
    L4:
        r0 = null;
        goto L5
    }

    private final com.yy.hiyo.wallet.pay.handler.h s(Activity r2) {
        if (this.d != null) goto L5;
        this.d = new com.yy.hiyo.wallet.pay.handler.h(r2);
    L5:
        com.yy.hiyo.wallet.pay.handler.h r3 = this.d;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.wallet.pay.handler.RechargeRetryHandler");
        return r3;
    }

    private final void t(com.yy.hiyo.wallet.base.pay.bean.d r8, int r9, String r10, String r11, com.yy.hiyo.wallet.base.pay.callback.c r12) {
        com.yy.hiyo.wallet.pay.monitor.a r0 = this.f;
        String r1 = r8.m();
        if (r12 == null) goto L5;
        int r5 = r12.c();
    L6:
        r0.h(r1, r11, r9, r10, r5, "revenue");
        return;
    L5:
        r5 = 0;
        goto L6
    }

    private final void u(final com.yy.mobile.framework.revenuesdk.baseapi.c r17, final String r18, final String r19, final Activity r20, final com.yy.hiyo.wallet.base.pay.bean.d r21, final com.yy.hiyo.wallet.base.pay.callback.c r22) {
        if (com.yy.hiyo.login.base.utils.a.a(10) == false) goto L6;
        PayUtils.i(r22, 10015, "guest can not recharge");
        return;
    L6:
        int r2 = 0;
        m.l("FTPay.SDK.SdkRechargeHandler", "rechargeDirect orderId " + r18 + ", payload " + r19 + ", bro: " + r21.x(), new Object[0]);
        final long r10 = System.currentTimeMillis();
        com.yy.mobile.framework.revenuesdk.payapi.request.a r0 = new com.yy.mobile.framework.revenuesdk.payapi.request.a();
        r0.s(1802);
        r0.W(1805);
        r0.V(r21.d());
        r0.H(r21.t());
        r0.C(com.yy.hiyo.wallet.base.revenue.proto.a.f());
        r0.G(com.yy.appbase.account.b.n());
        if (r21.n() == 0) goto L10;
        r2 = 1;
    L10:
        r0.g0(r2);
        final Ref$ObjectRef r15 = new Ref$ObjectRef();
        r15.element = "";
        Function2<String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r12 = new SdkRechargeHandler$rechargeDirect$successHandle$1(r18, r19, this, r15, r21, r22);
        n<Integer, String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r9 = new SdkRechargeHandler$rechargeDirect$failHandle$1(r18, r19, r17, this, r21, r22, r20, r10, r15);
        Function2<PurchaseStatus, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r11 = new SdkRechargeHandler$rechargeDirect$payStateUpdate$1(r18, r17, r15, r21, r22, this);
        if (r21.x() == false) goto L13;
        com.yy.mobile.framework.revenuesdk.payapi.c<String> r3 = new a(r9, r11, r12);
    L14:
        com.yy.mobile.framework.revenuesdk.payapi.c<String> r13 = r3;
        IAppPayService r4 = this.a;
        com.yy.mobile.framework.revenuesdk.payapi.bean.h r5 = new com.yy.mobile.framework.revenuesdk.payapi.bean.h();
        r5.a = r21.d();
        r5.A = r21.m();
        r5.e = Double.valueOf(r21.s());
        Unit r6 = Unit.a;
        r4.payWithProductId(r20, r5, r0, r19, PayType.GOOGLE_PLAY, r13);
        return;
    L13:
        r3 = new b(r9, r11, r12);
        goto L14
    }

    private final void v(com.yy.mobile.framework.revenuesdk.baseapi.c r9, Activity r10, com.yy.hiyo.wallet.base.pay.bean.d r11, com.yy.hiyo.wallet.base.pay.callback.c r12) {
        if (CommonExtensionsKt.k(r9.f()) == false) goto L5;
        u(r9, com.yy.hiyo.wallet.recharge.internal.sdk.b.b(r9), r9.f(), r10, r11, r12);
        return;
    L5:
        d(r10, r11, r12);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void a(@Nullable Activity r1, @Nullable com.yy.billing.base.b r2, @NotNull com.yy.hiyo.wallet.base.pay.bean.d r3, @Nullable String r4, @Nullable String r5, boolean r6, boolean r7, int r8, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r9) {
        Intrinsics.checkNotNullParameter(r3, "info");
        SdkHangJob.c(SdkHangJob.b.a(this.a), null, 1, null);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void b(@Nullable String r9, @Nullable String r10, @NotNull Activity r11, @NotNull com.yy.hiyo.wallet.base.pay.bean.d r12, @Nullable com.yy.hiyo.wallet.base.pay.callback.c r13) {
        Intrinsics.checkNotNullParameter(r11, "activity");
        Intrinsics.checkNotNullParameter(r12, "info");
        u(null, r9, r10, r11, r12, r13);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void c() {
        this.c.invoke(this);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void d(@NotNull final Activity r18, @NotNull final com.yy.hiyo.wallet.base.pay.bean.d r19, @Nullable final com.yy.hiyo.wallet.base.pay.callback.c r20) {
        Intrinsics.checkNotNullParameter(r18, "activity");
        Intrinsics.checkNotNullParameter(r19, "info");
        if (com.yy.hiyo.login.base.utils.a.a(10) == false) goto L6;
        PayUtils.i(r20, 10015, "guest can not recharge");
        return;
    L6:
        SdkOrderImpl r8 = new SdkOrderImpl(r18, this.a, this.f);
        final long r5 = System.currentTimeMillis();
        String r0 = r19.k();
        PayPlatform r9 = this.b;
        String r11 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        if (r0 != null) goto L9;
        r0 = "";
    L9:
        Intrinsics.checkNotNullExpressionValue(r11, "uniqueSeq()");
        r8.d(r9, r19, r11, "", r0, new SdkRechargeHandler$rechargeWithOrder$1(r20), new SdkRechargeHandler$rechargeWithOrder$2(r20, this, r19), new SdkRechargeHandler$rechargeWithOrder$3(this, r20, r19, r18, r5));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b, com.yy.hiyo.wallet.base.revenue.internal.b
    public void destroy() {
    }
}
