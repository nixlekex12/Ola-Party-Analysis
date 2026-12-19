package com.alibaba.sdk.android.oss.common.utils;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CaseInsensitiveHashMap<k, v> extends HashMap<k, v> {
    public CaseInsensitiveHashMap() {
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public v get(Object r2) {
        if (r2 == null) goto L14;
        if (containsKey(r2) == true) goto L14;
        if ((r2 instanceof String) == false) goto L14;
        String r3 = ((String) r2).toLowerCase();
        if (containsKey(r3) == true) goto L10;
        return null;
    L10:
        return get(r3);
    L14:
        return (v) super.get(r2);
    }
}
