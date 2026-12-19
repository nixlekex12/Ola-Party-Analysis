package com.duowan.hiyo.dress;

import com.duowan.hiyo.dress.innner.business.autopay.DressAutoPayService;
import com.duowan.hiyo.dress.innner.business.collect.service.DressCollectService;
import com.duowan.hiyo.dress.innner.business.coupons.DressCouponService;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponDataService;
import com.duowan.hiyo.dress.innner.business.diy.service.DiyDataService;
import com.duowan.hiyo.dress.innner.business.diy.service.DiyService;
import com.duowan.hiyo.dress.innner.business.page.service.DressPageService;
import com.duowan.hiyo.dress.innner.business.paint.service.MakeupService;
import com.duowan.hiyo.dress.innner.business.send.services.DressSendService;
import com.duowan.hiyo.dress.innner.business.shopcart.DressTopToastService;
import com.duowan.hiyo.dress.innner.service.DressDataService;
import com.duowan.hiyo.dress.innner.service.mount.DressMountDataService;
import com.duowan.hiyo.dress.innner.service.pay.DressPayService;
import com.duowan.hiyo.virtualmall.resource.VirtualMallResourceService;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c0 extends com.yy.appbase.core.d {
    public c0() {
    }

    public static /* synthetic */ com.duowan.hiyo.virtualmall.resource.b A(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.autopay.manager.b B(com.yy.framework.core.m r0) {
        return W(r0);
    }

    private static final com.duowan.hiyo.virtualmall.resource.b C(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new VirtualMallResourceService();
    }

    private static final com.duowan.hiyo.dress.base.b D(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new DressApiService(r0);
    }

    private static final com.duowan.hiyo.dress.innner.service.o E(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DressDataService();
    }

    private static final com.duowan.hiyo.dress.innner.business.page.moremenu.d F(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.duowan.hiyo.dress.innner.business.page.moremenu.c();
    }

    private static final com.duowan.hiyo.dress.innner.service.p G(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new MakeupService();
    }

    private static final com.duowan.hiyo.dress.innner.service.mount.a H(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new DressMountDataService(r1);
    }

    private static final com.duowan.hiyo.dress.innner.business.coupons.data.d I(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DressCouponDataService();
    }

    private static final com.duowan.hiyo.dress.innner.business.coupons.b J(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DressCouponService();
    }

    private static final com.duowan.hiyo.dress.base.c K(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new DressCollectService(r1);
    }

    private static final com.duowan.hiyo.dress.innner.business.shopcart.i L(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new DressTopToastService(r1);
    }

    private static final com.duowan.hiyo.dress.innner.business.autopay.a M(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new DressAutoPayService(r1);
    }

    private static final com.duowan.hiyo.dress.innner.service.pay.a N(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new DressPayService(r1);
    }

    private static final com.duowan.hiyo.dress.innner.business.send.services.b O(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new DressSendService(r1);
    }

    private static final com.duowan.hiyo.dress.base.d P(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new com.duowan.hiyo.dress.innner.business.send.services.a(r1);
    }

    private static final com.duowan.hiyo.dress.innner.business.page.service.c Q(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DressPageService();
    }

    private static final com.duowan.hiyo.dress.base.diy.d R(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DiyService();
    }

    private static final com.duowan.hiyo.dress.base.diy.b S(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DiyDataService();
    }

    private final void T() {
        int[] r0 = {com.yy.appbase.a.X};
        com.yy.framework.service.d r1 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r1 == null) goto L6;
        r1.a0(r0, null, com.duowan.hiyo.dress.innner.business.diy.select.f.class, new f());
        return;
    }

    private static final com.duowan.hiyo.dress.innner.business.diy.select.f U(com.yy.framework.core.m r1) {
        return new com.duowan.hiyo.dress.innner.business.diy.select.f(r1);
    }

    private final void V() {
        int[] r0 = {com.yy.appbase.a.W};
        com.yy.framework.service.d r1 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r1 == null) goto L6;
        r1.a0(r0, null, com.duowan.hiyo.dress.innner.business.autopay.manager.b.class, new n());
        return;
    }

    private static final com.duowan.hiyo.dress.innner.business.autopay.manager.b W(com.yy.framework.core.m r1) {
        return new com.duowan.hiyo.dress.innner.business.autopay.manager.b(r1);
    }

    private final void X() {
        int[] r0 = {com.yy.appbase.a.U};
        com.yy.framework.service.d r1 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r1 == null) goto L6;
        r1.a0(r0, null, com.duowan.hiyo.dress.innner.business.coupons.mycoupon.a.class, new u());
        return;
    }

    private static final com.duowan.hiyo.dress.innner.business.coupons.mycoupon.a Y(com.yy.framework.core.m r1) {
        return new com.duowan.hiyo.dress.innner.business.coupons.mycoupon.a(r1);
    }

    private final void Z() {
        int[] r0 = {com.yy.appbase.a.V};
        com.yy.framework.service.d r1 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r1 == null) goto L6;
        r1.a0(r0, null, com.duowan.hiyo.dress.innner.business.coupons.history.a.class, new q());
        return;
    }

    private static final com.duowan.hiyo.dress.innner.business.coupons.history.a a0(com.yy.framework.core.m r1) {
        return new com.duowan.hiyo.dress.innner.business.coupons.history.a(r1);
    }

    private final void b0() {
        int[] r0 = {com.yy.framework.core.d.OPEN_DRESS_PREVIEW_WINDOW};
        com.yy.framework.service.d r1 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r1 == null) goto L6;
        r1.a0(r0, null, com.duowan.hiyo.dress.innner.business.preview.b.class, new t());
        return;
    }

    private static final com.duowan.hiyo.dress.innner.business.preview.b c0(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "env");
        return new com.duowan.hiyo.dress.innner.business.preview.b(r2);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.preview.b g(com.yy.framework.core.m r0) {
        return c0(r0);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.base.c h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return K(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.service.pay.a i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return N(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.base.b j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return D(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.coupons.data.d k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return I(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.base.d l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return P(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.page.service.c m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return Q(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.base.diy.b n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return S(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.coupons.mycoupon.a o(com.yy.framework.core.m r0) {
        return Y(r0);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.service.p p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return G(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.coupons.b q(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return J(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.coupons.history.a r(com.yy.framework.core.m r0) {
        return a0(r0);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.diy.select.f s(com.yy.framework.core.m r0) {
        return U(r0);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.service.mount.a t(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return H(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.autopay.a u(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return M(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.page.moremenu.d v(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return F(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.service.o w(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return E(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.base.diy.d x(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return R(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.shopcart.i y(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return L(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.dress.innner.business.send.services.b z(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return O(r0, r1);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.duowan.hiyo.virtualmall.resource.b.class, new o());
        r0.a(com.duowan.hiyo.dress.base.b.class, new p());
        r0.a(com.duowan.hiyo.dress.innner.service.o.class, new s());
        return;
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        b0();
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.duowan.hiyo.dress.innner.service.pay.a.class, new v());
        r0.a(com.duowan.hiyo.dress.innner.business.send.services.b.class, new a0());
        r0.a(com.duowan.hiyo.dress.base.d.class, new b0());
        r0.a(com.duowan.hiyo.dress.innner.business.page.service.c.class, new g());
        r0.a(com.duowan.hiyo.dress.base.diy.d.class, new h());
        r0.a(com.duowan.hiyo.dress.base.diy.b.class, new i());
        r0.a(com.duowan.hiyo.dress.innner.business.page.moremenu.d.class, new j());
        r0.a(com.duowan.hiyo.dress.innner.service.p.class, new k());
        r0.a(com.duowan.hiyo.dress.innner.service.mount.a.class, new l());
        r0.a(com.duowan.hiyo.dress.innner.business.coupons.data.d.class, new m());
        r0.a(com.duowan.hiyo.dress.innner.business.coupons.b.class, new w());
        r0.a(com.duowan.hiyo.dress.base.c.class, new x());
        r0.a(com.duowan.hiyo.dress.innner.business.shopcart.i.class, new y());
        r0.a(com.duowan.hiyo.dress.innner.business.autopay.a.class, new z());
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).preload();
        X();
        Z();
        V();
        T();
    }
}
