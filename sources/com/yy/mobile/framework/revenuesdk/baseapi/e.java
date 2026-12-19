package com.yy.mobile.framework.revenuesdk.baseapi;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RevenuePurchaseState.values().length];
            r0[RevenuePurchaseState.PURCHASED.ordinal()] = 1;
            r0[RevenuePurchaseState.PENDING.ordinal()] = 2;
            a = r0;
        }
    }

    public static final int a(@NotNull RevenuePurchaseState r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r3 = a.a[r2.ordinal()];
        if (r3 == 1) goto L6;
        if (r3 == 2) goto L8;
        return 0;
    L8:
        return 2;
    L6:
        return 1;
    }

    @NotNull
    public static final RevenuePurchaseState b(int r1) {
        if (r1 == 1) goto L9;
        if (r1 == 2) goto L11;
        return RevenuePurchaseState.UNSPECIFIED_STATE;
    L11:
        return RevenuePurchaseState.PENDING;
    L9:
        return RevenuePurchaseState.PURCHASED;
    }
}
