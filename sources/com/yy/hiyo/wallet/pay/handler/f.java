package com.yy.hiyo.wallet.pay.handler;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.RechargeDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.RechargeRiskTipsConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.base.o;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.BalanceResponse;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.proto.bean.OrderResponse;
import com.yy.hiyo.wallet.pay.sku.SkuDetailManager;
import com.yy.hiyo.wallet.pay.u;
import java.util.Collections;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
public class f implements com.yy.hiyo.wallet.base.revenue.pay.b, com.yy.hiyo.wallet.base.revenue.internal.b, com.yy.hiyo.proto.thirdnotify.b<com.yy.hiyo.wallet.base.pay.bean.c> {
    private com.yy.hiyo.wallet.pay.request.e a;
    private com.yy.hiyo.wallet.pay.request.d b;
    private n c;
    private PayPlatform d;
    private String f;
    private com.yy.hiyo.wallet.pay.handler.c g;
    private j h;
    private com.yy.hiyo.wallet.pay.handler.h i;
    private com.yy.hiyo.wallet.pay.question.c j;
    private long k;
    private long l;

    @Nullable
    private SkuDetailManager m;
    private final com.yy.hiyo.wallet.pay.monitor.a n;
    private k o;
    private String p;
    private com.yy.hiyo.wallet.base.revenue.internal.c q;
    private String r;

    class a implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> {
        final /* synthetic */ Activity a;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d b;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c c;
        final /* synthetic */ f d;

        a(f r1, Activity r2, com.yy.hiyo.wallet.base.pay.bean.d r3, com.yy.hiyo.wallet.base.pay.callback.c r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.billing.base.c r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.billing.base.c r8) {
            m.l("FTPayRechargeHandler", "querySkuDetails data.size: %s", new Object[]{r8});
            if (r8 != null) goto L5;
            String r9 = "";
        L6:
            String r4 = r9;
            f r0 = this.d;
            PayPlatform r1 = f.g(r0);
            Activity r2 = this.a;
            com.yy.hiyo.wallet.base.pay.bean.d r3 = this.b;
            com.yy.hiyo.wallet.base.pay.callback.c r10 = this.c;
            if (r10 != null) goto L9;
            r10 = new com.yy.hiyo.wallet.base.pay.callback.d();
        L9:
            f.r(r0, r1, r2, r3, r4, r10, f.h(this.d));
            return;
        L5:
            r9 = r8.b();
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r9, String r10) {
            m.d("FTPayRechargeHandler", "querySkuDetails code: %d, msg: %s", new Object[]{Integer.valueOf(r9), r10});
            f r1 = this.d;
            PayPlatform r2 = f.g(r1);
            Activity r3 = this.a;
            com.yy.hiyo.wallet.base.pay.bean.d r4 = this.b;
            com.yy.hiyo.wallet.base.pay.callback.c r11 = this.c;
            if (r11 != null) goto L5;
            r11 = new com.yy.hiyo.wallet.base.pay.callback.d();
        L5:
            f.r(r1, r2, r3, r4, "", r11, f.h(this.d));
        }
    }

    class b implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ Activity c;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c e;
        final /* synthetic */ f f;

