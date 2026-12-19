package com.yy.appbase.abtest;

import android.text.TextUtils;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends f {
    private static final Type j = null;
    private static final Type k = null;
    private final Object c;
    private final Map<String, i> d;
    private final AtomicLong e;
    private final CountDownLatch f;
    private final com.yy.base.event.kvo.helper.a g;
    private final Runnable h;
    private final AtomicBoolean i;

    class a extends com.google.gson.reflect.a<Map<String, com.yy.appbase.abtest.oldab.a>> {
        a() {
        }
    }

    class b extends com.google.gson.reflect.a<Map<String, com.yy.appbase.abtest.newab.a>> {
        b() {
        }
    }

    class c implements Runnable {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.q();
        }
    }

    class d implements n {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.abtest.n
        public void a() {
            Iterator r0 = h.d(this.a).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            Map.Entry r1 = (Map.Entry) r0.next();
            h.e(this.a, (String) r1.getKey(), (i) r1.getValue());
            goto L4
        }
    }

    class e implements Runnable {
        final /* synthetic */ h a;

        e(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.f(this.a).set(System.currentTimeMillis());
            String r0 = com.yy.base.utils.json.a.o(h.d(this.a));     // Catch: Exception -> L11
            Object r1 = h.g(this.a);     // Catch: Exception -> L11
            monitor-enter(r1);     // Catch: Exception -> L11
            w1.D0(r0, h.h(this.a));     // Catch: Throwable -> L8
            monitor-exit(r1);     // Catch: Throwable -> L8
        L17:
            return;
        L8:
            th = move-exception;
            throw th;     // Catch: Exception -> L11
        L11:
            e = move-exception;
            com.yy.base.logger.m.e(this.a.a, e);
        }
    }

    static {
        j = new a().getType();
        k = new b().getType();
    }

    public h() {
        this.c = new Object();
        this.d = new ConcurrentHashMap();
        this.e = new AtomicLong(0);
        this.f = new CountDownLatch(1);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.h = new c(this);
        this.i = new AtomicBoolean(false);
        b("NewABDefine");
        p(new d(this));
    }

    public static /* synthetic */ void c(h r0, n r1) {
        r0.l(r1);
    }

    static /* synthetic */ Map d(h r0) {
        return r0.d;
    }

    static /* synthetic */ void e(h r0, String r1, i r2) {
        r0.o(r1, r2);
    }

    static /* synthetic */ AtomicLong f(h r0) {
        return r0.e;
    }

    static /* synthetic */ Object g(h r0) {
        return r0.c;
    }

    static /* synthetic */ String h(h r0) {
        return r0.k();
    }

    private void i() {
        u.Z(this.h);
        Runnable r0 = this.h;
        long r3 = 1000;
        if ((System.currentTimeMillis() - this.e.get()) <= 1000) goto L5;
        r3 = 0;
    L5:
        u.r(r0, r3);
    }

    private String k() {
        return com.yy.base.utils.filestorage.b.l().h() + File.separator + "abtest.txt";
    }

    private /* synthetic */ void l(n r3) {
    L9:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);
        return;
    L3:
        if (this.i.getAndSet(true) == true) goto L5;
        m();     // Catch: Exception -> L9
    L5:
        this.f.await();     // Catch: Exception -> L9
        if (r3 == null) goto L14;
        r3.a();     // Catch: Exception -> L9
        return;
    }

    private void m() {
        Object r0 = this.c;     // Catch: Throwable -> L40 Exception -> L42
        monitor-enter(r0);     // Catch: Throwable -> L40 Exception -> L42
        String r1 = k();     // Catch: Throwable -> L37
        if (w1.l0(r1) == true) goto L11;
        com.yy.base.logger.m.d(this.a, "readConfig path is not exist: %s", new Object[]{r1});     // Catch: Throwable -> L37
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L37
        this.f.countDown();
        return;
    L11:
        if (com.yy.base.g.f == true) goto L13;
    L15:
        Map r2 = (Map) com.yy.base.utils.json.a.h(r1, j);     // Catch: Throwable -> L37
        Map r3 = (Map) com.yy.base.utils.json.a.h(r1, k);     // Catch: Throwable -> L37
        if (com.yy.base.utils.r.g(r2) == true) goto L26;
        Iterator r4 = r2.entrySet().iterator();     // Catch: Throwable -> L37
    L19:
        if (r4.hasNext() == false) goto L26;
        Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Throwable -> L37
        if ((((com.yy.appbase.abtest.oldab.a) r5.getValue()).b() instanceof com.yy.appbase.abtest.c) == false) goto L19;
        if (((com.yy.appbase.abtest.oldab.a) r5.getValue()).b().isValid() == false) goto L19;
        this.d.put((String) r5.getKey(), (i) r5.getValue());     // Catch: Throwable -> L37
    L26:
        if (com.yy.base.utils.r.g(r3) == true) goto L35;
        Iterator r6 = r3.entrySet().iterator();     // Catch: Throwable -> L37
    L29:
        if (r6.hasNext() == false) goto L35;
        Map.Entry r7 = (Map.Entry) r6.next();     // Catch: Throwable -> L37
        if ((((com.yy.appbase.abtest.newab.a) r7.getValue()).d() instanceof com.yy.appbase.abtest.newab.b) == false) goto L29;
        if (((com.yy.appbase.abtest.newab.a) r7.getValue()).d().isValid() == false) goto L29;
        this.d.put((String) r7.getKey(), (i) r7.getValue());     // Catch: Throwable -> L37
    L35:
        monitor-exit(r0);     // Catch: Throwable -> L37
    L44:
        this.f.countDown();
        return;
    L13:
        if (TextUtils.isEmpty(w1.s0(r1)) == false) goto L15;
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40 Exception -> L42
    L42:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        this.f.countDown();
        throw th;
    }

    private void o(String r2, i r3) {
        if (r3 == null) goto L7;
        f.a r4 = this.b.get(r2);
        if (r4 == null) goto L8;
        r4.a().setTest(r3);
        return;
    L8:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.abtest.f
    public void a(@Nullable j<?> r3) {
        super.a(r3);
        if ((r3 instanceof com.yy.base.event.kvo.e) == false) goto L6;
        this.g.e(r3.getTestId(), (com.yy.base.event.kvo.e) r3);
        return;
    }

    public Set<ABConfig<i>> j() {
        HashSet r0 = new HashSet(this.b.size());
        Iterator<Map.Entry<String, f.a>> r1 = this.b.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        f.a r2 = r1.next().getValue();
        if (r2 == null) goto L4;
        j<?> r3 = r2.a();
        if ((r3 instanceof ABConfig) == false) goto L4;
        r0.add((ABConfig) r3);
        goto L4
    L10:
        return r0;
    }

    public void n(@NotNull j<?> r2) {
        if (r2.isValid() == false) goto L6;
        com.yy.appbase.abtest.b.s().x(r2.getTestId());
        return;
    }

    @KvoMethodAnnotation(name = "test", sourceClass = ABConfig.class, thread = 2)
    void onUpdateTest(com.yy.base.event.kvo.b r3) {
        if (r3.i() == false) goto L5;
        return;
    L5:
        ABConfig r4 = (ABConfig) r3.t();
        if (r4 == null) goto L17;
        i r0 = this.d.get(r4.getTestId());
        if (r4.isValid() == false) goto L14;
        i r1 = r4.getTestInner();
        if (r0 != null) goto L12;
    L13:
        this.d.put(r4.getTestId(), r1);
    L15:
        i();
        return;
    L12:
        if (r0.equals(r1) == false) goto L13;
        return;
    L14:
        this.d.remove(r4.getTestId());
        com.yy.yylite.commonbase.hiido.i.G(new String[]{r4.getTestId()});
        goto L15
    }

    public void p(final n r2) {
        u.q(new g(this, r2));
    }

    void q() {
        u.q(new e(this));
    }
}
