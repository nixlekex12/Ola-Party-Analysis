package com.yy.hiyo.mixmodule.discover;

import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.s;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class h {
    private static final Object a = null;
    private static final Type b = null;

    class a extends com.google.gson.reflect.a<List<com.yy.hiyo.mixmodule.discover.bean.e>> {
        a() {
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;

        b(List r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = h.a();
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (this.a.size() <= 50) goto L8;
            String r1 = h.b();     // Catch: Throwable -> L11
            List r2 = this.a.subList(0, 50);     // Catch: Throwable -> L11
            Type r3 = h.c();     // Catch: Throwable -> L11
        L7:
            com.yy.base.utils.json.a.q(r1, r2, r3);     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L8:
            r1 = h.b();     // Catch: Throwable -> L11
            r2 = this.a;     // Catch: Throwable -> L11
            r3 = h.c();     // Catch: Throwable -> L11
            goto L7
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.hiyo.mixmodule.discover.e a;

        c(com.yy.hiyo.mixmodule.discover.e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = h.b();
            Object r1 = h.a();
            monitor-enter(r1);
        L14:
            e = move-exception;
            m.c("StorageRecommend", "read recommend cache is failed.", e, new Object[0]);     // Catch: Throwable -> L12
            h.d(this.a, null);     // Catch: Throwable -> L12
        L16:
            monitor-exit(r1);     // Catch: Throwable -> L12
            return;
        L6:
            if (s.m(r0) == true) goto L10;
            m.d("StorageRecommend", "readCache path is not exist: %s", new Object[]{r0});     // Catch: Throwable -> L12 Exception -> L14
            h.d(this.a, null);     // Catch: Throwable -> L12 Exception -> L14
            monitor-exit(r1);     // Catch: Throwable -> L12
            return;
        L10:
            List r2 = (List) com.yy.base.utils.json.a.h(r0, h.c());     // Catch: Throwable -> L12 Exception -> L14
            h.e(r2);     // Catch: Throwable -> L12 Exception -> L14
            m.o();     // Catch: Throwable -> L12 Exception -> L14
            h.d(this.a, r2);     // Catch: Throwable -> L12 Exception -> L14
        L12:
            th = move-exception;
            throw th;
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = h.a();
            monitor-enter(r0);
            s.e(h.b());     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.hiyo.mixmodule.discover.e a;
        final /* synthetic */ List b;

        e(com.yy.hiyo.mixmodule.discover.e r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Ri(this.b);
        }
    }

    static {
        a = new Object();
        b = new a().getType();
    }

    static /* synthetic */ Object a() {
        return a;
    }

    static /* synthetic */ String b() {
        return h();
    }

    static /* synthetic */ Type c() {
        return b;
    }

    static /* synthetic */ void d(com.yy.hiyo.mixmodule.discover.e r0, List r1) {
        i(r0, r1);
    }

    static /* synthetic */ void e(List r0) {
        g(r0);
    }

    public static void f() {
        m.l("StorageRecommend", "onLoginOut clear discover cache", new Object[0]);
        u.q(new d());
    }

    private static void g(List<com.yy.hiyo.mixmodule.discover.bean.e> r2) {
        if (r.f(r2) == false) goto L6;
        return;
    L6:
        if (com.yy.location.d.d() == true) goto L13;
        Iterator<com.yy.hiyo.mixmodule.discover.bean.e> r3 = r2.iterator();
    L9:
        if (r3.hasNext() == false) goto L19;
        if (r3.next().g() != 2) goto L9;
        r3.remove();
        goto L9
    L19:
        return;
    }

    private static String h() {
        return com.yy.base.utils.filestorage.b.l().h() + File.separator + "recommend_cache.txt";
    }

    private static void i(com.yy.hiyo.mixmodule.discover.e r1, List<com.yy.hiyo.mixmodule.discover.bean.e> r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.Ri(r2);
        return;
    L7:
        u.W(new e(r1, r2));
    }

    @Nullable
    public static void j(com.yy.hiyo.mixmodule.discover.e r1) {
        u.q(new c(r1));
    }

    public static void k(List<com.yy.hiyo.mixmodule.discover.bean.e> r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        u.q(new b(new ArrayList(r1)));
    }
}
