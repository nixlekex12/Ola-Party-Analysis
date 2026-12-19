package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@WasExperimental
@SourceDebugExtension
public final class i<E> extends d<E> {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final Object[] f = null;
    private int a;

    @NotNull
    private Object[] b;
    private int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(int r3, int r4) {
            int r5 = r3 + (r3 >> 1);
            if ((r5 - r4) >= 0) goto L6;
            r5 = r4;
        L6:
            if ((r5 - 2147483639) <= 0) goto L11;
            if (r4 <= 2147483639) goto L9;
            return Integer.MAX_VALUE;
        L9:
            return 2147483639;
        L11:
            return r5;
        }
    }

    static {
        d = new a(null);
        f = new Object[0];
    }

    public i() {
        this.b = f;
    }

    private final void a(int r5, Collection<? extends E> r6) {
        Iterator<? extends E> r0 = r6.iterator();
        int r1 = this.b.length;
    L3:
        if (r5 >= r1) goto L7;
        if (r0.hasNext() == false) goto L7;
        this.b[r5] = r0.next();
        r5 = r5 + 1;
    L7:
        int r7 = 0;
        int r2 = this.a;
    L8:
        if (r7 >= r2) goto L12;
        if (r0.hasNext() == false) goto L12;
        this.b[r7] = r0.next();
        r7 = r7 + 1;
    L12:
        this.c = size() + r6.size();
    }

    private final void b(int r5) {
        Object[] r6 = new Object[r5];
        Object[] r0 = this.b;
        j.h(r0, r6, 0, this.a, r0.length);
        Object[] r1 = this.b;
        int r2 = r1.length;
        int r3 = this.a;
        j.h(r1, r6, r2 - r3, 0, r3);
        this.a = 0;
        this.b = r6;
    }

    private final int d(int r1) {
        if (r1 != 0) goto L5;
        return j.K(this.b);
    L5:
        return r1 - 1;
    }

    private final void ensureCapacity(int r3) {
        if (r3 < 0) goto L13;
        Object[] r0 = this.b;
        if (r3 > r0.length) goto L7;
        return;
    L7:
        if (r0 != f) goto L10;
        this.b = new Object[kotlin.ranges.l.c(r3, 10)];
        return;
    L10:
        b(d.a(r0.length, r3));
        return;
    L13:
        throw new IllegalStateException("Deque is too big.");
    }

    private final int f(int r2) {
        if (r2 != j.K(this.b)) goto L6;
        return 0;
    L6:
        return r2 + 1;
    }

    private final int h(int r2) {
        if (r2 < 0) goto L4;
        return r2;
    L4:
        return r2 + this.b.length;
    }

    private final int i(int r3) {
        Object[] r0 = this.b;
        if (r3 >= r0.length) goto L5;
        return r3;
    L5:
        return r3 - r0.length;
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public void add(int r8, E r9) {
        b.Companion.c(r8, size());
        if (r8 != size()) goto L6;
        addLast(r9);
        return;
    L6:
        if (r8 != 0) goto L9;
        addFirst(r9);
        return;
    L9:
        ensureCapacity(size() + 1);
        int r0 = i(this.a + r8);
        if (r8 >= ((size() + 1) >> 1)) goto L16;
        int r10 = d(r0);
        int r1 = d(this.a);
        int r2 = this.a;
        if (r10 < r2) goto L14;
        Object[] r3 = this.b;
        r3[r1] = r3[r2];
        j.h(r3, r3, r2, r2 + 1, r10 + 1);
    L15:
        this.b[r10] = r9;
        this.a = r1;
    L21:
        this.c = size() + 1;
        return;
    L14:
        Object[] r4 = this.b;
        j.h(r4, r4, r2 - 1, r2, r4.length);
        Object[] r5 = this.b;
        r5[r5.length - 1] = r5[0];
        j.h(r5, r5, 0, 1, r10 + 1);
        goto L15
    L16:
        int r11 = i(this.a + size());
        Object[] r6 = this.b;
        if (r0 >= r11) goto L19;
        j.h(r6, r6, r0 + 1, r0, r11);
    L20:
        this.b[r0] = r9;
        goto L21
    L19:
        j.h(r6, r6, 1, 0, r11);
        Object[] r12 = this.b;
        r12[0] = r12[r12.length - 1];
        j.h(r12, r12, r0 + 1, r0, r12.length - 1);
        goto L20
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r1) {
        addLast(r1);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r9, @NotNull Collection<? extends E> r10) {
        Intrinsics.checkNotNullParameter(r10, "elements");
        b.Companion.c(r9, size());
        if (r10.isEmpty() == false) goto L6;
        return false;
    L6:
        if (r9 == size()) goto L8;
        ensureCapacity(size() + r10.size());
        int r0 = i(this.a + size());
        int r2 = i(this.a + r9);
        int r3 = r10.size();
        if (r9 >= ((size() + 1) >> 1)) goto L24;
        int r11 = this.a;
        int r1 = r11 - r3;
        if (r2 < r11) goto L19;
        if (r1 < 0) goto L15;
        Object[] r4 = this.b;
        j.h(r4, r4, r1, r11, r2);
    L23:
        this.a = r1;
        a(h(r2 - r3), r10);
    L38:
        return true;
    L15:
        Object[] r5 = this.b;
        r1 = r1 + r5.length;
        int r6 = r2 - r11;
        int r7 = r5.length - r1;
        if (r7 < r6) goto L18;
        j.h(r5, r5, r1, r11, r2);
        goto L23
    L18:
        j.h(r5, r5, r1, r11, r11 + r7);
        Object[] r12 = this.b;
        j.h(r12, r12, 0, this.a + r7, r2);
        goto L23
    L19:
        Object[] r8 = this.b;
        j.h(r8, r8, r1, r11, r8.length);
        Object[] r13 = this.b;
        if (r3 < r2) goto L22;
        j.h(r13, r13, r13.length - r3, 0, r2);
        goto L23
    L22:
        j.h(r13, r13, r13.length - r3, 0, r3);
        Object[] r14 = this.b;
        j.h(r14, r14, 0, r3, r2);
        goto L23
    L24:
        int r15 = r2 + r3;
        if (r2 >= r0) goto L33;
        int r16 = r3 + r0;
        Object[] r17 = this.b;
        if (r16 > r17.length) goto L30;
    L28:
        j.h(r17, r17, r15, r2, r0);
    L37:
        a(r2, r10);
        goto L38
    L30:
        if (r15 < r17.length) goto L32;
        r15 = r15 - r17.length;
        goto L28
    L32:
        int r18 = r0 - (r16 - r17.length);
        j.h(r17, r17, 0, r18, r0);
        Object[] r19 = this.b;
        j.h(r19, r19, r15, r2, r18);
        goto L37
    L33:
        Object[] r20 = this.b;
        j.h(r20, r20, r3, 0, r0);
        Object[] r21 = this.b;
        if (r15 < r21.length) goto L36;
        j.h(r21, r21, r15 - r21.length, r2, r21.length);
        goto L37
    L36:
        j.h(r21, r21, 0, r21.length - r3, r21.length);
        Object[] r22 = this.b;
        j.h(r22, r22, r15, r2, r22.length - r3);
        goto L37
    L8:
        return addAll(r10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> r3) {
        Intrinsics.checkNotNullParameter(r3, "elements");
        if (r3.isEmpty() == false) goto L6;
        return false;
    L6:
        ensureCapacity(size() + r3.size());
        a(i(this.a + size()), r3);
        return true;
    }

    public final void addFirst(E r3) {
        ensureCapacity(size() + 1);
        int r0 = d(this.a);
        this.a = r0;
        this.b[r0] = r3;
        this.c = size() + 1;
    }

    public final void addLast(E r4) {
        ensureCapacity(size() + 1);
        this.b[i(this.a + size())] = r4;
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int r0 = i(this.a + size());
        int r1 = this.a;
        if (r1 >= r0) goto L6;
        j.o(this.b, null, r1, r0);
    L8:
        this.a = 0;
        this.c = 0;
        return;
    L6:
        if ((!isEmpty()) == false) goto L8;
        Object[] r2 = this.b;
        j.o(r2, null, this.a, r2.length);
        j.o(this.b, null, 0, r0);
        goto L8
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r2) {
        if (indexOf(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public final E e() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return (E) this.b[this.a];
    }

    public final E first() {
        if (isEmpty() == true) goto L7;
        return (E) this.b[this.a];
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Nullable
    public final E g() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return (E) this.b[i(this.a + r.o(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r3) {
        b.Companion.b(r3, size());
        return (E) this.b[i(this.a + r3)];
    }

    @Override // kotlin.collections.d
    public int getSize() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        int r0 = i(this.a + size());
        int r1 = this.a;
        if (r1 >= r0) goto L10;
    L4:
        if (r1 >= r0) goto L31;
        if (Intrinsics.c(r5, this.b[r1]) == true) goto L8;
        r1 = r1 + 1;
    L8:
        return r1 - this.a;
    L31:
        return -1;
    L10:
        if (r1 < r0) goto L23;
        int r2 = this.b.length;
    L12:
        if (r1 >= r2) goto L17;
        if (Intrinsics.c(r5, this.b[r1]) == true) goto L8;
        r1 = r1 + 1;
        goto L12
    L17:
        int r3 = 0;
    L18:
        if (r3 >= r0) goto L32;
        if (Intrinsics.c(r5, this.b[r3]) == true) goto L21;
        r3 = r3 + 1;
        goto L18
    L21:
        r1 = r3 + this.b.length;
        goto L8
    L32:
        return -1;
    L23:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public final E j() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return removeFirst();
    }

    @Nullable
    public final E k() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return removeLast();
    }

    public final E last() {
        if (isEmpty() == true) goto L7;
        return (E) this.b[i(this.a + r.o(this))];
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object r5) {
        int r0 = i(this.a + size());
        int r1 = this.a;
        if (r1 >= r0) goto L12;
        int r2 = r0 - 1;
        if (r1 <= r2) goto L7;
    L26:
        return -1;
    L7:
        if (Intrinsics.c(r5, this.b[r2]) == true) goto L9;
        if (r2 == r1) goto L26;
        r2 = r2 - 1;
    L9:
        return r2 - this.a;
    L12:
        if (r1 <= r0) goto L26;
        int r3 = r0 - 1;
    L14:
        if ((-1) >= r3) goto L19;
        if (Intrinsics.c(r5, this.b[r3]) == true) goto L17;
        r3 = r3 - 1;
        goto L14
    L17:
        r2 = r3 + this.b.length;
        goto L9
    L19:
        r2 = j.K(this.b);
        int r4 = this.a;
        if (r4 > r2) goto L26;
    L22:
        if (Intrinsics.c(r5, this.b[r2]) == true) goto L9;
        if (r2 == r4) goto L26;
        r2 = r2 - 1;
        goto L22
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r2) {
        int r3 = indexOf(r2);
        if (r3 != (-1)) goto L6;
        return false;
    L6:
        remove(r3);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> r12) {
        Intrinsics.checkNotNullParameter(r12, "elements");
        boolean r1 = false;
        r1 = false;
        int r2 = 0;
        r1 = false;
        if (isEmpty() == false) goto L5;
    L37:
        return r1;
    L5:
        if (this.b.length != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L37;
        int r3 = i(this.a + size());
        int r4 = this.a;
        if (r4 >= r3) goto L20;
        int r5 = r4;
    L13:
        if (r4 >= r3) goto L19;
        Object r6 = this.b[r4];
        if ((!r12.contains(r6)) == false) goto L17;
        this.b[r5] = r6;
        r5 = r5 + 1;
    L18:
        r4 = r4 + 1;
        goto L13
    L17:
        r1 = true;
        goto L18
    L19:
        j.o(this.b, null, r5, r3);
    L35:
        if (r1 == false) goto L37;
        this.c = h(r5 - this.a);
        goto L37
    L20:
        int r7 = this.b.length;
        int r8 = r4;
        boolean r9 = false;
    L21:
        if (r4 >= r7) goto L27;
        Object[] r10 = this.b;
        Object r11 = r10[r4];
        r10[r4] = null;
        if ((!r12.contains(r11)) == false) goto L25;
        this.b[r8] = r11;
        r8 = r8 + 1;
    L26:
        r4 = r4 + 1;
        goto L21
    L25:
        r9 = true;
        goto L26
    L27:
        r5 = i(r8);
    L28:
        if (r2 >= r3) goto L34;
        Object[] r13 = this.b;
        Object r14 = r13[r2];
        r13[r2] = null;
        if ((!r12.contains(r14)) == false) goto L32;
        this.b[r5] = r14;
        r5 = f(r5);
    L33:
        r2 = r2 + 1;
        goto L28
    L32:
        r9 = true;
        goto L33
    L34:
        r1 = r9;
        goto L35
    L7:
        r0 = false;
        goto L8
    }

    @Override // kotlin.collections.d
    public E removeAt(int r9) {
        b.Companion.b(r9, size());
        if (r9 == r.o(this)) goto L5;
        if (r9 == 0) goto L8;
        int r0 = i(this.a + r9);
        E r1 = (E) this.b[r0];
        if (r9 >= (size() >> 1)) goto L16;
        int r10 = this.a;
        if (r0 < r10) goto L14;
        Object[] r2 = this.b;
        j.h(r2, r2, r10 + 1, r10, r0);
    L15:
        Object[] r11 = this.b;
        int r3 = this.a;
        r11[r3] = null;
        this.a = f(r3);
    L21:
        this.c = size() - 1;
        return r1;
    L14:
        Object[] r12 = this.b;
        j.h(r12, r12, 1, 0, r0);
        Object[] r13 = this.b;
        r13[0] = r13[r13.length - 1];
        int r4 = this.a;
        j.h(r13, r13, r4 + 1, r4, r13.length - 1);
        goto L15
    L16:
        int r14 = i(this.a + r.o(this));
        Object[] r5 = this.b;
        if (r0 > r14) goto L19;
        j.h(r5, r5, r0, r0 + 1, r14 + 1);
    L20:
        this.b[r14] = null;
        goto L21
    L19:
        j.h(r5, r5, r0, r0 + 1, r5.length);
        Object[] r6 = this.b;
        r6[r6.length - 1] = r6[0];
        j.h(r6, r6, 0, 1, r14 + 1);
        goto L20
    L8:
        return removeFirst();
    L5:
        return removeLast();
    }

    public final E removeFirst() {
        if (isEmpty() == true) goto L7;
        Object[] r0 = this.b;
        int r1 = this.a;
        E r2 = (E) r0[r1];
        r0[r1] = null;
        this.a = f(r1);
        this.c = size() - 1;
        return r2;
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (isEmpty() == true) goto L7;
        int r0 = i(this.a + r.o(this));
        Object[] r1 = this.b;
        E r2 = (E) r1[r0];
        r1[r0] = null;
        this.c = size() - 1;
        return r2;
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<? extends Object> r12) {
        Intrinsics.checkNotNullParameter(r12, "elements");
        boolean r1 = false;
        r1 = false;
        int r2 = 0;
        r1 = false;
        if (isEmpty() == false) goto L5;
    L37:
        return r1;
    L5:
        if (this.b.length != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L37;
        int r3 = i(this.a + size());
        int r4 = this.a;
        if (r4 >= r3) goto L20;
        int r5 = r4;
    L13:
        if (r4 >= r3) goto L19;
        Object r6 = this.b[r4];
        if (r12.contains(r6) == false) goto L17;
        this.b[r5] = r6;
        r5 = r5 + 1;
    L18:
        r4 = r4 + 1;
        goto L13
    L17:
        r1 = true;
        goto L18
    L19:
        j.o(this.b, null, r5, r3);
    L35:
        if (r1 == false) goto L37;
        this.c = h(r5 - this.a);
        goto L37
    L20:
        int r7 = this.b.length;
        int r8 = r4;
        boolean r9 = false;
    L21:
        if (r4 >= r7) goto L27;
        Object[] r10 = this.b;
        Object r11 = r10[r4];
        r10[r4] = null;
        if (r12.contains(r11) == false) goto L25;
        this.b[r8] = r11;
        r8 = r8 + 1;
    L26:
        r4 = r4 + 1;
        goto L21
    L25:
        r9 = true;
        goto L26
    L27:
        r5 = i(r8);
    L28:
        if (r2 >= r3) goto L34;
        Object[] r13 = this.b;
        Object r14 = r13[r2];
        r13[r2] = null;
        if (r12.contains(r14) == false) goto L32;
        this.b[r5] = r14;
        r5 = f(r5);
    L33:
        r2 = r2 + 1;
        goto L28
    L32:
        r9 = true;
        goto L33
    L34:
        r1 = r9;
        goto L35
    L7:
        r0 = false;
        goto L8
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public E set(int r3, E r4) {
        b.Companion.b(r3, size());
        int r5 = i(this.a + r3);
        Object[] r0 = this.b;
        E r1 = (E) r0[r5];
        r0[r5] = r4;
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] r8) {
        Intrinsics.checkNotNullParameter(r8, "array");
        if (r8.length >= size()) goto L6;
        r8 = (T[]) k.a(r8, size());
    L6:
        int r4 = i(this.a + size());
        int r3 = this.a;
        if (r3 >= r4) goto L10;
        j.j(this.b, r8, 0, r3, r4, 2, null);
    L13:
        if (r8.length <= size()) goto L15;
        r8[size()] = null;
    L15:
        return r8;
    L10:
        if ((!isEmpty()) == false) goto L13;
        Object[] r0 = this.b;
        j.h(r0, r8, 0, this.a, r0.length);
        Object[] r1 = this.b;
        j.h(r1, r8, r1.length - this.a, 0, r4);
        goto L13
    }
}
