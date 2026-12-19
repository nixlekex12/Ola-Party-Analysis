package com.yy.base.event.kvo.list;

import com.yy.base.event.kvo.e;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
public class b<T> implements ListIterator<T> {
    private final e a;
    private final String b;
    private final ListIterator<T> c;
    private final a<T> d;
    private int f;

    public b(e r2, String r3, a<T> r4) {
        this(r2, r3, r4, 0);
    }

    public b(e r1, String r2, a<T> r3, int r4) {
        this.a = r1;
        this.d = r3;
        this.c = r3.e().listIterator(r4);
        this.b = r2;
    }

    @Override // java.util.ListIterator
    public void add(T r5) {
        this.c.add(r5);
        KvoListHelper.c(this.a, this.b, this.d, this.c.previousIndex(), 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.c.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        this.f = 1;
        return this.c.next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.c.nextIndex();
    }

    @Override // java.util.ListIterator
    public T previous() {
        this.f = 2;
        return this.c.previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.c.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        this.c.remove();
        KvoListHelper.f(this.a, this.b, this.d, this.c.nextIndex(), 1);
    }

    @Override // java.util.ListIterator
    public void set(T r5) {
        this.c.set(r5);
        e r6 = this.a;
        String r0 = this.b;
        a<T> r1 = this.d;
        if (this.f != 1) goto L5;
        int r2 = this.c.previousIndex();
    L6:
        KvoListHelper.g(r6, r0, r1, r2, 1);
        return;
    L5:
        r2 = this.c.nextIndex();
        goto L6
    }
}
