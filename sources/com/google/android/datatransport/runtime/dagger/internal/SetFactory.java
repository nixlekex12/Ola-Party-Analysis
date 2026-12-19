package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class SetFactory<T> implements Factory<Set<T>> {
    private static final Factory<Set<Object>> EMPTY_FACTORY = null;
    private final List<a<Collection<T>>> collectionProviders;
    private final List<a<T>> individualProviders;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.dagger.internal.SetFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder<T> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final List<a<Collection<T>>> collectionProviders;
        private final List<a<T>> individualProviders;

        static {
        }

        private Builder(int r1, int r2) {
            this.individualProviders = DaggerCollections.presizedList(r1);
            this.collectionProviders = DaggerCollections.presizedList(r2);
        }

        /* synthetic */ Builder(int r1, int r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public Builder<T> addCollectionProvider(a<? extends Collection<? extends T>> r2) {
            this.collectionProviders.add(r2);
            return this;
        }

        public Builder<T> addProvider(a<? extends T> r2) {
            this.individualProviders.add(r2);
            return this;
        }

        public SetFactory<T> build() {
            return new SetFactory(this.individualProviders, this.collectionProviders, null);
        }
    }

    static {
        EMPTY_FACTORY = InstanceFactory.create(Collections.emptySet());
    }

    private SetFactory(List<a<T>> r1, List<a<Collection<T>>> r2) {
        this.individualProviders = r1;
        this.collectionProviders = r2;
    }

    /* synthetic */ SetFactory(List r1, List r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    public static <T> Builder<T> builder(int r2, int r3) {
        return new Builder(r2, r3, null);
    }

    public static <T> Factory<Set<T>> empty() {
        return (Factory<Set<T>>) EMPTY_FACTORY;
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public Set<T> get() {
        int r0 = this.individualProviders.size();
        ArrayList r1 = new ArrayList(this.collectionProviders.size());
        int r2 = this.collectionProviders.size();
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        Collection<T> r5 = this.collectionProviders.get(r4).get();
        r0 = r0 + r5.size();
        r1.add(r5);
        r4 = r4 + 1;
        goto L3
    L5:
        HashSet r6 = DaggerCollections.newHashSetWithExpectedSize(r0);
        int r7 = this.individualProviders.size();
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L8;
        r6.add(Preconditions.checkNotNull(this.individualProviders.get(r8).get()));
        r8 = r8 + 1;
        goto L6
    L8:
        int r9 = r1.size();
    L9:
        if (r3 >= r9) goto L16;
        Iterator r10 = ((Collection) r1.get(r3)).iterator();
    L12:
        if (r10.hasNext() == false) goto L14;
        r6.add(Preconditions.checkNotNull(r10.next()));
        goto L12
    L14:
        r3 = r3 + 1;
        goto L9
    L16:
        return Collections.unmodifiableSet(r6);
    }
}
