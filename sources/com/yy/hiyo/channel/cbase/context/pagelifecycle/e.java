package com.yy.hiyo.channel.cbase.context.pagelifecycle;

import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class e implements c {
    private static String c = "PageLifeDispatcher";
    private List<b> a;
    private boolean b;

    static {
    }

    public e(String r3) {
        this.a = new CopyOnWriteArrayList();
        this.b = false;
        c = "PageLifeDispatcher " + r3 + " ";
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.c
    public synchronized void G4(b r5) {
        monitor-enter(this);
        m.l(c, "addLifeListener %s", new Object[]{r5});     // Catch: Throwable -> L9
        if (this.a.contains(r5) == true) goto L7;
        if (r5 == null) goto L7;
        this.a.add(r5);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void I4() {
        monitor-enter(this);
        m.l(c, "beforeShow!", new Object[0]);     // Catch: Throwable -> L10
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().I4();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void T7() {
        monitor-enter(this);
        m.l(c, "onPreMinimize", new Object[0]);     // Catch: Throwable -> L10
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().T7();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public /* synthetic */ void a() {
        a.i(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void g6() {
        monitor-enter(this);
        m.l(c, "beforeHide!", new Object[0]);     // Catch: Throwable -> L10
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().g6();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void i3() {
        monitor-enter(this);
        m.l(c, "onDestroy!", new Object[0]);     // Catch: Throwable -> L13
        if (this.b == false) goto L6;
        onDetach();     // Catch: Throwable -> L13
    L6:
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L13
    L8:
        if (r0.hasNext() == false) goto L10;
        r0.next().i3();     // Catch: Throwable -> L13
        goto L8
    L10:
        this.a.clear();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void l() {
        monitor-enter(this);
        m.l(c, "onAttach!", new Object[0]);     // Catch: Throwable -> L12
        if (this.b == true) goto L10;
        this.b = true;     // Catch: Throwable -> L12
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L12
    L7:
        if (r0.hasNext() == false) goto L10;
        r0.next().l();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void onDetach() {
        monitor-enter(this);
        m.l(c, "onDetach!", new Object[0]);     // Catch: Throwable -> L12
        if (this.b == false) goto L10;
        this.b = false;     // Catch: Throwable -> L12
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L12
    L7:
        if (r0.hasNext() == false) goto L10;
        r0.next().onDetach();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void onHidden() {
        monitor-enter(this);
        m.l(c, "onHidden!", new Object[0]);     // Catch: Throwable -> L10
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().onHidden();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
    public synchronized void onShown() {
        monitor-enter(this);
        m.l(c, "onShown!", new Object[0]);     // Catch: Throwable -> L10
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().onShown();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.c
    public synchronized void t6(b r5) {
        monitor-enter(this);
        m.l(c, "removeLifeListener %s", new Object[]{r5});     // Catch: Throwable -> L8
        if (r5 == null) goto L6;
        this.a.remove(r5);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
