package com.hgrouter.navigate.utils;

import android.annotation.TargetApi;
import androidx.annotation.NonNull;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes3.dex */
public class b<T> extends AbstractList<T> {
    private final LinkedList<a<T>> a;
    private final int b;

    private static class a<T> {
        int a;
        T b;

        a(T r1, int r2) {
            this.b = r1;
            this.a = r2;
        }
    }

    /* JADX INFO: renamed from: com.hgrouter.navigate.utils.b$b, reason: collision with other inner class name */
    private class C0478b implements Iterator<T> {
        private final ListIterator<a<T>> a;
        final /* synthetic */ b b;

        /* JADX INFO: renamed from: com.hgrouter.navigate.utils.b$b$a */
        class a implements Consumer<a<T>> {
            final /* synthetic */ Consumer a;
            final /* synthetic */ C0478b b;

            a(C0478b r1, Consumer r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(a<T> r2) {
                d.a(this.a, r2.b);
            }

            @Override // java.util.function.Consumer
            public /* bridge */ /* synthetic */ void accept(Object r1) {
                a((a) r1);
            }
        }

        public C0478b(b r2) {
            this(r2, 0);
        }

        public C0478b(b r1, int r2) {
            this.b = r1;
            this.a = b.a(r1).listIterator(r2);
        }

        @Override // java.util.Iterator
        @TargetApi(24)
        public void forEachRemaining(Consumer<? super T> r3) {
            c.a(this.a, new a(this, r3));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.a.next().b;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }
    }

    public b() {
        this(0);
    }

    public b(int r2) {
        this.a = new LinkedList();
        this.b = r2;
    }

    static /* bridge */ /* synthetic */ LinkedList a(b r0) {
        return r0.a;
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public void add(int r1, T r2) {
        throw new UnsupportedOperationException("不支持添加到指定位置");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T r2) {
        return b(r2, this.b);
    }

    public boolean b(T r4, int r5) {
        a<T> r0 = new a(r4, r5);
        if (this.a.isEmpty() == false) goto L6;
        this.a.add(r0);
        return true;
    L6:
        ListIterator<a<T>> r6 = this.a.listIterator();
    L8:
        if (r6.hasNext() == false) goto L13;
        if (r6.next().a >= r5) goto L8;
        r6.previous();
        r6.add(r0);
        return true;
    L13:
        this.a.addLast(r0);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int r2) {
        return this.a.get(r2).b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NonNull
    public Iterator<T> iterator() {
        return new C0478b(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        Iterator<a<T>> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().b != r3) goto L4;
        r0.remove();
        return true;
    L9:
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int r2, T r3) {
        a<T> r4 = this.a.get(r2);
        T r0 = r4.b;
        r4.b = r3;
        return r0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.a.size();
    }
}
