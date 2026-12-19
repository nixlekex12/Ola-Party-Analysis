package io.objectbox.query;

import io.objectbox.BoxStore;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.io.Closeable;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class Query<T> implements Closeable {
    final io.objectbox.a<T> a;
    private final BoxStore b;
    private final k<T> c;

    @Nullable
    private final List<a<T, ?>> d;

    @Nullable
    private final i<T> f;

    @Nullable
    private final Comparator<T> g;
    private final int h;
    volatile long i;

    Query(io.objectbox.a<T> r2, long r3, @Nullable List<a<T, ?>> r5, @Nullable i<T> r6, @Nullable Comparator<T> r7) {
        this.a = r2;
        BoxStore r0 = r2.j();
        this.b = r0;
        this.h = r0.a0();
        this.i = r3;
        this.c = new k(this, r2);
        this.d = r5;
        this.f = r6;
        this.g = r7;
    }

    public static /* synthetic */ Long a(Query r0, long r1) {
        return r0.s(r1);
    }

    public static /* synthetic */ List b(Query r0, long r1, long r3) {
        return r0.v(r1, r3);
    }

    public static /* synthetic */ List c(Query r0) {
        return r0.u();
    }

    public static /* synthetic */ Object d(Query r0) {
        return r0.w();
    }

    private void g() {
        if (this.i == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("This query is closed. Build and use a new one.");
    }

    private void i() {
        if (this.g != null) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("Does not work with a sorting comparator. Only find() supports sorting with a comparator.");
    }

    private void j() {
        if (this.f != null) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("Does not work with a filter. Only find() and forEach() support filters.");
    }

    private void k() {
        j();
        i();
    }

    private native void nativeSetParameters(long r1, int r3, int r4, @Nullable String r5, String r6, String r7);

    private /* synthetic */ Long s(long r3) {
        return Long.valueOf(nativeCount(this.i, r3));
    }

    private /* synthetic */ List u() throws Exception {
        List<T> r0 = nativeFind(this.i, h(), 0, 0);
        if (this.f == null) goto L10;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        T r2 = r1.next();
        if (this.f.a(r2) == true) goto L6;
        r1.remove();
    L10:
        O(r0);
        Comparator<T> r3 = this.g;
        if (r3 == null) goto L13;
        Collections.sort(r0, r3);
    L13:
        return r0;
    }

    private /* synthetic */ List v(long r10, long r12) throws Exception {
        List<T> r11 = nativeFind(this.i, h(), r10, r12);
        O(r11);
        return r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ Object w() throws Exception {
        Object r0 = nativeFindFirst(this.i, h());
        B(r0);
        return r0;
    }

    void B(@Nullable T r3) {
        List<a<T, ?>> r0 = this.d;
        if (r0 == null) goto L9;
        if (r3 == null) goto L11;
        Iterator<a<T, ?>> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        C(r3, r1.next());
        goto L7
    L12:
        return;
    L11:
        return;
    }

    void C(@Nonnull T r3, a<T, ?> r4) {
        if (this.d == null) goto L16;
        RelationInfo<T, ?> r5 = r4.b;
        ToOneGetter<T, ?> r0 = r5.toOneGetter;
        if (r0 == null) goto L9;
        ToOne<?> r6 = r0.getToOne(r3);
        if (r6 == null) goto L17;
        r6.getTarget();
        return;
    L17:
        return;
    L9:
        ToManyGetter<T, ?> r1 = r5.toManyGetter;
        if (r1 == null) goto L15;
        List<?> r7 = r1.getToMany(r3);
        if (r7 == null) goto L19;
        r7.size();
        return;
    L19:
        return;
    L15:
        throw new IllegalStateException("Relation info without relation getter: " + r5);
    }

    void K(@Nonnull T r4, int r5) {
        Iterator<a<T, ?>> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        a<T, ?> r1 = r0.next();
        int r2 = r1.a;
        if (r2 == 0) goto L8;
        if (r5 >= r2) goto L4;
    L8:
        C(r4, r1);
        goto L4
    }

    void O(List<T> r3) {
        if (this.d == null) goto L8;
        int r0 = 0;
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        K(r4.next(), r0);
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    public Query<T> Q(Property<?> r9, double r10) {
        g();
        nativeSetParameter(this.i, r9.getEntityId(), r9.getId(), null, r10);
        return this;
    }

    public Query<T> R(Property<?> r9, long r10) {
        g();
        nativeSetParameter(this.i, r9.getEntityId(), r9.getId(), null, r10);
        return this;
    }

    public Query<T> V(Property<?> r8, String r9) {
        g();
        nativeSetParameter(this.i, r8.getEntityId(), r8.getId(), null, r9);
        return this;
    }

    public Query<T> W(Property<?> r3, Date r4) {
        return R(r3, r4.getTime());
    }

    public Query<T> a0(Property<?> r3, boolean r4) {
        if (r4 == false) goto L4;
        long r0 = 1;
    L6:
        return R(r3, r0);
    L4:
        r0 = 0;
        goto L6
    }

    public Query<T> b0(Property<?> r8, byte[] r9) {
        g();
        nativeSetParameter(this.i, r8.getEntityId(), r8.getId(), null, r9);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.i == 0) goto L6;
        long r0 = this.i;     // Catch: Throwable -> L8
        this.i = 0;     // Catch: Throwable -> L8
        nativeDestroy(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public long count() {
        g();
        j();
        return ((Long) this.a.l(new f(this))).longValue();
    }

    <R> R e(Callable<R> r5) {
        g();
        return (R) this.b.g(r5, this.h, 10, true);
    }

    protected void finalize() throws Throwable {
        close();
        super.finalize();
    }

    long h() {
        return io.objectbox.e.b(this.a);
    }

    @Nonnull
    public List<T> m() {
        return (List) e(new c(this));
    }

    @Nonnull
    public List<T> n(final long r8, final long r10) {
        k();
        return (List) e(new e(this, r8, r10));
    }

    native long nativeClone(long r1);

    native long nativeCount(long r1, long r3);

    native String nativeDescribeParameters(long r1);

    native void nativeDestroy(long r1);

    native List<T> nativeFind(long r1, long r3, long r5, long r7) throws Exception;

    native Object nativeFindFirst(long r1, long r3);

    native long nativeFindFirstId(long r1, long r3);

    native long[] nativeFindIds(long r1, long r3, long r5, long r7);

    native Object nativeFindUnique(long r1, long r3);

    native long nativeFindUniqueId(long r1, long r3);

    native long nativeRemove(long r1, long r3);

    native void nativeSetParameter(long r1, int r3, int r4, @Nullable String r5, double r6);

    native void nativeSetParameter(long r1, int r3, int r4, @Nullable String r5, long r6);

    native void nativeSetParameter(long r1, int r3, int r4, @Nullable String r5, String r6);

    native void nativeSetParameter(long r1, int r3, int r4, @Nullable String r5, byte[] r6);

    native void nativeSetParameters(long r1, int r3, int r4, @Nullable String r5, double r6, double r8);

    native void nativeSetParameters(long r1, int r3, int r4, @Nullable String r5, long r6, long r8);

    native void nativeSetParameters(long r1, int r3, int r4, @Nullable String r5, int[] r6);

    native void nativeSetParameters(long r1, int r3, int r4, @Nullable String r5, long[] r6);

    native void nativeSetParameters(long r1, int r3, int r4, @Nullable String r5, String[] r6);

    native String nativeToString(long r1);

    @Nullable
    public T p() {
        k();
        return (T) e(new d(this));
    }
}
