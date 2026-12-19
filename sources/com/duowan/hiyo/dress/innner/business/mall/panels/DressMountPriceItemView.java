package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.c2;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMountPriceItemView extends YYFrameLayout {

    @NotNull
    private final c2 a;

    @Nullable
    private PriceItem b;

    @JvmOverloads
    public DressMountPriceItemView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        c2 r7 = c2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Mal…ItemViewBinding::inflate)");
        this.a = r7;
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.priceText");
        com.yy.weight.extensions.k.H(r8);
        com.yy.weight.extensions.k.E(this);
        if (isInEditMode() == false) goto L13;
        com.yy.weight.extensions.k.Y(this);
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = c2.c(r9, this, true);
        goto L7
    }

    private final void jc(PriceItem r6) {
        YYTextView r0 = this.a.f;
        Long r1 = r6.price;
        Intrinsics.checkNotNullExpressionValue(r1, "price.price");
        r0.setText(s0.a.c(r1.longValue()));
        YYTextView r2 = this.a.g;
        Long r3 = r6.valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r3, "price.valid_seconds");
        r2.setText(x0.l(R.string.btn_unlock_palette_time, new Object[]{Long.valueOf(s1.f.a(r3.longValue()))}));
        DressLabelView r4 = this.a.c;
        List<Long> r7 = r6.flags;
        Intrinsics.checkNotNullExpressionValue(r7, "price.flags");
        r4.setLabelId((Long) r.k0(r7, 0));
    }

    public final boolean gc(long r6) {
        PriceItem r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Long r2 = r0.id;
        if (r2 == null) goto L10;
        if (r6 != r2.longValue()) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L13;
        int r8 = R.drawable.mall_dress_price_selected_bg;
    L14:
        this.a.b.setBackgroundResource(r8);
        return r1;
    L13:
        r8 = R.drawable.bg_price_item_default;
        r1 = false;
    L10:
        r7 = false;
        goto L11
    }

    @Nullable
    public final PriceItem getPriceItem() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean hc(long r6) {
        PriceItem r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Long r2 = r0.id;
        if (r2 == null) goto L10;
        if (r6 != r2.longValue()) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L13;
        int r8 = R.drawable.mall_dress_price_wish_selected_bg;
    L14:
        this.a.b.setBackgroundResource(r8);
        return r1;
    L13:
        r8 = R.drawable.bg_price_item_wish_default;
        r1 = false;
    L10:
        r7 = false;
        goto L11
    }

    public final void setPrice(@Nullable PriceItem r1) {
        this.b = r1;
        if (r1 != null) goto L5;
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        com.yy.weight.extensions.k.Y(this);
        jc(r1);
    }
}
