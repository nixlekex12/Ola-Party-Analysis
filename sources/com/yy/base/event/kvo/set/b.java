package com.yy.base.event.kvo.set;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.base.event.kvo.e;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public class b<E> implements Set<E> {
    private final HashSet<E> a;
    public final e b;
    public final String c;

    public b(e r1, String r2) {
        this.b = r1;
        this.c = r2;
        this.a = new HashSet();
    }

    void a() {
        com.yy.base.event.kvo.b r0 = com.yy.base.event.kvo.b.l(this.b, this.c);
        r0.s(this);
        r0.r(this);
        this.b.notifyEvent(r0);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(E r2) {
        boolean r3 = this.a.add(r2);
        a();
        return r3;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(@NonNull Collection<? extends E> r2) {
        boolean r3 = this.a.addAll(r2);
        a();
        return r3;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.a.clear();
        a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(@Nullable Object r2) {
        return this.a.contains(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@NonNull Collection<?> r2) {
        return this.a.containsAll(r2);
    }

    @Override // java.lang.Iterable
    @RequiresApi
    public void forEach(@NonNull Consumer<? super E> r2) {
        this.a.forEach(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @NonNull
    public Iterator<E> iterator() {
        return new c(this.a.iterator(), this);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(@Nullable Object r2) {
        boolean r3 = this.a.remove(r2);
        a();
        return r3;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@NonNull Collection<?> r2) {
        boolean r3 = this.a.removeAll(r2);
        a();
        return r3;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@NonNull Collection<?> r2) {
        boolean r3 = this.a.retainAll(r2);
        a();
        return r3;
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.a.size();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @NonNull
    @RequiresApi
    public Spliterator<E> spliterator() {
        return a.a(this.a);
    }

    @Override // java.util.Set, java.util.Collection
    @NonNull
    public Object[] toArray() {
        return this.a.toArray();
    }

    @Override // java.util.Set, java.util.Collection
    @NonNull
    public <T> T[] toArray(@NonNull T[] r2) {
        return (T[]) this.a.toArray(r2);
    }
}
