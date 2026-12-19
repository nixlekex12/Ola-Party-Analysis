package com.xiaomi.push;

import android.os.SystemClock;
import android.util.Pair;
import com.xiaomi.push.service.XMPushService;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bt {
    private static final AtomicInteger a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f223a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f224a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected long f225a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected bu f226a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected ce f227a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected XMPushService f228a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected String f229a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Collection<bv> f230a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f231a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<bx, a> f232a;
    protected final int b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected volatile long f233b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected String f234b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected final Map<bx, a> f235b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    protected volatile long f236c;
    protected long d;
    private long e;

    public static class a {
        private bx a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private cf f237a;

        public a(bx r1, cf r2) {
            this.a = r1;
            this.f237a = r2;
        }

        public void a(bi r2) {
            this.a.a(r2);
        }

        public void a(cj r2) {
            cf r0 = this.f237a;
            if (r0 != null) goto L5;
        L6:
            this.a.a(r2);
            return;
        L5:
            if (r0.mo389a(r2) == true) goto L6;
        }
    }

    static {
        a = new AtomicInteger(0);
        f223a = false;
        f223a = Boolean.getBoolean("smack.debugEnabled");     // Catch: Exception -> L6
    L4:
        by.m400a();
    }

    protected bt(XMPushService r3, bu r4) {
        this.f225a = -1;
        this.f231a = new LinkedList();
        this.f230a = new CopyOnWriteArrayList();
        this.f232a = new ConcurrentHashMap();
        this.f235b = new ConcurrentHashMap();
        this.f227a = null;
        this.f229a = "";
        this.f234b = "";
        this.c = 2;
        this.b = a.getAndIncrement();
        this.e = 0;
        this.d = 0;
        this.f226a = r4;
        this.f228a = r3;
        m394b();
    }

    private String a(int r2) {
        if (r2 != 1) goto L6;
        return "connected";
    L6:
        if (r2 != 0) goto L10;
        return "connecting";
    L10:
        if (r2 != 2) goto L13;
        return "disconnected";
    L13:
        return "unknown";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m390a(int r6) {
        LinkedList<Pair<Integer, Long>> r0 = this.f231a;
        monitor-enter(r0);
        if (r6 != 1) goto L7;
        this.f231a.clear();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        this.f231a.add(new Pair(Integer.valueOf(r6), Long.valueOf(System.currentTimeMillis())));     // Catch: Throwable -> L12
        if (this.f231a.size() <= 6) goto L10;
        this.f231a.remove(0);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public int a() {
        return this.c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public bu m391a() {
        return this.f226a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo392a() {
        return this.f226a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected Map<bx, a> m393a() {
        return this.f232a;
    }

    public void a(int r6, int r7, Exception r8) {
        int r0 = this.c;
        if (r6 == r0) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("update the connection status. %1$s -> %2$s : %3$s ", new Object[]{a(r0), a(r6), com.xiaomi.push.service.bd.a(r7)}));
    L6:
        if (y.m704a(this.f228a) == false) goto L9;
        m390a(r6);
    L9:
        if (r6 != 1) goto L17;
        this.f228a.a(10);
        if (this.c == 0) goto L13;
        com.xiaomi.channel.commonutils.logger.b.m189a("try set connected while not connecting.");
    L13:
        this.c = r6;
        Iterator<bv> r9 = this.f230a.iterator();
    L15:
        if (r9.hasNext() == false) goto L50;
        r9.next().b(this);
        goto L15
    L50:
        return;
    L17:
        if (r6 == 0) goto L19;
        if (r6 != 2) goto L49;
        this.f228a.a(10);
        int r1 = this.c;
        if (r1 != 0) goto L36;
        Iterator<bv> r10 = this.f230a.iterator();
    L30:
        if (r10.hasNext() == false) goto L41;
        bv r2 = r10.next();
        if (r8 != null) goto L34;
        Exception r3 = new CancellationException("disconnect while connecting");
    L35:
        r2.a(this, r3);
        goto L30
    L34:
        r3 = r8;
    L41:
        this.c = r6;
        return;
    L36:
        if (r1 != 1) goto L41;
        Iterator<bv> r4 = this.f230a.iterator();
    L39:
        if (r4.hasNext() == false) goto L41;
        r4.next().a(this, r7, r8);
        goto L39
    L49:
        return;
    L19:
        if (this.c == 2) goto L21;
        com.xiaomi.channel.commonutils.logger.b.m189a("try set connecting while not disconnected.");
    L21:
        this.c = r6;
        Iterator<bv> r11 = this.f230a.iterator();
    L23:
        if (r11.hasNext() == false) goto L51;
        r11.next().a(this);
        goto L23
    }

    public void a(bv r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.f230a.contains(r2) == true) goto L8;
        this.f230a.add(r2);
        return;
    }

    public void a(bx r2, cf r3) {
        if (r2 == null) goto L6;
        a r0 = new a(r2, r3);
        this.f232a.put(r2, r0);
        return;
    L6:
        throw new NullPointerException("Packet listener is null.");
    }

    public abstract void a(cj r1);

    public abstract void a(com.xiaomi.push.service.az.b r1);

    public synchronized void a(String r5) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.c != 0) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("setChallenge hash = " + ac.a(r5).substring(0, 8));     // Catch: Throwable -> L9
        this.f229a = r5;     // Catch: Throwable -> L9
        a(1, 0, null);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        com.xiaomi.channel.commonutils.logger.b.m189a("ignore setChallenge because connection was disconnected");     // Catch: Throwable -> L9
        goto L7
    }

    public abstract void a(String r1, String r2);

    public abstract void a(bi[] r1);

    /* JADX INFO: renamed from: a */
    public boolean mo385a() {
        return false;
    }

    public synchronized boolean a(long r4) {
        monitor-enter(this);
        if (this.e < r4) goto L7;
        boolean r5 = true;
    L8:
        monitor-exit(this);
        return r5;
    L7:
        r5 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public String b() {
        return this.f226a.b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m394b() {
        if (this.f226a.m398a() == true) goto L5;
        return;
    L5:
        if (this.f227a != null) goto L30;
        Class<?> r0 = null;
        String r1 = System.getProperty("smack.debuggerClass");     // Catch: Throwable -> L9
    L10:
        if (r1 != null) goto L26;
    L15:
        if (r0 != null) goto L24;
        this.f227a = new br(this);
        return;
    L24:
        this.f227a = (ce) r0.getConstructor(new Class[]{bt.class, Writer.class, Reader.class}).newInstance(new Object[]{this});     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        throw new IllegalArgumentException("Can't initialize the configured debugger!", e);
    L26:
        r0 = Class.forName(r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        e.printStackTrace();
    L9:
        r1 = null;
        goto L10
    }

    public abstract void b(int r1, Exception r2);

    public abstract void b(bi r1);

    public void b(bv r2) {
        this.f230a.remove(r2);
    }

    public void b(bx r2, cf r3) {
        if (r2 == null) goto L6;
        a r0 = new a(r2, r3);
        this.f235b.put(r2, r0);
        return;
    L6:
        throw new NullPointerException("Packet listener is null.");
    }

    public abstract void b(boolean r1);

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m395b() {
        if (this.c != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public synchronized void c() {
        monitor-enter(this);
        this.e = SystemClock.elapsedRealtime();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m396c() {
        if (this.c == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void d() {
        LinkedList<Pair<Integer, Long>> r0 = this.f231a;
        monitor-enter(r0);
        this.f231a.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
