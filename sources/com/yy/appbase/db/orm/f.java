package com.yy.appbase.db.orm;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.appbase.db.orm.wrapper.QueryFunction;
import com.yy.base.logger.m;
import io.objectbox.BoxStore;
import io.objectbox.Property;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class f<T extends KvoDbBean> {

    @NonNull
    private final String a;

    @NonNull
    protected final BoxStore b;

    @NonNull
    protected final io.objectbox.a<T> c;

    @Nullable
    protected final Property<T> d;

    @Nullable
    protected final Field e;

    @Nullable
    private final com.yy.appbase.db.orm.wrapper.b<T> f;
    private final QueryFunction g;
    private volatile boolean h;
    private final HashSet<T> i;
    private final Object j;

    class a implements Runnable {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = f.d(this.a);
            monitor-enter(r0);
            ArrayList r1 = new ArrayList(f.e(this.a));     // Catch: Throwable -> L8
            f.e(this.a).clear();     // Catch: Throwable -> L8
            f.f(this.a, false);     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            f.g(this.a, r1);
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    public f(@NonNull g<T> r3) {
        this.i = new HashSet();
        this.j = new byte[0];
        this.a = "JTableInfo_" + r3.b.getSimpleName();
        BoxStore r0 = r3.a;
        this.b = r0;
        this.c = r0.d(r3.b);
        this.d = r3.c;
        Field r4 = h();
        this.e = r4;
        this.g = j();
        this.f = i();
        if (r4.isAccessible() == true) goto L6;
        r4.setAccessible(true);
        return;
    }

    public static /* synthetic */ void a(f r0, Collection r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void b(f r0, Collection r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void c(f r0, Collection r1) {
        r0.p(r1);
    }

    static /* synthetic */ Object d(f r0) {
        return r0.j;
    }

    static /* synthetic */ HashSet e(f r0) {
        return r0.i;
    }

    static /* synthetic */ boolean f(f r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void g(f r0, Collection r1) {
        r0.l(r1);
    }

    private Field h() {
    L8:
        e = move-exception;
        m.d(this.a, "build primary field error: " + Log.getStackTraceString(e), new Object[0]);
        return null;
    L4:
        if (this.d != null) goto L6;
        return null;
    L6:
        return this.c.g().getDeclaredField(this.d.name);
    }

    private com.yy.appbase.db.orm.wrapper.b<T> i() {
        if (this.d != null) goto L7;
        return null;
    L7:
        return q().b(this.d, this.g.defaultValue).a();
    }

    private QueryFunction j() {
        if (this.d != null) goto L7;
        return null;
    L7:
        return QueryFunction.getFunction(this.e.getType());
    }

    private void l(@NonNull final Collection<T> r6) {
        m.l(this.a, "doSave size: " + r6.size(), new Object[0]);
        if (r6.isEmpty() == false) goto L24;
        return;
    L24:
    L9:
        th = move-exception;
        m.d(this.a, "doSave no primary key: " + Log.getStackTraceString(th), new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L21;
    L22:
        this.b.g0(new c(this, r6));     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        m.d(this.a, "doSave runInTx: " + Log.getStackTraceString(th), new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L19;
        return;
    L19:
        throw new RuntimeException(this.a + " doSave runInTx error");
    L21:
        throw new RuntimeException(this.a + " doSave error");
    L6:
        if (this.d != null) goto L22;
        this.c.p(r6);     // Catch: Throwable -> L9
    }

    private /* synthetic */ void n(Collection r9) {
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L15
        Iterator r10 = r9.iterator();     // Catch: Throwable -> L15
    L5:
        if (r10.hasNext() == false) goto L13;
        KvoDbBean r2 = (KvoDbBean) r10.next();     // Catch: Throwable -> L15
        if (r2.id == 0) goto L8;
        r1.add(r2);     // Catch: Throwable -> L15
        goto L5
    L8:
        KvoDbBean r3 = r(this.e.get(r2));     // Catch: Throwable -> L15
        if (r3 != null) goto L10;
        m.d(this.a, "delete collection but no id : " + r2, new Object[0]);     // Catch: Throwable -> L15
        goto L5
    L10:
        r1.add(r3);     // Catch: Throwable -> L15
        goto L5
    L13:
        this.c.u(r1);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        m.d(this.a, "delete collection: " + Log.getStackTraceString(th), new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L20;
        return;
    L20:
        throw new RuntimeException(this.a + " delete collection error");
    }

    private /* synthetic */ void o(final Collection r6) {
    L7:
        th = move-exception;
        m.d(this.a, "delete collection no primary key : " + Log.getStackTraceString(th), new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L19;
    L20:
        this.b.g0(new e(this, r6));     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        m.d(this.a, "delete collection runInTx: " + Log.getStackTraceString(th), new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L17;
        return;
    L17:
        throw new RuntimeException(this.a + " delete collection runInTx error");
    L19:
        throw new RuntimeException(this.a + " delete collection no primary key error");
    L4:
        if (this.d != null) goto L20;
        this.c.u(r6);     // Catch: Throwable -> L7
    }

    private /* synthetic */ void p(Collection r9) {
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L12
        Iterator r1 = r9.iterator();     // Catch: Throwable -> L12
    L4:
        if (r1.hasNext() == false) goto L10;
        KvoDbBean r2 = (KvoDbBean) r1.next();     // Catch: Throwable -> L12
        if (r2.id != 0) goto L4;
        KvoDbBean r3 = r(this.e.get(r2));     // Catch: Throwable -> L12
        if (r3 == null) goto L4;
        r0.add(r3);     // Catch: Throwable -> L12
        goto L4
    L10:
        this.c.u(r0);     // Catch: Throwable -> L12
        this.c.p(r9);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        m.d(this.a, "doSave : " + Log.getStackTraceString(th), new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L17;
        return;
    L17:
        throw new RuntimeException(this.a + " doSave error");
    }

    private T r(@NonNull Object r4) {
        return (T) this.f.d(this.g, this.d, r4).c();
    }

    private void u(@NonNull Collection<T> r4) {
        m.l(this.a, "scheduleSave size: " + r4.size(), new Object[0]);
        Object r0 = this.j;
        monitor-enter(r0);
        this.i.addAll(r4);     // Catch: Throwable -> L12
        if (this.h == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L8:
        this.h = true;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        com.yy.base.thread.c.f(3, new a(this), 700);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void k(@NonNull final Collection<T> r4) {
        m.l(this.a, "delete datas size: " + r4.size(), new Object[0]);
        com.yy.base.thread.c.b(3, new d(this, r4));
    }

    @Nullable
    public T m(@NonNull Object r1) {
        return (T) r(r1);
    }

    public com.yy.appbase.db.orm.wrapper.a<T> q() {
        return new com.yy.appbase.db.orm.wrapper.a(this.c);
    }

    public void s(@NonNull T r1) {
        u(Collections.singletonList(r1));
    }

    public void t(@NonNull Collection<T> r1) {
        u(r1);
    }
}
