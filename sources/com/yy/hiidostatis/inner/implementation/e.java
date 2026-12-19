package com.yy.hiidostatis.inner.implementation;

import android.content.Context;
import com.yy.hiidostatis.inner.util.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private static final int k = 0;
    private static final int l = 0;
    private TaskDataSet a;
    private ReentrantLock b;
    private String c;
    private Context d;
    private f e;
    private int f;
    private boolean g;
    private List<String> h;
    private ConcurrentHashMap<String, AtomicInteger> i;
    private com.yy.hiidostatis.message.c j;

    static {
        k = com.yy.hiidostatis.inner.a.i;
        l = com.yy.hiidostatis.inner.a.j;
    }

    public e(Context r2, String r3) {
        this.a = new TaskDataSet();
        this.b = new ReentrantLock();
        this.f = -1;
        this.g = true;
        this.h = new ArrayList();
        this.d = r2;
        this.c = r3;
    }

    public e(Context r2, String r3, com.yy.hiidostatis.message.c r4) {
        this.a = new TaskDataSet();
        this.b = new ReentrantLock();
        this.f = -1;
        this.g = true;
        this.h = new ArrayList();
        this.d = r2;
        this.c = r3;
        this.j = r4;
    }

    private int a(String r3, int r4) {
        AtomicInteger r0 = this.i.get(r3);
        if (r0 != null) goto L6;
        r0 = new AtomicInteger();
        this.i.put(r3, r0);
    L6:
        return r0.addAndGet(r4);
    }

    private f d() {
        f r0 = this.e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        f r1 = this.e;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        String r2 = String.format("%s.db", new Object[]{com.yy.hiidostatis.inner.util.h.b(this.d, this.c)});     // Catch: Throwable -> L13
        com.yy.hiidostatis.inner.util.log.c.a("dbName = %s", new Object[]{r2});     // Catch: Throwable -> L13
        f r3 = new f(this.d, r2);     // Catch: Throwable -> L13
        this.e = r3;     // Catch: Throwable -> L13
        this.i = r3.c();     // Catch: Throwable -> L13
        f r4 = this.e;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    }

    private boolean e(TaskData r2) {
        if (r2.getTryTimes() < k) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean f(TaskData r6) {
        if (n.b(r6.getTime(), System.currentTimeMillis()) <= l) goto L12;
        return true;
    L12:
        return false;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
        return false;
    }

    private int g(String r2, int r3) {
        AtomicInteger r4 = this.i.get(r2);
        if (r4 != null) goto L5;
        return 0;
    L5:
        return r4.addAndGet(r3 * (-1));
    }

    private void l(Context r23) {
        this.f = d().n();
        if (this.g == false) goto L5;
        int r1 = 50;
    L6:
        this.g = false;
        TaskDataSet r2 = d().e(r1, this.h);
        if (r2 == null) goto L16;
        TaskDataSet r3 = new TaskDataSet();
        int r4 = 0;
        int r5 = 0;
    L9:
        TaskData r6 = r2.removeFirst();
        if (r6 == null) goto L15;
        if (r6.verifyMd5() == true) goto L13;
        r3.save(r6);
        r5 = r5 + 1;
        com.yy.hiidostatis.inner.util.log.c.y(this, "data verify failure ,give up .data=[%s]", new Object[]{r6.getContent()});
        com.yy.hiidostatis.inner.util.log.a.F(r23, "-", null, r6.getContent(), "drop one data.verifyMd5 Failure", "-1", null);
        com.yy.hiidostatis.inner.util.log.a.E(null, "Dis", r6.getContent(), null, null, null);
        goto L9
    L13:
        this.a.save(r6);
        r4 = r4 + 1;
        goto L9
    L15:
        d().k(r3);
        com.yy.hiidostatis.inner.util.log.c.b(this, "syncFromFile. succ dataset size = [%d],fail dataset size = [%d], file dataset size = [%d]", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(this.f)});
        return;
    L16:
        com.yy.hiidostatis.inner.util.log.c.b(this, "syncFromFile dataset size = 0", new Object[0]);
        return;
    L5:
        r1 = 100;
        goto L6
    }

    public int b(Context r1, List<TaskData> r2) {
        this.b.lock();
        this.a.addAll(r2);     // Catch: Throwable -> L11
        if (this.a.size() > 100) goto L6;
    L8:
        int r3 = this.a.size();     // Catch: Throwable -> L11
        this.b.unlock();
        return r3;
    L6:
        if (this.a.size() <= 100) goto L8;
        this.a.removeLast();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        this.b.unlock();
        throw th;
    }

    public List<TaskData> c(Context r11, int r12) {
        this.b.lock();
        ArrayList r0 = new ArrayList();
        d();     // Catch: Throwable -> L30
        if (this.a.isEmpty() == false) goto L7;
        l(r11);     // Catch: Throwable -> L30
    L7:
        if (this.a.isEmpty() == true) goto L28;
        int r3 = this.a.size();     // Catch: Throwable -> L30
        HashMap r4 = new HashMap();     // Catch: Throwable -> L30
        int r5 = 0;
        int r6 = 0;
    L9:
        if (r5 >= r3) goto L28;
        TaskData r7 = this.a.removeFirst();     // Catch: Throwable -> L30
        if (r7 != null) goto L16;
        l(r11);     // Catch: Throwable -> L30
        if (this.a.isEmpty() == true) goto L28;
    L16:
        if (f(r7) == false) goto L18;
    L26:
        d().i(r7);     // Catch: Throwable -> L30
        com.yy.hiidostatis.message.log.a.l(r7.getAct(), r7.getDataId());     // Catch: Throwable -> L30
        r5 = r5 - 1;     // Catch: Throwable -> L30
    L27:
        r5 = r5 + 1;     // Catch: Throwable -> L30
        goto L9
    L18:
        if (e(r7) == true) goto L26;
        r6 = r6 + r7.getContent().length();     // Catch: Throwable -> L30
        r7.setRemain(g(r7.getAct(), 1));     // Catch: Throwable -> L30
        Integer r8 = (Integer) r4.get(r7.getAct());     // Catch: Throwable -> L30
        if (r8 != null) goto L23;
        r8 = Integer.valueOf(this.j.a(r7.getAct()));     // Catch: Throwable -> L30
        r4.put(r7.getAct(), r8);     // Catch: Throwable -> L30
    L23:
        r7.setPackId(r8.intValue());     // Catch: Throwable -> L30
        r0.add(r7);     // Catch: Throwable -> L30
        this.h.add(r7.getDataId());     // Catch: Throwable -> L30
        if (r6 <= r12) goto L27;
    L28:
        com.yy.hiidostatis.inner.util.log.c.x(this, "getFirst from  memory cache. memory cache dataset size = %d. mLastFileSize = %d", new Object[]{Integer.valueOf(this.a.size()), Integer.valueOf(this.f)});     // Catch: Throwable -> L30
    L32:
        this.b.unlock();
        return r0;
    L30:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Failed to getFirst data .Exception:%s", new Object[]{th});     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        this.b.unlock();
        throw th;
    }

    public void h(Context r1, List<String> r2) {
        this.b.lock();
        this.h.removeAll(r2);     // Catch: Throwable -> L6
        d().j(r2);     // Catch: Throwable -> L6
        this.b.unlock();
        return;
    L6:
        th = move-exception;
        this.b.unlock();
        throw th;
    }

    public void i(Context r4, List<String[]> r5) {
        this.b.lock();
        Iterator<String[]> r6 = r5.iterator();     // Catch: Throwable -> L10
    L5:
        if (r6.hasNext() == false) goto L8;
        String[] r7 = r6.next();     // Catch: Throwable -> L10
        this.h.remove(r7[1]);     // Catch: Throwable -> L10
        a(r7[0], 1);     // Catch: Throwable -> L10
        goto L5
    L8:
        this.b.unlock();
        return;
    L10:
        th = move-exception;
        this.b.unlock();
        throw th;
    }

    public int j(Context r8, Collection<TaskData> r9, Map<String, Integer> r10) {
        long r0 = System.currentTimeMillis();
        this.b.lock();
        d().m(r9);     // Catch: Throwable -> L5 Exception -> L7
    L9:
        Iterator<Map.Entry<String, Integer>> r11 = r10.entrySet().iterator();     // Catch: Throwable -> L5
    L11:
        if (r11.hasNext() == false) goto L13;
        Map.Entry<String, Integer> r5 = r11.next();     // Catch: Throwable -> L5
        a(r5.getKey(), r5.getValue().intValue());     // Catch: Throwable -> L5
        goto L11
    L13:
        this.a.addAll(r9);     // Catch: Throwable -> L5
        if (this.a.size() > 100) goto L16;
    L18:
        com.yy.hiidostatis.inner.util.log.c.x(this, "saveAll data : dataSize [%d] to file . memory cache dataset size = %d. mLastFileSize = %d", new Object[]{Integer.valueOf(r9.size()), Integer.valueOf(this.a.size()), Integer.valueOf(this.f)});     // Catch: Throwable -> L5
        int r12 = this.a.size();     // Catch: Throwable -> L5
        this.b.unlock();
        com.yy.hiidostatis.inner.util.log.c.a("saveAll elapsed time :%d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
        return r12;
    L16:
        if (this.a.size() <= 100) goto L18;
        this.a.removeLast();     // Catch: Throwable -> L5
        goto L16
    L5:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Failed to saveAll data : dataSize [%d] Exception:%s", new Object[]{Integer.valueOf(r9.size()), th});     // Catch: Throwable -> L24
        int r13 = this.a.size();     // Catch: Throwable -> L24
        this.b.unlock();
        com.yy.hiidostatis.inner.util.log.c.a("saveAll elapsed time :%d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
        return r13;
    L24:
        th = move-exception;
        this.b.unlock();
        com.yy.hiidostatis.inner.util.log.c.a("saveAll elapsed time :%d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
        throw th;
    L7:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L5
        goto L9
    }

    public int k(Context r8) {
        long r0 = System.currentTimeMillis();
        this.b.lock();
        int r4 = d().n();     // Catch: Throwable -> L6
        this.b.unlock();
        com.yy.hiidostatis.inner.util.log.c.a("get size elapsed time :%d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
        return r4;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Failed to get size .Exception:%s", new Object[]{th});     // Catch: Throwable -> L10
        this.b.unlock();
        com.yy.hiidostatis.inner.util.log.c.a("get size elapsed time :%d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
        return 0;
    L10:
        th = move-exception;
        this.b.unlock();
        com.yy.hiidostatis.inner.util.log.c.a("get size elapsed time :%d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
        throw th;
    }
}
