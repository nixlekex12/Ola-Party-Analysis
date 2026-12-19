package com.yy.hiyo.wallet.pay;

import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class q implements com.yy.hiyo.proto.thirdnotify.b<com.yy.hiyo.wallet.base.pay.bean.c> {
    private final Set<com.yy.hiyo.wallet.base.revenue.pay.c> a;

    public q() {
        this.a = new HashSet();
        com.yy.hiyo.proto.r.o().D(com.yy.hiyo.wallet.base.pay.bean.c.class, this);
    }

    public static /* synthetic */ void a(q r0, com.yy.hiyo.wallet.base.pay.bean.c r1) {
        r0.c(r1);
    }

    private /* synthetic */ void c(com.yy.hiyo.wallet.base.pay.bean.c r1) {
        d(r1);
        h(r1);
    }

    private void d(com.yy.hiyo.wallet.base.pay.bean.c r4) {
        if (r4 != null) goto L11;
        return;
    L11:
        String r5 = com.yy.base.utils.json.a.o(r4);     // Catch: Exception -> L8
        if (ServiceManagerProxy.d() == null) goto L13;
        ((h0) ServiceManagerProxy.d().U(h0.class)).Ih("", com.yy.appbase.web.h.j, r5);     // Catch: Exception -> L8
        return;
    L13:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("FTPayRechargeSuccessBro", "notifyJsRechargeBro ", e, new Object[0]);
    }

    private void e(final com.yy.hiyo.wallet.base.pay.bean.c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.base.taskexecutor.u.q(new p(this, r3));
        Iterator<com.yy.hiyo.wallet.base.revenue.pay.c> r0 = this.a.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().mM(r3);
        goto L6
    }

    private void h(com.yy.hiyo.wallet.base.pay.bean.c r7) {
        com.yy.appbase.thirdreport.h.a.h(ThirdTrackEvent.z, r7.f(), r7.e(), "USD");
    }

    @Override // com.yy.hiyo.proto.thirdnotify.b
    public com.yy.hiyo.proto.thirdnotify.c.a BN() {
        return com.yy.hiyo.proto.thirdnotify.c.d;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.thirdnotify.a.c(this);
    }

    public void b(com.yy.hiyo.wallet.base.revenue.pay.c r2) {
        if (r2 == null) goto L5;
        this.a.add(r2);
        return;
    }

    public void f(@NonNull com.yy.hiyo.wallet.base.pay.bean.c r4) {
        com.yy.base.logger.m.l("FTPayRechargeSuccessBro", "RechargeSuccessBro notify: %s", new Object[]{r4});
        e(r4);
    }

    public void g(com.yy.hiyo.wallet.base.revenue.pay.c r2) {
        if (r2 == null) goto L5;
        this.a.remove(r2);
        return;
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
        f((com.yy.hiyo.wallet.base.pay.bean.c) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
