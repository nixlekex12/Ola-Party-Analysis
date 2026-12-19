package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements i0<K, V> {

    @GwtIncompatible
    private static final long serialVersionUID = 0;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableListMultimap<V, K> inverse;

    public static final class a<K, V> extends ImmutableMultimap.c<K, V> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultimap.c
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultimap.c c(Object r1, Object r2) {
            return g(r1, r2);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultimap.c d(Map.Entry r1) {
            return h(r1);
        }

        public ImmutableListMultimap<K, V> f() {
            return (ImmutableListMultimap) super.a();
        }

        @CanIgnoreReturnValue
        public a<K, V> g(K r1, V r2) {
            super.c(r1, r2);
            return this;
        }

        @CanIgnoreReturnValue
        public a<K, V> h(Map.Entry<? extends K, ? extends V> r1) {
            super.d(r1);
            return this;
        }

        @CanIgnoreReturnValue
        @Beta
        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
            super.e(r1);
            return this;
        }
    }

    ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> r1, int r2) {
        super(r1, r2);
    }

    public static <K, V> a<K, V> builder() {
        return new a();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(j0<? extends K, ? extends V> r2) {
        if (r2.isEmpty() == false) goto L7;
        return of();
    L7:
        if ((r2 instanceof ImmutableListMultimap) == false) goto L12;
        ImmutableListMultimap<K, V> r0 = (ImmutableListMultimap) r2;
        if (r0.isPartialView() == true) goto L12;
        return r0;
    L12:
        return fromMapEntries(r2.asMap().entrySet(), null);
    }

    @Beta
    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
        return new a().i(r1).f();
    }

    static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> r5, Comparator<? super V> r6) {
        if (r5.isEmpty() == true) goto L5;
        ImmutableMap.b r0 = new ImmutableMap.b(r5.size());
        int r1 = 0;
        Iterator<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L17;
        Map.Entry<? extends K, ? extends Collection<? extends V>> r2 = r7.next();
        K r3 = r2.getKey();
        Collection<? extends V> r4 = r2.getValue();
        if (r6 != null) goto L12;
        ImmutableList r8 = ImmutableList.copyOf(r4);
    L14:
        if (r8.isEmpty() == true) goto L8;
        r0.g(r3, r8);
        r1 = r1 + r8.size();
        goto L8
    L12:
        r8 = ImmutableList.sortedCopyOf(r6, r4);
        goto L14
    L17:
        return new ImmutableListMultimap(r0.d(), r1);
    L5:
        return of();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableListMultimap<V, K> invert() {
        a r0 = builder();
        h1 r1 = entries().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Map.Entry r2 = (Map.Entry) r1.next();
        r0.g(r2.getValue(), r2.getKey());
        goto L4
    L6:
        ImmutableListMultimap<V, K> r3 = r0.f();
        r3.inverse = this;
        return r3;
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K r1, V r2) {
        a r0 = builder();
        r0.g(r1, r2);
        return r0.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K r1, V r2, K r3, V r4) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        return r0.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        r0.g(r5, r6);
        return r0.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6, K r7, V r8) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        r0.g(r5, r6);
        r0.g(r7, r8);
        return r0.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        r0.g(r5, r6);
        r0.g(r7, r8);
        r0.g(r9, r10);
        return r0.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    private void readObject(ObjectInputStream r11) throws IOException, ClassNotFoundException {
        r11.defaultReadObject();
        int r0 = r11.readInt();
        if (r0 < 0) goto L20;
        ImmutableMap.b r1 = ImmutableMap.builder();
        int r3 = 0;
        int r4 = 0;
    L5:
        if (r3 >= r0) goto L22;
        Object r5 = r11.readObject();
        int r6 = r11.readInt();
        if (r6 <= 0) goto L12;
        ImmutableList.a r7 = ImmutableList.builder();
        int r8 = 0;
    L9:
        if (r8 >= r6) goto L11;
        r7.i(r11.readObject());
        r8 = r8 + 1;
        goto L9
    L11:
        r1.g(r5, r7.k());
        r4 = r4 + r6;
        r3 = r3 + 1;
        goto L5
    L12:
        StringBuilder r2 = new StringBuilder(31);
        r2.append("Invalid value count ");
        r2.append(r6);
        throw new InvalidObjectException(r2.toString());
    L22:
        ImmutableMap r12 = r1.d();     // Catch: IllegalArgumentException -> L17
        ImmutableMultimap.d.a.b(this, r12);
        ImmutableMultimap.d.b.a(this, r4);
        return;
    L17:
        e = move-exception;
        throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
    L20:
        StringBuilder r9 = new StringBuilder(29);
        r9.append("Invalid key count ");
        r9.append(r0);
        throw new InvalidObjectException(r9.toString());
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r1) throws IOException {
        r1.defaultWriteObject();
        v0.j(this, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ ImmutableCollection get(Object r1) {
        return get(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public ImmutableList<V> get(K r2) {
        ImmutableList<V> r3 = (ImmutableList) this.map.get(r2);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return ImmutableList.of();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection get(Object r1) {
        return get(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ List get(Object r1) {
        return get(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> r0 = this.inverse;
        if (r0 != null) goto L6;
        ImmutableListMultimap<V, K> r1 = invert();
        this.inverse = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public /* bridge */ /* synthetic */ ImmutableMultimap inverse() {
        return inverse();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ ImmutableCollection removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableList<V> removeAll(@CheckForNull Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ List removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ ImmutableCollection replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableList<V> replaceValues(K r1, Iterable<? extends V> r2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ List replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }
}
