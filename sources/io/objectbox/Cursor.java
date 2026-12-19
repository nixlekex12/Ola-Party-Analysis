package io.objectbox;

import io.objectbox.annotation.apihint.Beta;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToMany;
import java.io.Closeable;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes10.dex */
@Beta
@Internal
@NotThreadSafe
public abstract class Cursor<T> implements Closeable {

    @Internal
    static boolean i;

    @Internal
    static boolean j;
    protected final Transaction a;
    protected final long b;
    protected final EntityInfo<T> c;
    protected final BoxStore d;
    protected final boolean f;
    protected boolean g;
    private final Throwable h;

    protected Cursor(Transaction r4, long r5, EntityInfo<T> r7, BoxStore r8) {
        if (r4 == null) goto L17;
        this.a = r4;
        this.f = r4.isReadOnly();
        this.b = r5;
        this.c = r7;
        this.d = r8;
        Property<T>[] r6 = r7.getAllProperties();
        int r9 = r6.length;
        int r0 = 0;
    L5:
        if (r0 >= r9) goto L11;
        Property<T> r1 = r6[r0];
        if (r1.isIdVerified() == true) goto L9;
        r1.verifyId(i(r1.dbName));
    L9:
        r0 = r0 + 1;
        goto L5
    L11:
        if (i == false) goto L13;
        Throwable r10 = new Throwable();
    L14:
        this.h = r10;
        nativeSetBoxStoreForEntities(r5, r8);
        return;
    L13:
        r10 = null;
        goto L14
    L17:
        throw new IllegalArgumentException("Transaction is null");
    }

    protected static native long collect002033(long r0, long r2, int r4, int r5, long r6, int r8, long r9, int r11, float r12, int r13, float r14, int r15, float r16, int r17, double r18, int r20, double r21, int r23, double r24);

    protected static native long collect004000(long r0, long r2, int r4, int r5, long r6, int r8, long r9, int r11, long r12, int r14, long r15);

    protected static native long collect313311(long r0, long r2, int r4, int r5, @Nullable String r6, int r7, @Nullable String r8, int r9, @Nullable String r10, int r11, @Nullable byte[] r12, int r13, long r14, int r16, long r17, int r19, long r20, int r22, int r23, int r24, int r25, int r26, int r27, int r28, float r29, int r30, double r31);

    protected static native long collect400000(long r0, long r2, int r4, int r5, @Nullable String r6, int r7, @Nullable String r8, int r9, @Nullable String r10, int r11, @Nullable String r12);

    protected static native long collect430000(long r0, long r2, int r4, int r5, @Nullable String r6, int r7, @Nullable String r8, int r9, @Nullable String r10, int r11, @Nullable String r12, int r13, @Nullable byte[] r14, int r15, @Nullable byte[] r16, int r17, @Nullable byte[] r18);

    protected static native long collectCharArray(long r0, long r2, int r4, int r5, @Nullable char[] r6);

    protected static native long collectDoubleArray(long r0, long r2, int r4, int r5, @Nullable double[] r6);

    protected static native long collectFloatArray(long r0, long r2, int r4, int r5, @Nullable float[] r6);

    protected static native long collectIntArray(long r0, long r2, int r4, int r5, @Nullable int[] r6);

    protected static native long collectLongArray(long r0, long r2, int r4, int r5, @Nullable long[] r6);

    protected static native long collectShortArray(long r0, long r2, int r4, int r5, @Nullable short[] r6);

    protected static native long collectStringArray(long r0, long r2, int r4, int r5, @Nullable String[] r6);

    protected static native long collectStringList(long r0, long r2, int r4, int r5, @Nullable List<String> r6);

    static native boolean nativeDeleteEntity(long r0, long r2);

    static native Object nativeFirstEntity(long r0);

    static native Object nativeGetEntity(long r0, long r2);

    static native long nativeLookupKeyUsingIndex(long r0, int r2, String r3);

    static native Object nativeNextEntity(long r0);

    static native boolean nativeSeek(long r0, long r2);

