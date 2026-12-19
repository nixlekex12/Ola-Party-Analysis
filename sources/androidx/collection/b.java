package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {
    private static final int[] f = null;
    private static final Object[] g = null;

    @Nullable
    private static Object[] h;
    private static int i;

    @Nullable
    private static Object[] j;
    private static int k;
    private int[] a;
    Object[] b;
    int c;
    private g<E, E> d;

    class a extends g<E, E> {
        final /* synthetic */ b d;

        a(b r1) {
            this.d = r1;
        }

        @Override // androidx.collection.g
        protected void a() {
            this.d.clear();
        }

        @Override // androidx.collection.g
        protected Object b(int r1, int r2) {
            return this.d.b[r1];
        }

        @Override // androidx.collection.g
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // androidx.collection.g
        protected int d() {
            return this.d.c;
        }

        @Override // androidx.collection.g
        protected int e(Object r2) {
            return this.d.indexOf(r2);
        }

        @Override // androidx.collection.g
        protected int f(Object r2) {
            return this.d.indexOf(r2);
        }

        @Override // androidx.collection.g
        protected void g(E r1, E r2) {
            this.d.add(r1);
        }

        @Override // androidx.collection.g
        protected void h(int r2) {
            this.d.g(r2);
        }

        @Override // androidx.collection.g
        protected E i(int r1, E r2) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    static {
        f = new int[0];
        g = new Object[0];
    }

    public b() {
        this(0);
    }

    public b(int r1) {
        if (r1 != 0) goto L5;
        this.a = f;
        this.b = g;
    L6:
        this.c = 0;
        return;
    L5:
        a(r1);
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable Collection<E> r1) {
        this();
        if (r1 == 0) goto L6;
        addAll(r1);
        return;
    }

    private void a(int r6) {
        if (r6 != 8) goto L17;
        monitor-enter(b.class);
        Object[] r4 = j;     // Catch: Throwable -> L13
        if (r4 == null) goto L11;
        this.b = r4;     // Catch: Throwable -> L13
        j = (Object[]) r4[0];     // Catch: Throwable -> L13
        this.a = (int[]) r4[1];     // Catch: Throwable -> L13
        r4[1] = null;     // Catch: Throwable -> L13
        r4[0] = null;     // Catch: Throwable -> L13
        k--;     // Catch: Throwable -> L13
        monitor-exit(b.class);     // Catch: Throwable -> L13
        return;
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L13
    L30:
        this.a = new int[r6];
        this.b = new Object[r6];
        return;
    L13:
        th = move-exception;
        throw th;
    L17:
        if (r6 != 4) goto L30;
        monitor-enter(b.class);
        Object[] r5 = h;     // Catch: Throwable -> L27
        if (r5 == null) goto L25;
        this.b = r5;     // Catch: Throwable -> L27
        h = (Object[]) r5[0];     // Catch: Throwable -> L27
        this.a = (int[]) r5[1];     // Catch: Throwable -> L27
        r5[1] = null;     // Catch: Throwable -> L27
        r5[0] = null;     // Catch: Throwable -> L27
        i--;     // Catch: Throwable -> L27
        monitor-exit(b.class);     // Catch: Throwable -> L27
        return;
    L25:
        monitor-exit(b.class);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    private static void c(int[] r7, Object[] r8, int r9) {
        if (r7.length != 8) goto L18;
        monitor-enter(b.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (k >= 10) goto L12;
        r8[0] = j;     // Catch: Throwable -> L14
        r8[1] = r7;     // Catch: Throwable -> L14
        int r10 = r9 - 1;     // Catch: Throwable -> L14
    L9:
        if (r10 < 2) goto L11;
        r8[r10] = null;     // Catch: Throwable -> L14
        r10 = r10 - 1;     // Catch: Throwable -> L14
        goto L9
    L11:
        j = r8;     // Catch: Throwable -> L14
        k++;     // Catch: Throwable -> L14
    L12:
        monitor-exit(b.class);     // Catch: Throwable -> L14
        return;
    L18:
        if (r7.length == 4) goto L20;
        return;
    L20:
        monitor-enter(b.class);
    L29:
        th = move-exception;
        throw th;
    L22:
        if (i >= 10) goto L27;
        r8[0] = h;     // Catch: Throwable -> L29
        r8[1] = r7;     // Catch: Throwable -> L29
        int r11 = r9 - 1;     // Catch: Throwable -> L29
    L24:
        if (r11 < 2) goto L26;
        r8[r11] = null;     // Catch: Throwable -> L29
        r11 = r11 - 1;     // Catch: Throwable -> L29
        goto L24
    L26:
        h = r8;     // Catch: Throwable -> L29
        i++;     // Catch: Throwable -> L29
    L27:
        monitor-exit(b.class);     // Catch: Throwable -> L29
    }

    private g<E, E> d() {
        if (this.d != null) goto L6;
        this.d = new a(this);
    L6:
        return this.d;
    }

    private int e(Object r5, int r6) {
        int r0 = this.c;
        if (r0 != 0) goto L6;
        return -1;
    L6:
        int r1 = d.a(this.a, r0, r6);
        if (r1 >= 0) goto L10;
        return r1;
    L10:
        if (r5.equals(this.b[r1]) == false) goto L12;
        return r1;
    L12:
        int r2 = r1 + 1;
    L13:
        if (r2 >= r0) goto L20;
        if (this.a[r2] != r6) goto L20;
        if (r5.equals(this.b[r2]) == true) goto L18;
        r2 = r2 + 1;
        goto L13
    L18:
        return r2;
    L20:
        int r3 = r1 - 1;
    L21:
        if (r3 < 0) goto L29;
        if (this.a[r3] != r6) goto L29;
        if (r5.equals(this.b[r3]) == true) goto L26;
        r3 = r3 - 1;
        goto L21
    L26:
        return r3;
    L29:
        return ~r2;
    }

    private int f() {
        int r0 = this.c;
        if (r0 != 0) goto L6;
        return -1;
    L6:
        int r1 = d.a(this.a, r0, 0);
        if (r1 >= 0) goto L10;
        return r1;
    L10:
        if (this.b[r1] != null) goto L12;
        return r1;
    L12:
        int r2 = r1 + 1;
    L13:
        if (r2 >= r0) goto L20;
        if (this.a[r2] != 0) goto L20;
        if (this.b[r2] == null) goto L18;
        r2 = r2 + 1;
        goto L13
    L18:
        return r2;
    L20:
        int r3 = r1 - 1;
    L21:
        if (r3 < 0) goto L29;
        if (this.a[r3] != 0) goto L29;
        if (this.b[r3] == null) goto L26;
        r3 = r3 - 1;
        goto L21
    L26:
        return r3;
    L29:
        return ~r2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(@Nullable E r9) {
        if (r9 != null) goto L5;
        int r1 = f();
        int r2 = 0;
    L6:
        if (r1 < 0) goto L8;
        return false;
    L8:
        int r3 = ~r1;
        int r4 = this.c;
        int[] r5 = this.a;
        if (r4 < r5.length) goto L19;
        int r6 = 4;
        if (r4 < 8) goto L13;
        r6 = (r4 >> 1) + r4;
    L15:
        Object[] r7 = this.b;
        a(r6);
        int[] r8 = this.a;
        if (r8.length <= 0) goto L18;
        System.arraycopy(r5, 0, r8, 0, r5.length);
        System.arraycopy(r7, 0, this.b, 0, r7.length);
    L18:
        c(r5, r7, this.c);
        goto L19
    L13:
        if (r4 < 4) goto L15;
        r6 = 8;
    L19:
        int r0 = this.c;
        if (r3 >= r0) goto L22;
        int[] r10 = this.a;
        int r11 = r3 + 1;
        System.arraycopy(r10, r3, r10, r11, r0 - r3);
        Object[] r12 = this.b;
        System.arraycopy(r12, r3, r12, r11, this.c - r3);
    L22:
        this.a[r3] = r2;
        this.b[r3] = r9;
        this.c++;
        return true;
    L5:
        int r13 = r9.hashCode();
        r2 = r13;
        r1 = e(r9, r13);
        goto L6
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NonNull Collection<? extends E> r3) {
        b(this.c + r3.size());
        Iterator<? extends E> r4 = r3.iterator();
        boolean r0 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r0 | add(r4.next());
        goto L4
    L6:
        return r0;
    }

    public void b(int r5) {
        int[] r0 = this.a;
        if (r0.length >= r5) goto L9;
        Object[] r1 = this.b;
        a(r5);
        int r6 = this.c;
        if (r6 <= 0) goto L7;
        System.arraycopy(r0, 0, this.a, 0, r6);
        System.arraycopy(r1, 0, this.b, 0, this.c);
    L7:
        c(r0, r1, this.c);
        return;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int r0 = this.c;
        if (r0 == 0) goto L6;
        c(this.a, this.b, r0);
        this.a = f;
        this.b = g;
        this.c = 0;
        return;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(@Nullable Object r1) {
        if (indexOf(r1) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NonNull Collection<?> r2) {
        Iterator<?> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (contains(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L18;
        Set r6 = (Set) r5;
        if (size() == r6.size()) goto L10;
        return false;
    L10:
        int r1 = 0;
    L20:
        if (r1 >= this.c) goto L17;
        if (r6.contains(h(r1)) == false) goto L15;
        r1 = r1 + 1;
        goto L20
    L15:
        return false;
    L17:
        return true;
    L18:
        return false;
    }

    public E g(int r9) {
        Object[] r0 = this.b;
        E r1 = (E) r0[r9];
        int r2 = this.c;
        if (r2 > 1) goto L5;
        c(this.a, r0, r2);
        this.a = f;
        this.b = g;
        this.c = 0;
    L21:
        return r1;
    L5:
        int[] r5 = this.a;
        int r7 = 8;
        if (r5.length > 8) goto L8;
    L17:
        int r3 = r2 - 1;
        this.c = r3;
        if (r9 >= r3) goto L20;
        int r4 = r9 + 1;
        System.arraycopy(r5, r4, r5, r9, r3 - r9);
        Object[] r6 = this.b;
        System.arraycopy(r6, r4, r6, r9, this.c - r9);
    L20:
        this.b[this.c] = null;
        goto L21
    L8:
        if (r2 >= (r5.length / 3)) goto L17;
        if (r2 <= 8) goto L11;
        r7 = r2 + (r2 >> 1);
    L11:
        a(r7);
        this.c--;
        if (r9 <= 0) goto L14;
        System.arraycopy(r5, 0, this.a, 0, r9);
        System.arraycopy(r0, 0, this.b, 0, r9);
    L14:
        int r8 = this.c;
        if (r9 >= r8) goto L21;
        int r10 = r9 + 1;
        System.arraycopy(r5, r10, this.a, r9, r8 - r9);
        System.arraycopy(r0, r10, this.b, r9, this.c - r9);
        goto L21
    }

    @Nullable
    public E h(int r2) {
        return (E) this.b[r2];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] r0 = this.a;
        int r1 = this.c;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r3 = r3 + r0[r2];
        r2 = r2 + 1;
        goto L3
    L5:
        return r3;
    }

    public int indexOf(@Nullable Object r2) {
        if (r2 != null) goto L5;
        return f();
    L5:
        return e(r2, r2.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.c > 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return d().m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(@Nullable Object r1) {
        int r2 = indexOf(r1);
        if (r2 < 0) goto L6;
        g(r2);
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NonNull Collection<?> r3) {
        Iterator<?> r4 = r3.iterator();
        boolean r0 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r0 | remove(r4.next());
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NonNull Collection<?> r5) {
        int r0 = this.c - 1;
        boolean r2 = false;
    L3:
        if (r0 < 0) goto L8;
        if (r5.contains(this.b[r0]) == true) goto L7;
        g(r0);
        r2 = true;
    L7:
        r0 = r0 - 1;
        goto L3
    L8:
        return r2;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.c;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public Object[] toArray() {
        int r0 = this.c;
        Object[] r1 = new Object[r0];
        System.arraycopy(this.b, 0, r1, 0, r0);
        return r1;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public <T> T[] toArray(@NonNull T[] r4) {
        if (r4.length >= this.c) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), this.c));
    L5:
        T[] r5 = r4;
        System.arraycopy(this.b, 0, r5, 0, this.c);
        int r0 = r4.length;
        int r1 = this.c;
        if (r0 <= r1) goto L8;
        r4[r1] = null;
    L8:
        return r4;
    }

    public String toString() {
        if (isEmpty() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r0 = new StringBuilder(this.c * 14);
        r0.append('{');
        int r1 = 0;
    L8:
        if (r1 >= this.c) goto L16;
        if (r1 <= 0) goto L11;
        r0.append(", ");
    L11:
        E r2 = h(r1);
        if (r2 == this) goto L14;
        r0.append(r2);
    L15:
        r1 = r1 + 1;
        goto L8
    L14:
        r0.append("(this Set)");
        goto L15
    L16:
        r0.append('}');
        return r0.toString();
    }
}
