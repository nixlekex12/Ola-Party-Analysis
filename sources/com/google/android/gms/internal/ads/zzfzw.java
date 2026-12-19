package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzfzw implements Map.Entry {
    zzfzw() {
    }

    @Override // java.util.Map.Entry
    public final boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        if (zzfya.zza(getKey(), r5.getKey()) == false) goto L10;
        if (zzfya.zza(getValue(), r5.getValue()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.Map.Entry
    public abstract Object getKey();

    @Override // java.util.Map.Entry
    public abstract Object getValue();

    @Override // java.util.Map.Entry
    public final int hashCode() {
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

    @Override // java.util.Map.Entry
    public Object setValue(Object r1) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return String.valueOf(getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(getValue());
    }
}
