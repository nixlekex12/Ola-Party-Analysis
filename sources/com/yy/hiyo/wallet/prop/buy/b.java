package com.yy.hiyo.wallet.prop.buy;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.common.internal.RequestManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.prop.buy.proto.res.ConsumeConfirmBroInfo;
import com.yy.hiyo.wallet.prop.buy.proto.res.GiftBagAcquireBroInfo;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private com.yy.hiyo.wallet.prop.buy.proto.callback.a a;
    private com.yy.hiyo.wallet.base.revenue.pay.b b;
    private k c;
    private final com.yy.hiyo.wallet.prop.buy.monitor.b d;
    private Runnable e;
    private com.yy.hiyo.proto.thirdnotify.b<ConsumeConfirmBroInfo> f;
    private com.yy.hiyo.proto.thirdnotify.b<GiftBagAcquireBroInfo> g;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.callback.a a;
        final /* synthetic */ GiftBagAcquireBroInfo b;
        final /* synthetic */ b c;

        a(b r1, com.yy.hiyo.wallet.prop.buy.proto.callback.a r2, GiftBagAcquireBroInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.buy.b$b, reason: collision with other inner class name */
    class RunnableC2499b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2499b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.d("FTPayBuyPropHandler", "wait for GiftBagAcquireMessage time out", new Object[0]);
            b r0 = this.a;
            r0.o(b.b(r0), 7, "wait for GiftBagAcquireMessage time out");
            this.a.f();
        }
    }

    class c implements com.yy.hiyo.proto.thirdnotify.b<ConsumeConfirmBroInfo> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            return com.yy.hiyo.proto.thirdnotify.c.f;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NonNull ConsumeConfirmBroInfo r4) {
            m.l("FTPayBuyPropHandler", "mConfirmBro ConsumeConfirmBroInfo: %s", new Object[]{r4});
            b r0 = this.a;
            r0.n(b.b(r0), r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.thirdnotify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ String h1() {
            return com.yy.hiyo.proto.thirdnotify.a.b(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((ConsumeConfirmBroInfo) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class d implements com.yy.hiyo.proto.thirdnotify.b<GiftBagAcquireBroInfo> {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            return com.yy.hiyo.proto.thirdnotify.c.g;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NonNull GiftBagAcquireBroInfo r4) {
            m.l("FTPayBuyPropHandler", "mAcquireBro GiftBagAcquireBroInfo: %s", new Object[]{r4});
            b r0 = this.a;
            r0.k(b.b(r0), r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.thirdnotify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ String h1() {
            return com.yy.hiyo.proto.thirdnotify.a.b(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GiftBagAcquireBroInfo) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.param.a a;
        final /* synthetic */ b b;

        e(b r1, com.yy.hiyo.wallet.prop.buy.proto.param.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.wallet.base.revenue.prop.bean.d r4) {
            m.d("FTPayBuyPropHandler", "buyProp onSucceed result: %s", new Object[]{r4});
            b r0 = this.b;
            r0.m(b.b(r0), r4);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r4, String r5) {
            m.d("FTPayBuyPropHandler", "buyProp onFailed code: %s, msg: %s", new Object[]{Integer.valueOf(r4), r5});
            if (r4 != 20990) goto L5;
            b.c(this.b, this.a.c(), r5);
            return;
        L5:
            b r0 = this.b;
            r0.l(b.b(r0), r4, r5);
        }
    }

    class f extends com.yy.hiyo.wallet.base.pay.callback.d {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            e(r1);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d
        public void e(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r3) {
            b r0 = this.a;
            r0.r(b.b(r0), r3);
            u.X(b.d(this.a), 20000);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, String r4) {
            super.onFailed(r3, r4);
            b r0 = this.a;
            r0.p(b.b(r0), r3, r4);
        }
    }

    class g implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.callback.a a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ b d;

        g(b r1, com.yy.hiyo.wallet.prop.buy.proto.callback.a r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFail(this.b, this.c);
        }
    }

    class h implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.callback.a a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.d b;
        final /* synthetic */ b c;

        h(b r1, com.yy.hiyo.wallet.prop.buy.proto.callback.a r2, com.yy.hiyo.wallet.base.revenue.prop.bean.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d(this.b);
        }
    }

    class i implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.callback.a a;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.c b;
        final /* synthetic */ b c;

        i(b r1, com.yy.hiyo.wallet.prop.buy.proto.callback.a r2, com.yy.hiyo.wallet.base.pay.bean.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c(this.b);
        }
    }

    class j implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.callback.a a;
        final /* synthetic */ ConsumeConfirmBroInfo b;
        final /* synthetic */ b c;

        j(b r1, com.yy.hiyo.wallet.prop.buy.proto.callback.a r2, ConsumeConfirmBroInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    public interface k {
        Activity getActivity();
    }

    public b(@NonNull k r3) {
        this.d = new com.yy.hiyo.wallet.prop.buy.monitor.b();
        this.e = new RunnableC2499b(this);
        this.f = new c(this);
        this.g = new d(this);
        this.c = r3;
        r.o().D(ConsumeConfirmBroInfo.class, this.f);
        r.o().D(GiftBagAcquireBroInfo.class, this.g);
    }

    public static /* synthetic */ Unit a(b r0, com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        return r0.j(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.buy.proto.callback.a b(b r0) {
        return r0.a;
    }

    static /* synthetic */ void c(b r0, com.yy.hiyo.wallet.base.pay.bean.d r1, String r2) {
        r0.q(r1, r2);
    }

    static /* synthetic */ Runnable d(b r0) {
        return r0.e;
    }

    private String g(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return "";
    L10:
        return com.yy.base.utils.json.a.f(r3).optString("chOrderId", "");
    L7:
        e = move-exception;
        m.e("FTPayBuyPropHandler", e);
        return "";
    }

    private String h(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return "";
    L6:
        return r2;
    }

    private boolean i() {
        com.yy.hiyo.wallet.base.m r0 = (com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class);
        if ((r0 instanceof com.yy.hiyo.wallet.pay.f) == false) goto L6;
        this.b = ((com.yy.hiyo.wallet.pay.f) r0).h(PayUtils.v(), new com.yy.hiyo.wallet.prop.buy.a(this));
        return false;
    L6:
        p(this.a, RequestManager.NOTIFY_CONNECT_SUCCESS, "illegal status, pay sevice is null");
        return true;
    }

    private /* synthetic */ Unit j(com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        com.yy.hiyo.wallet.base.revenue.pay.b r2 = this.b;
        if (r2 == null) goto L5;
        r2.destroy();
    L5:
        this.b = null;
        return null;
    }

    private void q(com.yy.hiyo.wallet.base.pay.bean.d r9, String r10) {
        this.d.c(11);
        String r3 = g(r10);
        if (TextUtils.isEmpty(r3) == false) goto L6;
        p(this.a, 6, "need to recharge but orderId is empty");
        return;
    L6:
        if (this.b == null) goto L8;
    L10:
        Activity r5 = this.c.getActivity();
        if (r5 != null) goto L14;
        p(this.a, 10001, "illegal param, activity can not be null");
        return;
    L14:
        this.b.b(r3, h(r10), r5, r9, new f(this));
        return;
    L8:
        if (i() == false) goto L10;
    }

    public void e(com.yy.hiyo.wallet.prop.buy.proto.param.a r2, com.yy.hiyo.wallet.prop.buy.proto.callback.a r3) {
        this.a = r3;
        this.d.c(1);
        new com.yy.hiyo.wallet.prop.buy.proto.a().d(r2, new e(this, r2));
    }

    public void f() {
        m.l("FTPayBuyPropHandler", "destroy", new Object[0]);
        r.o().U(this.f);
        r.o().U(this.g);
        this.a = null;
        com.yy.hiyo.wallet.base.revenue.pay.b r1 = this.b;
        if (r1 == null) goto L5;
        r1.destroy();
        this.b = null;
    L5:
        u.Z(this.e);
    }

    void k(com.yy.hiyo.wallet.prop.buy.proto.callback.a r3, GiftBagAcquireBroInfo r4) {
        this.d.c(4);
        u.Z(this.e);
        if (r3 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r3.b(r4);
        return;
    L8:
        u.W(new a(this, r3, r4));
    }

    void l(com.yy.hiyo.wallet.prop.buy.proto.callback.a r4, int r5, String r6) {
        this.d.b(3, r5, r6);
        if (r5 == 20982) goto L5;
    L8:
        o(r4, r5, r6);
        return;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L7;
        ToastUtils.q(com.yy.base.g.b, r6, 1);
        goto L8
    L7:
        m.d("FTPayBuyPropHandler", "message tips is empty", new Object[0]);
        goto L8
    }

    void m(com.yy.hiyo.wallet.prop.buy.proto.callback.a r3, com.yy.hiyo.wallet.base.revenue.prop.bean.d r4) {
        this.d.c(2);
        if (r3 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r3.d(r4);
        return;
    L8:
        u.W(new h(this, r3, r4));
    }

    void n(com.yy.hiyo.wallet.prop.buy.proto.callback.a r3, ConsumeConfirmBroInfo r4) {
        this.d.c(14);
        if (r3 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r3.a(r4);
        return;
    L8:
        u.W(new j(this, r3, r4));
    }

    void o(com.yy.hiyo.wallet.prop.buy.proto.callback.a r2, int r3, String r4) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r2.onFail(r3, r4);
        return;
    L7:
        u.W(new g(this, r2, r3, r4));
    }

    void p(com.yy.hiyo.wallet.prop.buy.proto.callback.a r3, int r4, String r5) {
        this.d.b(13, r4, r5);
        o(r3, r4, r5);
    }

    void r(com.yy.hiyo.wallet.prop.buy.proto.callback.a r3, com.yy.hiyo.wallet.base.pay.bean.c r4) {
        this.d.c(12);
        if (r3 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r3.c(r4);
        return;
    L8:
        u.W(new i(this, r3, r4));
    }
}
