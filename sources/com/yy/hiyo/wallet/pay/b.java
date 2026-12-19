package com.yy.hiyo.wallet.pay;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.huawei.hms.actions.SearchIntents;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.pay.bean.BalanceInfo;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.BalanceResponse;
import com.yy.hiyo.wallet.base.pay.bean.PeriodBalanceInfo;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class b implements com.yy.hiyo.wallet.base.pay.a, com.yy.framework.core.t {
    private BalanceKvoInfo a;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.wallet.base.pay.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.b(this.b, this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.b$b, reason: collision with other inner class name */
    class C2491b extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a c;
        final /* synthetic */ String d;
        final /* synthetic */ b e;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.b$b$a */
        class a implements Runnable {
            final /* synthetic */ RevenueProtoRes a;
            final /* synthetic */ C2491b b;

            a(C2491b r1, RevenueProtoRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2491b r0 = this.b;
                b.c(r0.e, this.a, r0.d, r0.c);
            }
        }

        C2491b(b r1, com.yy.hiyo.wallet.base.pay.callback.a r2, String r3) {
            this.e = r1;
            this.c = r2;
            this.d = r3;
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(com.hiyo.grace.g r2, Exception r3, int r4) {
            com.yy.base.logger.m.c("FTPayPayRequestManager", "queryBalanceAsync", r3, new Object[0]);
            String r5 = r3.getMessage();
            PayUtils.i(this.c, 30002, r5);
            int r6 = com.yy.base.utils.network.g.s(r3);
            com.yy.hiyo.wallet.pay.monitor.b.n(this.d, String.valueOf(r6));
            com.yy.hiyo.wallet.pay.monitor.b.h(this.d, r6, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            c((RevenueProtoRes) r1, r2);
        }

        public void c(RevenueProtoRes r3, int r4) {
            com.yy.base.logger.m.l("FTPayPayRequestManager", "queryBalanceAsync onResponse: %s", new Object[]{r3});
            com.yy.hiyo.wallet.pay.monitor.b.n(this.d, "0");
            if (com.yy.base.taskexecutor.u.O() == false) goto L5;
            com.yy.base.taskexecutor.u.q(new a(this, r3));
            return;
        L5:
            b.c(this.e, r3, this.d, this.c);
        }
    }

    public b() {
        z.i().p(com.yy.framework.core.e.r, this);
    }

    static /* synthetic */ void b(b r0, com.yy.hiyo.wallet.base.pay.callback.a r1) {
        r0.f(r1);
    }

    static /* synthetic */ void c(b r0, RevenueProtoRes r1, String r2, com.yy.hiyo.wallet.base.pay.callback.a r3) {
        r0.e(r1, r2, r3);
    }

    @WorkerThread
    private void e(RevenueProtoRes r4, String r5, com.yy.hiyo.wallet.base.pay.callback.a<BalanceResponse> r6) {
        BalanceResponse r0 = (BalanceResponse) com.yy.hiyo.wallet.pay.request.b.c(r4, BalanceResponse.class);
        if (r0 != null) goto L6;
        PayUtils.i(r6, 30001, "maybe parse response json error");
        com.yy.hiyo.wallet.pay.monitor.b.h(r5, 30001, "maybe parse response json error");
        return;
    L6:
        com.yy.hiyo.wallet.pay.monitor.b.i(r0.seq, r4.result, r0.result, new String[0]);
        int r7 = r0.result;
        if (r7 == 1) goto L10;
        PayUtils.i(r6, r7, r0.message);
        return;
    L10:
        g(r0);
        PayUtils.l(r6, r0);
    }

    private void f(com.yy.hiyo.wallet.base.pay.callback.a<BalanceResponse> r10) {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        PayUtils.i(r10, 82, "uid <= 0");
        return;
    L6:
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1005);
        r0.l(com.yy.appbase.account.b.v());
        String r4 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        com.yy.appbase.data.f r5 = com.yy.hiyo.wallet.base.revenue.proto.a.b();
        r5.f("seq", r4);
        r5.f("cmd", 1005);
        r5.f("seq", r4);
        r5.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r5.f("appId", 1802);
        r5.f("usedChannel", Integer.valueOf(PayUtils.w()));
        r5.f("returnYb", Boolean.FALSE);
        r0.m(r5.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r1 = r0.j();
        String r2 = com.yy.hiyo.wallet.base.revenue.proto.a.d(SearchIntents.EXTRA_QUERY, r1.d());
        com.yy.base.logger.m.l("FTPayPayRequestManager", "queryBalanceAsync url: %s", new Object[]{r2});
        com.yy.hiyo.wallet.pay.monitor.b.g(0, r4, 1005, new String[0]);
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r2, r1, new C2491b(this, r10, r4));
    }

    private void g(@Nullable BalanceResponse r6) {
        this.a.reset();
        if (r6 == null) goto L32;
        List<BalanceInfo> r0 = r6.accountList;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isEmpty() == true) goto L56;
        Iterator<BalanceInfo> r1 = r6.accountList.iterator();
    L10:
        if (r1.hasNext() == false) goto L26;
        BalanceInfo r2 = r1.next();
        int r3 = r2.currencyType;
        if (r3 == 1805) goto L13;
        if (r3 == 1826) goto L16;
        if (r3 == 1827) goto L19;
        if (r3 == 1806) goto L22;
        if (r3 != 1831) goto L10;
        this.a.setAdAmount(r2.amount);
        goto L10
    L22:
        this.a.setBeanAmount(r2.amount);
        goto L10
    L19:
        this.a.setGameAmount(r2.amount);
        goto L10
    L16:
        this.a.setCrystalAmount(r2.amount);
        goto L10
    L13:
        this.a.setDiamondAmount(r2.amount);
        goto L10
    L26:
        Iterator<PeriodBalanceInfo> r7 = r6.accountPeriodList.iterator();
    L28:
        if (r7.hasNext() == false) goto L57;
        PeriodBalanceInfo r4 = r7.next();
        if (r4.currencyType != 1805) goto L28;
        this.a.setDiamondPeriodInfo(r4);
        goto L28
    L57:
        return;
    L56:
        return;
    }

    @Override // com.yy.hiyo.wallet.base.pay.a
    public void a(@Nullable com.yy.hiyo.wallet.base.pay.callback.a<BalanceResponse> r4) {
        com.yy.base.logger.m.l("FTPayPayRequestManager", "queryBalance", new Object[0]);
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.q(new a(this, r4));
        return;
    L5:
        f(r4);
    }

    public BalanceKvoInfo d() {
        if (this.a != null) goto L6;
        this.a = new BalanceKvoInfo(this);
        a(null);
    L6:
        return this.a;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2.a != com.yy.framework.core.e.r) goto L8;
        BalanceKvoInfo r3 = this.a;
        if (r3 == null) goto L9;
        r3.reset();
        return;
    L9:
        return;
    }
}
