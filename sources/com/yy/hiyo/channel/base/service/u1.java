package com.yy.hiyo.channel.base.service;

import com.yy.appbase.service.ServiceManagerProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class u1 {
    private CopyOnWriteArrayList<com.yy.hiyo.channel.base.bean.o0> a;
    private com.yy.hiyo.channel.base.callback.a b;
    private com.yy.hiyo.channel.base.l.c c;

    class a implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ u1 a;

        a(u1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void Ej() {
            com.yy.hiyo.channel.base.m.b(this);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void WH(String r4, com.yy.hiyo.channel.base.bean.s0 r5) {
            if (com.yy.base.utils.p1.E(r4) == true) goto L22;
            if (r5 == null) goto L23;
            Iterator r0 = u1.a(this.a).iterator();
        L8:
            if (r0.hasNext() == false) goto L24;
            com.yy.hiyo.channel.base.bean.o0 r1 = (com.yy.hiyo.channel.base.bean.o0) r0.next();
            if (r1 == null) goto L8;
            if (com.yy.base.utils.p1.k(r1.cid, r4) == false) goto L8;
            r1.b = r5.a;
            u1.b(this.a).q(u1.a(this.a).indexOf(r1));
            return;
        L24:
            return;
        L23:
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void j8(String r1, int r2) {
            com.yy.hiyo.channel.base.m.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void x6() {
            com.yy.hiyo.channel.base.m.c(this);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void zC(HashMap<String, com.yy.hiyo.channel.base.bean.s0> r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            Iterator r0 = u1.a(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L12;
            com.yy.hiyo.channel.base.bean.o0 r1 = (com.yy.hiyo.channel.base.bean.o0) r0.next();
            if (r5.containsKey(r1.cid) == false) goto L6;
            com.yy.hiyo.channel.base.bean.s0 r2 = r5.get(r1.cid);
            if (r2 == null) goto L6;
            r1.b = r2.a;
            u1.b(this.a).q(u1.a(this.a).indexOf(r1));
            goto L6
        }
    }

    public u1() {
        this.a = new CopyOnWriteArrayList();
    }

    static /* synthetic */ CopyOnWriteArrayList a(u1 r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.callback.a b(u1 r0) {
        return r0.b;
    }

    private com.yy.hiyo.channel.base.l.c c() {
        com.yy.hiyo.channel.base.l.c r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        a r1 = new a(this);
        this.c = r1;
        return r1;
    }

    public void d(List<com.yy.hiyo.channel.base.bean.o0> r1, com.yy.hiyo.channel.base.callback.a r2) {
        this.b = r2;
        this.a.clear();
        if (r1 == null) goto L8;
        if (r1.isEmpty() == true) goto L8;
        this.a.addAll(r1);
    L8:
        if (this.c != null) goto L11;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).dH(c());
        return;
    }
}
