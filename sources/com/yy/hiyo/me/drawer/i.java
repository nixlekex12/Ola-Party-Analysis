package com.yy.hiyo.me.drawer;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes8.dex */
public class i {
    private volatile long a;
    private final Object b;

    class a implements com.yy.appbase.callback.b<com.yy.hiyo.coins.base.b> {
        final /* synthetic */ l a;
        final /* synthetic */ i b;

        a(i r1, l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.coins.base.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.coins.base.b r6, Object... r7) {
            long r0 = d1.m("key_coinsmall_new_tag_show_version");
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.b == false) goto L20;
            Object r8 = i.a(this.b);
            monitor-enter(r8);
            i.c(this.b, r6.a);     // Catch: Throwable -> L14
            if (i.b(this.b) <= r0) goto L11;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "coin_shop_red_show"));     // Catch: Throwable -> L14
            this.a.setCoinsMallRedPoint(0);     // Catch: Throwable -> L14
        L12:
            monitor-exit(r8);     // Catch: Throwable -> L14
            return;
        L11:
            this.a.setCoinsMallRedPoint(8);     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            throw th;
        }
    }

    public i() {
        this.a = -1;
        this.b = new Object();
    }

    static /* synthetic */ Object a(i r0) {
        return r0.b;
    }

    static /* synthetic */ long b(i r2) {
        return r2.a;
    }

    static /* synthetic */ long c(i r0, long r1) {
        r0.a = r1;
        return r1;
    }

    public void d(l r4) {
        com.yy.appbase.account.a.a().putBoolean("key_data_center_red_point_show", false);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.P1(false);
    }

    void e(l r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).Q4(new a(this, r3));
    }

    public void f(l r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(d1.p("key_customer_service_url" + com.yy.appbase.account.b.n(), "")) == false) goto L7;
        int r0 = 8;
    L8:
        r4.setCustomerSerViceRedPoint(r0);
        return;
    L7:
        r0 = 0;
        goto L8
    }

    public void g(l r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.P1(com.yy.appbase.account.a.a().getBoolean("key_data_center_red_point_show", false));
    }

    public void h(l r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(d1.p("key_family_red_point_time" + com.yy.appbase.account.b.n(), "")) == false) goto L7;
        int r0 = 0;
    L8:
        r4.setFamilyRedPoint(r0);
        return;
    L7:
        r0 = 8;
        goto L8
    }

    public void i(l r5) {
        Object r0 = this.b;
        monitor-enter(r0);
        d1.x("key_coinsmall_new_tag_show_version", this.a);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r5.setCoinsMallRedPoint(8);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
