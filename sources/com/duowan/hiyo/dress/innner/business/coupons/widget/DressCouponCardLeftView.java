package com.duowan.hiyo.dress.innner.business.coupons.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.h0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.data.b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.globalmetadata.MallCouponType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponCardLeftView extends YYConstraintLayout implements b {

    @NotNull
    private final h0 d;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.coupons.data.a f;

    @JvmOverloads
    public DressCouponCardLeftView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        h0 r7 = h0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…CardLeftBinding::inflate)");
        this.d = r7;
        this.f = new com.duowan.hiyo.dress.innner.business.coupons.data.a(this);
        YYTextView r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.discountText");
        k.H(r8);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = h0.b(r9, this);
        goto L7
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.b
    public void D(@NotNull DressCouponItem r9) {
        Intrinsics.checkNotNullParameter(r9, "item");
        if (r9.getCouponType() != MallCouponType.MallCouponTypeDeduct) goto L7;
        YYTextView r0 = this.d.c;
        long r4 = r9.getAmount();
        r0.setText(s0.a.c(r4));
        YYTextView r10 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.offText");
        k.E(r10);
        View r11 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.crystalIcon");
    L5:
        k.Y(r11);
        return;
    L7:
        if (r9.getCouponType() != MallCouponType.MallCouponTypeDiscount) goto L10;
        YYTextView r1 = this.d.c;
        StringBuilder r2 = new StringBuilder();
        r2.append(((long) 100) - r9.getDiscount());
        r2.append('%');
        r1.setText(r2.toString());
        YYImageView r12 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.crystalIcon");
        k.E(r12);
        r11 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.offText");
        goto L5
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.b
    public void S2(@NotNull DressCouponItem r1) {
        b.a.a(this, r1);
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.b
    public void Z1(@NotNull DressCouponItem r1) {
        b.a.b(this, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.f.b(r2);
    }
}
