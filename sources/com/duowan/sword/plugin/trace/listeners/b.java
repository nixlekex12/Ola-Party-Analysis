package com.duowan.sword.plugin.trace.listeners;

import androidx.annotation.CallSuper;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final LinkedList<C0309b> e = null;
    private Executor a;
    public long b;
    private int c;
    private final List<C0309b> d;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ b b;

        a(b r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.g(this.a);
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((C0309b) r0.next()).b();
            goto L4
        }
    }

    /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.listeners.b$b, reason: collision with other inner class name */
    public static final class C0309b {
        public String a;
        public long b;
        public long c;
        public int d;
        public boolean e;
        public long f;
        public long g;
        public long h;
        public long i;

        public C0309b() {
        }

        public static C0309b a() {
            LinkedList r0 = b.a();
            monitor-enter(r0);
            C0309b r1 = (C0309b) b.a().poll();     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            if (r1 == null) goto L8;
            return r1;
        L8:
            return new C0309b();
        L10:
            th = move-exception;
            throw th;
        }

        public void b() {
            if (b.a().size() > 1000) goto L12;
            this.a = "";
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = false;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            LinkedList r0 = b.a();
            monitor-enter(r0);
            b.a().add(this);     // Catch: Throwable -> L9
            monitor-exit(r0);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }
    }

    static {
        e = new LinkedList();
    }

    public b() {
        this.d = new LinkedList();
        this.c = i();
    }

    static /* bridge */ /* synthetic */ LinkedList a() {
        return e;
    }

    @CallSuper
    public void b(String r5, long r6, long r8, int r10, boolean r11, long r12, long r14, long r16, long r18) {
        C0309b r1 = C0309b.a();
        r1.a = r5;
        r1.b = r6;
        r1.c = r8;
        r1.d = r10;
        r1.e = r11;
        r1.f = r12;
        r1.g = r14;
        r1.h = r16;
        r1.i = r18;
        this.d.add(r1);
        if (this.d.size() >= this.c) goto L5;
        return;
    L5:
        if (h() == null) goto L9;
        LinkedList r2 = new LinkedList(this.d);
        this.d.clear();
        h().execute(new a(this, r2));
        return;
    }

    @Deprecated
    public void c(String r1, long r2, long r4, int r6, boolean r7) {
    }

    @CallSuper
    public void d(String r1, long r2, long r4, int r6, boolean r7, long r8, long r10, long r12, long r14) {
        long r13 = (r4 - r8) / 1000000;
        c(r1, r13, r13, r6, r7);
    }

    @Deprecated
    public void e(String r1, long r2, long r4, int r6, boolean r7) {
    }

    @CallSuper
    public void f(String r1, long r2, long r4, int r6, boolean r7, long r8, long r10, long r12, long r14) {
        long r13 = (r4 - r8) / 1000000;
        e(r1, r13, r13, r6, r7);
    }

    public void g(List<C0309b> r1) {
    }

    public Executor h() {
        return this.a;
    }

    public int i() {
        return 0;
    }
}
