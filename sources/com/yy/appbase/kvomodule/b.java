package com.yy.appbase.kvomodule;

import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b<Data extends BaseModuleData> implements d {
    public List<Runnable> a;
    protected boolean b;
    protected boolean c;
    protected Data d;
    protected c0 f;
    protected m g;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("BaseModule", "unbindDataWhenDestroy invoke:" + getClass().getSimpleName(), new Object[0]);
        }
    }

    private b() {
        this.a = new ArrayList();
        this.b = false;
        this.c = false;
    }

    public b(Data r2) {
        this.a = new ArrayList();
        this.b = false;
        this.c = false;
        this.d = r2;
    }

    protected void A0() {
        u.q(new a(this));
    }

    @Override // com.yy.appbase.kvomodule.d
    public /* bridge */ /* synthetic */ Object getData() {
        return x0();
    }

    @Override // com.yy.appbase.kvomodule.d
    public synchronized void onDestroy() {
        monitor-enter(this);
        A0();     // Catch: Throwable -> L9
        Data r0 = this.d;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.resetData();     // Catch: Throwable -> L9
    L6:
        this.a.clear();     // Catch: Throwable -> L9
        this.f = null;     // Catch: Throwable -> L9
        this.g = null;     // Catch: Throwable -> L9
        this.b = false;     // Catch: Throwable -> L9
        this.c = true;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.kvomodule.d
    public void s(c0 r2, m r3) {
        this.f = r2;
        this.g = r3;
        this.b = true;
        List<Runnable> r4 = this.a;
        monitor-enter(r4);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.b == true) goto L7;
    L15:
        monitor-exit(r4);     // Catch: Throwable -> L17
        return;
    L7:
        if (this.a.isEmpty() == true) goto L15;
        Iterator<Runnable> r5 = this.a.iterator();     // Catch: Throwable -> L17
    L10:
        if (r5.hasNext() == false) goto L15;
        Runnable r0 = r5.next();     // Catch: Throwable -> L17
        if (r0 == null) goto L14;
        r0.run();     // Catch: Throwable -> L17
    L14:
        r5.remove();     // Catch: Throwable -> L17
        goto L10
    }

    protected synchronized boolean w0(Runnable r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b == true) goto L10;
        if (r2 == null) goto L10;
        this.a.add(r2);     // Catch: Throwable -> L11
        boolean r3 = true;
    L8:
        monitor-exit(this);
        return r3;
    L10:
        r3 = false;
        goto L8
    }

    public com.yy.base.event.kvo.e x0() {
        return this.d;
    }

    public m y0() {
        return this.g;
    }

    public c0 z0() {
        return this.f;
    }
}
