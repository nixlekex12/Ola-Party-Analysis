package com.yy.hiyo.channel.component.profile.profilecard.base;

import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n0 implements j1 {
    private List<j1> a;

    public n0() {
        this.a = new LinkedList();
    }

    public void a(j1 r2) {
        this.a.add(r2);
    }

    protected abstract void b(List<j1> r1);

    protected abstract void c(List<j1> r1);

    public void d() {
        b(this.a);
    }

    public void e() {
        c(this.a);
        this.a.clear();
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r3) {
        Iterator<j1> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onSeatUpdate(r3);
        goto L4
    }
}
