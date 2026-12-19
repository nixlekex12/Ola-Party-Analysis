package com.duowan.hiyo.dress.innner.business.shopcart;

import android.text.style.StrikethroughSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.ViewHolder<CartItem> {

    @NotNull
    private final ShoppingCartData b;
    private final boolean c;

    @NotNull
    private final String d;

    @NotNull
    private final com.duowan.hiyo.dress.databinding.j f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    public f(@NotNull ShoppingCartData r2, @NotNull ViewGroup r3, boolean r4, @NotNull String r5, @NotNull com.duowan.hiyo.dress.databinding.j r6) {
        Intrinsics.checkNotNullParameter(r2, "cartData");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r5, "route");
        Intrinsics.checkNotNullParameter(r6, "viewBinding");
        super(r6.b());
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        ViewGroup.LayoutParams r7 = new ViewGroup.LayoutParams(-1, -2);
        this.itemView.setLayoutParams(r7);
        r6.i.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        YYTextView r8 = r6.g;
        Intrinsics.checkNotNullExpressionValue(r8, "viewBinding.originPriceText");
        com.yy.weight.extensions.k.H(r8);
        YYTextView r9 = r6.k;
        Intrinsics.checkNotNullExpressionValue(r9, "viewBinding.validDay");
        com.yy.weight.extensions.k.H(r9);
    }

    public /* synthetic */ f(ShoppingCartData r7, ViewGroup r8, boolean r9, String r10, com.duowan.hiyo.dress.databinding.j r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = com.duowan.hiyo.dress.databinding.j.c(LayoutInflater.from(r8.getContext()));
        Intrinsics.checkNotNullExpressionValue(r11, "inflate(\n        LayoutI…rom(parent.context)\n    )");
    L5:
        this(r7, r8, r9, r10, r11);
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    private final void onSelectedChanged(com.yy.base.event.kvo.b r8) {
        RecycleImageView r9 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r9, "viewBinding.checkIcon");
        if (getData().getSelected().getSelected() == false) goto L5;
        int r0 = R.drawable.dress_mall_icon_shopping_cart_checked;
    L6:
        com.yy.weight.extensions.k.r(r9, r0);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.s(this.c, getData().getMallItem().getKey(), getData().getSelected().getSelected(), ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b(), this.d);
        return;
    L5:
        r0 = R.drawable.dress_mall_icon_shopping_cart_uncheck;
        goto L6
    }

    public static /* synthetic */ void s(f r0, CartItem r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(f r0, CartItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.b.onSelectChanged(r1);
    }

    private final void v(long r5) {
        YYTextView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.originPriceText");
        com.yy.weight.extensions.k.Y(r0);
        this.f.g.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).w(s0.a.c(r5), new Object[]{new StrikethroughSpan()}).l());
    }

    private final void w(long r3) {
        this.f.i.setText(s0.a.c(r3));
    }

    private final void x() {
        long r0 = getData().originPrice();
        long r2 = getData().discountPrice();
        RenewInfo r4 = getData().getMallItem().getRenewalInfo();
        if (this.c == false) goto L5;
    L13:
        YYTextView r3 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.originPriceText");
        com.yy.weight.extensions.k.E(r3);
        w(r0);
        return;
    L5:
        if (getData().getItemUiState().getOpenAutoRenewal() == false) goto L13;
        if (getData().getMallItem().getValidSeconds() <= 0) goto L13;
        Long r5 = r4.renew_id;
        Intrinsics.checkNotNullExpressionValue(r5, "renewInfo.renew_id");
        if (r5.longValue() <= 0) goto L13;
        if (r2 >= r0) goto L13;
        v(r0);
        w(r2);
    }

    @KvoMethodAnnotation(name = "openAutoRenewal", sourceClass = ItemUiState.class, thread = 1)
    public final void onRenewalChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        x();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CartItem r1) {
        t(r1);
    }

    public void t(@NotNull final CartItem r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        this.g.a();
        this.g.d(r12);
        this.g.d(r12.getSelected());
        this.g.d(r12.getItemUiState());
        this.f.c.setOnClickListener(new e(this, r12));
        this.f.f.setLabelId(r12.getLabelId());
        Iterator<T> r0 = r12.getMallItem().getPriceList().iterator();
    L3:
        int r3 = 1;
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();
        Long r4 = ((PriceItem) r1).id;
        long r5 = r12.getItemUiState().getSelectPrice();
        if (r4 != null) goto L9;
    L11:
        boolean r6 = false;
    L12:
        if (r6 == false) goto L3;
    L15:
        PriceItem r2 = (PriceItem) r1;
        if (r2 == null) goto L20;
        Long r7 = r2.valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r7, "selectPrice.valid_seconds");
        if (r7.longValue() <= 0) goto L20;
        YYTextView r8 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r8, "viewBinding.validDay");
        com.yy.weight.extensions.k.Y(r8);
        YYTextView r9 = this.f.k;
        Long r10 = r2.valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r10, "selectPrice.valid_seconds");
        r9.setText(x0.l(R.string.btn_unlock_palette_time, new Object[]{Long.valueOf(s1.f.a(r10.longValue()))}));
    L22:
        if (this.c == false) goto L24;
    L30:
        DressAutoRenewalView r11 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r11, "viewBinding.autoRenewal");
        com.yy.weight.extensions.k.E(r11);
    L31:
        this.f.j.setText(r12.getMallItem().getTopAndSubTabTitle());
        com.yy.base.imageloader.g.C(this.f.d, r12.getMallItem().getIcon(), 65, 65);
        return;
    L24:
        if (r12.getMallItem().getValidSeconds() <= 0) goto L30;
        DressAutoRenewalView r13 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r13, "viewBinding.autoRenewal");
        com.yy.weight.extensions.k.Y(r13);
        DressAutoRenewalView r14 = this.f.b;
        if (this.c == false) goto L29;
        r3 = 3;
    L29:
        r14.setSource(r3);
        DressAutoRenewalView r15 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r15, "viewBinding.autoRenewal");
        DressAutoRenewalView.D(r15, r12.getMallItem(), r12.getItemUiState(), false, 4, null);
    L20:
        YYTextView r16 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r16, "viewBinding.validDay");
        com.yy.weight.extensions.k.E(r16);
        goto L22
    L9:
        if (r4.longValue() != r5) goto L11;
        r6 = true;
        goto L12
    L14:
        r1 = null;
        goto L15
    }
}
