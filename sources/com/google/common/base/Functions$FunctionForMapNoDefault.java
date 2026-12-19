package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
class Functions$FunctionForMapNoDefault<K, V> implements g<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    Functions$FunctionForMapNoDefault(Map<K, V> r1) {
        this.map = (Map) o.p(r1);
    }

    @Override // com.google.common.base.g
    @ParametricNullness
    public V apply(@ParametricNullness K r4) {
        V r0 = this.map.get(r4);
        if (r0 == null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        o.k(r1, "Key '%s' not present in map", r4);
        return (V) k.a(r0);
    L5:
        if (this.map.containsKey(r4) == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof Functions$FunctionForMapNoDefault) == true) goto L5;
        return false;
    L5:
        return this.map.equals(((Functions$FunctionForMapNoDefault) r2).map);
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        String r0 = String.valueOf(this.map);
        StringBuilder r2 = new StringBuilder(r0.length() + 18);
        r2.append("Functions.forMap(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }
}
