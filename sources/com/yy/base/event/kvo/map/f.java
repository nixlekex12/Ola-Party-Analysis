package com.yy.base.event.kvo.map;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
class f<T> implements Iterator<T> {
    private final Iterator<T> a;
    private final s b;

    public f(Iterator<T> r1, s r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // java.util.Iterator
    @RequiresApi
    public void forEachRemaining(@NonNull Consumer<? super T> r2) {
        a.a(this.a, r2);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.a.remove();
        this.b.a();
    }
}
