package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EnumHashBiMap<K extends Enum<K>, V> extends AbstractBiMap<K, V> {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private transient Class<K> keyType;

    private EnumHashBiMap(Class<K> r3) {
        super(new EnumMap(r3), Maps.q(r3.getEnumConstants().length));
        this.keyType = r3;
    }

    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(Class<K> r1) {
        return new EnumHashBiMap(r1);
    }

    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(Map<K, ? extends V> r1) {
        EnumHashBiMap<K, V> r0 = create(EnumBiMap.inferKeyType(r1));
        r0.putAll(r1);
        return r0;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        this.keyType = (Class) r4.readObject();
        setDelegates(new EnumMap(this.keyType), new HashMap((this.keyType.getEnumConstants().length * 3) / 2));
        v0.b(this, r4);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.defaultWriteObject();
        r2.writeObject(this.keyType);
        v0.i(this, r2);
    }

    K checkKey(K r1) {
        return (K) com.google.common.base.o.p(r1);
    }

    @Override // com.google.common.collect.AbstractBiMap
    /* bridge */ /* synthetic */ Object checkKey(Object r1) {
        return checkKey((Enum) r1);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ boolean containsValue(@CheckForNull Object r1) {
        return super.containsValue(r1);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V forcePut(K r1, @ParametricNullness V r2) {
        return (V) super.forcePut(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.k
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object forcePut(Object r1, @ParametricNullness Object r2) {
        return forcePut((Enum) r1, r2);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.k
    public /* bridge */ /* synthetic */ k inverse() {
        return super.inverse();
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    public Class<K> keyType() {
        return this.keyType;
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V put(K r1, @ParametricNullness V r2) {
        return (V) super.put(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object put(Object r1, @ParametricNullness Object r2) {
        return put((Enum) r1, r2);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ void putAll(Map r1) {
        super.putAll(r1);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r1) {
        return super.remove(r1);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }
}
