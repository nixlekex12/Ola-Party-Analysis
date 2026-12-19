package com.duowan.hiyo.dress.innner.business.autopay.manager.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.d0;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.duowan.hiyo.virtualmall.resource.CommodityLabel;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressAutoPayMallVH extends BaseItemBinder.ViewHolder<com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a> {

    @NotNull
    private final d0 b;

    public DressAutoPayMallVH(@NotNull ViewGroup r8, @NotNull final a r9, @NotNull d0 r10) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        Intrinsics.checkNotNullParameter(r9, "listener");
        Intrinsics.checkNotNullParameter(r10, "vb");
        super(r10.b());
        this.b = r10;
        YYTextView r11 = r10.j;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.productPriceTv");
        k.H(r11);
        k.k(r10.f, 0, new AnonymousClass1(r9, this), 1, null);
        YYTextView r12 = r10.k;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.validityTxt");
        k.T(r12);
    }

    public /* synthetic */ DressAutoPayMallVH(ViewGroup r1, a r2, d0 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = d0.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void s(DressAutoPayMallVH r0) {
        r0.u();
    }

    private final void u() {
        if (getData().g() == false) goto L5;
        YYImageView r0 = this.b.f;
        int r1 = R.drawable.icon_sync_on;
    L6:
        r0.setImageResource(r1);
        return;
    L5:
        r0 = this.b.f;
        r1 = R.drawable.icon_sync_off;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r1) {
        t(r1);
    }

    public void t(@NotNull com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        String r0 = r10.a().getIcon();
        YYImageView r1 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.mallItemIv");
        float r2 = 65;
        HgImageLoader.t(r1).l(r0).y(w0.d(r2), w0.d(r2)).m();
        this.b.h.setText(r10.a().getCommodityName());
        this.b.j.setText(String.valueOf(r10.d()));
        DressLabelView r3 = this.b.d;
        CommodityLabel r4 = r10.a().getLabel();
        if (r4 == null) goto L5;
        long r5 = Long.valueOf(r4.getId());
    L6:
        r3.setLabelId(r5);
        u();
        Long r6 = r10.f().expire_seconds;
        Intrinsics.checkNotNullExpressionValue(r6, "data.reward.expire_seconds");
        if (r6.longValue() <= 0) goto L9;
        Long r7 = r10.f().expire_seconds;
        Intrinsics.checkNotNullExpressionValue(r7, "data.reward.expire_seconds");
        long r8 = s1.f.a(r7.longValue());
        YYTextView r9 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.validityTxt");
        k.Y(r9);
        this.b.k.setText(x0.l(R.string.dress_product_limit_time_day_label, new Object[]{Long.valueOf(r8)}));
    L11:
        if (r10.b() <= 0) goto L13;
        YYTextView r11 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.productDescTv");
        k.Y(r11);
        this.b.g.setText(x0.l(R.string.dress_auto_pay_manager_time_end, new Object[]{d.a.d(r10.b() * ((long) 1000), "yyyyMMdd")}));
        return;
    L13:
        YYTextView r12 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.productDescTv");
        k.E(r12);
        return;
    L9:
        YYTextView r13 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r13, "vb.validityTxt");
        k.E(r13);
        goto L11
    L5:
        r5 = 0L;
        goto L6
    }
}
