package com.duowan.hiyo.dress.innner.business.coupons.select;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.p0;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressCouponSelectNoHolder extends BaseItemBinder.ViewHolder<c> {

    @NotNull
    private final p0 b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public DressCouponSelectNoHolder(@NotNull ViewGroup r7, @NotNull final Function1<? super d, Unit> r8, @NotNull p0 r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "holderListener");
        Intrinsics.checkNotNullParameter(r9, "vb");
        super(r9.b());
        this.b = r9;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        k.k(r9.b, 0, new AnonymousClass1(this, r8), 1, null);
    }

    public /* synthetic */ DressCouponSelectNoHolder(ViewGroup r1, Function1 r2, p0 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = p0.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c((Boolean) r2.o(), Boolean.TRUE) == false) goto L5;
        YYImageView r3 = this.b.b;
        int r0 = R.drawable.dress_mall_icon_shopping_cart_checked;
    L6:
        r3.setSrcAsync(r0);
        return;
    L5:
        r3 = this.b.b;
        r0 = R.drawable.dress_mall_icon_shopping_cart_uncheck;
        goto L6
    }

    public void s(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.c.d(r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(c r1) {
        s(r1);
    }
}