        b(f r1, String r2, String r3, Activity r4, com.yy.hiyo.wallet.base.pay.bean.d r5, com.yy.hiyo.wallet.base.pay.callback.c r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.billing.base.c r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.billing.base.c r11) {
            m.l("FTPayRechargeHandler", "querySkuDetails data.size: %s", new Object[]{r11});
            if (r11 == null) goto L6;
            r11.b();
        L6:
            f r3 = this.f;
            f.s(r3, this.a, this.b, f.h(r3), this.c, this.d, this.e);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r9, String r10) {
            m.d("FTPayRechargeHandler", "querySkuDetails code: %d, msg: %s", new Object[]{Integer.valueOf(r9), r10});
            f r1 = this.f;
            f.s(r1, this.a, this.b, f.h(r1), this.c, this.d, this.e);
        }
    }

    class c implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.a> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c b;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d c;
        final /* synthetic */ n d;
        final /* synthetic */ Activity e;
        final /* synthetic */ PayPlatform f;
        final /* synthetic */ String g;
        final /* synthetic */ f h;

        c(f r1, String r2, com.yy.hiyo.wallet.base.pay.callback.c r3, com.yy.hiyo.wallet.base.pay.bean.d r4, n r5, Activity r6, PayPlatform r7, String r8) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.pay.proto.bean.a r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.hiyo.wallet.pay.proto.bean.a r13) {
            if (r13 != null) goto L5;
            m.d("FTPayRechargeHandler", "recharge requestOrder onSucceed msg: %s", new Object[]{"request order happen some error!"});
            f.t(this.h).f(this.a, 41001, "request order happen some error!");
            PayUtils.i(this.b, 41001, "request order happen some error!");
            f.v(this.h);
            return;
        L5:
            com.yy.hiyo.wallet.pay.monitor.a r3 = f.t(this.h);
            OrderResponse r4 = r13.b;
            r3.g(r4.seq, r13.d, r4.result, new String[]{this.c.m(), String.valueOf(this.c.s()), r13.a()});
            PayUtils.C(r13.a(), "", this.c, 1, null);
            m.l("FTPayRechargeHandler", "recharge requestOrder onSucceed payload = %s", new Object[]{r13.b()});
            f.w(this.h, r13.a(), r13.b(), r13.c(), this.d, this.e, this.c, this.b);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r11, String r12) {
            m.d("FTPayRechargeHandler", "requestOrder onFailed code: %s, msg: %s", new Object[]{Integer.valueOf(r11), r12});
            f.t(this.h).f(this.a, r11, r12);
            if (r11 != 40929) goto L5;
            f.x(this.h, r12, this.f, this.e, this.c, this.g, this.b, this.d, r11);
            return;
        L5:
            PayUtils.i(this.b, r11, r12);
            f.v(this.h);
            f.y(this.h, r11, this.e);
        }
    }

    class d implements u.a {
        final /* synthetic */ long a;
        final /* synthetic */ PayPlatform b;
        final /* synthetic */ Activity c;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d d;
        final /* synthetic */ String e;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c f;
        final /* synthetic */ n g;
        final /* synthetic */ int h;
        final /* synthetic */ String i;
        final /* synthetic */ f j;

        d(f r1, long r2, PayPlatform r4, Activity r5, com.yy.hiyo.wallet.base.pay.bean.d r6, String r7, com.yy.hiyo.wallet.base.pay.callback.c r8, n r9, int r10, String r11) {
            this.j = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
            this.h = r10;
            this.i = r11;
        }

        @Override // com.yy.hiyo.wallet.pay.u.a
        public void a(@Nullable String r10, int r11) {
            m.l("FTPayRechargeHandler", "riskChallenge code: %d, result: %s", new Object[]{Integer.valueOf(r11), r10});
            com.yy.hiyo.wallet.pay.monitor.b.p(r11, System.currentTimeMillis() - this.a);
            if (r11 != 0) goto L5;
            f.r(this.j, this.b, this.c, this.d, this.e, this.f, this.g);
            return;
        L5:
            PayUtils.i(this.f, this.h, this.i);
            f.v(this.j);
            u.a.d(r11);
        }
    }

    class e implements com.yy.hiyo.wallet.pay.a {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.pay.a
        public void h0() {
            v.r().a(com.yy.appbase.a.b);
            f.z(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.handler.f$f, reason: collision with other inner class name */
    class C2493f implements o<com.yy.billing.base.b> {
        final /* synthetic */ Activity a;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c e;
        final /* synthetic */ long f;
        final /* synthetic */ n g;
        final /* synthetic */ long h;
        final /* synthetic */ f i;

        C2493f(f r1, Activity r2, com.yy.hiyo.wallet.base.pay.bean.d r3, String r4, String r5, com.yy.hiyo.wallet.base.pay.callback.c r6, long r7, n r9, long r10) {
            this.i = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r9;
            this.h = r10;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable Object r1) {
            d((com.yy.billing.base.b) r1);
        }

        public void d(@Nullable com.yy.billing.base.b r11) {
            this.i.a(this.a, r11, this.b, this.c, this.d, false, true, 0, this.e);
            f.t(this.i).k("0");
            f.t(this.i).i(this.b.m(), this.c, r11.c, this.e.c(), f.i(this.i));
            PayUtils.B(this.c, r11);
            PayUtils.j(this.e, r11);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r17, String r18) {
            m.d("FTPayRechargeHandler", "rechargeReal onFailed code: %s, msg: %s", new Object[]{Integer.valueOf(r17), r18});
            f.t(this.i).k(String.valueOf(r17));
            f.j(this.i, r17, r18, this.a, this.b, this.d, this.c, this.f, this.e, this.g, this.h);
        }
    }

    class g implements com.yy.hiyo.wallet.pay.handler.h.f {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d c;
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c e;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ n h;
        final /* synthetic */ Activity i;
        final /* synthetic */ f j;

        g(f r1, int r2, String r3, com.yy.hiyo.wallet.base.pay.bean.d r4, String r5, com.yy.hiyo.wallet.base.pay.callback.c r6, String r7, long r8, n r10, Activity r11) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r10;
            this.i = r11;
        }

        @Override // com.yy.hiyo.wallet.pay.handler.h.f
        public void a(boolean r19) {
            m.l("FTPayRechargeHandler", "rechargeReal onFailed intercept needRetry: %b", new Object[]{Boolean.valueOf(r19)});
            if (r19 == true) goto L5;
            f.k(this.j);
            f.l(this.j, this.a, this.b, this.c, this.d, true, this.e);
            return;
        L5:
            f.w(this.j, this.d, this.f, this.g, this.h, this.i, this.c, this.e);
        }
    }

    class h implements com.yy.hiyo.wallet.pay.handler.c {
        final /* synthetic */ f a;

        h(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.pay.handler.c
        public void b(com.yy.hiyo.wallet.base.revenue.internal.b r1) {
            f.m(this.a);
            f.v(this.a);
        }
    }

    class i implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.b> {
        final /* synthetic */ Activity a;
        final /* synthetic */ com.yy.billing.base.b b;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a h;
        final /* synthetic */ f i;

        i(f r1, Activity r2, com.yy.billing.base.b r3, com.yy.hiyo.wallet.base.pay.bean.d r4, String r5, String r6, String r7, boolean r8, com.yy.hiyo.wallet.base.pay.callback.a r9) {
            this.i = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.pay.proto.bean.b r1) {
            d(r1);
        }

        public void d(@Nullable com.yy.hiyo.wallet.pay.proto.bean.b r15) {
            if (r15 != null) goto L5;
            m.d("FTPayRechargeHandler", "rechargeReal reportPayResult onSucceed msg: %s", new Object[]{"reportPayResult happen some error!"});
            f.n(this.i, 51100, "reportPayResult happen some error!", this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            return;
        L5:
            m.l("FTPayRechargeHandler", "reportPayResult onSucceed orderId: %s", new Object[]{this.d});
            f.o(this.i, r15, this.b, this.f, this.c, this.d, this.e, this.g, false, this.h);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r14, String r15) {
            m.d("FTPayRechargeHandler", "reportPayResult onFailed code: %d, msg: %s, orderId: %s", new Object[]{Integer.valueOf(r14), r15, this.d});
            if (r14 != 50980) goto L5;
            f.o(this.i, null, this.b, this.f, this.c, this.d, this.e, this.g, true, this.h);
            f.t(this.i).f(this.f, r14, r15);
            return;
        L5:
            f.n(this.i, r14, r15, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }
    }

    private class j {
        String a;
        String b;
        String c;
        long d;
        com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> e;
        Runnable f;
        final /* synthetic */ f g;

        class a implements Runnable {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j r0 = this.a;
                f.p(r0.g, r0);
            }
        }

        public j(f r1, String r2, String r3, String r4, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r5) {
            this.g = r1;
            this.f = new a(this);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.e = r5;
        }

        long a() {
            return Math.abs(SystemClock.elapsedRealtime() - this.d);
        }

        void b() {
            com.yy.base.taskexecutor.u.Z(this.f);
        }

        void c() {
            this.d = SystemClock.elapsedRealtime();
            com.yy.base.taskexecutor.u.X(this.f, 20000);
        }

        public String toString() {
            return "RechargeFinishListener{productId='" + this.a + "', payload='" + this.c + "'}";
        }
    }

    private class k implements Runnable {
        com.yy.hiyo.wallet.base.pay.bean.d a;
        String b;
        final /* synthetic */ f c;

        public k(f r1, com.yy.hiyo.wallet.base.pay.bean.d r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.q(this.c, this.a, this.b);
        }
    }

    public f(com.yy.hiyo.wallet.base.revenue.internal.c r2, @NonNull PayPlatform r3, SkuDetailManager r4, com.yy.hiyo.wallet.pay.handler.c r5) {
        this.n = new com.yy.hiyo.wallet.pay.monitor.a();
        this.r = "gp";
        this.q = r2;
        this.d = r3;
        n r6 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Ym(r3);
        this.c = r6;
        this.r = r6.c();
        this.g = r5;
        this.m = r4;
        r.o().D(com.yy.hiyo.wallet.base.pay.bean.c.class, this);
    }

    private void A(String r21, long r22, String r24, com.yy.hiyo.wallet.base.pay.bean.d r25, String r26) {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d().U(com.yy.appbase.service.o.class) == null) goto L17;
        Object r1 = r25.g("gameId");
        if ((r1 instanceof String) == false) goto L10;
        String r2 = (String) r1;
    L11:
        String r5 = r25.m();
        double r6 = r25.s();
        long r8 = r25.f();
        String r10 = r25.r();
        int r11 = r25.d();
        int r12 = r25.t();
        RechargeDbBean r3 = new RechargeDbBean(r21, r5, r6, r8, r10, r11, r12, r2, r25.n(), r24, r25.w(), r25.y(), r25.e(), r26);
        r3.A(r22);
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).Pk(RechargeDbBean.class);
        if (r0 != null) goto L14;
        return;
    L14:
        r0.u(r3);
        return;
    L10:
        r2 = "";
        goto L11
    }

    private void B() {
        com.yy.hiyo.wallet.pay.question.c r0 = this.j;
        if (r0 == null) goto L6;
        r0.destroy();
        this.j = null;
        return;
    }

    private void C() {
        com.yy.hiyo.wallet.pay.handler.h r0 = this.i;
        if (r0 == null) goto L6;
        r0.destroy();
        this.i = null;
        return;
    }

    private void D() {
        E(null, "");
    }

    private void E(final com.yy.hiyo.wallet.base.pay.bean.d r4, final String r5) {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class) == null) goto L9;
        final BalanceKvoInfo r0 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class)).Sf();
        r0.forceReq().a(new com.yy.hiyo.wallet.pay.handler.d(this, r0, r4, r5));
        return;
    }

    private com.yy.hiyo.wallet.pay.question.c F() {
        if (this.j != null) goto L6;
        this.j = new com.yy.hiyo.wallet.pay.question.c();
    L6:
        return this.j;
    }

    private k G(com.yy.hiyo.wallet.base.pay.bean.d r2, String r3) {
        X();
        k r0 = new k(this, r2, r3);
        this.o = r0;
        return r0;
    }

    private com.yy.hiyo.wallet.pay.handler.h H(Activity r2) {
        if (this.i != null) goto L6;
        this.i = new com.yy.hiyo.wallet.pay.handler.h(r2);
    L6:
        return this.i;
    }

    private void I(int r4, Activity r5) {
        if (40982 != r4) goto L5;
        return;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RECHARGE_RISK_TIPS);
        if ((r0 instanceof RechargeRiskTipsConfig) == false) goto L13;
        RechargeRiskTipsConfig r1 = (RechargeRiskTipsConfig) r0;
        String r2 = r1.a(r4);
        String r6 = r1.b(r4);
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        new com.yy.hiyo.wallet.pay.o(r5, r2, r6, new e(this)).show();
        return;
    L15:
        return;
    }

    private void J(int r8, String r9, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r10, String r11, boolean r12, com.yy.hiyo.wallet.base.pay.callback.c r13) {
        PayUtils.i(r13, r8, r9);
        if (r12 == false) goto L5;
        Q();
    L5:
        this.n.h(r10.m(), r11, r8, r9, r13.c(), this.r);
        if (r8 != 20001) goto L8;
    L13:
        int r14 = 10;
    L14:
        PayUtils.G(r11, r14, null, r10);
        return;
    L8:
        if (r8 == 20101) goto L13;
        if (r8 == 10012) goto L16;
        r14 = 12;
        goto L14
    }

    private void K(String r1, String r2, int r3, String r4, String r5, boolean r6, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r7, com.yy.hiyo.wallet.base.pay.bean.d r8) {
        this.n.f(r5, r3, r4);
        PayUtils.i(r7, r3, r4);
        if (r6 == false) goto L6;
        Q();
    L6:
        if (r3 != 50980) goto L8;
        m.l("FTPayRechargeHandler", "return -20 order had finish", new Object[0]);
        int r9 = 2;
    L9:
        PayUtils.G(r2, r9, null, r8);
        return;
    L8:
        r9 = 21;
        goto L9
    }

    private void L(@Nullable com.yy.hiyo.wallet.pay.proto.bean.b r13, @Nullable com.yy.billing.base.b r14, String r15, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r16, String r17, String r18, boolean r19, boolean r20, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r21) {
        if (r14 == null) goto L6;
        if (r13 == null) goto L6;
        this.n.g(r15, r13.c, r13.b.result, new String[]{r16.m(), String.valueOf(r16.s()), r14.c, r17});
    L6:
        PayUtils.G(r17, 20, null, r16);
        if (r16.x() == true) goto L9;
    L15:
        com.yy.hiyo.wallet.base.pay.bean.c r1 = U(r16, r17, 0);
        PayUtils.l(r21, r1);
        if (r19 == false) goto L18;
        Q();
    L18:
        PayUtils.G(r17, 2, Collections.singletonMap("diamond", Long.valueOf(r1.g())), r16);
        return;
    L9:
        if (this.h == null) goto L15;
        if (r20 == true) goto L15;
        if (r16.n() == 1) goto L14;
        com.yy.base.taskexecutor.u.X(G(r16, r18), 2000);
    L14:
        this.h.c();
    }

    private void M(final int r16, final String r17, @Nullable Activity r18, @Nullable final com.yy.billing.base.b r19, @NonNull final com.yy.hiyo.wallet.base.pay.bean.d r20, final String r21, final String r22, final String r23, final boolean r24, final com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r25) {
        if (r18 == null) goto L6;
        boolean r0 = H(r18).k(r16, r22, r17, r20.e(), new com.yy.hiyo.wallet.pay.handler.e(this, r19, r20, r21, r22, r16, r17, r23, r24, r25));
        m.l("FTPayRechargeHandler", "reportPayResult onFailed intercept: %b", new Object[]{Boolean.valueOf(r0)});
        if (r0 == false) goto L6;
        return;
    L6:
        C();
        K(r22, r21, r16, r17, r23, r24, r25, r20);
    }

    private /* synthetic */ Unit N(BalanceKvoInfo r7, com.yy.hiyo.wallet.base.pay.bean.d r8, String r9, BalanceResponse r10) {
        long r0 = this.k;
        long r2 = r7.getDiamondAmount();
        if (r8 == null) goto L8;
        if (r8.e() != 1826) goto L8;
        r0 = this.l;
        r2 = r7.getCrystalAmount();
    L8:
        if (r0 <= 0) goto L16;
        if (r8 == null) goto L16;
        if (TextUtils.isEmpty(r9) == true) goto L16;
        if (r2 <= r0) goto L16;
        P(U(r8, r9, r2 - r0));
    L23:
        this.k = r7.getDiamondAmount();
        this.l = r7.getCrystalAmount();
        return null;
    L16:
        if (r2 > r0) goto L23;
        if (r8 == null) goto L23;
        if (TextUtils.isEmpty(r9) == true) goto L23;
        if (this.h == null) goto L23;
        com.yy.base.taskexecutor.u.X(G(r8, r9), 2000);
        goto L23
    }

    private /* synthetic */ void O(com.yy.billing.base.b r11, com.yy.hiyo.wallet.base.pay.bean.d r12, String r13, String r14, int r15, String r16, String r17, boolean r18, com.yy.hiyo.wallet.base.pay.callback.a r19, boolean r20) {
        m.l("FTPayRechargeHandler", "reportPayResult intercept needRetry: %b", new Object[]{Boolean.valueOf(r20)});
        C();
        if (r20 == false) goto L5;
        a(null, r11, r12, r13, r14, false, true, 0, null);
    L5:
        K(r14, r13, r15, r16, r17, r18, r19, r12);
    }

    private void P(com.yy.hiyo.wallet.base.pay.bean.c r9) {
        j r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        String r1 = x0.k(R.string.short_tips_recharge_success);
        if (r9.g() <= 0) goto L10;
        r1 = x0.l(R.string.short_tips_recharge_success_with_amount, new Object[]{String.valueOf(r9.g())});
    L10:
        ToastUtils.q(com.yy.base.g.b, r1, 1);
        PayUtils.G(r9.e(), 2, Collections.singletonMap("diamond", Long.valueOf(r9.g())), null);
        return;
    L5:
        if (r0.b.equals(r9.e()) == false) goto L7;
        com.yy.hiyo.wallet.pay.monitor.a r2 = this.n;
        j r3 = this.h;
        r2.c(r3.a, r9, r3.a());
        this.h.b();
        PayUtils.l(this.h.e, r9);
        this.h = null;
        Q();
        X();
        goto L7
    }

    private void Q() {
        m.l("FTPayRechargeHandler", "onFinish", new Object[0]);
        X();
        com.yy.hiyo.wallet.pay.handler.c r0 = this.g;
        if (r0 == null) goto L6;
        r0.b(this);
        this.g = null;
        return;
    }

    private void S(int r18, String r19, @NonNull Activity r20, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r21, String r22, String r23, long r24, com.yy.hiyo.wallet.base.pay.callback.c r26, n r27, long r28) {
        boolean r0 = H(r20).j(r21, r23, r18, r19, new g(this, r18, r19, r21, r23, r26, r22, r24, r27, r20));
        m.l("FTPayRechargeHandler", "rechargeReal onFailed intercept: %b", new Object[]{Boolean.valueOf(r0)});
        if (r0 == true) goto L10;
        C();
        if (r18 == 20001) goto L7;
    L9:
        J(r18, r19, r21, r23, true, r26);
        goto L10
    L7:
        if ((System.currentTimeMillis() - r28) <= 5000) goto L9;
        J(20101, r19, r21, r23, false, r26);
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.b;
        r1.arg1 = r18;
        r1.obj = r19;
        v.r().v(r1);
        F().u(r20, new h(this));
    L10:
        if (r18 == 20001) goto L13;
        new com.yy.hiyo.wallet.recharge.internal.common.a().a("" + r23);
        return;
    }

    private void T() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.mixmodule.base.b.g;
        r0.arg1 = 7;
        r0.arg2 = 8;
        Bundle r1 = new Bundle();
        r1.putString("feedback_content", "");
        r0.setData(r1);
        v.r().v(r0);
    }

    @NonNull
    private com.yy.hiyo.wallet.base.pay.bean.c U(@NonNull com.yy.hiyo.wallet.base.pay.bean.d r6, String r7, long r8) {
        if (r6.f() <= 0) goto L6;
        r8 = r6.f();
    L6:
        return com.yy.hiyo.wallet.base.pay.bean.c.t().p(1802).v(r7).s(r6.e()).o(r6.s()).z(r6.t()).r(r8).y(r6.n()).w(this.d.getChannel()).x(this.d.getMethod()).u(Boolean.valueOf(r6.y())).q();
    }

    private void V(String r22, String r23, long r24, n r26, @NonNull Activity r27, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r28, com.yy.hiyo.wallet.base.pay.callback.c r29) {
        this.n.n(r28.m(), r22);
        A(r22, r24, r23, r28, r26.c());
        this.f = r23;
        this.p = r28.m();
        long r10 = System.currentTimeMillis();
        SkuDetailManager r0 = this.m;
        if (r0 == null) goto L7;
        com.yy.billing.base.c r1 = r0.e(r28.m());
        if (r1 == null) goto L7;
        String r2 = r1.a();
    L8:
        String r19 = r2;
        r26.e(r27, r28.m(), PayUtils.x(r28.n()), r23, PayUtils.n(), r19, new C2493f(this, r27, r28, r22, r23, r29, r24, r26, r10));
        return;
    L7:
        r2 = "";
        goto L8
    }

    private void W(String r10, String r11, n r12, @NonNull Activity r13, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r14, com.yy.hiyo.wallet.base.pay.callback.c r15) {
        V(r10, r11, 0, r12, r13, r14, r15);
    }

    private void X() {
        k r0 = this.o;
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.Z(r0);
        this.o = null;
        return;
    }

    private void Y(@NonNull PayPlatform r16, @NonNull Activity r17, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r18, String r19, @NonNull com.yy.hiyo.wallet.base.pay.callback.c r20, n r21) {
        String r10 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        this.n.e(r18.i(), r10, 1022, new String[]{r18.m(), String.valueOf(r18.s()), String.valueOf(r16)});
        this.a = new com.yy.hiyo.wallet.pay.request.e(this.q, r16, r18, r10, r19, this.n, new c(this, r10, r20, r18, r21, r17, r16, r19));
    }

    private void Z(String r15, @NonNull PayPlatform r16, @NonNull Activity r17, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r18, String r19, @NonNull com.yy.hiyo.wallet.base.pay.callback.c r20, n r21, int r22) {
        long r2 = System.currentTimeMillis();
        u.a.b(r15, new d(this, r2, r16, r17, r18, r19, r20, r21, r22, r15));
    }

    private void a0(j r7) {
        m.l("FTPayRechargeHandler", "waitNotifyTimeout listener: %s", new Object[]{r7});
        if (r7 != null) goto L6;
        return;
    L6:
        if (r7 != this.h) goto L8;
        this.h = null;
    L8:
        PayUtils.i(r7.e, 10004, "recharge success, but time out when wait for notify from server");
        Q();
        this.n.d(r7.a, r7.b, r7.a());
        PayUtils.G(r7.b, 30, null, null);
    }

    public static /* synthetic */ Unit e(f r0, BalanceKvoInfo r1, com.yy.hiyo.wallet.base.pay.bean.d r2, String r3, BalanceResponse r4) {
        return r0.N(r1, r2, r3, r4);
    }

    public static /* synthetic */ void f(f r0, com.yy.billing.base.b r1, com.yy.hiyo.wallet.base.pay.bean.d r2, String r3, String r4, int r5, String r6, String r7, boolean r8, com.yy.hiyo.wallet.base.pay.callback.a r9, boolean r10) {
        r0.O(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    static /* synthetic */ PayPlatform g(f r0) {
        return r0.d;
    }

    static /* synthetic */ n h(f r0) {
        return r0.c;
    }

    static /* synthetic */ String i(f r0) {
        return r0.r;
    }

    static /* synthetic */ void j(f r0, int r1, String r2, Activity r3, com.yy.hiyo.wallet.base.pay.bean.d r4, String r5, String r6, long r7, com.yy.hiyo.wallet.base.pay.callback.c r9, n r10, long r11) {
        r0.S(r1, r2, r3, r4, r5, r6, r7, r9, r10, r11);
    }

    static /* synthetic */ void k(f r0) {
        r0.C();
    }

    static /* synthetic */ void l(f r0, int r1, String r2, com.yy.hiyo.wallet.base.pay.bean.d r3, String r4, boolean r5, com.yy.hiyo.wallet.base.pay.callback.c r6) {
        r0.J(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ void m(f r0) {
        r0.B();
    }

    static /* synthetic */ void n(f r0, int r1, String r2, Activity r3, com.yy.billing.base.b r4, com.yy.hiyo.wallet.base.pay.bean.d r5, String r6, String r7, String r8, boolean r9, com.yy.hiyo.wallet.base.pay.callback.a r10) {
        r0.M(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    static /* synthetic */ void o(f r0, com.yy.hiyo.wallet.pay.proto.bean.b r1, com.yy.billing.base.b r2, String r3, com.yy.hiyo.wallet.base.pay.bean.d r4, String r5, String r6, boolean r7, boolean r8, com.yy.hiyo.wallet.base.pay.callback.a r9) {
        r0.L(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void p(f r0, j r1) {
        r0.a0(r1);
    }

    static /* synthetic */ void q(f r0, com.yy.hiyo.wallet.base.pay.bean.d r1, String r2) {
        r0.E(r1, r2);
    }

    static /* synthetic */ void r(f r0, PayPlatform r1, Activity r2, com.yy.hiyo.wallet.base.pay.bean.d r3, String r4, com.yy.hiyo.wallet.base.pay.callback.c r5, n r6) {
        r0.Y(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ void s(f r0, String r1, String r2, n r3, Activity r4, com.yy.hiyo.wallet.base.pay.bean.d r5, com.yy.hiyo.wallet.base.pay.callback.c r6) {
        r0.W(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.monitor.a t(f r0) {
        return r0.n;
    }

    static /* synthetic */ void v(f r0) {
        r0.Q();
    }

    static /* synthetic */ void w(f r0, String r1, String r2, long r3, n r5, Activity r6, com.yy.hiyo.wallet.base.pay.bean.d r7, com.yy.hiyo.wallet.base.pay.callback.c r8) {
        r0.V(r1, r2, r3, r5, r6, r7, r8);
    }

    static /* synthetic */ void x(f r0, String r1, PayPlatform r2, Activity r3, com.yy.hiyo.wallet.base.pay.bean.d r4, String r5, com.yy.hiyo.wallet.base.pay.callback.c r6, n r7, int r8) {
        r0.Z(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ void y(f r0, int r1, Activity r2) {
        r0.I(r1, r2);
    }

    static /* synthetic */ void z(f r0) {
        r0.T();
    }

    @Override // com.yy.hiyo.proto.thirdnotify.b
    public com.yy.hiyo.proto.thirdnotify.c.a BN() {
        return com.yy.hiyo.proto.thirdnotify.c.d;
    }

    public void R(@NonNull com.yy.hiyo.wallet.base.pay.bean.c r4) {
        m.l("FTPayRechargeHandler", "recharge success notify: %s", new Object[]{r4});
        P(r4);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.thirdnotify.a.c(this);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void a(@Nullable Activity r17, @Nullable com.yy.billing.base.b r18, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r19, String r20, String r21, boolean r22, boolean r23, int r24, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r25) {
        if (r19.n() == 1) goto L5;
        D();
    L5:
        String r12 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        if (r18 == null) goto L10;
        this.n.e(r19.i(), r12, 1045, new String[]{r19.m(), String.valueOf(r19.s()), r18.c, r18.d});
        if (r19.x() == false) goto L10;
        this.h = new j(this, r19.m(), r20, r18.d, r25);
    L10:
        this.b = new com.yy.hiyo.wallet.pay.request.d(r19, r18, r12, r23, this.n, r24, new i(this, r17, r18, r19, r20, r21, r12, r22, r25));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void b(String r10, String r11, @NonNull Activity r12, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r13, com.yy.hiyo.wallet.base.pay.callback.c r14) {
        if (com.yy.hiyo.login.base.utils.a.a(10) == false) goto L7;
        PayUtils.i(r14, 10015, "guest can not recharge");
        return;
    L7:
        if (this.c != null) goto L9;
        m.d("FTPayRechargeHandler", "recharge msg: %s", new Object[]{"can not found pay with platform "});
        PayUtils.i(r14, 10005, "can not found pay with platform ");
        Q();
        return;
    L9:
        this.m.j(r13, new b(this, r10, r11, r12, r13, r14));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void c() {
        m.l("FTPayRechargeHandler", "cancelRecharge", new Object[0]);
        n r0 = this.c;
        if (r0 == null) goto L5;
        r0.f(this.f);
    L5:
        this.n.o();
        Q();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b
    public void d(@NonNull Activity r3, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r4, com.yy.hiyo.wallet.base.pay.callback.c r5) {
        if (com.yy.hiyo.login.base.utils.a.a(10) == false) goto L7;
        PayUtils.i(r5, 10015, "guest can not recharge");
        return;
    L7:
        if (this.c != null) goto L9;
        m.d("FTPayRechargeHandler", "rechargeWithOrder msg: %s", new Object[]{"can not found pay with platform "});
        PayUtils.i(r5, 10005, "can not found pay with platform ");
        Q();
        return;
    L9:
        this.m.j(r4, new a(this, r3, r4, r5));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.b, com.yy.hiyo.wallet.base.revenue.internal.b
    public void destroy() {
        m.l("FTPayRechargeHandler", "destroy", new Object[0]);
        X();
        j r0 = this.h;
        if (r0 == null) goto L5;
        r0.b();
        this.h = null;
    L5:
        com.yy.hiyo.wallet.pay.request.e r1 = this.a;
        if (r1 == null) goto L8;
        r1.f();
        this.a = null;
    L8:
        com.yy.hiyo.wallet.pay.request.d r2 = this.b;
        if (r2 == null) goto L11;
        r2.f();
        this.b = null;
    L11:
        com.yy.hiyo.wallet.pay.handler.h r3 = this.i;
        if (r3 == null) goto L14;
        r3.destroy();
        this.i = null;
    L14:
        B();
        r.o().U(this);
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
        R((com.yy.hiyo.wallet.base.pay.bean.c) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
