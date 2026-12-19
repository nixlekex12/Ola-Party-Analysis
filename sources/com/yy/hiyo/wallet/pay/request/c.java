package com.yy.hiyo.wallet.pay.request;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private final HashMap<Integer, List<? extends ProductItemInfo>> a;
    private Runnable b;
    private com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> c;
    private final com.yy.hiyo.wallet.base.revenue.internal.c d;
    private boolean e;

    class a implements com.yy.hiyo.wallet.base.revenue.internal.a {
        final /* synthetic */ int a;
        final /* synthetic */ c b;

        a(c r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.internal.a
        public void a(@Nullable List<? extends ProductItemInfo> r6, boolean r7) {
            boolean r0 = c.a(this.b, r6);
            Object[] r1 = new Object[3];
            r1[0] = Boolean.valueOf(r7);
            boolean r4 = true;
            r1[1] = Boolean.valueOf(r0);
            if (c.b(this.b) == null) goto L6;
            r4 = false;
        L6:
            r1[2] = Boolean.valueOf(r4);
            m.l("FTPayRechargeListRequest", "onFinished isDefault: %b, isvalid: %b, mPpendingCallback: %b", r1);
            if (r7 == true) goto L9;
            if (r0 == false) goto L9;
        L12:
            if (r0 == false) goto L19;
            c r8 = this.b;
            if (c.a(r8, (List) c.d(r8).get(Integer.valueOf(this.a))) == true) goto L20;
            c.d(this.b).put(Integer.valueOf(this.a), r6);
            if (c.b(this.b) == null) goto L21;
            PayUtils.l(c.b(this.b), r6);
            c.c(this.b, null);
            return;
        L21:
            return;
        L20:
            return;
        L19:
            return;
        L9:
            c r9 = this.b;
            if (c.a(r9, (List) c.d(r9).get(Integer.valueOf(this.a))) == true) goto L12;
            this.b.p(-1, 0, null, null);
            goto L12
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a f;
        final /* synthetic */ c g;

        class a implements com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.wallet.base.pay.callback.a
            public /* bridge */ /* synthetic */ void b(@androidx.annotation.Nullable List<ProductItemInfo> r1) {
                d(r1);
            }

            public void d(@androidx.annotation.Nullable List<ProductItemInfo> r3) {
                c.d(this.a.g).put(Integer.valueOf(this.a.b), r3);
                PayUtils.l(this.a.f, r3);
            }

            @Override // com.yy.hiyo.wallet.base.pay.callback.a
            public void onFailed(int r3, String r4) {
                b r0 = this.a;
                List<ProductItemInfo> r1 = r0.g.j(r0.b);
                if (r.f(r1) == true) goto L5;
                PayUtils.l(this.a.f, r1);
                return;
            L5:
                PayUtils.i(this.a.f, r3, r4);
            }
        }

        b(c r1, int r2, int r3, String r4, Map r5, com.yy.hiyo.wallet.base.pay.callback.a r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.e(this.g, null);
            c.g(this.g).g(this.a, this.b, this.c, c.f(this.g, this.d), new a(this));
        }
    }

    public c(com.yy.hiyo.wallet.base.revenue.internal.c r3) {
        this.a = new HashMap(2);
        this.e = false;
        this.d = r3;
    }

    static /* synthetic */ boolean a(c r0, List r1) {
        return r0.l(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a b(c r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a c(c r0, com.yy.hiyo.wallet.base.pay.callback.a r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ HashMap d(c r0) {
        return r0.a;
    }

    static /* synthetic */ Runnable e(c r0, Runnable r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ Map f(c r0, Map r1) {
        return r0.h(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.internal.c g(c r0) {
        return r0.d;
    }

    private Map<String, Object> h(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        r3 = new HashMap();
    L4:
        r3.put("native", 1);
        return r3;
    }

    private boolean l(List<? extends ProductItemInfo> r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r.f(r1) == true) goto L9;
        return true;
    L9:
        return false;
    }

    private void n(int r3) {
        this.d.d(r3).a(new a(this, r3));
    }

    public void i() {
        this.a.clear();
        this.e = false;
        this.d.d(1826).clear();
        this.d.d(1805).clear();
    }

    @androidx.annotation.Nullable
    public List<ProductItemInfo> j(int r5) {
        List<ProductItemInfo> r0 = (List) this.a.get(Integer.valueOf(r5));
        if (r.f(r0) == false) goto L10;
        com.yy.hiyo.wallet.base.revenue.internal.c r1 = this.d;
        if (r1 == null) goto L9;
        r0 = r1.d(r5).getResponse();
        if (r.f(r0) == true) goto L9;
        this.a.put(Integer.valueOf(r5), this.d.d(r5).getResponse());
    L9:
        k();
    L10:
        return r0;
    }

    public void k() {
        Object[] r0 = new Object[2];
        boolean r2 = false;
        r0[0] = Boolean.valueOf(this.e);
        if (this.d != null) goto L5;
        r2 = true;
    L5:
        r0[1] = Boolean.valueOf(r2);
        m.l("FTPayRechargeListRequest", "initCache isInitCache %b, rechargeImpl == null: %b", r0);
        if (this.e == false) goto L8;
        return;
    L8:
        this.e = true;
        n(1805);
        n(1826);
    }

    public void m() {
        Runnable r0 = this.b;
        if (r0 == null) goto L6;
        u.q(r0);
        return;
    }

    public void o(int r12, int r13, String r14, Map<String, Object> r15, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r16) {
        if (g.N(com.yy.base.g.b) == true) goto L5;
    L6:
        if (r16 == null) goto L9;
        r16.onFailed(250, "network is not available or no login");
        return;
    L9:
        m.l("FTPayRechargeListRequest", "requestRechargeList", new Object[0]);
        if (l(this.a.get(Integer.valueOf(r13))) == true) goto L19;
        boolean r0 = true;
        Object[] r1 = new Object[1];
        if (r16 == null) goto L15;
        r0 = false;
    L15:
        r1[0] = Boolean.valueOf(r0);
        m.l("FTPayRechargeListRequest", "requestRechargeList invalid callback: %b", r1);
        if (r16 == null) goto L18;
        this.c = r16;
    L18:
        k();
    L19:
        b r10 = new b(this, r12, r13, r14, r15, r16);
        this.b = r10;
        if (g.N(com.yy.base.g.b) == true) goto L22;
        m.d("FTPayRechargeListRequest", "requestRechargeList net invalid", new Object[0]);
        return;
    L22:
        if (u.O() == false) goto L24;
        u.q(r10);
        return;
    L24:
        r10.run();
        return;
    L5:
        if (com.yy.appbase.account.b.n() > 0) goto L9;
        goto L6
    }

    public void p(int r7, int r8, Map<String, Object> r9, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r10) {
        o(r7, r8, "", r9, r10);
    }
}
