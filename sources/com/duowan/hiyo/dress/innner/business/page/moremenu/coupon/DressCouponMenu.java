package com.duowan.hiyo.dress.innner.business.page.moremenu.coupon;

import com.duowan.hiyo.dress.innner.business.coupons.data.d;
import com.duowan.hiyo.dress.innner.business.page.moremenu.DressMenuItemData;
import com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponMenu extends a {
    public DressCouponMenu(@NotNull DressMenuItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(r2);
    }

    private final void e() {
        long r6 = com.yy.appbase.account.a.a().getLong("key_dress_my_coupon_page_tls", 0);
        d.a.c((d) ServiceManagerProxy.getService(d.class), false, r6, new DressCouponMenu$checkCouponRedPoint$1(this), null, null, 25, null);
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a
    public void b() {
        e();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a
    public void d() {
        e();
    }
}
