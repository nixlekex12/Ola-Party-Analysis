package com.yy.hiyo.wallet.recharge.internal.sdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.functions.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
public final class SdkOrderImpl {

    @NotNull
    private final Activity a;

    @NotNull
    private final IAppPayService b;

    @NotNull
    private final com.yy.hiyo.wallet.pay.monitor.a c;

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

    public SdkOrderImpl(@NotNull Activity r2, @NotNull IAppPayService r3, @NotNull com.yy.hiyo.wallet.pay.monitor.a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "sdkService");
        Intrinsics.checkNotNullParameter(r4, "payHandlerMonitor");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ String a(SdkOrderImpl r0, com.yy.mobile.framework.revenuesdk.baseapi.c r1, String r2) {
        return r0.c(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.pay.monitor.a b(SdkOrderImpl r0) {
        return r0.c;
    }

    private final String c(com.yy.mobile.framework.revenuesdk.baseapi.c r2, String r3) {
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

    public final void d(@NotNull final PayPlatform r24, @NotNull final com.yy.hiyo.wallet.base.pay.bean.d r25, @NotNull final String r26, @NotNull String r27, @NotNull String r28, @NotNull final Function1<? super com.yy.billing.base.b, Unit> r29, @NotNull final Function1<? super com.yy.hiyo.wallet.base.pay.bean.c, Unit> r30, @NotNull final o<? super Integer, ? super String, ? super com.yy.mobile.framework.revenuesdk.baseapi.c, ? super String, Unit> r31) {
        Intrinsics.checkNotNullParameter(r24, "platform");
        Intrinsics.checkNotNullParameter(r25, "info");
        Intrinsics.checkNotNullParameter(r26, "seq");
        Intrinsics.checkNotNullParameter(r27, "gpCurCode");
        Intrinsics.checkNotNullParameter(r28, "pageId");
        Intrinsics.checkNotNullParameter(r29, "onUpdate");
        Intrinsics.checkNotNullParameter(r30, "onSuccess");
        Intrinsics.checkNotNullParameter(r31, "onFail");
        m.l("FTPay.SDK.Order", "requestOrderAsync " + r24 + ", " + r25 + ", " + r26 + ", " + r27 + ", bro: " + r25.x(), new Object[0]);
        HashMap r2 = new HashMap();
        int r4 = r25.i();
        if (1 <= r4) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == true) goto L11;
        r4 = 9;
    L11:
        r2.put("chargeEntry", Integer.valueOf(r4));
        if (r25.u() == 0) goto L15;
        r2.put("userCouponId", Long.valueOf(r25.u()));
    L15:
        if (TextUtils.isEmpty(r27) == true) goto L18;
        r2.put("currencyCode", r27);
    L18:
        if (r25.h() == null) goto L20;
        Map<String, Object> r0 = r25.h();
        Intrinsics.checkNotNullExpressionValue(r0, "info.expand");
        r2.putAll(r0);
    L20:
        String r1 = com.yy.hiyo.wallet.pay.request.b.a(r25.o(), r25.s(), r25.m(), com.yy.yylite.commonbase.hiido.l.a(), r25.r(), r2);
        if (r1 != null) goto L23;
        r1 = "";
    L23:
        final com.yy.mobile.framework.revenuesdk.payapi.request.a r13 = new com.yy.mobile.framework.revenuesdk.payapi.request.a();
        r13.s(1802);
        r13.c0(r25.m());
        if (r25.e() <= 0) goto L26;
        int r5 = r25.e();
    L27:
        r13.W(r5);
        r13.V(r25.d());
        r13.H(r25.t());
        r13.C(r26);
        r13.w(r1);
        r13.G(com.yy.appbase.account.b.n());
        if (r25.n() != 0) goto L30;
        int r3 = 0;
    L31:
        r13.g0(r3);
        final Ref$ObjectRef r14 = new Ref$ObjectRef();
        r14.element = "";
        final Ref$BooleanRef r7 = new Ref$BooleanRef();
        Function2<String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r8 = new SdkOrderImpl$requestOrderAsync$successHandle$1(r26, r7, this, r14, r25, r13, r24, r30);
        Function2<PurchaseStatus, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r9 = new SdkOrderImpl$requestOrderAsync$payStateUpdate$1(r7, r14, this, r25, r29);
        n<Integer, String, com.yy.mobile.framework.revenuesdk.baseapi.c, Unit> r10 = new SdkOrderImpl$requestOrderAsync$failHandle$1(r7, this, r31, r14);
        if (r25.x() == false) goto L34;
        com.yy.mobile.framework.revenuesdk.payapi.c<String> r11 = new a(r10, r9, r8);
    L35:
        com.yy.mobile.framework.revenuesdk.payapi.c<String> r16 = r11;
        IAppPayService r12 = this.b;
        Activity r15 = this.a;
        com.yy.mobile.framework.revenuesdk.payapi.bean.h r17 = new com.yy.mobile.framework.revenuesdk.payapi.bean.h();
        r17.a = r25.d();
        r17.A = r25.m();
        r17.e = Double.valueOf(r25.s());
        Unit r18 = Unit.a;
        r12.payWithProductInfo(r15, r13, r17, PayType.GOOGLE_PLAY, r28, r16);
        return;
    L34:
        r11 = new b(r10, r9, r8);
        goto L35
    L30:
        r3 = 1;
        goto L31
    L26:
        r5 = 1805;
        goto L27
    L5:
        if (r4 >= 5) goto L7;
        r6 = true;
        goto L8
    }
}
