package com.yy.mobile.framework.revenue.gppay.purchase;

import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final RevenuePurchaseState a(int r1) {
        if (r1 == 0) goto L11;
        if (r1 == 1) goto L13;
        if (r1 != 2) goto L11;
        return RevenuePurchaseState.PENDING;
    L13:
        return RevenuePurchaseState.PURCHASED;
    L11:
        return RevenuePurchaseState.UNSPECIFIED_STATE;
    }
}
