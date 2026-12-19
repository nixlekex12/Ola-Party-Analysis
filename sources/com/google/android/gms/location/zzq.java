package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzq implements Comparator {
    zzq() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r5, Object r6) {
        ActivityTransition r7 = (ActivityTransition) r5;
        ActivityTransition r8 = (ActivityTransition) r6;
        Preconditions.checkNotNull(r7);
        Preconditions.checkNotNull(r8);
        int r0 = r7.getActivityType();
        int r1 = r8.getActivityType();
        if (r0 == r1) goto L7;
        if (r0 >= r1) goto L15;
        return -1;
    L15:
        return 1;
    L7:
        int r9 = r7.getTransitionType();
        int r10 = r8.getTransitionType();
        if (r9 != r10) goto L10;
        return 0;
    L10:
        if (r9 >= r10) goto L14;
        return -1;
    L14:
        return 1;
    }
}
