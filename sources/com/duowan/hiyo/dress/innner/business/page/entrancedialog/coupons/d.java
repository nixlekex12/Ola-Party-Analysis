package com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons;

import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class d {

    @NotNull
    private final DressCouponItem a;

    @Nullable
    private DressCouponGrantCardView b;

    public d(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
    }

    @NotNull
    public final DressCouponItem a() {
        return this.a;
    }

    @Nullable
    public final DressCouponGrantCardView b() {
        return this.b;
    }

    public final void c(@Nullable DressCouponGrantCardView r1) {
        this.b = r1;
    }
}
