package org.apache.commons.lang3.tuple;

import java.io.Serializable;
import java.util.Map;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.builder.a;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Pair<L, R> implements Map.Entry<L, R>, Comparable<Pair<L, R>>, Serializable {
    private static final long serialVersionUID = 4954918890077093841L;

    public Pair() {
    }

    public static <L, R> Pair<L, R> of(L r1, R r2) {
        return new ImmutablePair(r1, r2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return compareTo((Pair) r1);
    }

    public int compareTo(Pair<L, R> r4) {
        return new a().g(getLeft(), r4.getLeft()).g(getRight(), r4.getRight()).t();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Map.Entry) == false) goto L14;
        Map.Entry r6 = (Map.Entry) r5;
        if (ObjectUtils.b(getKey(), r6.getKey()) == true) goto L10;
    L12:
        return false;
    L10:
        if (ObjectUtils.b(getValue(), r6.getValue()) == false) goto L12;
        return true;
    L14:
        return false;
    }

    @Override // java.util.Map.Entry
    public final L getKey() {
        return getLeft();
    }

    public abstract L getLeft();

    public abstract R getRight();

    @Override // java.util.Map.Entry
    public R getValue() {
        return getRight();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int r1 = 0;
        if (getKey() != null) goto L5;
        int r0 = 0;
    L7:
        if (getValue() == null) goto L11;
        r1 = getValue().hashCode();
    L11:
        return r0 ^ r1;
    L5:
        r0 = getKey().hashCode();
        goto L7
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append('(');
        r0.append(getLeft());
        r0.append(',');
        r0.append(getRight());
        r0.append(')');
        return r0.toString();
    }

    public String toString(String r4) {
        return String.format(r4, new Object[]{getLeft(), getRight()});
    }
}
