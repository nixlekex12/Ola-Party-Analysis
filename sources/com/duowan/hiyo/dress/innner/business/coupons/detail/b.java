package com.duowan.hiyo.dress.innner.business.coupons.detail;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.i1;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class b extends BaseItemBinder.ViewHolder<CommodityItem> {

    @NotNull
    private final i1 b;

    public b(@NotNull ViewGroup r2, @NotNull i1 r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
    }

    public /* synthetic */ b(ViewGroup r1, i1 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = i1.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    public void s(@NotNull CommodityItem r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        YYImageView r0 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.goodsIcon");
        String r5 = r4.getIcon();
        float r1 = 75;
        int r2 = w0.d(r1);
        int r3 = w0.d(r1);
        if (r2 <= 0) goto L5;
        r2 = w0.d(r2);
    L5:
        if (r3 <= 0) goto L7;
        r3 = w0.d(r3);
    L7:
        HgImageLoader.t(r0).l(r5).y(r2, r3).m();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommodityItem r1) {
        s(r1);
    }
}
