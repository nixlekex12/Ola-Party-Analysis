package com.yy.hiyo.wallet.base.giftbox;

import com.yy.appbase.roomfloat.JumpType;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends com.yy.appbase.roomfloat.a {

    @Nullable
    private List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> x;

    @Nullable
    private GiftItemInfo y;

    @Nullable
    private Integer z;

    public f(@Nullable Integer r21, @Nullable String r22, @Nullable String r23, @Nullable String r24, @Nullable String r25, @Nullable String r26, @Nullable String r27) {
        super(r21, r22, r23, r24, r25, r26, r27, JumpType.Unkown, "", null, null, 0, 0, 0, 15872, null);
        this.z = 0;
    }

    @Nullable
    public final Integer c0() {
        return this.z;
    }

    @Nullable
    public final GiftItemInfo d0() {
        return this.y;
    }

    @Nullable
    public final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> e0() {
        return this.x;
    }

    public final void f0(@Nullable Integer r1) {
        this.z = r1;
    }

    public final void g0(@Nullable GiftItemInfo r1) {
        this.y = r1;
    }

    public final void h0(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1) {
        this.x = r1;
    }
}
