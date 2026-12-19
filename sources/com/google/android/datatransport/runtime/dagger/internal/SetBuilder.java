package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class SetBuilder<T> {
    private final List<T> contributions;

    private SetBuilder(int r2) {
        this.contributions = new ArrayList(r2);
    }

    public static <T> SetBuilder<T> newSetBuilder(int r1) {
        return new SetBuilder(r1);
    }

    public SetBuilder<T> add(T r3) {
        this.contributions.add((T) Preconditions.checkNotNull(r3, "Set contributions cannot be null"));
        return this;
    }

    public SetBuilder<T> addAll(Collection<? extends T> r4) {
        Iterator<? extends T> r0 = r4.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Preconditions.checkNotNull(r0.next(), "Set contributions cannot be null");
        goto L4
    L6:
        this.contributions.addAll(r4);
        return this;
    }

    public Set<T> build() {
        int r0 = this.contributions.size();
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L9;
        return Collections.unmodifiableSet(new HashSet(this.contributions));
    L9:
        return Collections.singleton(this.contributions.get(0));
    L11:
        return Collections.emptySet();
    }
}
