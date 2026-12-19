package com.yy.framework.core;

import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class h implements r, s, o, z.b {
    private m a;
    private final ConcurrentHashMap<Class<? extends b>, a> b;
    private final ConcurrentHashMap<Class<? extends b>, b> c;
    private q d;
    private r.a e;

    private static class a {
        private List<C0853a> a;
        private List<C0853a> b;

        /* JADX INFO: renamed from: com.yy.framework.core.h$a$a, reason: collision with other inner class name */
        public static class C0853a {
            public int a;
            public int b;

            private C0853a(int r1, int r2) {
                this.a = r1;
                this.b = r2;
            }

            /* synthetic */ C0853a(int r1, int r2, g r3) {
                this(r1, r2);
            }
        }

        private a() {
        }

        /* synthetic */ a(i r1) {
            this();
        }

        static /* bridge */ /* synthetic */ List a(a r0) {
            return r0.a;
        }

        static /* bridge */ /* synthetic */ List b(a r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ void c(a r0, List r1) {
            r0.a = r1;
        }

        static /* bridge */ /* synthetic */ void d(a r0, List r1) {
            r0.b = r1;
        }
    }

    public h(m r1, q r2) {
        com.yy.base.a.n(r1);
        this.a = r1;
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = r2;
    }

    private static List<a.C0853a> g(int[] r7) {
        ArrayList r0 = new ArrayList();
        int r1 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        int r3 = r7[r2];
        r0.add(new a.C0853a(1073741823 & r3, r3 & (-1073741824), null));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private b h(int r9, int r10) {
        Iterator<Map.Entry<Class<? extends b>, a>> r0 = this.b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L45;
        Map.Entry<Class<? extends b>, a> r1 = r0.next();
        a r3 = r1.getValue();
        if (r10 != 1) goto L8;
        List r4 = a.a(r3);
    L9:
        a.C0853a r5 = k(r4, r9);
        if (r5 == null) goto L4;
        if (r5.a != r9) goto L4;
        Class<? extends b> r11 = r1.getKey();
        b r12 = this.c.get(r11);
        if (r12 == null) goto L16;
        return r12;
    L16:
        if (r5.b != 0) goto L57;
        monitor-enter(r11);
        b r13 = this.c.get(r11);     // Catch: Throwable -> L42
        if (r13 != null) goto L40;
        long r2 = -1;
    L34:
        e = move-exception;
        com.yy.base.a.c("ControllerCenter", e.getMessage(), new Object[]{e});     // Catch: Throwable -> L42
        if (com.yy.base.a.b == false) goto L40;
        throw new IllegalStateException("fail to construct controller " + r11, e);     // Catch: Throwable -> L42
    L22:
        if (com.yy.base.a.b == false) goto L24;
        r2 = System.currentTimeMillis();     // Catch: Exception -> L34 Throwable -> L42
    L24:
        q r6 = this.d;     // Catch: Exception -> L34 Throwable -> L42
        if (r6 == null) goto L27;
        r13 = r6.b(r11, this.a);     // Catch: Exception -> L34 Throwable -> L42
    L27:
        if (r13 != null) goto L30;
        r13 = r11.getConstructor(new Class[]{m.class}).newInstance(new Object[]{this.a});     // Catch: Exception -> L34 Throwable -> L42
    L30:
        if (com.yy.base.a.b == false) goto L32;
        com.yy.base.a.l("ControllerCenter", "create controller time = " + (System.currentTimeMillis() - r2) + " clazz = " + r11, new Object[0]);     // Catch: Exception -> L34 Throwable -> L42
    L32:
        l(r13);     // Catch: Exception -> L34 Throwable -> L42
        this.c.put(r11, r13);     // Catch: Exception -> L34 Throwable -> L42
    L40:
        monitor-exit(r11);     // Catch: Throwable -> L42
        return r13;
    L42:
        th = move-exception;
        throw th;
    L57:
        return r12;
    L8:
        r4 = a.b(r3);
        goto L9
    L45:
        return null;
    }

    private ArrayList<b> i(int r12, boolean r13) {
        ArrayList<b> r0 = new ArrayList();
        Iterator<Map.Entry<Class<? extends b>, a>> r1 = this.b.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L46;
        Map.Entry<Class<? extends b>, a> r2 = r1.next();
        a.C0853a r3 = k(a.b(r2.getValue()), r12);
        if (r3 == null) goto L4;
        if (r3.a != r12) goto L4;
        Class<? extends b> r4 = r2.getKey();
        b r5 = this.c.get(r4);
        if (r5 != null) goto L44;
        if (r13 == false) goto L44;
        if (r3.b != 0) goto L44;
        monitor-enter(r4);
        b r6 = this.c.get(r4);     // Catch: Throwable -> L41
        if (r6 != null) goto L38;
        long r7 = -1;
    L36:
        e = move-exception;
        f0.d("fail to construct controller " + r4, e);     // Catch: Throwable -> L41
        goto L38
    L19:
        if (com.yy.base.a.b == false) goto L21;
        r7 = System.currentTimeMillis();     // Catch: Exception -> L36 Throwable -> L41
    L21:
        q r8 = this.d;     // Catch: Exception -> L36 Throwable -> L41
        if (r8 == null) goto L25;
        r6 = r8.b(r4, this.a);     // Catch: Exception -> L36 Throwable -> L41
    L25:
        if (r6 != null) goto L32;
        if (com.yy.base.a.b == true) goto L30;
        r6 = r4.getConstructor(new Class[]{m.class}).newInstance(new Object[]{this.a});     // Catch: Exception -> L36 Throwable -> L41
        goto L32
    L30:
        throw new IllegalStateException("未静态注册创建Controller，避免反射 ANR， " + r4.getName());     // Catch: Exception -> L36 Throwable -> L41
    L32:
        if (com.yy.base.a.b == false) goto L34;
        com.yy.base.a.l("ControllerCenter", "create controller time = " + (System.currentTimeMillis() - r7) + " clazz = " + r4, new Object[0]);     // Catch: Exception -> L36 Throwable -> L41
    L34:
        this.c.put(r4, r6);     // Catch: Exception -> L36 Throwable -> L41
    L38:
        r5 = r6;
        monitor-exit(r4);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;
    L44:
        if (r5 == null) goto L4;
        r0.add(r5);
        goto L4
    L46:
        return r0;
    }

    private static a.C0853a k(List<a.C0853a> r3, int r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Iterator<a.C0853a> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        a.C0853a r1 = r5.next();
        if (r1.a != r4) goto L7;
        return r1;
    L11:
        return null;
    }

    private void l(b r2) {
        r2.onCreate(this.a);
    }

    private void m(int[] r5, Class<? extends b> r6) {
        monitor-enter(r6);
        com.yy.base.a.n(r5);     // Catch: Throwable -> L20
        boolean r1 = true;
        if (r5.length <= 0) goto L6;
        boolean r0 = true;
    L7:
        f0.a(r0);     // Catch: Throwable -> L20
        if (this.b.containsKey(r6) == true) goto L10;
        a r2 = new a(null);     // Catch: Throwable -> L20
        a.c(r2, g(r5));     // Catch: Throwable -> L20
        this.b.put(r6, r2);     // Catch: Throwable -> L20
    L18:
        monitor-exit(r6);     // Catch: Throwable -> L20
        return;
    L10:
        a r3 = this.b.get(r6);     // Catch: Throwable -> L20
        if (a.a(r3) != null) goto L18;
        if (a.b(r3) != null) goto L17;
        r1 = false;
    L17:
        f0.a(r1);     // Catch: Throwable -> L20
        a.c(r3, g(r5));     // Catch: Throwable -> L20
        goto L18
    L6:
        r0 = false;
    L20:
        th = move-exception;
        throw th;
    }

    private static void o(List<a.C0853a> r3, int r4) {
        if (r3 == null) goto L13;
        Iterator<a.C0853a> r0 = r3.iterator();
    L5:
        if (r0.hasNext() == false) goto L14;
        a.C0853a r1 = r0.next();
        if (r1.a != r4) goto L5;
        r3.remove(r1);
        return;
    L14:
        return;
    }

    @Override // com.yy.framework.core.r
    public <T extends b> void I(List<Class<T>> r3) {
        Iterator<Class<T>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L13;
        Class<T> r0 = r4.next();
        monitor-enter(r0);
        this.b.remove(r0);     // Catch: Throwable -> L10
        this.c.remove(r0);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.s
    public Object a(Message r4, boolean r5) {
        int r0 = r4.what;
        b r2 = h(r0, 1);
        if (r2 != null) goto L5;
        r.a r3 = this.e;
        if (r3 == null) goto L9;
        r3.onMsgHanderNotFind(r0);
    L9:
        b r1 = h(r0, 1);
        if (r1 != null) goto L12;
        return null;
    L12:
        return r1.onMessage(r0, r4, r5);
    L5:
        return r2.onMessage(r0, r4, r5);
    }

    @Override // com.yy.framework.core.r
    public <T extends b> void a0(int[] r2, int[] r3, Class<T> r4, p<T> r5) {
        this.d.a(r4, r5);
        if (r2 != null) goto L5;
    L7:
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.length <= 0) goto L13;
        n(r3, r4);
        return;
    L13:
        return;
    L5:
        if (r2.length <= 0) goto L7;
        m(r2, r4);
        goto L7
    }

    @Override // com.yy.framework.core.s
    public void b(int r2) {
        r.a r0 = this.e;
        if (r0 == null) goto L6;
        r0.onMsgHanderNotFind(r2);
        return;
    }

    @Override // com.yy.framework.core.z.b
    public void c(z r4, y r5) {
        Iterator<b> r6 = i(r5.a, true).iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        b r0 = r6.next();
        z.i().p(r5.a, r0);
        goto L4
    }

    @Override // com.yy.framework.core.s
    public boolean d(int r2) {
        if (h(r2, 1) != null) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.yy.framework.core.o
    public void e(int r4, b r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Class<?> r0 = r5.getClass();
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.b.containsKey(r5.getClass()) == false) goto L9;
        o(a.a(this.b.get(r5.getClass())), r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.framework.core.o
    public void f(int r9, b r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        Class<?> r0 = r10.getClass();
        monitor-enter(r0);
        g r3 = null;
        Object[] r4 = 0;
        if (this.b.containsKey(r10.getClass()) == false) goto L12;
        a r1 = this.b.get(r10.getClass());     // Catch: Throwable -> L16
        int r5 = 1073741823 & r9;     // Catch: Throwable -> L16
        int r11 = r9 & (-1073741824);     // Catch: Throwable -> L16
        if (com.yy.base.a.b == false) goto L11;
        com.yy.base.a.b("ControllerCenter", "registerMessageController id = " + r5 + "  flag = " + r11, new Object[0]);     // Catch: Throwable -> L16
    L11:
        a.a(r1).add(new a.C0853a(r5, r11, r3));     // Catch: Throwable -> L16
    L13:
        this.c.put((Class<? extends b>) r10.getClass(), r10);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L12:
        a r2 = new a(r4 == true ? 1 : 0);     // Catch: Throwable -> L16
        a.c(r2, g(new int[]{r9}));     // Catch: Throwable -> L16
        this.b.put((Class<? extends b>) r10.getClass(), r2);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public boolean j(int r1) {
        return d(r1);
    }

    public void n(int[] r5, Class<? extends b> r6) {
        f0.e(r5);
        boolean r1 = true;
        if (r5.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        f0.a(r0);
        monitor-enter(r6);
    L21:
        th = move-exception;
        throw th;
    L9:
        if (this.b.containsKey(r6) == true) goto L11;
        a r2 = new a(null);     // Catch: Throwable -> L21
        a.d(r2, g(r5));     // Catch: Throwable -> L21
        this.b.put(r6, r2);     // Catch: Throwable -> L21
    L19:
        monitor-exit(r6);     // Catch: Throwable -> L21
        return;
    L11:
        a r3 = this.b.get(r6);     // Catch: Throwable -> L21
        if (a.b(r3) != null) goto L19;
        if (a.a(r3) != null) goto L18;
        r1 = false;
    L18:
        f0.a(r1);     // Catch: Throwable -> L21
        a.d(r3, g(r5));     // Catch: Throwable -> L21
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    public void p(r.a r1) {
        this.e = r1;
    }
}
