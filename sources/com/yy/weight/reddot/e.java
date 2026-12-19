package com.yy.weight.reddot;

import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class e implements c, b {
    private Set<a> a;
    private List<b> b;
    private Boolean c;

    public e() {
        f();
    }

    private void d() {
        if (r.f(this.a) == true) goto L10;
        boolean r0 = g();
        Boolean r1 = this.c;
        if (r1 != null) goto L7;
    L8:
        Boolean r2 = Boolean.valueOf(r0);
        this.c = r2;
        e(r2.booleanValue());
        return;
    L7:
        if (r0 != r1.booleanValue()) goto L8;
        return;
    }

    private void e(boolean r3) {
        Iterator<b> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c(r3);
        goto L4
    }

    @Override // com.yy.weight.reddot.c
    public void a(a r2) {
        if (r2 == null) goto L4;
        this.a.add(r2);
        r2.a(this);
    L4:
        d();
    }

    @Override // com.yy.weight.reddot.c
    public void b(b r2) {
        this.b.add(r2);
        Boolean r0 = this.c;
        if (r0 == null) goto L6;
        r2.c(r0.booleanValue());
        return;
    }

    @Override // com.yy.weight.reddot.b
    public void c(boolean r1) {
        d();
    }

    public void f() {
        this.a = new HashSet();
        this.b = new ArrayList();
    }

    public boolean g() {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().isVisible() == false) goto L4;
        return true;
    L9:
        return false;
    }
}
