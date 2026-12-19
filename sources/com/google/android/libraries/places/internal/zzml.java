package com.google.android.libraries.places.internal;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzml implements Comparator {
    zzml() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r1, Object r2) {
        return ((String) ((Map.Entry) r1).getKey()).compareTo((String) ((Map.Entry) r2).getKey());
    }
}
