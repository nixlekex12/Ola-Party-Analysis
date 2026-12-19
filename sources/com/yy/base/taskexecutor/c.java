package com.yy.base.taskexecutor;

import android.os.SystemClock;
import com.yy.base.utils.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static boolean c = false;
    private static boolean d = false;
    private static long e = 0;
    private static long f = 10000;
    private final HashMap<Runnable, b> a;
    private final ArrayList<b> b;

    static {
    }

    public c() {
        this.a = new HashMap();
        this.b = new ArrayList();
    }

    private boolean a(b r5) {
        if ((SystemClock.uptimeMillis() - r5.g) <= 5000) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean i() {
        if (d == true) goto L8;
        if (d1.q() == false) goto L8;
        c = d1.g("yytaskexecutefix", false);
        d = true;
    L8:
        if (c == false) goto L10;
    L11:
        return true;
    L10:
        if (com.yy.base.g.f == true) goto L11;
        return false;
    }

    public b b(Runnable r6) {
        if (i() == false) goto L21;
        b r0 = null;
        ArrayList<b> r1 = this.b;
        monitor-enter(r1);
    L18:
        th = move-exception;
        throw th;
    L7:
        if (this.b.size() <= 0) goto L16;
        Iterator<b> r2 = this.b.iterator();     // Catch: Throwable -> L18
    L10:
        if (r2.hasNext() == false) goto L16;
        b r3 = r2.next();     // Catch: Throwable -> L18
        if (r3 == null) goto L10;
        if (r3.a != r6) goto L10;
        r0 = r3;
    L16:
        monitor-exit(r1);     // Catch: Throwable -> L18
        return r0;
    L21:
        HashMap<Runnable, b> r4 = this.a;
        monitor-enter(r4);
        b r7 = this.a.get(r6);     // Catch: Throwable -> L26
        monitor-exit(r4);     // Catch: Throwable -> L26
        return r7;
    L26:
        th = move-exception;
        throw th;
    }

    public boolean c() {
        if ((SystemClock.uptimeMillis() - e) >= f) goto L5;
        return false;
    L5:
        e = SystemClock.uptimeMillis();
        if (i() == false) goto L22;
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
        Iterator<b> r5 = this.b.iterator();     // Catch: Throwable -> L19
    L11:
        if (r5.hasNext() == false) goto L17;
        if (a(r5.next()) == false) goto L11;
        f = 300000;     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
    L33:
        f = 10000;
        return false;
    L19:
        th = move-exception;
        throw th;
    L22:
        HashMap<Runnable, b> r1 = this.a;
        monitor-enter(r1);
        Iterator<b> r6 = this.a.values().iterator();     // Catch: Throwable -> L35
    L26:
        if (r6.hasNext() == false) goto L32;
        if (a(r6.next()) == false) goto L26;
        f = 300000;     // Catch: Throwable -> L35
        monitor-exit(r1);     // Catch: Throwable -> L35
        return true;
    L32:
        monitor-exit(r1);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;
    }

    public void d(Runnable r3, b r4) {
        if (i() == false) goto L12;
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
        this.b.add(r4);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        HashMap<Runnable, b> r1 = this.a;
        monitor-enter(r1);
        this.a.put(r3, r4);     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public void e() {
        if (i() == false) goto L14;
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.b.size() <= 0) goto L9;
        this.b.clear();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L14:
        HashMap<Runnable, b> r1 = this.a;
        monitor-enter(r1);
        this.a.clear();     // Catch: Throwable -> L19
        monitor-exit(r1);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public void f(b r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (i() == false) goto L16;
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (this.b.size() <= 0) goto L11;
        this.b.remove(r3);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L16:
        HashMap<Runnable, b> r1 = this.a;
        monitor-enter(r1);
    L23:
        th = move-exception;
        throw th;
    L19:
        if (this.a.size() <= 0) goto L21;
        this.a.remove(r3.a);     // Catch: Throwable -> L23
    L21:
        monitor-exit(r1);     // Catch: Throwable -> L23
    }

    public b g(Runnable r6) {
        b r1 = null;
        if (i() == false) goto L22;
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (this.b.size() <= 0) goto L17;
        int r2 = 0;
    L10:
        if (r2 >= this.b.size()) goto L17;
        b r3 = this.b.get(r2);     // Catch: Throwable -> L19
        if (r3 == null) goto L16;
        if (r3.a != r6) goto L16;
        this.b.remove(r2);     // Catch: Throwable -> L19
        r1 = r3;
    L16:
        r2 = r2 + 1;     // Catch: Throwable -> L19
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
    L28:
        return r1;
    L22:
        HashMap<Runnable, b> r4 = this.a;
        monitor-enter(r4);
    L29:
        th = move-exception;
        throw th;
    L25:
        if (this.a.size() <= 0) goto L27;
        r1 = this.a.remove(r6);     // Catch: Throwable -> L29
    L27:
        monitor-exit(r4);     // Catch: Throwable -> L29
        goto L28
    }

    public int h() {
        if (i() == false) goto L12;
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
        int r1 = this.b.size();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    L12:
        HashMap<Runnable, b> r2 = this.a;
        monitor-enter(r2);
        int r3 = this.a.size();     // Catch: Throwable -> L17
        monitor-exit(r2);     // Catch: Throwable -> L17
        return r3;
    L17:
        th = move-exception;
        throw th;
    }
}