    protected <TARGET> void a(List<TARGET> r2, Class<TARGET> r3) {
        if ((r2 instanceof ToMany) == false) goto L17;
        ToMany r4 = (ToMany) r2;
        if (r4.internalCheckApplyToDbRequired() == false) goto L22;
        Cursor<TARGET> r5 = k(r3);
        r4.internalApplyToDb(this, r5);     // Catch: Throwable -> L10
        if (r5 == null) goto L23;
        r5.close();
        return;
    L23:
        return;
    L10:
        th = move-exception;
        if (r5 != null) goto L18;
    L16:
        throw th;
    L18:
        r5.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    L22:
        return;
    }

    public void b() {
        nativeDeleteAll(this.b);
    }

    public boolean c(long r3) {
        return nativeDeleteEntity(this.b, r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.g == true) goto L10;
        this.g = true;     // Catch: Throwable -> L12
        Transaction r0 = this.a;     // Catch: Throwable -> L12
        if (r0 == null) goto L10;
        if (r0.e().isClosed() == true) goto L10;
        nativeDestroy(this.b);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
    }

    public T d() {
        return (T) nativeFirstEntity(this.b);
    }

    public T e(long r3) {
        return (T) nativeGetEntity(this.b, r3);
    }

    protected void finalize() throws Throwable {
        if (this.g == false) goto L5;
        return;
    L5:
        if (this.f == true) goto L7;
    L8:
        System.err.println("Cursor was not closed.");
        if (this.h == null) goto L11;
        System.err.println("Cursor was initially created here:");
    L11:
        System.err.flush();
    L12:
        close();
        super.finalize();
        return;
    L7:
        if (j == false) goto L12;
        goto L8
    }

    @Internal
    List<T> g(int r8, Property<?> r9, long r10) {
        return nativeGetBacklinkEntities(this.b, r8, r9.getId(), r10);
    L4:
        e = move-exception;
        throw new IllegalArgumentException("Please check if the given property belongs to a valid @Relation: " + r9, e);
    }

    protected abstract long h(T r1);

    public int i(String r3) {
        return nativePropertyId(this.b, r3);
    }

    public boolean isClosed() {
        return this.g;
    }

    @Internal
    public List<T> j(int r9, int r10, long r11, boolean r13) {
        return nativeGetRelationEntities(this.b, r9, r10, r11, r13);
    }

    protected <TARGET> Cursor<TARGET> k(Class<TARGET> r5) {
        EntityInfo<T> r6 = this.d.C(r5);
        long r0 = nativeGetCursorFor(this.b, r6.getEntityId());
        return r6.getCursorFactory().a(this.a, r0, this.d);
    }

    public Transaction m() {
        return this.a;
    }

    @Internal
    long n() {
        return this.b;
    }

    native long nativeCount(long r1, long r3);

    native void nativeDeleteAll(long r1);

    native void nativeDestroy(long r1);

    native List<T> nativeGetAllEntities(long r1);

    native List<T> nativeGetBacklinkEntities(long r1, int r3, int r4, long r5);

    native long[] nativeGetBacklinkIds(long r1, int r3, int r4, long r5);

    native long nativeGetCursorFor(long r1, int r3);

    native List<T> nativeGetRelationEntities(long r1, int r3, int r4, long r5, boolean r7);

    native long[] nativeGetRelationIds(long r1, int r3, int r4, long r5, boolean r7);

    native void nativeModifyRelations(long r1, int r3, long r4, long[] r6, boolean r7);

    native void nativeModifyRelationsSingle(long r1, int r3, long r4, long r6, boolean r8);

    native int nativePropertyId(long r1, String r3);

    native long nativeRenew(long r1);

    native void nativeSetBoxStoreForEntities(long r1, Object r3);

    @Internal
    public void p(int r9, long r10, long[] r12, boolean r13) {
        nativeModifyRelations(this.b, r9, r10, r12, r13);
    }

    public T s() {
        return (T) nativeNextEntity(this.b);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Cursor ");
        r0.append(Long.toString(this.b, 16));
        if (isClosed() == false) goto L5;
        String r1 = "(closed)";
    L6:
        r0.append(r1);
        return r0.toString();
    L5:
        r1 = "";
        goto L6
    }

    public abstract long u(T r1);

    public void v() {
        nativeRenew(this.b);
    }
}
