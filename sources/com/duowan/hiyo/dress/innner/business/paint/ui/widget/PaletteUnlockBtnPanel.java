package com.duowan.hiyo.dress.innner.business.paint.ui.widget;

import android.content.Context;
import android.text.style.StrikethroughSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.u1;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class PaletteUnlockBtnPanel extends YYConstraintLayout {

    @NotNull
    private final u1 d;

    @NotNull
    private final a f;

    @Nullable
    private ItemUiState g;

    @Nullable
    private MallItem h;

    @Nullable
    private PriceItem i;

    @JvmOverloads
    public PaletteUnlockBtnPanel(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        u1 r7 = u1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…BtnPanelBinding::inflate)");
        this.d = r7;
        this.f = new a(this);
        setClipToPadding(false);
        YYTextView r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "viewBinding.btnPrice");
        k.Q(r8);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = u1.b(r9, this);
        goto L7
    }

    private final void s3() {
        PriceItem r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == null) goto L30;
        Intrinsics.e(r0);
        Long r1 = r0.price;
        if (this.h == null) goto L26;
        ItemUiState r2 = this.g;
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L26;
        MallItem r4 = this.h;
        Intrinsics.e(r4);
        RenewInfo r5 = r4.getRenewalInfo();
        Long r6 = r5.renew_id;
        Intrinsics.checkNotNullExpressionValue(r6, "renewInfo.renew_id");
        if (r6.longValue() <= 0) goto L26;
        Boolean r7 = r5.first_renew;
        Intrinsics.checkNotNullExpressionValue(r7, "renewInfo.first_renew");
        if (r7.booleanValue() == false) goto L26;
        Long r8 = r5.first_discount;
        Intrinsics.checkNotNullExpressionValue(r8, "renewInfo.first_discount");
        if (r8.longValue() >= 100) goto L26;
        Long r9 = r5.first_discount;
        Intrinsics.checkNotNullExpressionValue(r9, "renewInfo.first_discount");
        if (r9.longValue() < 0) goto L26;
        YYTextView r10 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r10, "viewBinding.originPriceText");
        k.Y(r10);
        YYTextView r11 = this.d.g;
        ChainSpan r12 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(r1, "price");
        s0 r13 = s0.a;
        r11.setText(r12.w(r13.c(r1.longValue()), new Object[]{new StrikethroughSpan()}).l());
        long r14 = r1.longValue();
        Long r15 = r5.first_discount;
        Intrinsics.checkNotNullExpressionValue(r15, "renewInfo.first_discount");
        this.d.c.setText(r13.c((long) Math.ceil((r14 * r15.longValue()) / 100.0d)));
        return;
    L12:
        if (r2.getOpenAutoRenewal() == true) goto L14;
        r3 = true;
    L26:
        YYTextView r16 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r16, "viewBinding.originPriceText");
        k.E(r16);
        YYTextView r17 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r1, "price");
        r17.setText(s0.a.c(r1.longValue()));
        return;
    }

    private final void setTime(long r3) {
        this.d.d.setText(x0.l(R.string.btn_unlock_palette_time, new Object[]{Long.valueOf(s1.f.a(r3))}));
    }

    @NotNull
    public final a getKvoBinder() {
        return this.f;
    }

    @NotNull
    public final u1 getViewBinding() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "openAutoRenewal", sourceClass = ItemUiState.class, thread = 1)
    public final void onPriceSelectedChange(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        s3();
    }

    public final void r3(@Nullable MallItem r2, @NotNull PriceItem r3, @NotNull ItemUiState r4) {
        Intrinsics.checkNotNullParameter(r3, "priceItem");
        Intrinsics.checkNotNullParameter(r4, "itemUiState");
        this.h = r2;
        this.i = r3;
        this.g = r4;
        Long r5 = r3.valid_seconds;
        Intrinsics.checkNotNullExpressionValue(r5, "priceItem.valid_seconds");
        setTime(r5.longValue());
        this.f.d(r4);
    }

    public final void setLabel(long r3) {
        this.d.f.setData(((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).MA(r3));
    }
}
