package com.yy.framework.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class z {
    public static SparseArray<z> k;
    private int[] a;
    private ArrayList<WeakReference<t>>[] b;
    private ArrayList<WeakReference<t>>[] c;
    private b d;
    private boolean e;
    private ArrayList<Integer> f;
    private ArrayList<Integer> g;
    private Handler h;
    private boolean i;
    private b0 j;

    class a extends Handler {
        final /* synthetic */ z a;

        a(z r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r0 = r3.what;
            if (r0 != 2) goto L6;
            z.b(this.a, (t) r3.obj, r3.arg1);
            return;
        L6:
            if (r0 != 3) goto L9;
            z.c(this.a, (t) r3.obj, r3.arg1);
            return;
        L9:
            if (r0 != 4) goto L14;
            z.a(this.a, (y) r3.obj);
            return;
        }
    }

    public interface b {
        void c(z r1, y r2);
    }

    static {
        k = new SparseArray();
    }

    private z() {
        this.a = new int[0];
    }

    static /* bridge */ /* synthetic */ void a(z r0, y r1) {
        r0.m(r1);
    }

    static /* bridge */ /* synthetic */ void b(z r0, t r1, int r2) {
        r0.q(r1, r2);
    }

    static /* bridge */ /* synthetic */ void c(z r0, t r1, int r2) {
        r0.u(r1, r2);
    }

    private boolean d(t r5, int r6) {
        int r0 = this.b[r6].size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L18;
        WeakReference<t> r3 = this.b[r6].get(r2);
        if (r3 == null) goto L11;
        t r4 = r3.get();
        if (r4 == null) goto L11;
        if (r4 != r5) goto L11;
        return true;
    L11:
        r2 = r2 + 1;
        goto L3
    L18:
        return false;
    }

    private void e(int r4, int r5) {
        if (com.yy.base.a.b == false) goto L16;
        if (r5 != 0) goto L17;
        int r0 = 0;
    L6:
        int[] r1 = this.a;
        if (r0 >= r1.length) goto L12;
        if (r1[r0] == r4) goto L10;
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    L12:
        com.yy.base.a.c("NotificationCenter", new Error("notify: " + r4 + " has NO handler.").toString(), new Object[0]);
        return;
    L17:
        return;
    }

    private boolean f(String r1, int r2) {
        if (this.e == true) goto L5;
        return true;
    L5:
        if (this.f.contains(Integer.valueOf(r2)) == false) goto L10;
        return false;
    L10:
        return true;
    }

    private void g(y r2) {
        b r0 = this.d;
        if (r0 == null) goto L6;
        r0.c(this, r2);
        return;
    }

    private boolean h(int r3) {
        if (this.e == true) goto L5;
        return true;
    L5:
        if (this.f.contains(Integer.valueOf(r3)) == false) goto L10;
        com.yy.base.a.f("NotificationCenter", "Trying to notify the SAME NOTIFICATION while notifying! nid: " + r3 + " Array: " + this.f.toString());
        return false;
    L10:
        return true;
    }

    public static synchronized z i() {
        monitor-enter(z.class);
        z r2 = n(0);     // Catch: Throwable -> L10
        if (r2.k() == true) goto L8;
        r2.j(Looper.getMainLooper(), e.b());     // Catch: Throwable -> L10
        r2.r(new int[0]);     // Catch: Throwable -> L10
    L8:
        monitor-exit(z.class);
        return r2;
    L10:
        th = move-exception;
        throw th;
    }

    private void m(y r19) {
        g(r19);
        h(r19.a);
        boolean r5 = !this.e;
        this.e = true;
        this.f.add(Integer.valueOf(r19.a));
        this.g.add(Integer.valueOf(r19.a));
        if (com.yy.base.a.b == true) goto L5;
        com.yy.base.a.b("NotificationCenter", "notifyInner, id: " + r19.a + " isTopLevelCall: " + r5, new Object[0]);
    L5:
        long r8 = SystemClock.uptimeMillis();
        int r0 = r19.a;
        if (r0 != e.o) goto L8;
        boolean r10 = true;
    L73:
        int r11 = this.b[r0].size();     // Catch: Throwable -> L43 Exception -> L45
        e(r19.a, r11);     // Catch: Throwable -> L43 Exception -> L45
        int r12 = 0;
    L10:
        if (r12 >= r11) goto L33;
        WeakReference<t> r1 = this.b[r19.a].get(r12);     // Catch: Throwable -> L43 Exception -> L45
        t r13 = r1.get();     // Catch: Throwable -> L43 Exception -> L45
        if (r13 != null) goto L14;
        long r16 = r8;
        this.c[r19.a].add(r1);     // Catch: Throwable -> L43 Exception -> L45
    L32:
        r12 = r12 + 1;
        r8 = r16;
        goto L10
    L14:
        if (this.j == null) goto L20;
        if (r10 == true) goto L20;
        r16 = r8;
        if ((SystemClock.uptimeMillis() - r8) < this.j.a) goto L19;
        r10 = true;
    L21:
        b0 r2 = this.j;     // Catch: Throwable -> L43 Exception -> L45
        if (r2 == null) goto L71;
        if (r10 == false) goto L71;
        r2.a(r13, r19);     // Catch: Throwable -> L43 Exception -> L45
    L71:
        r13.notify(r19);     // Catch: Exception -> L28 Throwable -> L43
    L28:
        e = move-exception;
        com.yy.base.a.g("NotificationCenter", "notify %s, error", e, new Object[]{r13.toString()});     // Catch: Throwable -> L43 Exception -> L45
        goto L32
    L19:
        r10 = false;
    L20:
        r16 = r8;
        goto L21
    L33:
        this.f.remove(Integer.valueOf(r19.a));
        if (r5 == false) goto L86;
        com.yy.base.a.b("NotificationCenter", "notifyInner, top level call return, ids: " + this.g.toString(), new Object[0]);
        int r3 = 0;
    L37:
        if (r3 >= this.g.size()) goto L57;
        int r4 = this.g.get(r3).intValue();
        int r6 = 0;
    L40:
        if (r6 >= this.c[r4].size()) goto L42;
        this.b[r19.a].remove(this.c[r4].get(r6));
        r6 = r6 + 1;
        goto L40
    L42:
        this.c[r4].clear();
        r3 = r3 + 1;
    L57:
        this.e = false;
        this.g.clear();
        this.f.clear();
        return;
    L86:
        return;
    L43:
        th = move-exception;
        this.f.remove(Integer.valueOf(r19.a));
        if (r5 == false) goto L70;
        com.yy.base.a.b("NotificationCenter", "notifyInner, top level call return, ids: " + this.g.toString(), new Object[0]);
        int r14 = 0;
    L63:
        if (r14 >= this.g.size()) goto L69;
        int r7 = this.g.get(r14).intValue();
        int r9 = 0;
    L66:
        if (r9 >= this.c[r7].size()) goto L68;
        this.b[r19.a].remove(this.c[r7].get(r9));
        r9 = r9 + 1;
        goto L66
    L68:
        this.c[r7].clear();
        r14 = r14 + 1;
        goto L63
    L69:
        this.e = false;
        this.g.clear();
        this.f.clear();
    L70:
        throw th;
    L45:
        e = move-exception;
        com.yy.base.a.g("NotificationCenter", "notifyInner error", e, new Object[0]);     // Catch: Throwable -> L43
        this.f.remove(Integer.valueOf(r19.a));
        if (r5 == false) goto L87;
        com.yy.base.a.b("NotificationCenter", "notifyInner, top level call return, ids: " + this.g.toString(), new Object[0]);
        int r15 = 0;
    L51:
        if (r15 >= this.g.size()) goto L57;
        int r17 = this.g.get(r15).intValue();
        int r18 = 0;
    L54:
        if (r18 >= this.c[r17].size()) goto L56;
        this.b[r19.a].remove(this.c[r17].get(r18));
        r18 = r18 + 1;
        goto L54
    L56:
        this.c[r17].clear();
        r15 = r15 + 1;
        goto L51
    L87:
        return;
    L8:
        r10 = false;
        goto L73
    }

    public static synchronized z n(int r3) {
        monitor-enter(z.class);
        z r1 = k.get(r3);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new z();     // Catch: Throwable -> L9
        k.append(r3, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(z.class);
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    private void q(t r2, int r3) {
        if (d(r2, r3) == true) goto L6;
        this.b[r3].add(new WeakReference(r2));
        return;
    }

    private void u(t r5, int r6) {
        int r0 = this.b[r6].size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L18;
        WeakReference<t> r2 = this.b[r6].get(r1);
        if (r2 == null) goto L11;
        t r3 = r2.get();
        if (r3 == null) goto L11;
        if (r3 != r5) goto L11;
        this.b[r6].remove(r2);
        return;
    L11:
        r1 = r1 + 1;
        goto L3
    }

    public void j(Looper r4, int r5) {
        if (this.i == true) goto L13;
        this.h = new a(this, r4);
        this.j = new b0(r4, 50);
        this.b = new ArrayList[r5];
        int r6 = 0;
        int r0 = 0;
    L5:
        if (r0 >= r5) goto L7;
        this.b[r0] = new ArrayList();
        r0 = r0 + 1;
        goto L5
    L7:
        this.c = new ArrayList[r5];
    L8:
        if (r6 >= r5) goto L10;
        this.c[r6] = new ArrayList();
        r6 = r6 + 1;
        goto L8
    L10:
        this.f = new ArrayList(10);
        this.g = new ArrayList(10);
        this.i = true;
        return;
    L13:
        throw new IllegalStateException("NotificationCenter instance has been inited!!!");
    }

    public boolean k() {
        return this.i;
    }

    public void l(y r3) {
        if (com.hgrouter.utils.b.c() == false) goto L5;
        m(r3);
        return;
    L5:
        Handler r0 = this.h;
        r0.sendMessage(r0.obtainMessage(4, r3));
    }

    public y o(int r2, Object r3) {
        return new y(r2, r3);
    }

    public void p(int r4, t r5) {
        if (com.hgrouter.utils.b.c() == true) goto L5;
    L7:
        Handler r0 = this.h;
        r0.sendMessage(r0.obtainMessage(2, r4, 0, r5));
        return;
    L5:
        if (f("reg", r4) == false) goto L7;
        q(r5, r4);
    }

    public void r(int[] r2) {
        if (r2 == null) goto L4;
    L6:
        this.a = r2;
        return;
    L4:
        if (this.a.length <= 0) goto L6;
        this.a = new int[0];
    }

    public void s(b r1) {
        this.d = r1;
    }

    public void t(int r4, t r5) {
        if (com.hgrouter.utils.b.c() == true) goto L5;
    L7:
        Handler r0 = this.h;
        r0.sendMessage(r0.obtainMessage(3, r4, 0, r5));
        return;
    L5:
        if (f("unreg", r4) == false) goto L7;
        u(r5, r4);
    }
}
