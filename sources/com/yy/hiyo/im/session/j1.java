package com.yy.hiyo.im.session;

import android.view.View;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.presenter.n1;
import com.yy.hiyo.im.session.presenter.o1;
import com.yy.hiyo.im.session.presenter.s1;
import com.yy.hiyo.im.session.presenter.t1;
import com.yy.hiyo.im.session.presenter.w1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class j1 {
    private h.a a;
    private List<h> b;
    private b c;

    static /* synthetic */ class a {
    }

    private static final class b extends com.yy.hiyo.im.session.presenter.f {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.yy.hiyo.im.session.h
        public com.yy.hiyo.im.session.bean.e c() {
            return null;
        }

        @Override // com.yy.hiyo.im.session.h
        public long f(ChatSession r3) {
            return 0;
        }

        @Override // com.yy.hiyo.im.session.h
        public com.yy.hiyo.im.session.bean.f i() {
            return null;
        }

        @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
        public void j(ChatSession r1, View r2, int r3, int r4) {
        }

        @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
        public void notify(com.yy.framework.core.y r1) {
        }
    }

    public j1(h.a r3) {
        this.b = new ArrayList(7);
        this.c = new b(null);
        this.a = r3;
    }

    public h a(Class r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Iterator<h> r0 = this.b.iterator();
    L7:
        if (r0.hasNext() == false) goto L14;
        h r1 = r0.next();
        com.yy.hiyo.im.session.bean.e r2 = r1.c();
        if (r2 == null) goto L7;
        if (r2.b() != r4) goto L7;
        return r1;
    L14:
        return this.c;
    }

    public List<h> b() {
        return this.b;
    }

    public void c(com.yy.framework.core.m r3) {
        s1 r0 = new s1();
        this.b.add(r0);
        r0.C(r3, this.a);
        t1 r1 = new t1();
        this.b.add(r1);
        r1.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.a r2 = new com.yy.hiyo.im.session.presenter.a();
        this.b.add(r2);
        r2.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.z r4 = new com.yy.hiyo.im.session.presenter.z();
        this.b.add(r4);
        r4.C(r3, this.a);
        n1 r5 = new n1();
        this.b.add(r5);
        r5.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.w r6 = new com.yy.hiyo.im.session.presenter.w();
        this.b.add(r6);
        r6.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.o0 r7 = new com.yy.hiyo.im.session.presenter.o0();
        this.b.add(r7);
        r7.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.f0 r8 = new com.yy.hiyo.im.session.presenter.f0();
        this.b.add(r8);
        r8.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.l r9 = new com.yy.hiyo.im.session.presenter.l();
        this.b.add(r9);
        r9.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.m r10 = new com.yy.hiyo.im.session.presenter.m();
        this.b.add(r10);
        r10.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.u0 r11 = new com.yy.hiyo.im.session.presenter.u0();
        this.b.add(r11);
        r11.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.h1 r12 = new com.yy.hiyo.im.session.presenter.h1();
        this.b.add(r12);
        r12.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.r0 r13 = new com.yy.hiyo.im.session.presenter.r0();
        this.b.add(r13);
        r13.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.c0 r14 = new com.yy.hiyo.im.session.presenter.c0();
        this.b.add(r14);
        r14.C(r3, this.a);
        o1 r15 = new o1();
        this.b.add(r15);
        r15.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.t0 r16 = new com.yy.hiyo.im.session.presenter.t0();
        this.b.add(r16);
        r16.C(r3, this.a);
        w1 r17 = new w1();
        this.b.add(r17);
        r17.C(r3, this.a);
        com.yy.hiyo.im.session.presenter.e0 r18 = new com.yy.hiyo.im.session.presenter.e0();
        this.b.add(r18);
        r18.C(r3, this.a);
    }

    public void d(List<ChatSession> r3, List<ChatSession> r4) {
        Iterator<h> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        h r1 = r0.next();
        if (r1 == null) goto L4;
        r1.l(r3, r4);
        goto L4
    }
}
