package com.google.android.libraries.places.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzgs extends LinkedHashMap {
    zzgs(int r1, float r2, boolean r3) {
        super(16, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry r2) {
        if (size() <= 10) goto L6;
        return true;
    L6:
        return false;
    }
}
