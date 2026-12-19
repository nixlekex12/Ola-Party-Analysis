package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes10.dex */
@ThreadSafe
public class a<T> {
    private final BoxStore a;
    private final Class<T> b;
    final ThreadLocal<Cursor<T>> c;
    private final ThreadLocal<Cursor<T>> d;
    private final io.objectbox.internal.c<T> e;

    a(BoxStore r2, Class<T> r3) {
        this.c = new ThreadLocal();
        this.d = new ThreadLocal();
        this.a = r2;
        this.b = r3;
        this.e = r2.C(r3).getIdGetter();
    }

    public void a() {
        Cursor<T> r0 = this.d.get();
        if (r0 == null) goto L6;
        r0.close();
        r0.m().close();
        this.d.remove();
        return;
    }

    void b(Cursor<T> r2) {
        if (this.c.get() != null) goto L6;
        r2.close();
        r2.m().c();
        return;
    }

    public T c(long r2) {
        Cursor<T> r0 = i();
        T r3 = r0.e(r2);     // Catch: Throwable -> L6
        s(r0);
        return r3;
    L6:
        th = move-exception;
        s(r0);
        throw th;
    }

    public List<T> d(Iterable<Long> r5) {
        ArrayList r0 = new ArrayList();
        Cursor<T> r1 = i();
        Iterator<Long> r6 = r5.iterator();     // Catch: Throwable -> L12
    L5:
        if (r6.hasNext() == false) goto L10;
        T r2 = r1.e(r6.next().longValue());     // Catch: Throwable -> L12
        if (r2 == null) goto L5;
        r0.add(r2);     // Catch: Throwable -> L12
        goto L5
    L10:
        s(r1);
        return r0;
    L12:
        th = move-exception;
        s(r1);
        throw th;
    }

