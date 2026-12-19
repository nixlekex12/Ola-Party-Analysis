package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class g implements Map.Entry {
    g() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        if (Objects.equal(getKey(), r5.getKey()) == true) goto L7;
        return false;
    L7:
        if (Objects.equal(getValue(), r5.getValue()) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // java.util.Map.Entry
    public abstract Object getKey();

    @Override // java.util.Map.Entry
    public abstract Object getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object r0 = getKey();
        Object r1 = getValue();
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

    public String toString() {
        return getKey() + ContainerUtils.KEY_VALUE_DELIMITER + getValue();
    }
}
