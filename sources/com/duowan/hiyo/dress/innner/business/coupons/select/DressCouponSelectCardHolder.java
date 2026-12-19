package com.duowan.hiyo.dress.innner.business.coupons.select;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.o0;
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
final class DressCouponSelectCardHolder extends BaseItemBinder.ViewHolder<b> {

    @NotNull
    private final o0 b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public DressCouponSelectCardHolder(@NotNull ViewGroup r7, @NotNull final Function1<? super b, Unit> r8, @NotNull o0 r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "holderListener");
        Intrinsics.checkNotNullParameter(r9, "vb");
        super(r9.b());
        this.b = r9;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        k.k(r9.c, 0, new AnonymousClass1(this, r8), 1, null);
        r9.b.t3();
    }

    public /* synthetic */ DressCouponSelectCardHolder(ViewGroup r1, Function1 r2, o0 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = o0.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ o0 s(DressCouponSelectCardHolder r0) {
        return r0.b;
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c((Boolean) r2.o(), Boolean.TRUE) == false) goto L5;
        YYImageView r3 = this.b.c;
        int r0 = R.drawable.dress_mall_icon_shopping_cart_checked;
    L6:
        r3.setSrcAsync(r0);
        return;
    L5:
        r3 = this.b.c;
        r0 = R.drawable.dress_mall_icon_shopping_cart_uncheck;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(b r1) {
        t(r1);
    }

    public void t(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.b.b.setData(r3.b());
        this.b.b.setValid(r3.d());
        this.c.d(r3.a());
    }
}