    Cursor<T> e() {
        Transaction r0 = this.a.q.get();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.isClosed() == true) goto L13;
        Cursor<T> r1 = this.c.get();
        if (r1 != null) goto L9;
    L10:
        Cursor<T> r2 = r0.d(this.b);
        this.c.set(r2);
        return r2;
    L9:
        if (r1.m().isClosed() == true) goto L10;
        return r1;
    L13:
        throw new IllegalStateException("Active TX is closed");
    }

    public List<T> f() {
        ArrayList r0 = new ArrayList();
        Cursor<T> r1 = i();
        T r2 = r1.d();     // Catch: Throwable -> L9
    L4:
        if (r2 == null) goto L7;
        r0.add(r2);     // Catch: Throwable -> L9
        r2 = r1.s();     // Catch: Throwable -> L9
        goto L4
    L7:
        s(r1);
        return r0;
    L9:
        th = move-exception;
        s(r1);
        throw th;
    }

    public Class<T> g() {
        return this.b;
    }

    @Internal
    public long h(T r3) {
        return this.e.a(r3);
    }

    Cursor<T> i() {
        Cursor<T> r0 = e();
        if (r0 == null) goto L5;
        return r0;
    L5:
        Cursor<T> r1 = this.d.get();
        if (r1 == null) goto L14;
        Transaction r2 = r1.a;
        if (r2.isClosed() == true) goto L13;
        if (r2.g() == false) goto L13;
        r2.i();
        r1.v();
        return r1;
    L13:
        throw new IllegalStateException("Illegal reader TX state");
    L14:
        Cursor<T> r3 = this.a.b().d(this.b);
        this.d.set(r3);
        return r3;
    }

    public BoxStore j() {
        return this.a;
    }

    Cursor<T> k() {
        Cursor<T> r0 = e();
        if (r0 == null) goto L5;
        return r0;
    L5:
        Transaction r1 = this.a.c();
        return r1.d(this.b);
    L8:
        e = move-exception;
        r1.close();
        throw e;
    }

    @Internal
    public <RESULT> RESULT l(io.objectbox.internal.a<RESULT> r4) {
        Cursor<T> r0 = i();
        RESULT r5 = r4.a(r0.n());     // Catch: Throwable -> L6
        s(r0);
        return r5;
    L6:
        th = move-exception;
        s(r0);
        throw th;
    }

    @Internal
    public List<T> m(int r2, Property<?> r3, long r4) {
        Cursor<T> r0 = i();
        List<T> r5 = r0.g(r2, r3, r4);     // Catch: Throwable -> L6
        s(r0);
        return r5;
    L6:
        th = move-exception;
        s(r0);
        throw th;
    }

    @Internal
    public List<T> n(int r8, int r9, long r10, boolean r12) {
        Cursor<T> r6 = i();
        List<T> r11 = r6.j(r8, r9, r10, r12);     // Catch: Throwable -> L6
        s(r6);
        return r11;
    L6:
        th = move-exception;
        s(r6);
        throw th;
    }

    public long o(T r4) {
        Cursor<T> r0 = k();
        long r1 = r0.u(r4);     // Catch: Throwable -> L6
        b(r0);     // Catch: Throwable -> L6
        t(r0);
        return r1;
    L6:
        th = move-exception;
        t(r0);
        throw th;
    }

    public void p(@Nullable Collection<T> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L21;
        Cursor<T> r0 = k();
        Iterator<T> r4 = r3.iterator();     // Catch: Throwable -> L14
    L9:
        if (r4.hasNext() == false) goto L11;
        r0.u(r4.next());     // Catch: Throwable -> L14
        goto L9
    L11:
        b(r0);     // Catch: Throwable -> L14
        t(r0);
        return;
    L14:
        th = move-exception;
        t(r0);
        throw th;
    }

    public QueryBuilder<T> q() {
        return new QueryBuilder(this, this.a.W(), this.a.w(this.b));
    }

    void r(Transaction r3) {
        Cursor<T> r0 = this.c.get();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.m() != r3) goto L9;
        this.c.remove();
        r0.close();
        return;
    }

    void s(Cursor<T> r2) {
        if (this.c.get() != null) goto L13;
        Transaction r3 = r2.m();
        if (r3.isClosed() == true) goto L12;
        if (r3.g() == true) goto L12;
        if (r3.isReadOnly() == false) goto L12;
        r3.h();
        return;
    L12:
        throw new IllegalStateException("Illegal reader TX state");
    }

    void t(Cursor<T> r3) {
        if (this.c.get() != null) goto L8;
        Transaction r0 = r3.m();
        if (r0.isClosed() == true) goto L9;
        r3.close();
        r0.a();
        r0.close();
        return;
    L9:
        return;
    }

    public void u(@Nullable Collection<T> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L21;
        Cursor<T> r0 = k();
        Iterator<T> r5 = r4.iterator();     // Catch: Throwable -> L14
    L9:
        if (r5.hasNext() == false) goto L11;
        r0.c(r0.h(r5.next()));     // Catch: Throwable -> L14
        goto L9
    L11:
        b(r0);     // Catch: Throwable -> L14
        t(r0);
        return;
    L14:
        th = move-exception;
        t(r0);
        throw th;
    }

    public boolean v(T r4) {
        Cursor<T> r0 = k();
        boolean r5 = r0.c(r0.h(r4));     // Catch: Throwable -> L6
        b(r0);     // Catch: Throwable -> L6
        t(r0);
        return r5;
    L6:
        th = move-exception;
        t(r0);
        throw th;
    }

    public void w() {
        Cursor<T> r0 = k();
        r0.b();     // Catch: Throwable -> L6
        b(r0);     // Catch: Throwable -> L6
        t(r0);
        return;
    L6:
        th = move-exception;
        t(r0);
        throw th;
    }

    public void x(@Nullable Collection<Long> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L21;
        Cursor<T> r0 = k();
        Iterator<Long> r5 = r4.iterator();     // Catch: Throwable -> L14
    L9:
        if (r5.hasNext() == false) goto L11;
        r0.c(r5.next().longValue());     // Catch: Throwable -> L14
        goto L9
    L11:
        b(r0);     // Catch: Throwable -> L14
        t(r0);
        return;
    L14:
        th = move-exception;
        t(r0);
        throw th;
    }

    @Deprecated
    public void y(@Nullable Collection<Long> r1) {
        x(r1);
    }

    void z(Transaction r2) {
        Cursor<T> r3 = this.c.get();
        if (r3 == null) goto L6;
        this.c.remove();
        r3.close();
        return;
    }
}
