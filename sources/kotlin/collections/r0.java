package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class r0<T> extends b<T> implements RandomAccess {

    @NotNull
    private final Object[] a;
    private final int b;
    private int c;
    private int d;

    @SourceDebugExtension
    public static final class a extends kotlin.collections.a<T> {
        private int c;
        private int d;
        final /* synthetic */ r0<T> f;

        a(r0<T> r2) {
            this.f = r2;
            this.c = r2.size();
            this.d = r0.d(r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.a
        protected void a() {
            if (this.c != 0) goto L5;
            b();
            return;
        L5:
            d(r0.a(this.f)[this.d]);
            this.d = (this.d + 1) % r0.b(this.f);
            this.c--;
        }
    }

    public r0(int r2) {
        this(new Object[r2], 0);
    }

    public r0(@NotNull Object[] r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "buffer");
        this.a = r4;
        boolean r0 = true;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L17;
        if (r5 <= r4.length) goto L11;
        r0 = false;
    L11:
        if (r0 == false) goto L15;
        this.b = r4.length;
        this.d = r5;
        return;
    L15:
        throw new IllegalArgumentException(("ring buffer filled size: " + r5 + " cannot be larger than the buffer size: " + r4.length).toString());
    L17:
        throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + r5).toString());
    L5:
        r2 = false;
        goto L6
    }

    public static final /* synthetic */ Object[] a(r0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ int b(r0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ int d(r0 r0) {
        return r0.c;
    }

    public final void e(T r4) {
        if (g() == true) goto L7;
        this.a[(this.c + size()) % b(this)] = r4;
        this.d = size() + 1;
        return;
    L7:
        throw new IllegalStateException("ring buffer is full");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final r0<T> f(int r3) {
        int r0 = this.b;
        int r4 = kotlin.ranges.l.f((r0 + (r0 >> 1)) + 1, r3);
        if (this.c != 0) goto L5;
        Object[] r5 = Arrays.copyOf(this.a, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "copyOf(this, newSize)");
    L7:
        return new r0(r5, size());
    L5:
        r5 = toArray(new Object[r4]);
        goto L7
    }

    public final boolean g() {
        if (size() != this.b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // kotlin.collections.b, java.util.List
    public T get(int r3) {
        b.Companion.b(r3, size());
        return (T) this.a[(this.c + r3) % b(this)];
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.d;
    }

    public final void h(int r7) {
        boolean r0 = true;
        if (r7 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L22;
        if (r7 <= size()) goto L11;
        r0 = false;
    L11:
        if (r0 == false) goto L20;
        if (r7 <= 0) goto L23;
        int r1 = this.c;
        int r3 = (r1 + r7) % b(this);
        if (r1 <= r3) goto L16;
        j.o(this.a, null, r1, this.b);
        j.o(this.a, null, 0, r3);
    L17:
        this.c = r3;
        this.d = size() - r7;
        return;
    L16:
        j.o(this.a, null, r1, r3);
        goto L17
    L23:
        return;
    L20:
        throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + r7 + ", size = " + size()).toString());
    L22:
        throw new IllegalArgumentException(("n shouldn't be negative but it is " + r7).toString());
    L5:
        r2 = false;
        goto L6
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    @NotNull
    public <T> T[] toArray(@NotNull T[] r6) {
        Intrinsics.checkNotNullParameter(r6, "array");
        if (r6.length >= size()) goto L5;
        r6 = (T[]) Arrays.copyOf(r6, size());
        Intrinsics.checkNotNullExpressionValue(r6, "copyOf(this, newSize)");
    L5:
        int r0 = size();
        int r1 = this.c;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L10;
        if (r1 >= this.b) goto L10;
        T[] r7 = r6;
        r7[r3] = this.a[r1];
        r3 = r3 + 1;
        r1 = r1 + 1;
    L10:
        if (r3 >= r0) goto L13;
        T[] r8 = r6;
        r8[r3] = this.a[r2];
        r3 = r3 + 1;
        r2 = r2 + 1;
        goto L10
    L13:
        if (r6.length <= size()) goto L15;
        T[] r9 = r6;
        r9[size()] = null;
    L15:
        return r6;
    }
}
