package com.yy.hiyo.wallet.prop.gift.ui.shootflymic;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends com.yy.hiyo.wallet.base.revenue.gift.bean.e implements Comparable<i> {
    public i(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
        super(r2);
    }

    public int b(@NotNull i r10) {
        Intrinsics.checkNotNullParameter(r10, "other");
        if (r10.a().z() == false) goto L8;
        if (a().z() == true) goto L8;
        return 1;
    L8:
        if (r10.a().z() == false) goto L10;
    L12:
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r0 = r10.a().o();
        long r3 = 0;
        if (r0 == null) goto L15;
        long r5 = r0.c();
    L16:
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r1 = a().o();
        if (r1 == null) goto L19;
        long r7 = r1.c();
    L21:
        if (r5 <= r7) goto L23;
        return 1;
    L23:
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r11 = r10.a().o();
        if (r11 == null) goto L26;
        long r2 = r11.c();
    L27:
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r12 = a().o();
        if (r12 == null) goto L31;
        r3 = r12.c();
    L31:
        if (r2 >= r3) goto L33;
        return -1;
    L33:
        return 0;
    L26:
        r2 = 0;
        goto L27
    L19:
        r7 = 0;
        goto L21
    L15:
        r5 = 0;
        goto L16
    L10:
        if (a().z() == false) goto L12;
        return -1;
    }

    @NotNull
    public final String c() {
        StringBuilder r0 = new StringBuilder();
        r0.append(a().r());
        r0.append('-');
        r0.append(a().t());
        r0.append('-');
        r0.append(a().h().j());
        return r0.toString();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(i r1) {
        return b(r1);
    }
}
