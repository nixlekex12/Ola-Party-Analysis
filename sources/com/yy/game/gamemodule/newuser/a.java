package com.yy.game.gamemodule.newuser;

import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private File a;
    private volatile boolean b;
    private Map<Long, com.yy.game.gamemodule.newuser.c> c;
    private List<Runnable> d;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.newuser.a$a, reason: collision with other inner class name */
    class RunnableC0875a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ a c;

        RunnableC0875a(a r1, long r2, boolean r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.h(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.a;
            monitor-enter(r0);
        L22:
            th = move-exception;
            throw th;
        L5:
            if (a.a(this.a) != null) goto L7;
        L13:
            String r1 = null;
        L15:
            if (p1.G(r1) == true) goto L27;
        L20:
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L27:
            w1.R0(a.b(this.a), r1.getBytes(), false);     // Catch: IOException -> L18 Throwable -> L22
        L18:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L22
            goto L20
        L7:
            if (a.a(this.a).isEmpty() == true) goto L13;
            ArrayList r2 = new ArrayList();     // Catch: Throwable -> L22
            Iterator r3 = a.a(this.a).entrySet().iterator();     // Catch: Throwable -> L22
        L10:
            if (r3.hasNext() == false) goto L12;
            r2.add((com.yy.game.gamemodule.newuser.c) ((Map.Entry) r3.next()).getValue());     // Catch: Throwable -> L22
            goto L10
        L12:
            r1 = com.yy.base.utils.json.a.o(r2);     // Catch: Throwable -> L22
            goto L15
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r0 = w1.p0(a.b(this.a));
            if (r0 != null) goto L5;
        L27:
            a.c(this.a, true);
            if (a.d(this.a) != null) goto L30;
            return;
        L30:
            if (a.d(this.a).isEmpty() == true) goto L49;
            Iterator r1 = a.d(this.a).iterator();
        L33:
            if (r1.hasNext() == false) goto L50;
            Runnable r2 = (Runnable) r1.next();
            if (r2 == null) goto L37;
            r2.run();
        L37:
            r1.remove();
            goto L33
        L50:
            return;
        L49:
            return;
        L5:
            if (r0.length <= 0) goto L27;
            a r3 = this.a;
            monitor-enter(r3);
        L24:
            th = move-exception;
            throw th;
        L39:
            List r4 = com.yy.base.utils.json.a.i(new String(r0), com.yy.game.gamemodule.newuser.c.class);     // Catch: Exception -> L20 Throwable -> L24
            if (r4 != null) goto L12;
        L22:
            monitor-exit(r3);     // Catch: Throwable -> L24
            goto L27
        L12:
            if (r4.size() <= 0) goto L22;
            int r5 = 0;
        L15:
            if (r5 >= r4.size()) goto L22;
            com.yy.game.gamemodule.newuser.c r6 = (com.yy.game.gamemodule.newuser.c) r4.get(r5);     // Catch: Exception -> L20 Throwable -> L24
            if (r6 == null) goto L19;
            a.a(this.a).put(Long.valueOf(r6.c), r6);     // Catch: Exception -> L20 Throwable -> L24
        L19:
            r5 = r5 + 1;
        L20:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L24
            goto L22
        }
    }

    public a() {
        this.c = new HashMap();
        this.d = new ArrayList();
    }

    static /* synthetic */ Map a(a r0) {
        return r0.c;
    }

    static /* synthetic */ File b(a r0) {
        return r0.f();
    }

    static /* synthetic */ boolean c(a r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ List d(a r0) {
        return r0.d;
    }

    private synchronized File f() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        this.a = new File(g.b.getFilesDir(), "newusergameresult.txt");     // Catch: Throwable -> L9
    L6:
        File r0 = this.a;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private void j() {
        u.q(new b(this));
    }

    public synchronized com.yy.game.gamemodule.newuser.c e(long r2) {
        monitor-enter(this);
        com.yy.game.gamemodule.newuser.c r3 = this.c.get(Long.valueOf(r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void g(long r2) {
        monitor-enter(this);
        com.yy.game.gamemodule.newuser.c r3 = this.c.get(Long.valueOf(r2));     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        r3.a++;     // Catch: Throwable -> L8
        j();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void h(long r3, boolean r5) {
        if (this.b == true) goto L6;
        this.d.add(new RunnableC0875a(this, r3, r5));
        return;
    L6:
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.c.get(Long.valueOf(r3)) != null) goto L11;
        if (r5 == false) goto L11;
        com.yy.game.gamemodule.newuser.c r6 = new com.yy.game.gamemodule.newuser.c();     // Catch: Throwable -> L13
        r6.b = true;     // Catch: Throwable -> L13
        r6.a = 0;     // Catch: Throwable -> L13
        r6.c = r3;     // Catch: Throwable -> L13
        this.c.put(Long.valueOf(r3), r6);     // Catch: Throwable -> L13
        j();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
    }

    public synchronized void i() {
        monitor-enter(this);
        u.q(new c(this));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
