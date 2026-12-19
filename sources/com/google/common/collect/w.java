package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class w<K, V> extends z implements Map.Entry<K, V> {
    protected w() {
    }

    protected abstract Map.Entry<K, V> a();

    public boolean equals(@CheckForNull Object r2) {
        return a().equals(r2);
    }

    @Override // java.util.Map.Entry
    @ParametricNullness
    public K getKey() {
        return a().getKey();
    }

    @ParametricNullness
    public V getValue() {
        return a().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return a().hashCode();
    }

    @ParametricNullness
    public V setValue(@ParametricNullness V r2) {
        return a().setValue(r2);
    }

    protected boolean standardEquals(@CheckForNull Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        if (com.google.common.base.l.a(getKey(), r5.getKey()) == true) goto L7;
        return false;
    L7:
        if (com.google.common.base.l.a(getValue(), r5.getValue()) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }
}
