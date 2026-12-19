package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements k<K, V> {

    private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        SerializedForm(ImmutableBiMap<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        a<K, V> makeBuilder(int r2) {
            return new a(r2);
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        /* bridge */ /* synthetic */ ImmutableMap.b makeBuilder(int r1) {
            return makeBuilder(r1);
        }
    }

    public static final class a<K, V> extends ImmutableMap.b<K, V> {
        public a() {
        }

        a(int r1) {
            super(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        public /* bridge */ /* synthetic */ ImmutableMap a() {
            return l();
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @DoNotCall
        @Deprecated
        public /* bridge */ /* synthetic */ ImmutableMap c() {
            return m();
        }

        @Override // com.google.common.collect.ImmutableMap.b
        public /* bridge */ /* synthetic */ ImmutableMap d() {
            return n();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMap.b g(Object r1, Object r2) {
            return o(r1, r2);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMap.b h(Map.Entry r1) {
            return p(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        @Beta
        public /* bridge */ /* synthetic */ ImmutableMap.b i(Iterable r1) {
            return q(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMap.b j(Map r1) {
            return r(r1);
        }

        public ImmutableBiMap<K, V> l() {
            return n();
        }

        @DoNotCall
        @Deprecated
        public ImmutableBiMap<K, V> m() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        public ImmutableBiMap<K, V> n() {
            int r0 = this.c;
            if (r0 != 0) goto L7;
            return ImmutableBiMap.of();
        L7:
            if (this.a != null) goto L9;
        L12:
            this.d = true;
            return new RegularImmutableBiMap(this.b, this.c);
        L9:
            if (this.d == false) goto L11;
            this.b = Arrays.copyOf(this.b, r0 * 2);
        L11:
            ImmutableMap.b.k(this.b, this.c, this.a);
            goto L12
        }

        @CanIgnoreReturnValue
        public a<K, V> o(K r1, V r2) {
            super.g(r1, r2);
            return this;
        }

        @CanIgnoreReturnValue
        public a<K, V> p(Map.Entry<? extends K, ? extends V> r1) {
            super.h(r1);
            return this;
        }

        @CanIgnoreReturnValue
        @Beta
        public a<K, V> q(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
            super.i(r1);
            return this;
        }

        @CanIgnoreReturnValue
        public a<K, V> r(Map<? extends K, ? extends V> r1) {
            super.j(r1);
            return this;
        }
    }

    ImmutableBiMap() {
    }

    public static <K, V> a<K, V> builder() {
        return new a();
    }

    @Beta
    public static <K, V> a<K, V> builderWithExpectedSize(int r1) {
        m.b(r1, "expectedSize");
        return new a(r1);
    }

    @Beta
    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r2) {
        if ((r2 instanceof Collection) == false) goto L5;
        int r0 = ((Collection) r2).size();
    L7:
        return new a(r0).q(r2).l();
    L5:
        r0 = 4;
        goto L7
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> r2) {
        if ((r2 instanceof ImmutableBiMap) == false) goto L8;
        ImmutableBiMap<K, V> r0 = (ImmutableBiMap) r2;
        if (r0.isPartialView() == true) goto L8;
        return r0;
    L8:
        return copyOf(r2.entrySet());
    }

    public static <K, V> ImmutableBiMap<K, V> of() {
        return RegularImmutableBiMap.EMPTY;
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r3, V r4) {
        m.a(r3, r4);
        return new RegularImmutableBiMap(new Object[]{r3, r4}, 1);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r3, V r4, K r5, V r6) {
        m.a(r3, r4);
        m.a(r5, r6);
        return new RegularImmutableBiMap(new Object[]{r3, r4, r5, r6}, 2);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        return new RegularImmutableBiMap(new Object[]{r3, r4, r5, r6, r7, r8}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        m.a(r9, r10);
        return new RegularImmutableBiMap(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        m.a(r9, r10);
        m.a(r11, r12);
        return new RegularImmutableBiMap(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12, K r13, V r14) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        m.a(r9, r10);
        m.a(r11, r12);
        m.a(r13, r14);
        return new RegularImmutableBiMap(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13, K r14, V r15, K r16, V r17) {
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        m.a(r12, r13);
        m.a(r14, r15);
        m.a(r16, r17);
        return new RegularImmutableBiMap(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13, K r14, V r15, K r16, V r17, K r18, V r19) {
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        m.a(r12, r13);
        m.a(r14, r15);
        m.a(r16, r17);
        m.a(r18, r19);
        return new RegularImmutableBiMap(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13, K r14, V r15, K r16, V r17, K r18, V r19, K r20, V r21) {
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        m.a(r12, r13);
        m.a(r14, r15);
        m.a(r16, r17);
        m.a(r18, r19);
        m.a(r20, r21);
        return new RegularImmutableBiMap(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13, K r14, V r15, K r16, V r17, K r18, V r19, K r20, V r21, K r22, V r23) {
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        m.a(r12, r13);
        m.a(r14, r15);
        m.a(r16, r17);
        m.a(r18, r19);
        m.a(r20, r21);
        m.a(r22, r23);
        return new RegularImmutableBiMap(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23}, 10);
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... r0) {
        return copyOf(Arrays.asList(r0));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* bridge */ /* synthetic */ ImmutableCollection createValues() {
        return createValues();
    }

    @Override // com.google.common.collect.ImmutableMap
    final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.k
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V forcePut(K r1, V r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k
    public abstract ImmutableBiMap<V, K> inverse();

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ k inverse() {
        return inverse();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ ImmutableCollection values() {
        return values();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Set values() {
        return values();
    }

    @Override // com.google.common.collect.ImmutableMap
    Object writeReplace() {
        return new SerializedForm(this);
    }
}
