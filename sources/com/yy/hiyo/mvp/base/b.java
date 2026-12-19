package com.yy.hiyo.mvp.base;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b<T> implements j<T>, com.yy.hiyo.proto.callback.f<T> {
    private List<j.a> a;
    private final Object b;
    private ArrayList<T> c;
    private volatile long d;
    private Runnable f;
    private volatile long g;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.c(this.a, SystemClock.uptimeMillis());
            ArrayList r0 = new ArrayList(b.d(this.a).size());
            r0.addAll(b.d(this.a));
            b.e(this.a, r0);
            b.d(this.a).clear();
        }
    }

    public b() {
        this.b = new Object();
        this.c = new ArrayList();
        this.d = -1;
        this.f = null;
        this.g = 0;
        this.a = new CopyOnWriteArrayList();
    }

    static /* synthetic */ long c(b r0, long r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ ArrayList d(b r0) {
        return r0.c;
    }

    static /* synthetic */ void e(b r0, ArrayList r1) {
        r0.h(r1);
    }

    private void g(T r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        Iterator<j.a> r1 = this.a.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().h0(r4);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void h(ArrayList<T> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L12;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        g(r3.next());
        goto L8
    L13:
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    @Override // com.yy.hiyo.mvp.base.j
    public void a(j.a<T> r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        if (r3 != null) goto L13;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L13:
        if (this.a.contains(r3) == true) goto L8;
        this.a.add(r3);     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.yy.hiyo.mvp.base.j
    public void b(j.a<T> r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        if (r3 != null) goto L11;
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L11:
        this.a.remove(r3);     // Catch: Throwable -> L8
        goto L6
    }

    public void f() {
        Object r0 = this.b;
        monitor-enter(r0);
        List<j.a> r1 = this.a;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.clear();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    protected abstract boolean i(T r1);

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    public void u(@NonNull T r10) {
        if (i(r10) == true) goto L5;
        return;
    L5:
        long r0 = 20;
        long r2 = SystemClock.uptimeMillis();
        long r4 = r2 - this.d;
        if (r2 > 0) goto L8;
    L26:
        this.g = 0;
        r0 = 0;
    L27:
        Runnable r3 = this.f;
        if (r3 == null) goto L30;
        com.yy.base.taskexecutor.u.Y(r3);
    L32:
        if (r0 <= 0) goto L35;
        this.c.add(r10);
        com.yy.base.taskexecutor.u.X(this.f, r0);
        return;
    L35:
        if (this.c.size() <= 0) goto L37;
        this.c.add(r10);
        this.f.run();
        return;
    L37:
        this.d = SystemClock.uptimeMillis();
        g(r10);
        return;
    L30:
        this.f = new a(this);
        goto L32
    L8:
        if (this.d <= 0) goto L26;
        if (r4 < 0) goto L26;
        if (r4 >= 20) goto L26;
        if (r4 <= 0) goto L15;
        long r5 = 20 - r4;
    L22:
        if (r5 > 20) goto L25;
        r0 = r5;
    L25:
        this.g = r0;
        goto L27
    L15:
        if (r4 == 0) goto L17;
        r5 = 0;
        goto L22
    L17:
        if (this.g <= 0) goto L19;
        r5 = this.g;
        goto L22
    L19:
        r5 = 20;
        goto L22
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
