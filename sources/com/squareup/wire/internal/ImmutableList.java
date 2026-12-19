package com.squareup.wire.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ImmutableList<T> extends b<T> implements RandomAccess, Serializable {
    private final ArrayList<T> list;

    public ImmutableList(@NotNull List<? extends T> r2) {
        Intrinsics.g(r2, "list");
        this.list = new ArrayList(r2);
    }

    private final Object writeReplace() throws ObjectStreamException {
        List r0 = Collections.unmodifiableList(this.list);
        Intrinsics.d(r0, "Collections.unmodifiableList(this)");
        return r0;
    }

    @Override // kotlin.collections.b, java.util.List
    public T get(int r2) {
        return this.list.get(r2);
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.list.size();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        Object[] r0 = this.list.toArray(new Object[0]);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
