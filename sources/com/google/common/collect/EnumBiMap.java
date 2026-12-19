package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EnumBiMap<K extends Enum<K>, V extends Enum<V>> extends AbstractBiMap<K, V> {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private transient Class<K> keyType;
    private transient Class<V> valueType;

    private EnumBiMap(Class<K> r3, Class<V> r4) {
        super(new EnumMap(r3), new EnumMap(r4));
        this.keyType = r3;
        this.valueType = r4;
    }

    public static <K extends Enum<K>, V extends Enum<V>> EnumBiMap<K, V> create(Class<K> r1, Class<V> r2) {
        return new EnumBiMap(r1, r2);
    }

    public static <K extends Enum<K>, V extends Enum<V>> EnumBiMap<K, V> create(Map<K, V> r2) {
        EnumBiMap<K, V> r0 = create(inferKeyType(r2), inferValueType(r2));
        r0.putAll(r2);
        return r0;
    }

    static <K extends Enum<K>> Class<K> inferKeyType(Map<K, ?> r1) {
        if ((r1 instanceof EnumBiMap) == false) goto L7;
        return ((EnumBiMap) r1).keyType();
    L7:
        if ((r1 instanceof EnumHashBiMap) == true) goto L9;
        com.google.common.base.o.d(!r1.isEmpty());
        return r1.keySet().iterator().next().getDeclaringClass();
    L9:
        return ((EnumHashBiMap) r1).keyType();
    }

    private static <V extends Enum<V>> Class<V> inferValueType(Map<?, V> r1) {
        if ((r1 instanceof EnumBiMap) == true) goto L5;
        com.google.common.base.o.d(!r1.isEmpty());
        return r1.values().iterator().next().getDeclaringClass();
    L5:
        return ((EnumBiMap) r1).valueType;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        this.keyType = (Class) r4.readObject();
        this.valueType = (Class) r4.readObject();
        setDelegates(new EnumMap(this.keyType), new EnumMap(this.valueType));
        v0.b(this, r4);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.defaultWriteObject();
        r2.writeObject(this.keyType);
        r2.writeObject(this.valueType);
        v0.i(this, r2);
    }

    K checkKey(K r1) {
        return (K) com.google.common.base.o.p(r1);
    }

    @Override // com.google.common.collect.AbstractBiMap
    /* bridge */ /* synthetic */ Object checkKey(Object r1) {
        return checkKey((Enum) r1);
    }

    V checkValue(V r1) {
        return (V) com.google.common.base.o.p(r1);
    }

    @Override // com.google.common.collect.AbstractBiMap
    /* bridge */ /* synthetic */ Object checkValue(Object r1) {
        return checkValue((Enum) r1);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.k
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object forcePut(@ParametricNullness Object r1, @ParametricNullness Object r2) {
        return super.forcePut(r1, r2);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object put(@ParametricNullness Object r1, @ParametricNullness Object r2) {
        return super.put(r1, r2);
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

    public Class<V> valueType() {
        return this.valueType;
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }
}
