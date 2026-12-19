package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class LinkedListMultimap<K, V> extends com.google.common.collect.c<K, V> implements i0<K, V>, Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient g<K, V> head;
    private transient Map<K, f<K, V>> keyToKeyList;
    private transient int modCount;
    private transient int size;

    @CheckForNull
    private transient g<K, V> tail;

    class a extends AbstractSequentialList<V> {
        final /* synthetic */ Object a;
        final /* synthetic */ LinkedListMultimap b;

        a(LinkedListMultimap r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int r4) {
            return new i(this.b, this.a, r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f r0 = (f) LinkedListMultimap.access$500(this.b).get(this.a);
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.c;
        }
    }

    class b extends AbstractSequentialList<Map.Entry<K, V>> {
        final /* synthetic */ LinkedListMultimap a;

        b(LinkedListMultimap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int r3) {
            return new h(this.a, r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.access$800(this.a);
        }
    }

    class c extends Sets.a<K> {
        final /* synthetic */ LinkedListMultimap a;

        c(LinkedListMultimap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(this.a, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r2) {
            return !this.a.removeAll(r2).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.access$500(this.a).size();
        }
    }

    class d extends AbstractSequentialList<V> {
        final /* synthetic */ LinkedListMultimap a;

        class a extends f1<Map.Entry<K, V>, V> {
            final /* synthetic */ h b;

            a(d r1, ListIterator r2, h r3) {
                this.b = r3;
                super(r2);
            }

            @Override // com.google.common.collect.e1
            @ParametricNullness
            /* bridge */ /* synthetic */ Object a(Object r1) {
                return c((Map.Entry) r1);
            }

            @ParametricNullness
            V c(Map.Entry<K, V> r1) {
                return r1.getValue();
            }

            @Override // com.google.common.collect.f1, java.util.ListIterator
            public void set(@ParametricNullness V r2) {
                this.b.f(r2);
            }
        }

        d(LinkedListMultimap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int r3) {
            h r0 = new h(this.a, r3);
            return new a(this, r0, r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.access$800(this.a);
        }
    }

    private class e implements Iterator<K> {
        final Set<K> a;

        @CheckForNull
        g<K, V> b;

        @CheckForNull
        g<K, V> c;
        int d;
        final /* synthetic */ LinkedListMultimap f;

        private e(LinkedListMultimap r2) {
            this.f = r2;
            this.a = Sets.d(r2.keySet().size());
            this.b = LinkedListMultimap.access$200(r2);
            this.d = LinkedListMultimap.access$000(r2);
        }

        /* synthetic */ e(LinkedListMultimap r1, a r2) {
            this(r1);
        }

        private void a() {
            if (LinkedListMultimap.access$000(this.f) != this.d) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            if (this.b == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public K next() {
            a();
            g<K, V> r0 = this.b;
            if (r0 == null) goto L12;
            this.c = r0;
            this.a.add(r0.a);
        L5:
            g<K, V> r1 = this.b.c;
            this.b = r1;
            if (r1 == null) goto L10;
            if (this.a.add(r1.a) == false) goto L5;
        L10:
            return this.c.a;
        L12:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            if (this.c == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            LinkedListMultimap.access$400(this.f, this.c.a);
            this.c = null;
            this.d = LinkedListMultimap.access$000(this.f);
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    private static class f<K, V> {
        g<K, V> a;
        g<K, V> b;
        int c;

        f(g<K, V> r2) {
            this.a = r2;
            this.b = r2;
            r2.g = null;
            r2.f = null;
            this.c = 1;
        }
    }

    private static final class g<K, V> extends com.google.common.collect.b<K, V> {

        @ParametricNullness
        final K a;

        @ParametricNullness
        V b;

        @CheckForNull
        g<K, V> c;

        @CheckForNull
        g<K, V> d;

        @CheckForNull
        g<K, V> f;

        @CheckForNull
        g<K, V> g;

        g(@ParametricNullness K r1, @ParametricNullness V r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V getValue() {
            return this.b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V setValue(@ParametricNullness V r2) {
            V r0 = this.b;
            this.b = r2;
            return r0;
        }
    }

    private class h implements ListIterator<Map.Entry<K, V>> {
        int a;

        @CheckForNull
        g<K, V> b;

        @CheckForNull
        g<K, V> c;

        @CheckForNull
        g<K, V> d;
        int f;
        final /* synthetic */ LinkedListMultimap g;

        h(LinkedListMultimap r3, int r4) {
            this.g = r3;
            this.f = LinkedListMultimap.access$000(r3);
            int r0 = r3.size();
            com.google.common.base.o.s(r4, r0);
            if (r4 < (r0 / 2)) goto L8;
            this.d = LinkedListMultimap.access$100(r3);
            this.a = r0;
        L5:
            int r5 = r4 + 1;
            if (r4 >= r0) goto L12;
            d();
            r4 = r5;
        L12:
            this.c = null;
            return;
        L8:
            this.b = LinkedListMultimap.access$200(r3);
        L9:
            int r6 = r4 - 1;
            if (r4 <= 0) goto L12;
            c();
            r4 = r6;
            goto L9
        }

        private void b() {
            if (LinkedListMultimap.access$000(this.g) != this.f) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        public void a(Map.Entry<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object r1) {
            a((Map.Entry) r1);
        }

        @CanIgnoreReturnValue
        public g<K, V> c() {
            b();
            g<K, V> r0 = this.b;
            if (r0 == null) goto L7;
            this.c = r0;
            this.d = r0;
            this.b = r0.c;
            this.a++;
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @CanIgnoreReturnValue
        public g<K, V> d() {
            b();
            g<K, V> r0 = this.d;
            if (r0 == null) goto L7;
            this.c = r0;
            this.b = r0;
            this.d = r0.d;
            this.a--;
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        public void e(Map.Entry<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        void f(@ParametricNullness V r2) {
            if (this.c == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.v(r0);
            this.c.b = r2;
            return;
        L5:
            r0 = false;
            goto L6
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            b();
            if (this.b == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            b();
            if (this.d == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ Object next() {
            return c();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a;
        }

        @Override // java.util.ListIterator
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ Object previous() {
            return d();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            if (this.c == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            g<K, V> r1 = this.c;
            if (r1 == this.b) goto L9;
            this.d = r1.d;
            this.a--;
        L10:
            LinkedListMultimap.access$300(this.g, r1);
            this.c = null;
            this.f = LinkedListMultimap.access$000(this.g);
            return;
        L9:
            this.b = r1.c;
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object r1) {
            e((Map.Entry) r1);
        }
    }

    private class i implements ListIterator<V> {

        @ParametricNullness
        final K a;
        int b;

        @CheckForNull
        g<K, V> c;

        @CheckForNull
        g<K, V> d;

        @CheckForNull
        g<K, V> f;
        final /* synthetic */ LinkedListMultimap g;

        i(@ParametricNullness LinkedListMultimap r1, K r2) {
            this.g = r1;
            this.a = r2;
            f r3 = (f) LinkedListMultimap.access$500(r1).get(r2);
            if (r3 != null) goto L5;
            g<K, V> r4 = null;
        L6:
            this.c = r4;
            return;
        L5:
            r4 = r3.a;
            goto L6
        }

        public i(@ParametricNullness LinkedListMultimap r4, K r5, int r6) {
            this.g = r4;
            f r7 = (f) LinkedListMultimap.access$500(r4).get(r5);
            if (r7 != null) goto L5;
            int r0 = 0;
        L6:
            com.google.common.base.o.s(r6, r0);
            if (r6 < (r0 / 2)) goto L15;
            if (r7 != null) goto L10;
            g<K, V> r8 = null;
        L11:
            this.f = r8;
            this.b = r0;
        L12:
            int r9 = r6 + 1;
            if (r6 >= r0) goto L22;
            previous();
            r6 = r9;
        L22:
            this.a = r5;
            this.d = null;
            return;
        L10:
            r8 = r7.b;
            goto L11
        L15:
            if (r7 != null) goto L17;
            g<K, V> r10 = null;
        L18:
            this.c = r10;
        L19:
            int r11 = r6 - 1;
            if (r6 <= 0) goto L22;
            next();
            r6 = r11;
            goto L19
        L17:
            r10 = r7.a;
            goto L18
        L5:
            r0 = r7.c;
            goto L6
        }

        @Override // java.util.ListIterator
        public void add(@ParametricNullness V r4) {
            this.f = LinkedListMultimap.access$600(this.g, this.a, r4, this.c);
            this.b++;
            this.d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.c == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.f == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @ParametricNullness
        @CanIgnoreReturnValue
        public V next() {
            g<K, V> r0 = this.c;
            if (r0 == null) goto L7;
            this.d = r0;
            this.f = r0;
            this.c = r0.f;
            this.b++;
            return r0.b;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        @ParametricNullness
        @CanIgnoreReturnValue
        public V previous() {
            g<K, V> r0 = this.f;
            if (r0 == null) goto L7;
            this.d = r0;
            this.c = r0;
            this.f = r0.g;
            this.b--;
            return r0.b;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            if (this.d == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            g<K, V> r1 = this.d;
            if (r1 == this.c) goto L9;
            this.f = r1.g;
            this.b--;
        L10:
            LinkedListMultimap.access$300(this.g, r1);
            this.d = null;
            return;
        L9:
            this.c = r1.f;
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        @Override // java.util.ListIterator
        public void set(@ParametricNullness V r2) {
            if (this.d == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.v(r0);
            this.d.b = r2;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    LinkedListMultimap() {
        this(12);
    }

    private LinkedListMultimap(int r1) {
        this.keyToKeyList = q0.c(r1);
    }

    private LinkedListMultimap(j0<? extends K, ? extends V> r2) {
        this(r2.keySet().size());
        putAll(r2);
    }

    static /* synthetic */ int access$000(LinkedListMultimap r0) {
        return r0.modCount;
    }

    static /* synthetic */ g access$100(LinkedListMultimap r0) {
        return r0.tail;
    }

    static /* synthetic */ g access$200(LinkedListMultimap r0) {
        return r0.head;
    }

    static /* synthetic */ void access$300(LinkedListMultimap r0, g r1) {
        r0.removeNode(r1);
    }

    static /* synthetic */ void access$400(LinkedListMultimap r0, Object r1) {
        r0.removeAllNodes(r1);
    }

    static /* synthetic */ Map access$500(LinkedListMultimap r0) {
        return r0.keyToKeyList;
    }

    static /* synthetic */ g access$600(LinkedListMultimap r0, Object r1, Object r2, g r3) {
        return r0.addNode(r1, r2, r3);
    }

    static /* synthetic */ int access$800(LinkedListMultimap r0) {
        return r0.size;
    }

    @CanIgnoreReturnValue
    private g<K, V> addNode(@ParametricNullness K r2, @ParametricNullness V r3, @CheckForNull g<K, V> r4) {
        g<K, V> r0 = new g(r2, r3);
        if (this.head != null) goto L6;
        this.tail = r0;
        this.head = r0;
        Map<K, f<K, V>> r5 = this.keyToKeyList;
        f<K, V> r6 = new f(r0);
    L5:
        r5.put(r2, r6);
        this.modCount++;
    L20:
        this.size++;
        return r0;
    L6:
        if (r4 != null) goto L11;
        g<K, V> r7 = this.tail;
        Objects.requireNonNull(r7);
        r7.c = r0;
        r0.d = this.tail;
        this.tail = r0;
        f<K, V> r8 = this.keyToKeyList.get(r2);
        if (r8 != null) goto L10;
        r5 = this.keyToKeyList;
        r6 = new f(r0);
        goto L5
    L10:
        r8.c++;
        g<K, V> r9 = r8.b;
        r9.f = r0;
        r0.g = r9;
        r8.b = r0;
        goto L20
    L11:
        f<K, V> r10 = this.keyToKeyList.get(r2);
        Objects.requireNonNull(r10);
        r10.c++;
        r0.d = r4.d;
        r0.g = r4.g;
        r0.c = r4;
        r0.f = r4;
        g<K, V> r11 = r4.g;
        if (r11 != null) goto L14;
        r10.a = r0;
    L15:
        g<K, V> r12 = r4.d;
        if (r12 != null) goto L18;
        this.head = r0;
    L19:
        r4.d = r0;
        r4.g = r0;
        goto L20
    L18:
        r12.c = r0;
        goto L19
    L14:
        r11.f = r0;
        goto L15
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap();
    }

    public static <K, V> LinkedListMultimap<K, V> create(int r1) {
        return new LinkedListMultimap(r1);
    }

    public static <K, V> LinkedListMultimap<K, V> create(j0<? extends K, ? extends V> r1) {
        return new LinkedListMultimap(r1);
    }

    private List<V> getCopy(@ParametricNullness K r2) {
        return Collections.unmodifiableList(Lists.k(new i(this, r2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    private void readObject(ObjectInputStream r5) throws IOException, ClassNotFoundException {
        r5.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int r0 = r5.readInt();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        put(r5.readObject(), r5.readObject());
        r1 = r1 + 1;
        goto L3
    }

    private void removeAllNodes(@ParametricNullness K r2) {
        Iterators.d(new i(this, r2));
    }

    private void removeNode(g<K, V> r4) {
        g<K, V> r0 = r4.d;
        g<K, V> r1 = r4.c;
        if (r0 == null) goto L5;
        r0.c = r1;
    L6:
        g<K, V> r2 = r4.c;
        if (r2 == null) goto L9;
        r2.d = r0;
    L11:
        if (r4.g == null) goto L13;
    L15:
        f<K, V> r3 = this.keyToKeyList.get(r4.a);
        Objects.requireNonNull(r3);
        r3.c--;
        g<K, V> r5 = r4.g;
        if (r5 != null) goto L18;
        g<K, V> r6 = r4.f;
        Objects.requireNonNull(r6);
        r3.a = r6;
    L19:
        g<K, V> r7 = r4.f;
        g<K, V> r8 = r4.g;
        if (r7 != null) goto L22;
        Objects.requireNonNull(r8);
        r3.b = r8;
    L23:
        this.size--;
        return;
    L22:
        r7.g = r8;
        goto L23
    L18:
        r5.f = r4.f;
        goto L19
    L13:
        if (r4.f != null) goto L15;
        f<K, V> r9 = this.keyToKeyList.remove(r4.a);
        Objects.requireNonNull(r9);
        r9.c = 0;
        this.modCount++;
        goto L23
    L9:
        this.tail = r0;
        goto L11
    L5:
        this.head = r1;
        goto L6
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r4) throws IOException {
        r4.defaultWriteObject();
        r4.writeInt(size());
        Iterator<Map.Entry<K, V>> r0 = entries().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<K, V> r1 = r0.next();
        r4.writeObject(r1.getKey());
        r4.writeObject(r1.getValue());
        goto L4
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.j0
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.containsEntry(r1, r2);
    }

    @Override // com.google.common.collect.j0
    public boolean containsKey(@CheckForNull Object r2) {
        return this.keyToKeyList.containsKey(r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public boolean containsValue(@CheckForNull Object r2) {
        return values().contains(r2);
    }

    @Override // com.google.common.collect.c
    Map<K, Collection<V>> createAsMap() {
        return new Multimaps.a(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ Collection createEntries() {
        return createEntries();
    }

    @Override // com.google.common.collect.c
    List<Map.Entry<K, V>> createEntries() {
        return new b(this);
    }

    @Override // com.google.common.collect.c
    Set<K> createKeySet() {
        return new c(this);
    }

    @Override // com.google.common.collect.c
    k0<K> createKeys() {
        return new Multimaps.c(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ Collection createValues() {
        return createValues();
    }

    @Override // com.google.common.collect.c
    List<V> createValues() {
        return new d(this);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection entries() {
        return entries();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.c
    Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object r1) {
        return get(r1);
    }

    @Override // com.google.common.collect.j0
    public List<V> get(@ParametricNullness K r2) {
        return new a(this, r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public boolean isEmpty() {
        if (this.head != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ k0 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public boolean put(@ParametricNullness K r2, @ParametricNullness V r3) {
        addNode(r2, r3, null);
        return true;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(j0 r1) {
        return super.putAll(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(@ParametricNullness Object r1, Iterable r2) {
        return super.putAll(r1, r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean remove(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.remove(r1, r2);
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Collection removeAll(Object r1) {
        return removeAll(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public List<V> removeAll(Object r2) {
        List<V> r0 = getCopy(r2);
        removeAllNodes(r2);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public List<V> replaceValues(@ParametricNullness K r3, Iterable<? extends V> r4) {
        List<V> r0 = getCopy(r3);
        i r1 = new i(this, r3);
        Iterator<? extends V> r5 = r4.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        if (r5.hasNext() == false) goto L9;
        r1.next();
        r1.set(r5.next());
    L9:
        if (r1.hasNext() == false) goto L12;
        r1.next();
        r1.remove();
    L12:
        if (r5.hasNext() == false) goto L14;
        r1.add(r5.next());
        goto L12
    L14:
        return r0;
    }

    @Override // com.google.common.collect.j0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public List<V> values() {
        return (List) super.values();
    }
}
