package com.yy.hiyo.module.performancemonitor.perfcollect.global;

import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class h implements DefaultWindow.a {
    private final ArrayList<b> a;
    private volatile b b;
    private a c;

    public interface a {
        void a();
    }

    public static class b {
        public volatile String a;
        public volatile long b;

        public b() {
        }
    }

    public h(a r2) {
        this.a = new ArrayList();
        this.c = r2;
    }

    public String a() {
        if (this.b != null) goto L5;
        return "";
    L5:
        return this.b.a;
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void b(AbstractWindow r1) {
        q.c(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void c(AbstractWindow r1) {
        q.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
        q.g(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void e(DefaultWindow r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.b != null) goto L7;
    L8:
        this.b = new b();
    L9:
        b r0 = this.b;
        r0.b = System.currentTimeMillis();
        b r1 = this.b;
        r1.a = r4.getName();
        ArrayList<b> r5 = this.a;
        monitor-enter(r5);
        this.a.remove(this.b);     // Catch: Throwable -> L17
        this.a.add(this.b);     // Catch: Throwable -> L17
        monitor-exit(r5);     // Catch: Throwable -> L17
        a r6 = this.c;
        if (r6 == null) goto L22;
        r6.a();
        return;
    L22:
        return;
    L17:
        th = move-exception;
        throw th;
    L7:
        if (p1.k(this.b.a, r4.getName()) == true) goto L9;
        goto L8
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void f(DefaultWindow r1) {
        q.f(this, r1);
    }

    public ArrayList<b> g() {
        return new ArrayList(this.a);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void h(AbstractWindow r1) {
        q.e(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void i(AbstractWindow r1) {
        q.h(this, r1);
    }

    public long j() {
        if (this.b != null) goto L5;
        return -1;
    L5:
        return this.b.b;
    }

    public void k() {
        if (this.a.size() > 0) goto L6;
        m.d("App Window switch process:", "", new Object[0]);
        return;
    L6:
        StringBuffer r0 = new StringBuffer("");
        ArrayList<b> r2 = this.a;
        monitor-enter(r2);
        Iterator<b> r3 = this.a.iterator();     // Catch: Throwable -> L15
    L10:
        if (r3.hasNext() == false) goto L12;
        b r4 = r3.next();     // Catch: Throwable -> L15
        r0.append("\n");     // Catch: Throwable -> L15
        r0.append(r4.a);     // Catch: Throwable -> L15
        r0.append("   ");     // Catch: Throwable -> L15
        r0.append(com.yy.base.utils.xml.a.b("yyyy-MM-dd kk:mm:ss.SSS").format(Long.valueOf(r4.b)));     // Catch: Throwable -> L15
        goto L10
    L12:
        monitor-exit(r2);     // Catch: Throwable -> L15
        m.d("App Window switch process:", r0.toString(), new Object[0]);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void l(DefaultWindow r1) {
        q.k(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void n(DefaultWindow r1) {
        q.d(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void p(DefaultWindow r1) {
        q.b(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void q(AbstractWindow r1) {
        q.j(this, r1);
    }
}
