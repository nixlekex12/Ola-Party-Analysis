package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzu implements Comparator {
    zzu() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        DetectedActivity r5 = (DetectedActivity) r3;
        DetectedActivity r6 = (DetectedActivity) r4;
        Preconditions.checkNotNull(r5);
        Preconditions.checkNotNull(r6);
        int r0 = Integer.valueOf(r6.getConfidence()).compareTo(Integer.valueOf(r5.getConfidence()));
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return Integer.valueOf(r5.getType()).compareTo(Integer.valueOf(r6.getType()));
    }
}
