package com.yy.hiyo.wallet.prop.common.pannel;

import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.f9;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class v {
    private int a;

    public v() {
    }

    private final boolean a() {
        int r0 = this.a;
        if (r0 != 14) goto L5;
    L15:
        return true;
    L5:
        if (r0 == 15) goto L15;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_CARD_GIFT_ENTRY_SWITCH);
        if ((r1 instanceof f9) == false) goto L15;
        f9 r2 = (f9) r1;
        if (this.a != 19) goto L13;
        String r3 = com.yy.appbase.account.b.v();
        Intrinsics.checkNotNullExpressionValue(r3, "realCountry()");
        return !r2.b(r3);
    L13:
        String r4 = com.yy.appbase.account.b.v();
        Intrinsics.checkNotNullExpressionValue(r4, "realCountry()");
        return !r2.c(r4);
    }

    @NotNull
    public final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> b(@NotNull List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r10) {
        Intrinsics.checkNotNullParameter(r10, "mSeatHeaderList");
        if (a() == false) goto L5;
        return r10;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L7:
        if (r11.hasNext() == false) goto L16;
        Object r1 = r11.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r2 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r1;
        boolean r4 = false;
        if (r2 == null) goto L14;
        if (r2.p() != com.yy.appbase.account.b.n()) goto L14;
        r4 = true;
    L14:
        if ((!r4) == false) goto L7;
        r0.add(r1);
        goto L7
    L16:
        return r0;
    }

    public final void c(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r6) {
        if (a() == false) goto L6;
        return;
    L6:
        if (r6 != null) goto L8;
    L10:
        boolean r7 = false;
    L11:
        if (r7 == false) goto L14;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.short_tips_send_gift_error), 0);
        return;
    L14:
        return;
    L8:
        if (r6.p() != com.yy.appbase.account.b.n()) goto L10;
        r7 = true;
        goto L11
    }

    public final void d(@NotNull List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r8) {
        Intrinsics.checkNotNullParameter(r8, "userInfos");
        if (a() == false) goto L5;
        return;
    L5:
        Iterator<T> r9 = r8.iterator();
    L7:
        if (r9.hasNext() == false) goto L16;
        Object r0 = r9.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r2 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r0;
        if (r2 != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L7;
    L18:
        if (((com.yy.hiyo.wallet.base.revenue.gift.param.b) r0) == null) goto L26;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.short_tips_send_gift_error), 0);
        return;
    L26:
        return;
    L11:
        if (r2.p() != com.yy.appbase.account.b.n()) goto L13;
        r3 = true;
        goto L14
    L16:
        r0 = null;
        goto L18
    }

    public final void e(int r1) {
        this.a = r1;
    }
}
