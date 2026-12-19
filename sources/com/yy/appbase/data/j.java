package com.yy.appbase.data;

import androidx.annotation.NonNull;
import com.yy.appbase.data.b;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class j<T extends com.yy.appbase.data.b> {
    private static boolean l = true;
    private final ArrayList<T> a;
    private final ArrayList<T> b;
    private final com.yy.base.taskexecutor.j c;
    private final ArrayList<Runnable> d;
    private volatile boolean e;
    private volatile io.objectbox.a<T> f;
    private final HashMap<io.objectbox.reactive.a<Class<T>>, io.objectbox.reactive.d> g;
    private final ArrayList<T> h;
    private final ArrayList<T> i;
    private final com.yy.base.taskexecutor.g j;
    private final com.yy.base.taskexecutor.g k;

    class a implements Runnable {
        final /* synthetic */ l a;
        final /* synthetic */ j b;

        /* JADX INFO: renamed from: com.yy.appbase.data.j$a$a, reason: collision with other inner class name */
        class RunnableC0742a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ a b;

            RunnableC0742a(a r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                l r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        a(j r1, l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();
            ArrayList r1 = j.n(this.b);
            monitor-enter(r1);
            r0.addAll(j.n(this.b));     // Catch: Throwable -> L8
            monitor-exit(r1);     // Catch: Throwable -> L8
            u.W(new RunnableC0742a(this, r0));
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ l b;
        final /* synthetic */ j c;

        class a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ b b;

            a(b r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                l r0 = this.b.b;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        b(j r1, int r2, l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();
            ArrayList r1 = j.n(this.c);
            monitor-enter(r1);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (j.n(this.c).size() <= this.a) goto L10;
            int r2 = j.n(this.c).size() - this.a;     // Catch: Throwable -> L14
        L8:
            if (r2 >= j.n(this.c).size()) goto L11;
            r0.add((com.yy.appbase.data.b) j.n(this.c).get(r2));     // Catch: Throwable -> L14
            r2 = r2 + 1;     // Catch: Throwable -> L14
        L11:
            monitor-exit(r1);     // Catch: Throwable -> L14
            u.W(new a(this, r0));
            return;
        L10:
            r0.addAll(j.n(this.c));     // Catch: Throwable -> L14
            goto L11
        }
    }

    class c implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ l c;
        final /* synthetic */ j d;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c r0 = this.a;
                l r1 = r0.c;
                if (r1 == null) goto L6;
                r1.a(r0.b);
                return;
            }
        }

        c(j r1, ArrayList r2, ArrayList r3, l r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = j.n(this.d);
            monitor-enter(r0);
            j r1 = this.d;     // Catch: Throwable -> L10
            ArrayList r2 = j.k(r1, this.a, j.n(r1));     // Catch: Throwable -> L10
            if (r2 == null) goto L7;
            this.b.addAll(r2);     // Catch: Throwable -> L10
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L10
            u.W(new a(this));
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    class d implements Runnable {
        final /* synthetic */ j a;

        d(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = j.c(this.a);
            monitor-enter(r0);
            j.c(this.a).clear();     // Catch: Throwable -> L44
            monitor-exit(r0);     // Catch: Throwable -> L44
            HashMap r1 = j.d(this.a);
            monitor-enter(r1);
            Iterator r2 = j.d(this.a).values().iterator();     // Catch: Throwable -> L41
        L10:
            if (r2.hasNext() == false) goto L16;
            io.objectbox.reactive.d r3 = (io.objectbox.reactive.d) r2.next();     // Catch: Throwable -> L41
            if (r3 == null) goto L10;
            if (r3.isCanceled() == true) goto L10;
            r3.cancel();     // Catch: Throwable -> L41
            goto L10
        L16:
            j.d(this.a).clear();     // Catch: Throwable -> L41
            monitor-exit(r1);     // Catch: Throwable -> L41
            j.m(this.a, null);
            ArrayList r4 = j.n(this.a);
            monitor-enter(r4);
            j.n(this.a).clear();     // Catch: Throwable -> L38
            monitor-exit(r4);     // Catch: Throwable -> L38
            j.o(this.a, false);
            ArrayList r5 = j.p(this.a);
            monitor-enter(r5);
            j.p(this.a).clear();     // Catch: Throwable -> L35
            monitor-exit(r5);     // Catch: Throwable -> L35
            ArrayList r6 = j.q(this.a);
            monitor-enter(r6);
            j.q(this.a).clear();     // Catch: Throwable -> L32
            monitor-exit(r6);     // Catch: Throwable -> L32
            j.r(this.a).a();
            j.s(this.a).a();
            return;
        L32:
            th = move-exception;
            throw th;
        L35:
            th = move-exception;
            throw th;
        L38:
            th = move-exception;
            throw th;
        L41:
            th = move-exception;
            throw th;
        L44:
            th = move-exception;
            throw th;
        }
    }

    class e implements Runnable {
        final /* synthetic */ j a;

        e(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.t(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ j b;

        f(j r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = j.n(this.b);
            monitor-enter(r0);
            j r1 = this.b;     // Catch: Throwable -> L10
            ArrayList r2 = j.f(r1, this.a, j.n(r1), null, null);     // Catch: Throwable -> L10
            if (r2 == null) goto L7;
            j.n(this.b).removeAll(r2);     // Catch: Throwable -> L10
        L7:
            j.g(this.b, this.a);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    class g implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ j b;

        class a implements Runnable {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.h() == false) goto L16;
                ArrayList r0 = j.q(this.a.b);
                monitor-enter(r0);
            L13:
                th = move-exception;
                throw th;
            L7:
                if (j.q(this.a.b).size() > 0) goto L10;
                monitor-exit(r0);     // Catch: Throwable -> L13
                return;
            L10:
                List r1 = new ArrayList(j.q(this.a.b));     // Catch: Throwable -> L13
                j.q(this.a.b).clear();     // Catch: Throwable -> L13
                monitor-exit(r0);     // Catch: Throwable -> L13
            L17:
                j r2 = this.a.b;
                ArrayList r3 = j.f(r2, r1, j.c(r2), null, null);
                if (r3 == null) goto L20;
                j.c(this.a.b).removeAll(r3);
            L20:
                io.objectbox.a r4 = j.l(this.a.b);
                if (r4 == null) goto L32;
                if (r3 != null) goto L24;
                return;
            L24:
                if (r3.size() <= 0) goto L34;
                r4.u(r3);
                if (com.yy.base.utils.g.e() == true) goto L28;
                return;
            L28:
                if (j.l(this.a.b) == null) goto L36;
                com.yy.base.logger.perf.a.a("DataBox_" + r4 + "_remove", new Object[0]);
                return;
            L36:
                return;
            L34:
                return;
            L32:
                return;
            L16:
                r1 = this.a.a;
                goto L17
            }
        }

        g(j r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.e(this.b).execute(new a(this), 0);
        }
    }

    class h implements l {
        final /* synthetic */ j a;

        h(j r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.size() <= 0) goto L8;
            this.a.A(r2);
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ j a;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j.c(this.a.a).clear();
                io.objectbox.a r0 = j.l(this.a.a);
                if (r0 == null) goto L6;
                r0.w();
                return;
            }
        }

        i(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = j.n(this.a);
            monitor-enter(r0);
            j.n(this.a).clear();     // Catch: Throwable -> L24
            if (j.h() == false) goto L21;
            ArrayList r1 = j.p(this.a);     // Catch: Throwable -> L24
            monitor-enter(r1);     // Catch: Throwable -> L24
            j.p(this.a).clear();     // Catch: Throwable -> L18
            monitor-exit(r1);     // Catch: Throwable -> L18
            ArrayList r2 = j.q(this.a);     // Catch: Throwable -> L24
            monitor-enter(r2);     // Catch: Throwable -> L24
            j.q(this.a).clear();     // Catch: Throwable -> L15
            monitor-exit(r2);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;     // Catch: Throwable -> L24
        L18:
            th = move-exception;
            throw th;     // Catch: Throwable -> L24
        L21:
            j.e(this.a).execute(new a(this), 0);     // Catch: Throwable -> L24
            monitor-exit(r0);     // Catch: Throwable -> L24
            return;
        L24:
            th = move-exception;
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.data.j$j, reason: collision with other inner class name */
    class RunnableC0743j implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ boolean b;
        final /* synthetic */ j c;

        /* JADX INFO: renamed from: com.yy.appbase.data.j$j$a */
        class a implements Runnable {
            final /* synthetic */ RunnableC0743j a;

            a(RunnableC0743j r1) {
                this.a = r1;
            }

            public static /* synthetic */ Object a(com.yy.appbase.data.b r0) {
                return b(r0);
            }

            private static /* synthetic */ Object b(com.yy.appbase.data.b r0) {
                return r0.getIndex();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.h() == false) goto L16;
                ArrayList r0 = j.p(this.a.c);
                monitor-enter(r0);
            L13:
                th = move-exception;
                throw th;
            L7:
                if (j.p(this.a.c).size() > 0) goto L10;
                monitor-exit(r0);     // Catch: Throwable -> L13
                return;
            L10:
                List r1 = new ArrayList(j.p(this.a.c));     // Catch: Throwable -> L13
                j.p(this.a.c).clear();     // Catch: Throwable -> L13
                monitor-exit(r0);     // Catch: Throwable -> L13
            L18:
                if (com.yy.base.utils.g.e() == true) goto L20;
            L22:
                List r2 = r.b(r1, new com.yy.appbase.data.k());
                if (com.yy.base.utils.g.e() == true) goto L25;
            L29:
                int r3 = 12;
                if (r2.size() <= 12) goto L32;
                int r4 = 12;
            L33:
                ArrayList r5 = new ArrayList(r4);
                if (r2.size() > 12) goto L37;
                r3 = r2.size();
            L37:
                ArrayList r6 = new ArrayList(r3);
                j r7 = this.a.c;
                ArrayList r8 = j.f(r7, r2, j.c(r7), r5, r6);
                if (r6.size() <= 0) goto L42;
                RunnableC0743j r9 = this.a;
                if (r9.b == false) goto L42;
                j.c(r9.c).addAll(r6);
            L42:
                j r10 = this.a.c;
                j.i(r10, j.c(r10), r5, r8);
                if (r6.size() > 0) goto L45;
            L52:
                io.objectbox.a r11 = j.l(this.a.c);
                if (r11 != null) goto L55;
                return;
            L55:
                if (this.a.b == false) goto L57;
                ArrayList r12 = new ArrayList(r5.size() + r6.size());
                r12.addAll(r5);
                r12.addAll(r6);
                r11.p(r12);
            L59:
                if (com.yy.base.utils.g.e() == true) goto L61;
                return;
            L61:
                if (j.l(this.a.c) == null) goto L72;
                com.yy.base.logger.perf.a.a("DataBox_" + r11 + "_update", new Object[0]);
                return;
            L72:
                return;
            L57:
                r11.p(r5);
                goto L59
            L45:
                if (this.a.b == false) goto L52;
                Iterator r13 = r6.iterator();
            L48:
                if (r13.hasNext() == false) goto L52;
                com.yy.appbase.data.b r14 = (com.yy.appbase.data.b) r13.next();
                if (r14 == null) goto L48;
                r14.setId(0);
                goto L48
            L32:
                r4 = r2.size();
                goto L33
            L25:
                if (r1.size() == r2.size()) goto L29;
                if (r2.size() <= 0) goto L29;
                com.yy.base.logger.m.l("MyBox", "命中重复数据去重:%s, 源size:%d, 去重后size:%d", new Object[]{r2.get(0), Integer.valueOf(r1.size()), Integer.valueOf(r2.size())});
                goto L29
            L20:
                if (r1.size() <= 0) goto L22;
                com.yy.base.logger.m.l("MyBox_UseAggregateWrite", "聚合更新缓存的items：%d, %s", new Object[]{Integer.valueOf(r1.size()), r1.get(0)});
                goto L22
            L16:
                r1 = this.a.a;
                goto L18
            }
        }

        RunnableC0743j(j r1, List r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.e(this.c).execute(new a(this), 0);
        }
    }

    class k implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ boolean b;
        final /* synthetic */ j c;

        k(j r1, ArrayList r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = j.n(this.c);
            monitor-enter(r0);
            int r3 = 12;
            if (this.a.size() <= 12) goto L7;
            int r2 = 12;
        L8:
            ArrayList r1 = new ArrayList(r2);     // Catch: Throwable -> L20
            if (this.a.size() > 12) goto L12;
            r3 = this.a.size();     // Catch: Throwable -> L20
        L12:
            ArrayList r4 = new ArrayList(r3);     // Catch: Throwable -> L20
            j r5 = this.c;     // Catch: Throwable -> L20
            ArrayList r6 = j.f(r5, this.a, j.n(r5), r1, r4);     // Catch: Throwable -> L20
            j r7 = this.c;     // Catch: Throwable -> L20
            j.i(r7, j.n(r7), r1, r6);     // Catch: Throwable -> L20
            if (r4.size() > 0) goto L15;
        L17:
            j.j(this.c, this.a, this.b);     // Catch: Throwable -> L20
            monitor-exit(r0);     // Catch: Throwable -> L20
            return;
        L15:
            if (this.b == false) goto L17;
            j.n(this.c).addAll(r4);     // Catch: Throwable -> L20
            goto L17
        L7:
            r2 = this.a.size();     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            throw th;
        }
    }

    public interface l<T> {
        void a(ArrayList<T> r1);
    }

    static {
    }

    public j(io.objectbox.a<T> r5) {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = u.k();
        this.d = new ArrayList();
        this.e = false;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = u.h(2000, false);
        this.k = u.h(2000, false);
        this.f = r5;
        this.g = new HashMap();
        M();
    }

    private void B(List<T> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() > 0) goto L7;
        return;
    L7:
        if (l == false) goto L37;
        ArrayList<T> r0 = this.i;
        monitor-enter(r0);
    L34:
        th = move-exception;
        throw th;
    L11:
        if (com.yy.base.utils.g.e() == true) goto L13;
    L15:
        ArrayList<T> r1 = D(r7, this.i, null, null);     // Catch: Throwable -> L34
        if (r1 != null) goto L18;
    L20:
        this.i.addAll(r7);     // Catch: Throwable -> L34
        monitor-exit(r0);     // Catch: Throwable -> L34
        ArrayList<T> r2 = this.h;
        monitor-enter(r2);
        ArrayList<T> r3 = D(r7, this.h, null, null);     // Catch: Throwable -> L31
        if (r3 != null) goto L27;
    L29:
        monitor-exit(r2);     // Catch: Throwable -> L31
        goto L37
    L27:
        if (r3.size() <= 0) goto L29;
        this.h.removeAll(r3);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    L18:
        if (r1.size() <= 0) goto L20;
        this.i.removeAll(r1);     // Catch: Throwable -> L34
        goto L20
    L13:
        if (this.i.size() <= 0) goto L15;
        com.yy.base.logger.m.l("MyBox_UseAggregateWrite", "命中聚合删除：%d, %s", new Object[]{Integer.valueOf(r7.size()), r7.get(0)});     // Catch: Throwable -> L34
    L37:
        g r4 = new g(this, r7);
        if (l == false) goto L40;
        this.k.execute(r4);
        return;
    L40:
        r4.run();
    }

    private void C(Runnable r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.e == false) goto L7;
        r3.run();
        return;
    L7:
        ArrayList<Runnable> r0 = this.d;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L10:
        if (this.e == false) goto L12;
        r3.run();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        this.d.add(r3);     // Catch: Throwable -> L15
        goto L13
    }

    private ArrayList<T> D(List<T> r20, List<T> r21, List<T> r22, List<T> r23) {
        if (r20 == null) goto L64;
        if (r20.size() <= 0) goto L64;
        if (r21 != null) goto L9;
    L59:
        if (r23 == null) goto L62;
        r23.addAll(r20);
    L62:
        return new ArrayList(0);
    L9:
        if (r21.size() <= 0) goto L59;
        ArrayList<T> r4 = new ArrayList();
        Iterator<T> r0 = r20.iterator();
        byte r5 = -1;
        byte r6 = -1;
    L13:
        if (r0.hasNext() == false) goto L58;
        T r7 = r0.next();
        if (r7 == null) goto L13;
        T r8 = null;
        Object r9 = r7.getIndex();
        if (r6 == r5) goto L20;
        if (r6 == 1) goto L25;
    L27:
        long r13 = Long.MIN_VALUE;
    L28:
        Iterator<T> r10 = r21.iterator();
    L30:
        if (r10.hasNext() == false) goto L51;
        T r15 = r10.next();
        if (r15 == null) goto L30;
        if (r7 == r15) goto L49;
        if (r13 != Long.MIN_VALUE) goto L39;
    L43:
        if (r9 != null) goto L45;
    L46:
        if (r9 != null) goto L30;
        if (r15.getIndex() != null) goto L30;
    L45:
        if (r9.equals(r15.getIndex()) == true) goto L49;
    L39:
        if (r15.getLongIndex() == Long.MIN_VALUE) goto L43;
        if (r15.getLongIndex() != r13) goto L30;
    L49:
        r8 = r15;
    L51:
        if (r8 == null) goto L55;
        r4.add(r8);
        if (r22 == null) goto L57;
        r22.add(r7);
    L57:
        r5 = -1;
        goto L13
    L55:
        if (r23 == null) goto L57;
        r23.add(r7);
        goto L57
    L25:
        if ((r9 instanceof Long) == false) goto L27;
        r13 = ((Long) r9).longValue();
        goto L28
    L20:
        if ((r9 instanceof Long) == false) goto L22;
        r13 = ((Long) r9).longValue();
        r6 = 1;
        goto L28
    L22:
        r13 = Long.MIN_VALUE;
        r6 = 0;
        goto L28
    L58:
        return r4;
    L64:
        return new ArrayList(0);
    }

    private ArrayList<T> E(List<? extends Object> r16, List<T> r17) {
        if (r16 == null) goto L48;
        if (r16.size() <= 0) goto L48;
        if (r17 == null) goto L48;
        if (r17.size() <= 0) goto L48;
        ArrayList<T> r1 = new ArrayList();
        Iterator<? extends Object> r2 = r16.iterator();
        byte r4 = -1;
    L12:
        if (r2.hasNext() == false) goto L46;
        Object r5 = r2.next();
        if (r5 == null) goto L12;
        if (r4 == (-1)) goto L19;
        if (r4 == 1) goto L24;
    L26:
        long r9 = Long.MIN_VALUE;
    L27:
        Iterator<T> r6 = r17.iterator();
    L29:
        if (r6.hasNext() == false) goto L12;
        T r11 = r6.next();
        if (r11 == null) goto L29;
        if (r9 == Long.MIN_VALUE) goto L41;
        if (r11.getLongIndex() == Long.MIN_VALUE) goto L41;
        if (r11.getLongIndex() != r9) goto L29;
    L42:
        r1.add(r11);
    L41:
        if (r5 == r11.getIndex()) goto L42;
        if (r5.equals(r11.getIndex()) == false) goto L29;
    L24:
        if ((r5 instanceof Long) == false) goto L26;
        r9 = ((Long) r5).longValue();
        goto L27
    L19:
        if ((r5 instanceof Long) == false) goto L21;
        r9 = ((Long) r5).longValue();
        r4 = 1;
        goto L27
    L21:
        r9 = Long.MIN_VALUE;
        r4 = 0;
        goto L27
    L46:
        return r1;
    L48:
        return new ArrayList(0);
    }

    private ArrayList<T> L(List<? extends Object> r7, l r8) {
        if (r7 != null) goto L5;
    L20:
        return null;
    L5:
        if (r7.size() == 0) goto L20;
        int r2 = 12;
        if (com.yy.base.utils.g.e() == false) goto L14;
        com.yy.base.monitor.c.a r3 = com.yy.base.monitor.c.a;
        if (r8 == null) goto L12;
        String r4 = "getTheItems_" + r8.getClass().getSimpleName();
    L13:
        r3.c(11, 12, r4, null).f();
        goto L14
    L12:
        r4 = "getTheItems";
    L14:
        ArrayList r0 = new ArrayList(r7);
        if (r0.size() > 12) goto L18;
        r2 = r0.size();
    L18:
        ArrayList<T> r9 = new ArrayList(r2);
        C(new c(this, r0, r9, r8));
        return r9;
    }

    private /* synthetic */ void N(Class r2, boolean r3, io.objectbox.reactive.a r4) {
        io.objectbox.a<T> r0 = this.f;
        if (r0 != null) goto L9;
        com.yy.base.logger.m.d("MyBox", "request subscribe for " + r2 + ", but box is destroyed!! ", new Object[0]);
        if (com.yy.base.g.f == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("box is destroyed!!");
    L9:
        io.objectbox.reactive.k r5 = r0.j().j0(r2);
        if (r3 == true) goto L12;
        r5.g();
    L12:
        io.objectbox.reactive.d r6 = r5.f(io.objectbox.android.c.c()).e(r4);
        HashMap<io.objectbox.reactive.a<Class<T>>, io.objectbox.reactive.d> r7 = this.g;
        monitor-enter(r7);
        io.objectbox.reactive.d r8 = this.g.put(r4, r6);     // Catch: Throwable -> L21
        if (r8 != null) goto L17;
    L19:
        monitor-exit(r7);     // Catch: Throwable -> L21
        return;
    L17:
        if (r6.isCanceled() == true) goto L19;
        r8.cancel();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void O(Class r3, io.objectbox.reactive.a r4) {
        if (this.f != null) goto L6;
        com.yy.base.logger.m.w("MyBox", "request unsubscribe for " + r3 + ", but box is destroyed!! ", new Object[0]);
        return;
    L6:
        HashMap<io.objectbox.reactive.a<Class<T>>, io.objectbox.reactive.d> r5 = this.g;
        monitor-enter(r5);
        io.objectbox.reactive.d r6 = this.g.remove(r4);     // Catch: Throwable -> L15
        if (r6 != null) goto L11;
    L13:
        monitor-exit(r5);     // Catch: Throwable -> L15
        return;
    L11:
        if (r6.isCanceled() == true) goto L13;
        r6.cancel();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private void P() {
        if (com.yy.base.utils.g.e() == true) goto L5;
    L7:
        List<T> r0 = null;
        if (this.f == null) goto L10;
        r0 = this.f.f();
    L10:
        y(r0);
        ArrayList<T> r1 = this.b;
        monitor-enter(r1);
        if (r0 != null) goto L37;
    L16:
        ArrayList<Runnable> r2 = this.d;     // Catch: Throwable -> L32
        monitor-enter(r2);     // Catch: Throwable -> L32
    L29:
        th = move-exception;
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    L19:
        if (this.d.size() <= 0) goto L25;
        Iterator<Runnable> r3 = this.d.iterator();     // Catch: Throwable -> L29
    L22:
        if (r3.hasNext() == false) goto L24;
        r3.next().run();     // Catch: Throwable -> L29
        goto L22
    L24:
        this.d.clear();     // Catch: Throwable -> L29
    L25:
        this.e = true;     // Catch: Throwable -> L29
        monitor-exit(r2);     // Catch: Throwable -> L29
        monitor-exit(r1);     // Catch: Throwable -> L32
        return;
    L37:
        if (r0.size() <= 0) goto L16;
        this.a.addAll(r0);     // Catch: Throwable -> L32
        this.b.addAll(r0);     // Catch: Throwable -> L32
        goto L16
    L5:
        if (this.f == null) goto L7;
        com.yy.base.logger.perf.a.a("DataBox_" + this.f + "_load", new Object[0]);
        goto L7
    }

    public static void R(boolean r0) {
        l = r0;
    }

    private void W(ArrayList<T> r7, ArrayList<T> r8, ArrayList<T> r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() <= 0) goto L20;
        int r0 = 0;
    L7:
        if (r0 >= r8.size()) goto L21;
        T r1 = r8.get(r0);
        T r2 = r9.get(r0);
        if (r1 == r2) goto L14;
        int r3 = r7.indexOf(r2);
        if (r3 < 0) goto L14;
        r1.setId(r2.getId());
        r7.remove(r2);
        r7.add(r3, r1);
    L14:
        r0 = r0 + 1;
        goto L7
    L21:
        return;
    }

    private void Y(List<T> r7, boolean r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() > 0) goto L7;
        return;
    L7:
        if (l == false) goto L44;
        ArrayList<T> r0 = this.h;
        monitor-enter(r0);
    L41:
        th = move-exception;
        throw th;
    L11:
        if (com.yy.base.utils.g.e() == true) goto L13;
    L15:
        int r3 = 12;
        if (r7.size() <= 12) goto L18;
        int r2 = 12;
    L19:
        ArrayList<T> r1 = new ArrayList(r2);     // Catch: Throwable -> L41
        if (r7.size() > 12) goto L23;
        r3 = r7.size();     // Catch: Throwable -> L41
    L23:
        ArrayList r4 = new ArrayList(r3);     // Catch: Throwable -> L41
        ArrayList<T> r5 = D(r7, this.h, r1, r4);     // Catch: Throwable -> L41
        if (r4.size() <= 0) goto L26;
        this.h.addAll(r4);     // Catch: Throwable -> L41
    L26:
        W(this.h, r1, r5);     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        ArrayList<T> r6 = this.i;
        monitor-enter(r6);
        if (r8 == true) goto L49;
    L36:
        monitor-exit(r6);     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    L49:
        ArrayList<T> r9 = D(r7, this.i, null, null);     // Catch: Throwable -> L38
        if (r9 == null) goto L36;
        if (r9.size() <= 0) goto L36;
        this.i.removeAll(r9);     // Catch: Throwable -> L38
        goto L36
    L18:
        r2 = r7.size();     // Catch: Throwable -> L41
        goto L19
    L13:
        if (this.h.size() <= 0) goto L15;
        com.yy.base.logger.m.l("MyBox_UseAggregateWrite", "命中聚合更新：%d, %s", new Object[]{Integer.valueOf(r7.size()), r7.get(0)});     // Catch: Throwable -> L41
    L44:
        RunnableC0743j r10 = new RunnableC0743j(this, r7, r8);
        if (l == false) goto L47;
        this.j.execute(r10);
        return;
    L47:
        r10.run();
    }

    public static /* synthetic */ void a(j r0, Class r1, io.objectbox.reactive.a r2) {
        r0.O(r1, r2);
    }

    public static /* synthetic */ void b(j r0, Class r1, boolean r2, io.objectbox.reactive.a r3) {
        r0.N(r1, r2, r3);
    }

    static /* synthetic */ ArrayList c(j r0) {
        return r0.a;
    }

    static /* synthetic */ HashMap d(j r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.base.taskexecutor.j e(j r0) {
        return r0.c;
    }

    static /* synthetic */ ArrayList f(j r0, List r1, List r2, List r3, List r4) {
        return r0.D(r1, r2, r3, r4);
    }

    static /* synthetic */ void g(j r0, List r1) {
        r0.B(r1);
    }

    static /* synthetic */ boolean h() {
        return l;
    }

    static /* synthetic */ void i(j r0, ArrayList r1, ArrayList r2, ArrayList r3) {
        r0.W(r1, r2, r3);
    }

    static /* synthetic */ void j(j r0, List r1, boolean r2) {
        r0.Y(r1, r2);
    }

    static /* synthetic */ ArrayList k(j r0, List r1, List r2) {
        return r0.E(r1, r2);
    }

    static /* synthetic */ io.objectbox.a l(j r0) {
        return r0.f;
    }

    static /* synthetic */ io.objectbox.a m(j r0, io.objectbox.a r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ ArrayList n(j r0) {
        return r0.b;
    }

    static /* synthetic */ boolean o(j r0, boolean r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ ArrayList p(j r0) {
        return r0.h;
    }

    static /* synthetic */ ArrayList q(j r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.base.taskexecutor.g r(j r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.base.taskexecutor.g s(j r0) {
        return r0.k;
    }

    static /* synthetic */ void t(j r0) {
        r0.P();
    }

    private void y(List<T> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() <= 0) goto L58;
        T r1 = r7.get(0);
        if (r1 != null) goto L8;
        return;
    L8:
        int r2 = r1.getMaxStoreNum();
        if (r7.size() > r2) goto L11;
        return;
    L11:
        int r3 = r7.size() - r2;
        ArrayList r4 = new ArrayList(r3);
        Iterator<T> r5 = r7.iterator();
    L13:
        if (r5.hasNext() == false) goto L20;
        T r6 = r5.next();
        if (r3 <= 0) goto L20;
        if (r6.canDelete() == false) goto L13;
        r4.add(r6);
        r3 = r3 - 1;
    L20:
        if (r3 <= 0) goto L30;
        Iterator<T> r8 = r7.iterator();
    L23:
        if (r8.hasNext() == false) goto L30;
        T r9 = r8.next();
        if (r3 <= 0) goto L30;
        if (r9.canDelete() == true) goto L23;
        r4.add(r9);
        r3 = r3 - 1;
    L30:
        Iterator r10 = r4.iterator();
    L32:
        if (r10.hasNext() == false) goto L35;
        r7.remove((com.yy.appbase.data.b) r10.next());
        goto L32
    L35:
        if (this.f != null) goto L37;
        return;
    L37:
        if (r4.size() <= 0) goto L60;
        com.yy.base.logger.m.l("MyBox", "deleteIfExceed itemsToDelete.size()=%d", new Object[]{Integer.valueOf(r4.size())});
        this.f.u(r4);
        if (com.yy.base.utils.g.e() == true) goto L41;
        return;
    L41:
        if (this.f == null) goto L62;
        com.yy.base.logger.perf.a.a("DataBox_" + this.f + "_remove", new Object[0]);
        return;
    L62:
        return;
    L60:
        return;
    }

    public void A(List<T> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.size() > 0) goto L7;
        return;
    L7:
        if (com.yy.base.utils.g.e() == true) goto L9;
    L11:
        C(new f(this, new ArrayList(r6)));
        return;
    L9:
        if (r6.get(0) == null) goto L11;
        com.yy.base.monitor.c.a.c(11, 4, r6.get(0).getClass().getSimpleName() + "_deleteItems", null).f();
        goto L11
    }

    public void F(l<T> r6) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        if (r6 == null) goto L6;
        com.yy.base.monitor.c.a.c(11, 10, "getAll_" + r6.getClass().getSimpleName(), null).f();
    L6:
        C(new a(this, r6));
    }

    public List<T> G() {
        return new ArrayList(this.b);
    }

    public void H(Object r3, l r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList(1);
        r0.add(r3);
        I(r0, r4);
    }

    public void I(List<? extends Object> r2, l r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.size() == 0) goto L9;
        L(r2, r3);
        return;
    }

    public ArrayList<T> J(List<? extends Object> r3) {
        if (r3 != null) goto L5;
    L9:
        return null;
    L5:
        if (r3.size() <= 0) goto L9;
        return L(r3, null);
    }

    public void K(l r5, int r6) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        if (r5 == null) goto L6;
        com.yy.base.monitor.c.a.c(11, 11, "getRecent_" + r5.getClass().getSimpleName(), null).f();
    L6:
        C(new b(this, r6, r5));
    }

    public void M() {
        this.c.execute(new e(this), 0);
    }

    public void Q() {
        this.c.execute(new d(this), 0);
    }

    public void S(@NonNull final Class<T> r6, final boolean r7, @NonNull final io.objectbox.reactive.a<Class<T>> r8) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        if (r6 == null) goto L6;
        com.yy.base.monitor.c.a.c(11, 2, r6.getClass().getSimpleName() + "_subscribe", null).f();
    L6:
        C(new com.yy.appbase.data.i(this, r6, r7, r8));
    }

    public void T(@NonNull final Class<T> r6, @NonNull final io.objectbox.reactive.a<Class<T>> r7) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        if (r6 == null) goto L6;
        com.yy.base.monitor.c.a.c(11, 3, r6.getClass().getSimpleName() + "_unsubscribe", null).f();
    L6:
        C(new com.yy.appbase.data.h(this, r6, r7));
    }

    public void U(T r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList(1);
        r0.add(r3);
        V(r0, r4);
    }

    public void V(List<T> r1, boolean r2) {
        X(r1, r2);
    }

    public void X(List<T> r6, boolean r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.size() == 0) goto L17;
        ArrayList r0 = new ArrayList(r6);
        if (r0.size() != 0) goto L10;
        return;
    L10:
        if (com.yy.base.utils.g.e() == true) goto L12;
    L14:
        C(new k(this, r0, r7));
        return;
    L12:
        if (r0.get(0) == null) goto L14;
        com.yy.base.monitor.c.a.c(11, 1, ((com.yy.appbase.data.b) r0.get(0)).getClass().getSimpleName() + "_updateItems", null).f();
        goto L14
    }

    public void u(T r2) {
        U(r2, true);
    }

    public void v(List<T> r2) {
        V(r2, true);
    }

    public void w() {
        C(new i(this));
    }

    public void x(List<? extends Object> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.size() > 0) goto L7;
        return;
    L7:
        if (com.yy.base.utils.g.e() == false) goto L9;
        com.yy.base.monitor.c.a.c(11, 5, "deleteByIndexs", null).f();
    L9:
        I(r6, new h(this));
    }

    public void z(T r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList(1);
        r0.add(r3);
        A(r0);
    }
}
