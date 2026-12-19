package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class b<K, V> implements Map.Entry<K, V> {
    b() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        if (com.google.common.base.l.a(getKey(), r5.getKey()) == true) goto L7;
        return false;
    L7:
        if (com.google.common.base.l.a(getValue(), r5.getValue()) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // java.util.Map.Entry
    @ParametricNullness
    public abstract K getKey();

    @Override // java.util.Map.Entry
    @ParametricNullness
    public abstract V getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        K r0 = getKey();
        V r1 = getValue();
        int r2 = 0;
        if (r0 != null) goto L5;
        int r3 = 0;
    L6:
        if (r1 == null) goto L10;
        r2 = r1.hashCode();
    L10:
        return r3 ^ r2;
    L5:
        r3 = r0.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    @ParametricNullness
    public V setValue(@ParametricNullness V r1) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        String r0 = String.valueOf(getKey());
        String r1 = String.valueOf(getValue());
        StringBuilder r3 = new StringBuilder((r0.length() + 1) + r1.length());
        r3.append(r0);
        r3.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r3.append(r1);
        return r3.toString();
    }
}
