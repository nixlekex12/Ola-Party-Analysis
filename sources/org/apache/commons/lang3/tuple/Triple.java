package org.apache.commons.lang3.tuple;

import java.io.Serializable;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.builder.a;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable {
    private static final long serialVersionUID = 1;

    public Triple() {
    }

    public static <L, M, R> Triple<L, M, R> of(L r1, M r2, R r3) {
        return new ImmutableTriple(r1, r2, r3);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return compareTo((Triple) r1);
    }

    public int compareTo(Triple<L, M, R> r4) {
        return new a().g(getLeft(), r4.getLeft()).g(getMiddle(), r4.getMiddle()).g(getRight(), r4.getRight()).t();
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Triple) == false) goto L16;
        Triple r6 = (Triple) r5;
        if (ObjectUtils.b(getLeft(), r6.getLeft()) == true) goto L10;
    L14:
        return false;
    L10:
        if (ObjectUtils.b(getMiddle(), r6.getMiddle()) == false) goto L14;
        if (ObjectUtils.b(getRight(), r6.getRight()) == false) goto L14;
        return true;
    L16:
        return false;
    }

    public abstract L getLeft();

    public abstract M getMiddle();

    public abstract R getRight();

    public int hashCode() {
        int r1 = 0;
        if (getLeft() != null) goto L5;
        int r0 = 0;
    L7:
        if (getMiddle() != null) goto L9;
        int r2 = 0;
    L10:
        int r3 = r0 ^ r2;
        if (getRight() == null) goto L15;
        r1 = getRight().hashCode();
    L15:
        return r3 ^ r1;
    L9:
        r2 = getMiddle().hashCode();
        goto L10
    L5:
        r0 = getLeft().hashCode();
        goto L7
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append('(');
        r0.append(getLeft());
        r0.append(',');
        r0.append(getMiddle());
        r0.append(',');
        r0.append(getRight());
        r0.append(')');
        return r0.toString();
    }

    public String toString(String r4) {
        return String.format(r4, new Object[]{getLeft(), getMiddle(), getRight()});
    }
}
