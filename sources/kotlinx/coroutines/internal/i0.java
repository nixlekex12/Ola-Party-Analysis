package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.PublishedApi;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
@SourceDebugExtension
public class i0<T extends j0 & Comparable<? super T>> {

    @NotNull
    private static final AtomicIntegerFieldUpdater b = null;

    @Volatile
    private volatile int _size;

    @Nullable
    private T[] a;

    static {
        b = AtomicIntegerFieldUpdater.newUpdater(i0.class, "_size");
    }

    public i0() {
    }

    private final T[] f() {
        T[] r0 = this.a;
        if (r0 != null) goto L6;
        T[] r1 = (T[]) new j0[4];
        this.a = r1;
        return r1;
    L6:
        if (c() < r0.length) goto L10;
        Object[] r2 = Arrays.copyOf(r0, c() * 2);
        Intrinsics.checkNotNullExpressionValue(r2, "copyOf(this, newSize)");
        T[] r3 = (T[]) ((j0[]) r2);
        this.a = r3;
        return r3;
    L10:
        return r0;
    }

    private final void j(int r2) {
        b.set(this, r2);
    }

    private final void k(int r6) {
    L2:
        int r0 = (r6 * 2) + 1;
        if (r0 >= c()) goto L4;
        T[] r1 = this.a;
        Intrinsics.e(r1);
        int r2 = r0 + 1;
        if (r2 >= c()) goto L10;
        T r3 = r1[r2];
        Intrinsics.e(r3);
        T r4 = r1[r0];
        Intrinsics.e(r4);
        if (((Comparable) r3).compareTo(r4) >= 0) goto L10;
        r0 = r2;
    L10:
        T r5 = r1[r6];
        Intrinsics.e(r5);
        T r7 = r1[r0];
        Intrinsics.e(r7);
        if (((Comparable) r5).compareTo(r7) <= 0) goto L12;
        m(r6, r0);
        r6 = r0;
        goto L2
    L12:
        return;
    }

    private final void l(int r4) {
    L2:
        if (r4 <= 0) goto L3;
        T[] r0 = this.a;
        Intrinsics.e(r0);
        int r1 = (r4 - 1) / 2;
        T r2 = r0[r1];
        Intrinsics.e(r2);
        T r3 = r0[r4];
        Intrinsics.e(r3);
        if (((Comparable) r2).compareTo(r3) <= 0) goto L6;
        m(r4, r1);
        r4 = r1;
        goto L2
    L6:
        return;
    }

    private final void m(int r4, int r5) {
        T[] r0 = this.a;
        Intrinsics.e(r0);
        T r1 = r0[r5];
        Intrinsics.e(r1);
        T r2 = r0[r4];
        Intrinsics.e(r2);
        r0[r4] = r1;
        r0[r5] = r2;
        r1.setIndex(r4);
        r2.setIndex(r5);
    }

    @PublishedApi
    public final void a(@NotNull T r4) {
        r4.a(this);
        j0[] r0 = f();
        int r1 = c();
        j(r1 + 1);
        r0[r1] = r4;
        r4.setIndex(r1);
        l(r1);
    }

    @PublishedApi
    @Nullable
    public final T b() {
        T[] r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0[0];
    }

    public final int c() {
        return b.get(this);
    }

    public final boolean d() {
        if (c() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public final T e() {
        monitor-enter(this);
        T r0 = (T) b();
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean g(@NotNull T r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (r2.c() != null) goto L6;
        boolean r3 = false;
    L8:
        monitor-exit(this);
        return r3;
    L6:
        h(r2.getIndex());     // Catch: Throwable -> L10
        r3 = true;
        goto L8
    }

    @PublishedApi
    @NotNull
    public final T h(int r6) {
        T[] r0 = this.a;
        Intrinsics.e(r0);
        j(c() - 1);
        if (r6 >= c()) goto L10;
        m(r6, c());
        int r1 = (r6 - 1) / 2;
        if (r6 <= 0) goto L9;
        T r3 = r0[r6];
        Intrinsics.e(r3);
        T r4 = r0[r1];
        Intrinsics.e(r4);
        if (((Comparable) r3).compareTo(r4) >= 0) goto L9;
        m(r6, r1);
        l(r1);
    L9:
        k(r6);
    L10:
        T r7 = r0[c()];
        Intrinsics.e(r7);
        r7.a(null);
        r7.setIndex(-1);
        r0[c()] = null;
        return r7;
    }

    @Nullable
    public final T i() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (c() <= 0) goto L7;
        T r0 = (T) h(0);
    L8:
        monitor-exit(this);
        return r0;
    L7:
        r0 = null;
        goto L8
    }
}
