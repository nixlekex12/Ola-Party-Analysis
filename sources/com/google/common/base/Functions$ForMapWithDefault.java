package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
class Functions$ForMapWithDefault<K, V> implements g<K, V>, Serializable {
    private static final long serialVersionUID = 0;

    @ParametricNullness
    final V defaultValue;
    final Map<K, ? extends V> map;

    Functions$ForMapWithDefault(Map<K, ? extends V> r1, @ParametricNullness V r2) {
        this.map = (Map) o.p(r1);
        this.defaultValue = r2;
    }

    @Override // com.google.common.base.g
    @ParametricNullness
    public V apply(@ParametricNullness K r3) {
        V r0 = this.map.get(r3);
        if (r0 != null) goto L9;
        if (this.map.containsKey(r3) == true) goto L9;
        return this.defaultValue;
    L9:
        return (V) k.a(r0);
    }

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof Functions$ForMapWithDefault) == false) goto L10;
        Functions$ForMapWithDefault r5 = (Functions$ForMapWithDefault) r4;
        if (this.map.equals(r5.map) == true) goto L7;
        return false;
    L7:
        if (l.a(this.defaultValue, r5.defaultValue) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return l.b(new Object[]{this.map, this.defaultValue});
    }

    public String toString() {
        String r0 = String.valueOf(this.map);
        String r1 = String.valueOf(this.defaultValue);
        StringBuilder r3 = new StringBuilder((r0.length() + 33) + r1.length());
        r3.append("Functions.forMap(");
        r3.append(r0);
        r3.append(", defaultValue=");
        r3.append(r1);
        r3.append(")");
        return r3.toString();
    }
}
