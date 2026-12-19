package com.yy.base.taskexecutor.hook;

import android.annotation.SuppressLint;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.threadpool.k;
import com.yy.base.taskexecutor.u;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ThreadUsage"})
public class f extends Thread {
    private static int d;
    private Runnable a;
    private String b;
    private j c;

    static {
    }

    public f(Runnable r1, String r2, String r3) {
        super(r1, e(r2));
        this.a = r1;
        this.b = r3;
        d++;
    }

    public f(Runnable r1, String r2, String r3, String r4) {
        super(r1, f(r2, r3));
        this.a = r1;
        this.b = r4;
        d++;
    }

    public f(ThreadGroup r7, Runnable r8, String r9, long r10, String r12, String r13) {
        super(r7, r8, f(r9, r12), r10);
        this.a = r8;
        this.b = r13;
        d++;
    }

    public f(ThreadGroup r1, Runnable r2, String r3, String r4, String r5) {
        super(r1, r2, f(r3, r4));
        this.a = r2;
        this.b = r5;
        d++;
    }

    public static /* synthetic */ Unit a(f r0) {
        return r0.c();
    }

    public static /* synthetic */ Unit b(f r0) {
        return r0.d();
    }

    private /* synthetic */ Unit c() {
        super.start();
        return Unit.a;
    }

    private /* synthetic */ Unit d() {
        g();
        return Unit.a;
    }

    public static String e(String r2) {
        if (r2 != null) goto L5;
        return "";
    L5:
        if (r2.startsWith("\u200b") == false) goto L8;
        return r2;
    L8:
        return "\u200b" + r2;
    }

    public static String f(String r1, String r2) {
        if (r1 != null) goto L5;
        return r2;
    L5:
        if (r1.startsWith("\u200b") == false) goto L8;
        return r1;
    L8:
        return r2 + "#" + r1;
    }

    private void g() {
        if (this.c != null) goto L5;
        this.c = u.l(i());
    L5:
        Runnable r0 = this.a;
        if (r0 == null) goto L8;
        this.c.execute(r0, 0);
        return;
    L8:
        this.c.execute(this, 0);
    }

    public static Thread h(Thread r1, String r2) {
        r1.setName(f(r1.getName(), r2));
        return r1;
    }

    private boolean i() {
        return ThreadHookHelper.p(this.b);
    }

    public boolean j() {
        return ThreadHookHelper.m(this.b);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (j() == true) goto L6;
        super.run();
        return;
    L6:
        Runnable r0 = this.a;
        if (r0 == null) goto L10;
        r0.run();
        return;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (j() == true) goto L8;
        k.a(this.b, new d(this), new e(this));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        g();     // Catch: Throwable -> L11
        monitor-exit(this);
    }
}
