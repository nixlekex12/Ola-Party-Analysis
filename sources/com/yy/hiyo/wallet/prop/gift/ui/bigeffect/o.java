package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends a {

    @Nullable
    private GiftItemInfo.GiftBoxInfo x;

    public o(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, @Nullable String r2, int r3, @Nullable p r4, long r5, @Nullable String r7, @Nullable l r8, @Nullable GiftItemInfo.GiftBoxInfo r9) {
        super(r1, r2, r3, r4, r5, r7, r8);
        this.x = r9;
        this.r = true;
    }

    public /* synthetic */ o(com.yy.hiyo.wallet.base.revenue.gift.bean.d r12, String r13, int r14, p r15, long r16, String r18, l r19, GiftItemInfo.GiftBoxInfo r20, int r21, DefaultConstructorMarker r22) {
        if ((r21 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        GiftItemInfo.GiftBoxInfo r10 = null;
    L6:
        this(r12, r13, r14, r15, r16, r18, r19, r10);
        return;
    L5:
        r10 = r20;
        goto L6
    }

    @Nullable
    public final GiftItemInfo.GiftBoxInfo b() {
        return this.x;
    }
}
