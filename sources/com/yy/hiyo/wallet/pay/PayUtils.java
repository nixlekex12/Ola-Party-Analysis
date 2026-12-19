package com.yy.hiyo.wallet.pay;

import android.text.TextUtils;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.RechargeDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;
import com.yy.socialplatformbase.platform.google.billing.IGooglePay$VERSION;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public final class PayUtils {

    @NotNull
    public static final PayUtils a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static String c;
    private static long d;
    private static int e;
    private static int f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RevenuePurchaseState.values().length];
            r0[RevenuePurchaseState.PURCHASED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[RevenuePurchaseState.PENDING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<?> a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        b(com.yy.hiyo.wallet.base.pay.callback.a<?> r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFailed(this.b, this.c);
        }
    }

    public static final class c implements com.yy.appbase.data.j.l<RechargeDbBean> {
        final /* synthetic */ com.yy.billing.base.b a;
        final /* synthetic */ com.yy.appbase.data.j<RechargeDbBean> b;

        c(com.yy.billing.base.b r1, com.yy.appbase.data.j<RechargeDbBean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<RechargeDbBean> r5) {
            if (r5 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L11;
            return;
        L11:
            RechargeDbBean r6 = r5.get(0);
            Intrinsics.checkNotNullExpressionValue(r6, "datas[0]");
            RechargeDbBean r7 = r6;
            com.yy.billing.base.b r0 = this.a;
            r7.y(r0.c, r0.e, r0.a, r0.b);
            PayUtils.K(r7, 11, this.b);
            return;
        L5:
            if (r5.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }
    }

    public static final class d implements com.yy.appbase.data.j.l<RechargeDbBean> {
        final /* synthetic */ Map<String, Object> a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.appbase.data.j<RechargeDbBean> c;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d d;

        d(Map<String, ? extends Object> r1, int r2, com.yy.appbase.data.j<RechargeDbBean> r3, com.yy.hiyo.wallet.base.pay.bean.d r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<RechargeDbBean> r8) {
            boolean r0 = true;
            if (r8 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
            return;
        L11:
            Intrinsics.e(r8);
            RechargeDbBean r9 = r8.get(0);
            Intrinsics.checkNotNullExpressionValue(r9, "datas!![0]");
            RechargeDbBean r10 = r9;
            Map<String, Object> r3 = this.a;
            if (r3 != null) goto L14;
        L17:
            if (r0 == true) goto L24;
            Object r1 = this.a.get("diamond");
            Intrinsics.e(r1);
            if ((r1 instanceof Long) == false) goto L24;
            Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Long");
            Long r4 = (Long) r1;
            if (r4.longValue() <= 0) goto L24;
            Intrinsics.e(r4);
            r10.z(r4.longValue());
        L24:
            if (this.b == r10.r()) goto L27;
            r10.B(this.b);
            this.c.U(r10, false);
            PayUtils.e(PayUtils.a, r10, this.d);
            return;
        L27:
            return;
        L14:
            if (r3.isEmpty() == true) goto L17;
            r0 = false;
            goto L17
        L5:
            if (r8.isEmpty() == true) goto L8;
            r2 = false;
            goto L9
        }
    }

    static {
        a = new PayUtils();
        b = "FTPayUtils";
        c = "";
    }

    private PayUtils() {
    }

    @JvmStatic
    public static final void B(@Nullable String r3, @Nullable com.yy.billing.base.b r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        c0 r1 = ServiceManagerProxy.d();
        com.yy.appbase.data.j r2 = null;
        if (r1 == null) goto L8;
        com.yy.appbase.service.o r5 = (com.yy.appbase.service.o) r1.U(com.yy.appbase.service.o.class);
    L9:
        if (r5 != null) goto L11;
        return;
    L11:
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) r6.U(com.yy.appbase.service.o.class)).Pk(RechargeDbBean.class);
        if ((r0 instanceof com.yy.appbase.data.j) == false) goto L14;
        r2 = r0;
    L14:
        if (r2 != null) goto L16;
        return;
    L16:
        r2.H(r3, new c(r4, r2));
        return;
    L8:
        r5 = null;
        goto L9
    }

    @JvmStatic
    public static final void C(@Nullable String r18, @Nullable String r19, @NotNull com.yy.hiyo.wallet.base.pay.bean.d r20, int r21, @Nullable Map<String, String> r22) {
        Intrinsics.checkNotNullParameter(r20, "info");
        com.yy.base.logger.m.l(b, "sendOrderToIm orderId %s, gpOrder %s, state %d, info %s", new Object[]{r18, r19, Integer.valueOf(r21), r20});
        if (PayPlatform.needImMsg(v()) == true) goto L5;
        return;
    L5:
        if (r20.n() != 1) goto L8;
        return;
    L8:
        if (r20.y() == true) goto L12;
        PayUtils r4 = a;
        r4.h(r18, r19, r21, r20.s(), r20.f(), r20.r(), r4.s(), r4.p(r20), r4.q(r20), r20.e(), r22);
        return;
    }

    public static /* synthetic */ void D(String r0, String r1, com.yy.hiyo.wallet.base.pay.bean.d r2, int r3, Map r4, int r5, Object r6) {
        if ((r5 & 16) == 0) goto L5;
        r4 = null;
    L5:
        C(r0, r1, r2, r3, r4);
    }

    private final void E(RechargeDbBean r18, com.yy.hiyo.wallet.base.pay.bean.d r19) {
        if (PayPlatform.needImMsg(v()) == true) goto L5;
        return;
    L5:
        if (r18.k() == 1) goto L13;
        com.yy.base.logger.m.l(b, "msg intercept: %b, bean: %s", new Object[]{Boolean.valueOf(r18.v()), r18});
        if (r18.v() == true) goto L12;
        f(r18.f(), r18.e(), r18.i(), r18.c(), r18.q(), r18.r(), r18.p(), s(), r18.g(), p(r19), q(r19), r18.b());
        return;
    L12:
        return;
    }

    static /* synthetic */ void F(PayUtils r0, RechargeDbBean r1, com.yy.hiyo.wallet.base.pay.bean.d r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.E(r1, r2);
    }

    @JvmStatic
    public static final void G(@NotNull String r3, int r4, @Nullable Map<String, ? extends Object> r5, @Nullable com.yy.hiyo.wallet.base.pay.bean.d r6) {
        Intrinsics.checkNotNullParameter(r3, "orderId");
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (ServiceManagerProxy.d() == null) goto L20;
        c0 r1 = ServiceManagerProxy.d();
        com.yy.appbase.data.j r2 = null;
        if (r1 == null) goto L10;
        com.yy.appbase.service.o r7 = (com.yy.appbase.service.o) r1.U(com.yy.appbase.service.o.class);
    L11:
        if (r7 == null) goto L21;
        c0 r8 = ServiceManagerProxy.d();
        Intrinsics.e(r8);
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) r8.U(com.yy.appbase.service.o.class)).Pk(RechargeDbBean.class);
        if ((r0 instanceof com.yy.appbase.data.j) == false) goto L16;
        r2 = r0;
    L16:
        if (r2 != null) goto L18;
        return;
    L18:
        r2.H(r3, new d(r5, r4, r2, r6));
        return;
    L21:
        return;
    L10:
        r7 = null;
        goto L11
    }

    @JvmStatic
    public static final void H(@Nullable final String r4, @Nullable final String r5, final int r6, @Nullable final Map<String, String> r7) {
        if (PayPlatform.needImMsg(v()) == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l(b, "updateImState orderId %s, gpOrder %s, state %d", new Object[]{r4, r5, Integer.valueOf(r6)});
        com.yy.base.taskexecutor.u.q(new i(r4, r5, r6, r7));
    }

    public static /* synthetic */ void I(String r0, String r1, int r2, Map r3, int r4, Object r5) {
        if ((r4 & 8) == 0) goto L5;
        r3 = null;
    L5:
        H(r0, r1, r2, r3);
    }

    private static final void J(String r1, String r2, int r3, Map r4) {
        ImMessageDBBean r5 = com.yy.hiyo.im.n.a.D(r1, r2, r3, r4);
        com.yy.hiyo.im.r r6 = (com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class);
        if (r6 == null) goto L8;
        com.yy.hiyo.im.l r7 = r6.wx();
        if (r7 == null) goto L9;
        r7.f(r5);
        return;
    L9:
        return;
    }

    @JvmStatic
    public static final void K(@Nullable RechargeDbBean r1, int r2, @Nullable com.yy.appbase.data.j<RechargeDbBean> r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r2 == r1.r()) goto L8;
        L(r1, r2, r3, false);
        return;
    }

    @JvmStatic
    public static final void L(@Nullable RechargeDbBean r0, int r1, @Nullable com.yy.appbase.data.j<RechargeDbBean> r2, boolean r3) {
        if (r0 == null) goto L6;
        if (r2 == null) goto L7;
        r0.B(r1);
        r2.U(r0, r3);
        F(a, r0, null, 2, null);
        return;
    L7:
        return;
    }

    public static /* synthetic */ void a(com.yy.hiyo.wallet.base.pay.callback.a r0, Object r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.hiyo.wallet.base.pay.callback.c r0, com.yy.billing.base.b r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(String r0, String r1, String r2, double r3, long r5, long r7, int r9, String r10, String r11, Integer r12, String r13, int r14) {
        g(r0, r1, r2, r3, r5, r7, r9, r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ void d(String r0, String r1, int r2, Map r3) {
        J(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void e(PayUtils r0, RechargeDbBean r1, com.yy.hiyo.wallet.base.pay.bean.d r2) {
        r0.E(r1, r2);
    }

    private final void f(final String r18, final String r19, final double r20, final long r22, final long r24, final int r26, final String r27, final String r28, final String r29, final Integer r30, final String r31, final int r32) {
        com.yy.base.taskexecutor.u.q(new j(r18, r29, r19, r20, r22, r24, r26, r27, r28, r30, r31, r32));
    }

    private static final void g(String r40, String r41, String r42, double r43, long r45, long r47, int r49, String r50, String r51, Integer r52, String r53, int r54) {
        boolean r20 = p1.k(r40, r41);
        com.yy.hiyo.im.n r21 = com.yy.hiyo.im.n.a;
        ImMessageDBBean r0 = com.yy.hiyo.im.n.E(r21, r40, r42, r43, r45, r47, r49, r50, r51, false, r52, r53, r54, null, 4096, null);
        if (r20 == false) goto L9;
        ImMessageDBBean r1 = com.yy.hiyo.im.n.E(r21, r40, r42, r43, r45, r47, r49, r50, r51, true, r52, r53, r54, null, 4096, null);
        com.yy.hiyo.im.r r2 = (com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class);
        if (r2 == null) goto L9;
        com.yy.hiyo.im.l r3 = r2.wx();
        if (r3 == null) goto L9;
        r3.f(r1);
    L9:
        com.yy.hiyo.im.r r4 = (com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class);
        if (r4 == null) goto L15;
        com.yy.hiyo.im.l r5 = r4.wx();
        if (r5 == null) goto L16;
        r5.f(r0);
        return;
    L16:
        return;
    }

    private final void h(final String r16, final String r17, final int r18, final double r19, final long r21, final String r23, final String r24, final Integer r25, final String r26, final int r27, final Map<String, String> r28) {
        com.yy.weight.extensions.k.w(this, new PayUtils$appendNewImMsg$1(r16, r17, r19, r21, r18, r23, r24, r25, r26, r27, r28));
    }

    @JvmStatic
    public static final void i(@Nullable com.yy.hiyo.wallet.base.pay.callback.a<?> r1, int r2, @Nullable String r3) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L7;
        r1.onFailed(r2, r3);
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new b(r1, r2, r3));
    }

    @JvmStatic
    public static final void j(@Nullable final com.yy.hiyo.wallet.base.pay.callback.c r1, @Nullable final com.yy.billing.base.b r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L7;
        r1.a(r2);
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new g(r1, r2));
    }

    private static final void k(com.yy.hiyo.wallet.base.pay.callback.c r0, com.yy.billing.base.b r1) {
        r0.a(r1);
    }

    @JvmStatic
    public static final <T> void l(@Nullable final com.yy.hiyo.wallet.base.pay.callback.a<T> r1, final T r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L7;
        r1.b(r2);
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new h(r1, r2));
    }

    private static final void m(com.yy.hiyo.wallet.base.pay.callback.a r0, Object r1) {
        r0.b(r1);
    }

    @NotNull
    public static final String n() {
        if (d1.g("gp_account_id_close", false) == false) goto L6;
        return "";
    L6:
        if (d == com.yy.appbase.account.b.n()) goto L9;
        c = "";
        d = com.yy.appbase.account.b.n();
    L9:
        if (TextUtils.isEmpty(c) == false) goto L12;
        String r0 = n0.g("" + d);
        Intrinsics.checkNotNullExpressionValue(r0, "getMD5String(\"\" + uid)");
        c = r0;
    L12:
        return c;
    }

    @NotNull
    public static final IGooglePay$VERSION o() {
        IGooglePay$VERSION r0 = IGooglePay$VERSION.V1_1;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r1 instanceof q2) == false) goto L9;
        q2 r2 = (q2) r1;
        if (r2.a() == null) goto L9;
        if (r2.a().W == false) goto L9;
        r0 = IGooglePay$VERSION.V2_0_3;
    L9:
        com.yy.base.logger.m.l(b, "getBillingVersion version: %s", new Object[]{r0});
        return r0;
    }

    private final Integer p(com.yy.hiyo.wallet.base.pay.bean.d r3) {
        if (r3 == null) goto L5;
        Object r4 = r3.g("giftBagId");
    L7:
        if ((r4 instanceof Integer) == true) goto L9;
        return null;
    L9:
        return (Integer) r4;
    L5:
        r4 = null;
        goto L7
    }

    private final String q(com.yy.hiyo.wallet.base.pay.bean.d r3) {
        if (r3 == null) goto L5;
        Object r4 = r3.g("giftBagName");
    L7:
        if ((r4 instanceof String) == true) goto L9;
        return null;
    L9:
        return (String) r4;
    L5:
        r4 = null;
        goto L7
    }

    @JvmStatic
    @NotNull
    public static final String r(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L13;
        return "";
    L13:
        String r0 = "chOrderId";
        if (y() == false) goto L8;
        r0 = "orderId";
    L8:
        String r4 = com.yy.base.utils.json.a.f(r3).optString(r0, "");     // Catch: JSONException -> L10
        Intrinsics.checkNotNullExpressionValue(r4, "jo.optString(name, \"\")");     // Catch: JSONException -> L10
        return r4;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("OrderResult", e);
        return "";
    }

    private final String s() {
        if (y() == false) goto L6;
        return "Huawei";
    L6:
        if (z() == false) goto L8;
        return "Xiaomi";
    L8:
        return "Google";
    }

    @JvmStatic
    public static final int t(int r1) {
        if (r1 != 1826) goto L7;
        return u();
    L7:
        return w();
    }

    public static final int u() {
        int r0 = f;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if (p1.k(com.yy.base.utils.a.d(com.yy.base.g.b), "catappult") == false) goto L9;
        int r1 = 3009;
    L15:
        f = r1;
        return r1;
    L9:
        if (y() == false) goto L12;
        r1 = 2041;
        goto L15
    L12:
        if (z() == false) goto L14;
        r1 = 3016;
        goto L15
    L14:
        r1 = 3008;
        goto L15
    }

    @JvmStatic
    @NotNull
    public static final PayPlatform v() {
        if (p1.k(com.yy.base.utils.a.d(com.yy.base.g.b), "catappult") == false) goto L6;
        return PayPlatform.CATAPPULT;
    L6:
        if (y() == false) goto L9;
        return PayPlatform.HUAWEI;
    L9:
        if (z() == false) goto L12;
        return PayPlatform.XIAOMI;
    L12:
        return PayPlatform.GOOGLE_PLAY;
    }

    public static final int w() {
        int r0 = e;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if (p1.k(com.yy.base.utils.a.d(com.yy.base.g.b), "catappult") == false) goto L9;
        int r1 = 1918;
    L15:
        e = r1;
        return r1;
    L9:
        if (y() == false) goto L12;
        r1 = 1945;
        goto L15
    L12:
        if (z() == false) goto L14;
        r1 = 2044;
        goto L15
    L14:
        r1 = 1932;
        goto L15
    }

    @JvmStatic
    @NotNull
    public static final ProductType x(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (com.yy.base.g.f == true) goto L10;
        return ProductType.INAPP;
    L10:
        throw new IllegalArgumentException("illegal type " + r3);
    L12:
        return ProductType.SUBS;
    L14:
        return ProductType.INAPP;
    }

    @JvmStatic
    public static final boolean y() {
        return com.yy.hiyo.wallet.pay.platform.b.a();
    }

    @JvmStatic
    public static final boolean z() {
        return com.yy.hiyo.wallet.pay.platform.b.b();
    }

    public final int A(@Nullable RevenuePurchaseState r3) {
        if (r3 != null) goto L4;
        int r4 = -1;
    L6:
        if (r4 == 1) goto L9;
        if (r4 == 2) goto L11;
        return 0;
    L11:
        return 2;
    L9:
        return 1;
    L4:
        r4 = a.a[r3.ordinal()];
        goto L6
    }
}
