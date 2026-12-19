package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.base.logger.m;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SdkHangJob {

    @NotNull
    public static final a b = null;

    @NotNull
    private final k a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final SdkHangJob a(@NotNull IAppPayService r5) {
            Intrinsics.checkNotNullParameter(r5, "service");
            return new SdkHangJob(new k(r5, null, 2, null));
        }
    }

    static {
        b = new a(null);
    }

    public SdkHangJob(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "service");
        this.a = r2;
    }

    public static final /* synthetic */ void a(SdkHangJob r0, PurchaseInfo r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2, Function1 r3) {
        r0.e(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(SdkHangJob r0, Function0 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.b(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(final String r5, final boolean r6, Function1<? super Boolean, Unit> r7) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r7;
        m.l("FTPay.SDK.SdkHangJob", "doHangJob productId " + r5 + ", checkProduct " + r6, new Object[0]);
        this.a.b().hasHangPayJobs(com.yy.base.g.b, PayType.GOOGLE_PLAY, new SdkHangJob$doHangJob$1(r5, r0, r6, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e(PurchaseInfo r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6, Function1<? super Boolean, Unit> r7) {
        Ref$ObjectRef r8 = new Ref$ObjectRef();
        r8.element = r7;
        m.l("FTPay.SDK.SdkHangJob", "consumeHangJob " + r5.data, new Object[0]);
        com.yy.billing.base.a r9 = b.a(r5);
        com.yy.mobile.framework.revenuesdk.payapi.request.k r1 = new com.yy.mobile.framework.revenuesdk.payapi.request.k();
        r1.G(com.yy.appbase.account.b.n());
        r1.b0(0);
        r1.C(com.yy.hiyo.wallet.base.revenue.proto.a.f());
        r1.Z(r9.d());
        r1.s(1802);
        r1.T(this.a.a().w());
        PayType r0 = PayType.GOOGLE_PLAY;
        r1.Y(r0);
        r1.H(this.a.a().G());
        String r2 = this.a.a().t();
        Intrinsics.checkNotNullExpressionValue(r2, "service.config.clientVersion");
        r1.u(r2);
        r1.a0(r5);
        this.a.b().doHangJob(com.yy.base.g.b, r1, r0, new SdkHangJob$fixHangJob$1(r8, r9));
    }

    public final void b(@Nullable final Function0<Unit> r5) {
        m.l("FTPay.SDK.SdkHangJob", "autoDoHangJob", new Object[0]);
        d("", false, new SdkHangJob$autoDoHangJob$1(r5));
    }
}
