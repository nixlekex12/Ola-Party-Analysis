package com.yy.hiyo.channel.plugins.pickme.business.manager;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.ihago.room.srv.makefriend.CPData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class e extends com.yy.hiyo.channel.plugins.pickme.business.manager.a implements com.yy.hiyo.channel.plugins.pickme.business.manager.b, com.yy.hiyo.channel.plugins.pickme.business.base.a {
    protected long f;
    protected final t<Integer> g;
    protected final t<Boolean> h;
    protected final t<Boolean> i;
    protected final t<Boolean> j;
    protected final List<com.yy.hiyo.channel.plugins.pickme.business.base.a> k;
    private com.yy.hiyo.channel.plugins.pickme.model.base.a l;

    class a implements com.yy.hiyo.channel.plugins.pickme.model.base.c {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void a(long r2, String r4) {
            m.d("FTPickMe#LifecycleManager", "startNewRound failed, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
            this.a.j.q(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void onSuccess() {
            m.l("FTPickMe#LifecycleManager", "startNewRound success", new Object[0]);
            this.a.j.q(Boolean.FALSE);
        }
    }

    class b implements com.yy.hiyo.channel.plugins.pickme.model.base.c {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void a(long r2, String r4) {
            m.d("FTPickMe#LifecycleManager", "startChoose failed,code: %s , msg: %s", new Object[]{Long.valueOf(r2), r4});
            this.a.h.q(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void onSuccess() {
            m.l("FTPickMe#LifecycleManager", "startChoose success.", new Object[0]);
            this.a.h.q(Boolean.FALSE);
        }
    }

    class c implements com.yy.hiyo.channel.plugins.pickme.model.base.c {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void a(long r2, String r4) {
            m.d("FTPickMe#LifecycleManager", "startPublish failed, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
            this.a.i.q(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void onSuccess() {
            m.l("FTPickMe#LifecycleManager", "startPublish success", new Object[0]);
            this.a.i.q(Boolean.FALSE);
        }
    }

    class d implements com.yy.hiyo.channel.plugins.pickme.model.base.c {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void a(long r2, String r4) {
            m.d("FTPickMe#LifecycleManager", "startCpAnimState failed, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.c
        public void onSuccess() {
            m.l("FTPickMe#LifecycleManager", "startCpAnimState success", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.business.manager.e$e, reason: collision with other inner class name */
    class C1619e extends com.yy.hiyo.channel.plugins.pickme.model.base.e {
        final /* synthetic */ e a;

        C1619e(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void a() {
            e.I(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void b() {
            e.I(this.a, 6);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void c(List<CPData> r2) {
            e.I(this.a, 5);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void e() {
            e.I(this.a, 3);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void g() {
            if (this.a.g.f() != null) goto L5;
        L7:
            e.I(this.a, 1);
            return;
        L5:
            if (this.a.g.f().intValue() != 6) goto L7;
            this.a.G(com.yy.hiyo.channel.plugins.pickme.common.a.j);
            goto L7
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.model.base.e, com.yy.hiyo.channel.plugins.pickme.model.base.a
        public void i() {
            if (this.a.a.d() == false) goto L5;
        L9:
            e.I(this.a, 2);
            return;
        L5:
            if (this.a.g.f() == null) goto L9;
            if (this.a.g.f().intValue() != 6) goto L9;
            this.a.G(com.yy.hiyo.channel.plugins.pickme.common.a.j);
            goto L9
        }
    }

    public e(@NotNull com.yy.hiyo.channel.plugins.pickme.base.d r1, @NotNull com.yy.hiyo.channel.plugins.pickme.model.base.b r2) {
        super(r1, r2);
        this.g = new t();
        this.h = new t();
        this.i = new t();
        this.j = new t();
        this.k = new LinkedList();
        this.l = new C1619e(this);
    }

    static /* synthetic */ void I(e r0, int r1) {
        r0.K(r1);
    }

    private boolean J(int r2) {
        if (this.g.f() != null) goto L5;
        return true;
    L5:
        if (r2 != this.g.f().intValue()) goto L10;
        return false;
    L10:
        return true;
    }

    private void K(int r3) {
        if (J(r3) == true) goto L5;
        return;
    L5:
        this.f = System.currentTimeMillis();
        this.g.q(Integer.valueOf(r3));
        switch(r3) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L22;
        };
    L8:
        onFinish();
        return;
    L9:
        y();
        return;
    L10:
        q();
        return;
    L11:
        l();
        return;
    L12:
        g();
        return;
    L13:
        d();
        return;
    L14:
        onDestroy();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.a, com.yy.hiyo.channel.plugins.pickme.base.c
    public void a() {
        super.a();
        this.b.d(this.l);
        this.k.clear();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.b
    public void close() {
        m.l("FTPickMe#LifecycleManager", "close", new Object[0]);
        K(0);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void d() {
        m.l("FTPickMe#LifecycleManager", "onIntroduce", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d();
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.b
    public void f() {
        this.b.h(new d(this));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void g() {
        m.l("FTPickMe#LifecycleManager", "onChoose", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().g();
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.b
    public LiveData<Integer> getStatus() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.b
    public void i() {
        m.l("FTPickMe#LifecycleManager", "startChoose", new Object[0]);
        if (this.h.f() != null) goto L5;
    L8:
        this.h.q(Boolean.TRUE);
        this.b.a(new b(this));
        return;
    L5:
        if (this.h.f().booleanValue() == false) goto L8;
        m.d("FTPickMe#LifecycleManager", "startChoose,but start choose requesting.", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.b
    public void k() {
        m.l("FTPickMe#LifecycleManager", "startNewRound", new Object[0]);
        if (this.j.f() != null) goto L5;
    L8:
        this.j.q(Boolean.TRUE);
        this.b.i(new a(this));
        return;
    L5:
        if (this.j.f().booleanValue() == false) goto L8;
        m.d("FTPickMe#LifecycleManager", "startNewRound, but new round requesting", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void l() {
        m.l("FTPickMe#LifecycleManager", "onPublish", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().l();
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.b
    public long m() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void onDestroy() {
        m.l("FTPickMe#LifecycleManager", "onDestroy", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onDestroy();
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void onFinish() {
        m.l("FTPickMe#LifecycleManager", "onFinish", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onFinish();
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.b
    public void p() {
        m.l("FTPickMe#LifecycleManager", "startPublish", new Object[0]);
        if (this.i.f() != null) goto L5;
    L8:
        this.i.q(Boolean.TRUE);
        this.b.b(new c(this));
        return;
    L5:
        if (this.i.f().booleanValue() == false) goto L8;
        m.d("FTPickMe#LifecycleManager", "startPublish, but start publish requesting", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void q() {
        m.l("FTPickMe#LifecycleManager", "onCPSendGift", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().q();
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.b
    public void r(int r4) {
        m.l("FTPickMe#LifecycleManager", "initStatus, status=%d", new Object[]{Integer.valueOf(r4)});
        K(r4);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.a, com.yy.hiyo.channel.plugins.pickme.base.c
    public void v() {
        super.v();
        t<Boolean> r0 = this.h;
        Boolean r1 = Boolean.FALSE;
        r0.q(r1);
        this.j.q(r1);
        this.i.q(r1);
        this.b.j(this.l);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.a
    public void y() {
        m.l("FTPickMe#LifecycleManager", "onCPShowAnim", new Object[0]);
        Iterator<com.yy.hiyo.channel.plugins.pickme.business.base.a> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().y();
        goto L4
    }
}
