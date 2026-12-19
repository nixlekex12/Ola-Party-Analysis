package com.yy.hiyo.wallet.pay.handler;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.appbase.data.RechargeDbBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.base.pay.bean.OrderInfoRes;
import com.yy.hiyo.wallet.base.pay.bean.OrderStatus;
import com.yy.hiyo.wallet.base.pay.bean.RechargeOrder;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class b implements com.yy.hiyo.wallet.base.revenue.internal.b {
    private com.yy.hiyo.wallet.pay.handler.c a;
    private j<RechargeDbBean> b;
    private final List<RechargeDbBean> c;
    private final List<RechargeDbBean> d;
    private com.yy.hiyo.wallet.base.revenue.pay.b f;
    private com.yy.hiyo.wallet.pay.f g;
    private boolean h;

    class a implements j.l<RechargeDbBean> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<RechargeDbBean> r2) {
            if (r.f(r2) == true) goto L5;
            b.b(this.a).addAll(r2);
        L5:
            b.c(this.a, r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.handler.b$b, reason: collision with other inner class name */
    class C2492b implements com.yy.hiyo.wallet.base.pay.callback.a<OrderInfoRes> {
        final /* synthetic */ RechargeDbBean a;
        final /* synthetic */ long b;
        final /* synthetic */ b c;

        C2492b(b r1, RechargeDbBean r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable OrderInfoRes r1) {
            d(r1);
        }

        public void d(@Nullable OrderInfoRes r4) {
            if (r4 != null) goto L4;
        L6:
            m.d("FTPayCheckRechargeHandler", "checkOrderStatus  is null orderId: %d", new Object[]{Long.valueOf(this.b)});
            return;
        L4:
            if (r4.getChargeOrder() == null) goto L6;
            b.d(this.c, this.a, r4.getChargeOrder());
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r4, String r5) {
            m.d("FTPayCheckRechargeHandler", "checkOrderStatus orderId: %d, code: %d, msg: %s", new Object[]{Long.valueOf(this.b), Integer.valueOf(r4), r5});
        }
    }

    class c implements com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> {
        final /* synthetic */ ProductType a;
        final /* synthetic */ RechargeDbBean b;
        final /* synthetic */ b c;

        c(b r1, ProductType r2, RechargeDbBean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<com.yy.billing.base.a> r1) {
            d(r1);
        }

        public void d(@Nullable List<com.yy.billing.base.a> r5) {
            m.l("FTPayCheckRechargeHandler", "queryUnConsumeProduct onSucceed type: %s, data.size: %d, bean: %s", new Object[]{this.a, Integer.valueOf(r.t(r5)), this.b});
            b.e(this.c, true);
            b.f(this.c, this.a, r5, this.b);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, String r4) {
            m.d("FTPayCheckRechargeHandler", "queryUnConsumeProduct onFailed code: %d, msg: %s, bean: %s", new Object[]{Integer.valueOf(r3), r4, this.b});
            this.b.t();
            b.g(this.c, this.b);
            b.h(this.c);
        }
    }

    class d implements com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> {
        final /* synthetic */ ProductType a;
        final /* synthetic */ b b;

        d(b r1, ProductType r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<com.yy.billing.base.a> r1) {
            d(r1);
        }

        public void d(@Nullable List<com.yy.billing.base.a> r5) {
            m.l("FTPayCheckRechargeHandler", "queryUnConsumeProduct onSucceed type: %s, data.size: %d", new Object[]{this.a, Integer.valueOf(r.t(r5))});
            b.e(this.b, true);
            if (b.i(this.b, this.a, r5) == false) goto L6;
            b.h(this.b);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, String r4) {
            m.d("FTPayCheckRechargeHandler", "queryUnConsumeProduct onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
        }
    }

    class e implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.a> {
        final /* synthetic */ ProductType a;
        final /* synthetic */ b b;

        e(b r1, ProductType r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.billing.base.a r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.billing.base.a r3) {
            m.l("FTPayCheckRechargeHandler", "consume onSucceed data: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r4, String r5) {
            m.d("FTPayCheckRechargeHandler", "consume type: %s, code: %d, msg: %s", new Object[]{this.a, Integer.valueOf(r4), r5});
        }
    }

    class f implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> {
        final /* synthetic */ RechargeDbBean a;
        final /* synthetic */ b b;

        f(b r1, RechargeDbBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r4) {
            m.l("FTPayCheckRechargeHandler", "reportRecharge onSucceed data: %s, bean: %s", new Object[]{r4, this.a});
            if (r4 == null) goto L5;
            this.a.z(r4.g());
        L5:
            PayUtils.K(this.a, 20, b.j(this.b));
            b.h(this.b);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r5, String r6) {
            m.d("FTPayCheckRechargeHandler", "reportRecharge onFailed code: %d, msg: %s, bean: %s", new Object[]{Integer.valueOf(r5), r6, this.a});
            if (r5 != 50980) goto L5;
            m.l("FTPayCheckRechargeHandler", "return -20 order had finish", new Object[0]);
            PayUtils.K(this.a, 2, b.j(this.b));
        L6:
            b.h(this.b);
            return;
        L5:
            this.a.t();
            b.g(this.b, this.a);
            goto L6
        }
    }

    public b(com.yy.hiyo.wallet.pay.f r3, com.yy.hiyo.wallet.pay.handler.c r4) {
        this.c = new CopyOnWriteArrayList();
        this.d = new ArrayList();
        this.h = false;
        this.a = r4;
        this.g = r3;
        if (ServiceManagerProxy.d() != null) goto L5;
    L7:
        j<RechargeDbBean> r5 = this.b;
        if (r5 == null) goto L11;
        r5.F(new a(this));
        return;
    L11:
        return;
    L5:
        if (ServiceManagerProxy.d().U(o.class) == null) goto L7;
        this.b = ((o) ServiceManagerProxy.d().U(o.class)).Pk(RechargeDbBean.class);
        goto L7
    }

    private void A(RechargeDbBean r4, RechargeOrder r5) {
        int r6 = r5.getStatus();
        m.l("FTPayCheckRechargeHandler", "updateOrderStatus status: %d", new Object[]{Integer.valueOf(r6)});
        if (r6 != OrderStatus.SUCCESS.getCode()) goto L6;
        PayUtils.K(r4, 2, p());
        return;
    }

    public static /* synthetic */ Unit a(b r0, com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        return r0.u(r1);
    }

    static /* synthetic */ List b(b r0) {
        return r0.c;
    }

    static /* synthetic */ void c(b r0, List r1) {
        r0.m(r1);
    }

    static /* synthetic */ void d(b r0, RechargeDbBean r1, RechargeOrder r2) {
        r0.A(r1, r2);
    }

    static /* synthetic */ boolean e(b r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void f(b r0, ProductType r1, List r2, RechargeDbBean r3) {
        r0.v(r1, r2, r3);
    }

    static /* synthetic */ void g(b r0, RechargeDbBean r1) {
        r0.z(r1);
    }

    static /* synthetic */ void h(b r0) {
        r0.s();
    }

    static /* synthetic */ boolean i(b r0, ProductType r1, List r2) {
        return r0.t(r1, r2);
    }

    static /* synthetic */ j j(b r0) {
        return r0.p();
    }

    private void k(RechargeDbBean r5) {
        long r0 = r5.o();
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.m.class)).y3(r0, new C2492b(this, r5, r0));
    }

    private void l(ProductType r3, com.yy.billing.base.a r4) {
        q().d(r3, r4, new e(this, r3));
    }

    private void m(List<RechargeDbBean> r7) {
        m.l("FTPayCheckRechargeHandler", "filterAbnormalOrder datas.size: %d", new Object[]{Integer.valueOf(r.t(r7))});
        if (r.f(r7) == false) goto L7;
        com.yy.hiyo.wallet.pay.handler.c r8 = this.a;
        if (r8 == null) goto L20;
        r8.b(this);
    L20:
        s();
        return;
    L7:
        Iterator<RechargeDbBean> r9 = r7.iterator();
    L9:
        if (r9.hasNext() == false) goto L20;
        RechargeDbBean r1 = r9.next();
        int r4 = r1.x();
        if (r4 != 0) goto L13;
        z(r1);
    L18:
        if (r1.w() == false) goto L9;
        k(r1);
        goto L9
    L13:
        if (r4 != 1) goto L18;
        if (this.d.contains(r1) == true) goto L18;
        m.l("FTPayCheckRechargeHandler", "filterAbnormalOrder abnormal bean: %s", new Object[]{r1});
        this.d.add(r1);
        goto L18
    }

    private RechargeDbBean n(List<RechargeDbBean> r4, com.yy.billing.base.a r5) {
        boolean r0 = q().c().equals("xiaomi");
        String r6 = r5.c();
        if (r0 == false) goto L17;
        String r7 = PayUtils.r(r6);
        if (TextUtils.isEmpty(r7) == false) goto L7;
        return null;
    L7:
        Iterator<RechargeDbBean> r8 = r4.iterator();
    L9:
        if (r8.hasNext() == false) goto L15;
        RechargeDbBean r1 = r8.next();
        if (r1 == null) goto L9;
        if (r7.equals(r1.f()) == false) goto L9;
        return r1;
    L15:
        return null;
    L17:
        if (TextUtils.isEmpty(r6) == false) goto L19;
        return null;
    L19:
        Iterator<RechargeDbBean> r9 = r4.iterator();
    L21:
        if (r9.hasNext() == false) goto L27;
        RechargeDbBean r2 = r9.next();
        if (r2 == null) goto L21;
        if (r6.equals(r2.h()) == false) goto L21;
        return r2;
    L27:
        return null;
    }

    private RechargeDbBean o(com.yy.billing.base.a r5) {
        j<RechargeDbBean> r0 = this.b;
        if (r0 != null) goto L6;
        return null;
    L6:
        List<RechargeDbBean> r1 = r0.G();
        m.l("FTPayCheckRechargeHandler", "findFromDbCache allOrders: %d", new Object[]{Integer.valueOf(r1.size())});
        return n(r1, r5);
    }

    private j<RechargeDbBean> p() {
        j<RechargeDbBean> r1 = this.b;
        if (r1 == null) goto L6;
        return r1;
    L6:
        if (ServiceManagerProxy.d() == null) goto L11;
        if (ServiceManagerProxy.d().U(o.class) == null) goto L11;
        this.b = ((o) ServiceManagerProxy.d().U(o.class)).Pk(RechargeDbBean.class);
    L11:
        return this.b;
    }

    private n q() {
        return ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Ym(PayUtils.v());
    }

    private com.yy.hiyo.wallet.base.revenue.pay.b r() {
        if (this.f != null) goto L6;
        this.f = this.g.h(PayUtils.v(), new com.yy.hiyo.wallet.pay.handler.a(this));
    L6:
        return this.f;
    }

    private void s() {
        m.l("FTPayCheckRechargeHandler", "handleNextAbnormalOrder mAbnormalOrder.size: %d", new Object[]{Integer.valueOf(r.t(this.d))});
        if (r.f(this.d) == true) goto L5;
        RechargeDbBean r1 = this.d.remove(0);
        int r4 = r1.r();
        if (r4 != 1) goto L15;
        x(r1);
        return;
    L15:
        if (r4 != 21) goto L17;
        y(r1, r1.h());
        return;
    L17:
        m.l("FTPayCheckRechargeHandler", "handleNextAbnormalOrder don't need to retry bean: %s", new Object[]{r1});
        return;
    L5:
        if (this.h == true) goto L7;
        m.l("FTPayCheckRechargeHandler", "handleNextAbnormalOrder check queryPurchase", new Object[0]);
        w();
        return;
    L7:
        com.yy.hiyo.wallet.pay.handler.c r0 = this.a;
        if (r0 == null) goto L10;
        r0.b(this);
        return;
    L10:
        destroy();
    }

    private boolean t(ProductType r10, @NotNull List<com.yy.billing.base.a> r11) {
        if (r.f(r11) == false) goto L5;
        return true;
    L5:
        Iterator<com.yy.billing.base.a> r12 = r11.iterator();
        boolean r0 = true;
    L7:
        if (r12.hasNext() == false) goto L23;
        com.yy.billing.base.a r2 = r12.next();
        if (r2 == null) goto L7;
        if (r10 != ProductType.SUBS) goto L16;
        if (r2.g() == false) goto L16;
        m.l("FTPayCheckRechargeHandler", "sub type had acknowledged", new Object[0]);
    L16:
        RechargeDbBean r3 = n(this.c, r2);
        if (r3 == null) goto L19;
        com.yy.billing.base.b r1 = new com.yy.billing.base.b(r2);
        r3.y(r1.c, r1.e, r1.a, r1.b);
        PayUtils.K(r3, 11, p());
        y(r3, r2.c());
        r0 = false;
    L20:
        if (r3 != null) goto L22;
        m.d("FTPayCheckRechargeHandler", "handleUncosumeProduct db is null, info: %s", new Object[]{r2});
    L22:
        l(r10, r2);
        goto L7
    L19:
        r3 = o(r2);
        goto L20
    L23:
        return r0;
    }

    private /* synthetic */ Unit u(com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        s();
        return null;
    }

    private void v(ProductType r2, @Nullable List<com.yy.billing.base.a> r3, RechargeDbBean r4) {
        if (r.f(r3) == false) goto L5;
        PayUtils.K(r4, 10, p());
        s();
        boolean r5 = true;
    L6:
        if (r5 == false) goto L9;
        s();
        return;
    L9:
        return;
    L5:
        r5 = t(r2, r3);
        goto L6
    }

    private void w() {
        ProductType r0 = ProductType.INAPP;
        q().g(r0, new d(this, r0));
    }

    private void x(RechargeDbBean r4) {
        ProductType r0 = ProductType.from(r4.k());
        if (r0 != null) goto L5;
        r0 = ProductType.INAPP;
    L5:
        q().g(r0, new c(this, r0, r4));
    }

    private void y(RechargeDbBean r11, String r12) {
        r().a(null, com.yy.hiyo.wallet.base.pay.bean.d.q(r11), com.yy.hiyo.wallet.base.pay.bean.d.p(r11), r11.f(), r12, false, false, 1, new f(this, r11));
    }

    private void z(RechargeDbBean r3) {
        if (p() == null) goto L6;
        p().U(r3, false);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.b
    public void destroy() {
        m.l("FTPayCheckRechargeHandler", "destroy", new Object[0]);
        this.a = null;
        com.yy.hiyo.wallet.base.revenue.pay.b r1 = this.f;
        if (r1 == null) goto L5;
        r1.destroy();
        this.f = null;
    L5:
        this.b = null;
    }
}
