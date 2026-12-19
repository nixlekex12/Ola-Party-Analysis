package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class g<T> extends h1<T> {

    @CheckForNull
    private T a;

    protected g(@CheckForNull T r1) {
        this.a = r1;
    }

    @CheckForNull
    protected abstract T a(T r1);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        T r0 = this.a;
        if (r0 == null) goto L7;
        this.a = a(r0);
        return r0;
    L7:
        throw new NoSuchElementException();
    }
}
