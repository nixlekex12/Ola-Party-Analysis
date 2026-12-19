package com.duowan.hiyo.dress.innner.business.mall.detail.validtime;

import android.text.style.StrikethroughSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.l;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class ItemViewHolder extends BaseItemBinder.ViewHolder<a> {

    @NotNull
    private final l b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public ItemViewHolder(@NotNull ViewGroup r8, @NotNull l r9) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        Intrinsics.checkNotNullParameter(r9, "vb");
        super(r9.b());
        this.b = r9;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        YYTextView r10 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.priceText");
        k.H(r10);
        k.k(r9.b(), 0, new AnonymousClass1(this), 1, null);
    }

    public /* synthetic */ ItemViewHolder(ViewGroup r1, l r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = l.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2);
    }

    private final void t() {
        RenewInfo r0 = getData().b().getRenewalInfo();
        Long r1 = getData().c().price;
        if (getData().b().getValidSeconds() > 0) goto L5;
    L15:
        YYTextView r2 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.originPriceText");
        k.E(r2);
        YYTextView r3 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r1, "price");
        r3.setText(s0.a.c(r1.longValue()));
        return;
    L5:
        if (getData().a().getOpenAutoRenewal() == false) goto L15;
        Long r4 = r0.renew_id;
        Intrinsics.checkNotNullExpressionValue(r4, "renewInfo.renew_id");
        if (r4.longValue() <= 0) goto L15;
        Boolean r5 = r0.first_renew;
        Intrinsics.checkNotNullExpressionValue(r5, "renewInfo.first_renew");
        if (r5.booleanValue() == false) goto L15;
        Long r6 = r0.first_discount;
        Intrinsics.checkNotNullExpressionValue(r6, "renewInfo.first_discount");
        if (r6.longValue() >= 100) goto L15;
        Long r7 = r0.first_discount;
        Intrinsics.checkNotNullExpressionValue(r7, "renewInfo.first_discount");
        if (r7.longValue() < 0) goto L15;
        YYTextView r8 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.originPriceText");
        k.Y(r8);
        YYTextView r9 = this.b.b;
        ChainSpan r10 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(r1, "price");
        s0 r11 = s0.a;
        r9.setText(r10.w(r11.c(r1.longValue()), new Object[]{new StrikethroughSpan()}).l());
        long r12 = r1.longValue();
        Long r13 = r0.first_discount;
        Intrinsics.checkNotNullExpressionValue(r13, "renewInfo.first_discount");
        this.b.d.setText(r11.c((long) Math.ceil((r12 * r13.longValue()) / 100.0d)));
    }

    @KvoMethodAnnotation(name = "kvo_selectPrice", sourceClass = ItemUiState.class, thread = 1)
    public final void onPriceSelectedChange(@NotNull b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        Object r7 = r6.n(0L);
        Intrinsics.checkNotNullExpressionValue(r7, "event.caseNewValue(0L)");
        long r0 = ((Number) r7).longValue();
        a r8 = getData();
        boolean r2 = false;
        if (r8 == null) goto L12;
        PriceItem r9 = r8.c();
        if (r9 == null) goto L12;
        Long r10 = r9.id;
        if (r10 == null) goto L12;
        if (r0 != r10.longValue()) goto L12;
        r2 = true;
    L12:
        YYImageView r1 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.selectIcon");
        if (r2 == false) goto L15;
        k.Y(r1);
        YYConstraintLayout r11 = this.b.b();
        int r3 = R.drawable.bg_price_item_selected;
    L16:
        r11.setBackgroundResource(r3);
        return;
    L15:
        k.E(r1);
        r11 = this.b.b();
        r3 = R.drawable.bg_price_item_default;
        goto L16
    }

    @KvoMethodAnnotation(name = "openAutoRenewal", sourceClass = ItemUiState.class, thread = 1)
    public final void onRenewalChange(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        t();
    }

    public void s(@NotNull a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        Long r0 = r9.c().valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r0, "data.price.valid_seconds");
        if (r0.longValue() <= 0) goto L9;
        Long r1 = r9.c().valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r1, "data.price.valid_seconds");
        long r2 = s1.f.a(r1.longValue());
        YYTextView r3 = this.b.g;
        Object[] r4 = new Object[1];
        Long r5 = Long.valueOf(r2);
        if (r2 <= 1) goto L7;
        r4[0] = r5;
        String r6 = x0.l(R.string.days, r4);
    L8:
        r3.setText(r6);
    L10:
        this.c.d(r9.a());
        return;
    L7:
        r4[0] = r5;
        r6 = x0.l(R.string.days, r4);
        goto L8
    L9:
        this.b.g.setText(x0.k(R.string.dress_product_downtime_forever));
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(a r1) {
        s(r1);
    }
}
