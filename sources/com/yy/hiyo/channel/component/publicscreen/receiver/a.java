package com.yy.hiyo.channel.component.publicscreen.receiver;

import biz.IMMsgItem;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.callback.j;
import com.yy.hiyo.channel.base.service.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class a extends k implements com.yy.hiyo.channel.publicscreen.b {
    private List<j> a;
    private List<x0> b;
    private boolean c;
    private j d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.publicscreen.receiver.a$a, reason: collision with other inner class name */
    class C1339a implements j {
        final /* synthetic */ a a;

        C1339a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public BaseImMsg b(String r2, IMMsgItem r3, ChannelPushContent r4) {
            com.yy.hiyo.channel.cbase.publicscreen.c r0 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.i8().b(r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public boolean c(IMMsgItem r2) {
            com.yy.hiyo.channel.cbase.publicscreen.c r0 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.i8().c(r2) == false) goto L7;
            return true;
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public void d(String r3, BaseImMsg r4) {
            Iterator r0 = a.tO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((j) r0.next()).d(r3, r4);
            goto L4
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public void e(String r3, List<BaseImMsg> r4) {
            Iterator r0 = a.tO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((j) r0.next()).e(r3, r4);
            goto L4
        }
    }

    public a(m r2) {
        super(r2);
        this.a = new CopyOnWriteArrayList();
        this.b = new ArrayList();
        this.d = new C1339a(this);
        z.i().p(com.yy.framework.core.e.h, this);
        if (g.o == false) goto L6;
        vO();
        return;
    }

    static /* synthetic */ List tO(a r0) {
        return r0.a;
    }

    private void uO(x0 r2) {
        this.b.add(r2);
    }

    private void vO() {
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        e r0 = new e(getEnvironment());
        uO(r0);
        r0.g6(this.d);
        Object r1 = ((com.yy.appbase.service.j) getServiceManager().U(com.yy.appbase.service.j.class)).Q5();
        if ((r1 instanceof x0) == false) goto L8;
        x0 r2 = (x0) r1;
        uO(r2);
        r2.g6(this.d);
    L8:
        d r3 = new d(getEnvironment());
        uO(r3);
        r3.g6(this.d);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.framework.core.e.h) goto L6;
        vO();
        return;
    }

    @Override // com.yy.hiyo.channel.publicscreen.b
    public void ps(j r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.a.contains(r2) == true) goto L8;
        this.a.add(r2);
        return;
    }
}
