package com.yy.gslbsdk.cache;

import android.content.Context;
import com.yy.gslbsdk.thread.AsynTaskMgr;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    private static volatile boolean h = true;
    private volatile String a;
    private CountDownLatch b;
    private final List<c> c;
    private final List<String> d;
    private final List<String> e;
    protected final List<Integer> f;
    protected final List<Integer> g;

    /* JADX INFO: renamed from: com.yy.gslbsdk.cache.a$a, reason: collision with other inner class name */
    class RunnableC0993a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ a b;

        RunnableC0993a(a r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.gslbsdk.util.e.d(this.b.v(), "initServerIP...");     // Catch: Throwable -> L6
            this.b.h(this.a);     // Catch: Throwable -> L6
            this.b.b();
            com.yy.gslbsdk.util.e.d(this.b.v(), "initServerIP done");
            return;
        L6:
            th = move-exception;
            this.b.b();
            com.yy.gslbsdk.util.e.d(this.b.v(), "initServerIP done");
            throw th;
        }
    }

    static {
    }

    public a() {
        this.b = new CountDownLatch(1);
        this.c = new LinkedList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = Arrays.asList(new Integer[]{1, 2, 3, 4, 5, 7});
        this.g = Arrays.asList(new Integer[]{6, 5, 7});
    }

    private List<String> c(Context r7, int r8) {
        ArrayList r0 = new ArrayList();
        List<String> r1 = m(r7, r8);
        Collections.shuffle(r1);
        i(r1, r0, 2);
        List<String> r2 = m(r7, 7);
        if (r2.isEmpty() == false) goto L5;
        r2 = m(r7, 5);
    L5:
        i(r2, r0, 1);
        ArrayList r3 = new ArrayList();
        Iterator<Integer> r4 = q().iterator();
    L7:
        if (r4.hasNext() == false) goto L13;
        int r5 = r4.next().intValue();
        if (r8 == r5) goto L7;
        r3.addAll(m(r7, r5));
        goto L7
    L13:
        if (r3.isEmpty() == true) goto L16;
        Collections.shuffle(r3);
        i(r3, r0, 1);
    L16:
        if (r0.size() >= 3) goto L26;
        int r9 = 0;
    L19:
        if (r9 >= r1.size()) goto L26;
        if (r0.size() >= 3) goto L26;
        if (r0.contains(r1.get(r9)) == true) goto L25;
        r0.add(r1.get(r9));
    L25:
        r9 = r9 + 1;
    L26:
        return r0;
    }

    private List<String> d(Context r8) {
        ArrayList r0 = new ArrayList();
        boolean r1 = y();
        Iterator<Integer> r2 = q().iterator();
    L3:
        int r4 = 6;
        if (r2.hasNext() == false) goto L14;
        int r3 = r2.next().intValue();
        List<String> r5 = m(r8, r3);
        if (r5.isEmpty() == true) goto L3;
        if (r1 == false) goto L12;
    L10:
        Collections.shuffle(r5);
    L11:
        i(r5, r0, 1);
        goto L3
    L12:
        if (r3 != 6) goto L11;
        i(r5, r0, 2);
        goto L10
    L14:
        if (r1 == false) goto L17;
        r4 = 7;
    L17:
        if (r0.size() >= 3) goto L19;
        i(m(r8, r4), r0, 3 - r0.size());
    L19:
        return r0;
    }

    private void i(List<String> r3, List<String> r4, int r5) {
        if (r3 == null) goto L12;
        if (r4 == null) goto L18;
        Iterator<String> r6 = r3.iterator();
    L7:
        if (r6.hasNext() == false) goto L19;
        String r0 = r6.next();
        if (r4.contains(r0) == true) goto L11;
        r4.add(r0);
        r5 = r5 - 1;
    L11:
        if (r5 > 0) goto L7;
        return;
    L19:
        return;
    L18:
        return;
    }

    private List<String> m(Context r3, int r4) {
        if (u() == false) goto L5;
    L10:
        z();
        List<String> r0 = k(r4);
        if (r0.isEmpty() == false) goto L13;
        r0 = l(r3, r4);
    L13:
        r0.removeAll(o());
        return r0;
    L5:
        if (r4 == 5) goto L9;
        if (r4 != 7) goto L10;
    L9:
        return Collections.emptyList();
    }

    public static boolean u() {
        return h;
    }

    protected String[] a(byte[][] r8) {
        int r0 = r8.length;
        String[] r1 = new String[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        r1[r2] = InetAddress.getByAddress(r8[r2]).getHostAddress();     // Catch: Throwable -> L6
        com.yy.gslbsdk.util.e.d(v(), "byteArrayArray2StringArray =" + r1[r2]);     // Catch: Throwable -> L6
    L8:
        r2 = r2 + 1;
    L6:
        th = move-exception;
        com.yy.gslbsdk.util.e.f(v(), "byteArrayArray2StringArray erro =" + th.toString());
        goto L8
    L9:
        return r1;
    }

    protected void b() {
        com.yy.gslbsdk.util.e.a(v(), "call release");
        n().countDown();
    }

    public List<String> e(Context r1, int r2) {
        if (r2 != 0) goto L6;
        return d(r1);
    L6:
        return c(r1, r2);
    }

    public synchronized void f() {
        monitor-enter(this);
        com.yy.gslbsdk.util.e.d(v(), "clear best server");     // Catch: Throwable -> L6
        this.d.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void g() {
        monitor-enter(this);
        com.yy.gslbsdk.util.e.d(v(), "clear called server");     // Catch: Throwable -> L6
        this.c.clear();     // Catch: Throwable -> L6
        this.d.clear();     // Catch: Throwable -> L6
        this.e.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    protected abstract void h(Context r1);

    public synchronized List<String> j() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(this.d);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    protected abstract List<String> k(int r1);

    protected abstract List<String> l(Context r1, int r2);

    protected synchronized CountDownLatch n() {
        monitor-enter(this);
        CountDownLatch r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized List<String> o() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(this.e);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    protected synchronized void p() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.b.getCount() > 0) goto L6;
        this.b = new CountDownLatch(1);     // Catch: Throwable -> L8
        com.yy.gslbsdk.util.e.a(v(), "new lock");     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public synchronized List<Integer> q() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (y() == false) goto L8;
        List<Integer> r0 = this.f;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L8:
        List<Integer> r1 = this.g;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    }

    public void r(Context r2, String r3) {
        x(r3);
        AsynTaskMgr.INSTANCE.post(new RunnableC0993a(this, r2));
    }

    public boolean s(int r2) {
        if (r2 != 0) goto L6;
        return true;
    L6:
        return this.g.contains(Integer.valueOf(r2));
    }

    public boolean t(int r2) {
        return this.f.contains(Integer.valueOf(r2));
    }

    protected abstract String v();

    public synchronized void w(String r13, long r14) {
        monitor-enter(this);
        com.yy.gslbsdk.util.e.a(v(), String.format(Locale.US, "update best server %s, score: %d", new Object[]{r13, Long.valueOf(r14)}));     // Catch: Throwable -> L43
        int r0 = this.c.size();     // Catch: Throwable -> L43
        int r2 = 0;
        int r4 = -1;
        int r6 = -1;
    L4:
        if (r2 >= r0) goto L21;
        c r8 = this.c.get(r2);     // Catch: Throwable -> L43
        if (r8.a().equals(r13) == true) goto L8;
    L11:
        if (r4 == (-1)) goto L13;
    L17:
        if (r6 == (-1)) goto L20;
        if (r4 != (-1)) goto L21;
    L20:
        r2 = r2 + 1;     // Catch: Throwable -> L43
        goto L4
    L13:
        if (r14 < 0) goto L17;
        if (r14 >= r8.b()) goto L17;
        r4 = r2;
        goto L17
    L8:
        if (r14 >= 0) goto L10;
        r4 = r2;
        r6 = r4;
        goto L11
    L10:
        r6 = r2;
    L21:
        if (r6 != (-1)) goto L23;
        c r1 = new c(r13);     // Catch: Throwable -> L43
    L24:
        r1.e(r14);     // Catch: Throwable -> L43
        if (r4 != (-1)) goto L27;
        this.c.add(r1);     // Catch: Throwable -> L43
    L32:
        this.d.clear();     // Catch: Throwable -> L43
        this.e.clear();     // Catch: Throwable -> L43
        Iterator<c> r15 = this.c.iterator();     // Catch: Throwable -> L43
    L34:
        if (r15.hasNext() == false) goto L40;
        c r16 = r15.next();     // Catch: Throwable -> L43
        if (r16.c() == false) goto L39;
        List<String> r17 = this.e;     // Catch: Throwable -> L43
        String r18 = r16.a();     // Catch: Throwable -> L43
    L38:
        r17.add(r18);     // Catch: Throwable -> L43
        goto L34
    L39:
        r17 = this.d;     // Catch: Throwable -> L43
        r18 = r16.a();     // Catch: Throwable -> L43
        goto L38
    L40:
        com.yy.gslbsdk.util.e.a(v(), String.format(Locale.US, "after best server list: %s, obsolete list: %s", new Object[]{this.d, this.e}));     // Catch: Throwable -> L43
        monitor-exit(this);
        return;
    L27:
        if (r6 == (-1)) goto L31;
        if (r4 <= r6) goto L31;
        this.c.add(r4 - 1, r1);     // Catch: Throwable -> L43
    L31:
        this.c.add(r4, r1);     // Catch: Throwable -> L43
        goto L32
    L23:
        r1 = this.c.remove(r6);     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        throw th;
    }

    public synchronized void x(String r6) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (Objects.equals(this.a, r6) == true) goto L9;
        com.yy.gslbsdk.util.e.d(v(), String.format("update localize of last: %s to new: %s", new Object[]{this.a, r6}));     // Catch: Throwable -> L11
        if (this.a == null) goto L8;
        g();     // Catch: Throwable -> L11
    L8:
        this.a = r6;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    public boolean y() {
        return "CN".equalsIgnoreCase(this.a);
    }

    protected void z() {
        com.yy.gslbsdk.util.e.a(v(), "call await");     // Catch: InterruptedException -> L4
        n().await();     // Catch: InterruptedException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
