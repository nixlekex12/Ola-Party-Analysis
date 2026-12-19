package com.yy.hiyo.app.wrapper;

import android.os.Message;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class f extends com.yy.framework.core.k {
    private static ArrayList<com.yy.hiyo.app.wrapper.c> b;
    private k a;

    class a implements Runnable {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = f.tO().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.app.wrapper.c) r0.next()).m();
            goto L4
        }
    }

    class b implements Runnable {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = f.tO().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.app.wrapper.c) r0.next()).o();
            goto L4
        }
    }

    class c implements Runnable {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = f.tO().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.app.wrapper.c) r0.next()).l();
            goto L4
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = f.tO().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.app.wrapper.c) r0.next()).n();
            goto L4
        }
    }

    public f(com.yy.framework.core.m r3) {
        super(r3);
        z.i().p(com.yy.framework.core.e.h, this);
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(com.yy.framework.core.e.j, this);
        z.i().p(com.yy.framework.core.e.k, this);
        z.i().p(com.yy.framework.core.e.l, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(a0.z, this);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(a0.A, this);
        z.i().p(com.yy.framework.core.e.o, this);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.framework.core.e.b, this);
        z.i().p(com.yy.appbase.notify.a.v, this);
        z.i().p(com.yy.appbase.notify.a.w, this);
        uO();
        wO();
        b.add(new k());
        registerMessage(com.yy.framework.core.d.MSG_GET_USER_EXTRA_INFO);
        Iterator<com.yy.hiyo.app.wrapper.c> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().e(r3);
        goto L4
    }

    static /* synthetic */ ArrayList tO() {
        return b;
    }

    private static void uO() {
        if (b != null) goto L8;
        ArrayList<com.yy.hiyo.app.wrapper.c> r0 = new ArrayList();
        b = r0;
        r0.add(new g());
        b.add(new q());
        if (com.yy.base.utils.g.e() == false) goto L9;
        b.add(new l());
        return;
    L9:
        return;
    }

    public static void vO() {
        uO();
        Iterator<com.yy.hiyo.app.wrapper.c> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d();
        goto L4
    }

    private void wO() {
        b.add(new h());
        b.add(new t());
        b.add(new m());
        b.add(new i());
        b.add(new j());
        b.add(new n());
        if (com.yy.base.env.l.D() == true) goto L6;
        b.add(new k());
        b.add(new p());
        b.add(new s());
        b.add(new e());
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (com.yy.framework.core.d.MSG_GET_USER_EXTRA_INFO != r3.what) goto L8;
        k r0 = this.a;
        if (r0 == null) goto L9;
        r0.B(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = r5.a;
        if (r0 != com.yy.framework.core.e.h) goto L11;
        Iterator<com.yy.hiyo.app.wrapper.c> r6 = b.iterator();
    L8:
        if (r6.hasNext() == false) goto L96;
        r6.next().k();
        goto L8
    L96:
        return;
    L11:
        if (r0 != com.yy.framework.core.e.i) goto L15;
        Runnable r7 = new a(this);
    L13:
        u.W(r7);
        return;
    L15:
        if (r0 != com.yy.framework.core.e.j) goto L18;
        r7 = new b(this);
        goto L13
    L18:
        if (r0 != com.yy.framework.core.e.k) goto L21;
        r7 = new c(this);
        goto L13
    L21:
        if (r0 != com.yy.framework.core.e.l) goto L24;
        r7 = new d(this);
        goto L13
    L24:
        if (r0 != com.yy.framework.core.e.e) goto L30;
        Iterator<com.yy.hiyo.app.wrapper.c> r8 = b.iterator();
    L27:
        if (r8.hasNext() == false) goto L97;
        r8.next().f(com.yy.base.g.t);
        goto L27
    L97:
        return;
    L30:
        if (r0 != a0.A) goto L36;
        Iterator<com.yy.hiyo.app.wrapper.c> r9 = b.iterator();
    L33:
        if (r9.hasNext() == false) goto L98;
        r9.next().q();
        goto L33
    L98:
        return;
    L36:
        if (r0 != com.yy.framework.core.e.o) goto L42;
        int r10 = ((Integer) r5.b).intValue();
        Iterator<com.yy.hiyo.app.wrapper.c> r1 = b.iterator();
    L39:
        if (r1.hasNext() == false) goto L99;
        r1.next().p(r10);
        goto L39
    L99:
        return;
    L42:
        if (r0 != com.yy.framework.core.e.q) goto L48;
        Iterator<com.yy.hiyo.app.wrapper.c> r11 = b.iterator();
    L45:
        if (r11.hasNext() == false) goto L100;
        r11.next().h();
        goto L45
    L100:
        return;
    L48:
        if (r0 != com.yy.framework.core.e.r) goto L54;
        Iterator<com.yy.hiyo.app.wrapper.c> r2 = b.iterator();
    L51:
        if (r2.hasNext() == false) goto L101;
        r2.next().i(((Long) r5.b).longValue());
        goto L51
    L101:
        return;
    L54:
        if (r0 != a0.z) goto L60;
        Iterator<com.yy.hiyo.app.wrapper.c> r12 = b.iterator();
    L57:
        if (r12.hasNext() == false) goto L102;
        r12.next().g();
        goto L57
    L102:
        return;
    L60:
        if (r0 != com.yy.framework.core.e.p) goto L66;
        boolean r13 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        Iterator<com.yy.hiyo.app.wrapper.c> r3 = b.iterator();
    L63:
        if (r3.hasNext() == false) goto L103;
        r3.next().j(r13);
        goto L63
    L103:
        return;
    L66:
        if (r0 != com.yy.framework.core.e.b) goto L72;
        Iterator<com.yy.hiyo.app.wrapper.c> r14 = b.iterator();
    L69:
        if (r14.hasNext() == false) goto L104;
        r14.next().c();
        goto L69
    L104:
        return;
    L72:
        if (r0 != com.yy.appbase.notify.a.v) goto L78;
        Iterator<com.yy.hiyo.app.wrapper.c> r15 = b.iterator();
    L75:
        if (r15.hasNext() == false) goto L105;
        r15.next().r(true);
        goto L75
    L105:
        return;
    L78:
        if (r0 != com.yy.appbase.notify.a.w) goto L95;
        Iterator<com.yy.hiyo.app.wrapper.c> r16 = b.iterator();
    L81:
        if (r16.hasNext() == false) goto L106;
        r16.next().r(false);
        goto L81
    L106:
        return;
    }
}
