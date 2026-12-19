package com.yy.hiyo.wallet.prop.gift.ui.svgaflymic;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends com.yy.hiyo.wallet.base.revenue.gift.bean.e implements Comparable<e> {
    public e(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
        super(r2);
    }

    public int b(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        if (r2.a().z() == false) goto L9;
        if (a().z() == true) goto L9;
        return 1;
    L9:
        if (r2.a().z() == false) goto L11;
        return 0;
    L11:
        if (a().z() == false) goto L16;
        return -1;
    L16:
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(e r1) {
        return b(r1);
    }
}
