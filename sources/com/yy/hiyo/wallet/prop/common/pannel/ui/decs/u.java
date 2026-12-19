package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.h0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class u extends YYConstraintLayout {

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @NotNull
    private final h0 f;

    @NotNull
    private String g;

    public u(@NotNull Context r3, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        h0 r6 = h0.b(r5, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …yledDescBinding::inflate)");
        this.f = r6;
        this.g = "";
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = h0.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void r3(GiftItemInfo r0, u r1, View r2) {
        w3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(GiftItemInfo r0, u r1, View r2) {
        v3(r0, r1, r2);
    }

    private final void t3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    private static final void v3(GiftItemInfo r7, u r8, View r9) {
        Intrinsics.checkNotNullParameter(r7, "$giftItemInfo");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        String r10 = r7.getClickJumpLink();
        Intrinsics.checkNotNullExpressionValue(r10, "giftItemInfo.clickJumpLink");
        if (r10.length() <= 0) goto L5;
        boolean r11 = true;
    L6:
        if (r11 == false) goto L11;
        c0 r12 = ServiceManagerProxy.d();
        Intrinsics.e(r12);
        ((i0) r12.U(i0.class)).nO(r7.getClickJumpLink());
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r8.d;
        if (r1 == null) goto L12;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7, r7.getClickJumpLink(), 0, 4, null);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r11 = false;
        goto L6
    }

    private static final void w3(GiftItemInfo r7, u r8, View r9) {
        Intrinsics.checkNotNullParameter(r7, "$giftItemInfo");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        String r10 = r7.getClickJumpLink();
        Intrinsics.checkNotNullExpressionValue(r10, "giftItemInfo.clickJumpLink");
        boolean r0 = true;
        if (r10.length() <= 0) goto L5;
        boolean r11 = true;
    L6:
        if (r11 == false) goto L18;
        String r12 = r7.getClickJumpText();
        if (r12 != null) goto L10;
    L13:
        if (r0 == false) goto L19;
        c0 r13 = ServiceManagerProxy.d();
        Intrinsics.e(r13);
        ((i0) r13.U(i0.class)).nO(r7.getClickJumpLink());
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r8.d;
        if (r1 == null) goto L20;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7, r7.getClickJumpLink(), 0, 4, null);
        return;
    L20:
        return;
    L19:
        return;
    L10:
        if (r12.length() == 0) goto L13;
        r0 = false;
        goto L13
    L18:
        return;
    L5:
        r11 = false;
        goto L6
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void u3(@NotNull final GiftItemInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "giftItemInfo");
        if (Intrinsics.c(this.g, r8.getDescBackground()) == true) goto L6;
        com.yy.framework.core.ui.svga.i.m(this.f.b, r8.getDescBackground(), true);
        String r0 = r8.getDescBackground();
        Intrinsics.checkNotNullExpressionValue(r0, "giftItemInfo.descBackground");
        this.g = r0;
    L6:
        if (r8.showGiftIcon() == true) goto L8;
    L10:
        RecycleImageView r1 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.giftImg");
        com.yy.weight.extensions.k.E(r1);
    L11:
        this.f.d.setSelected(true);
        this.f.d.setTextColor(com.yy.base.utils.i.f(r8.getDescColor(), -1));
        this.f.d.setText(r8.getSelectHint());
        if (CommonExtensionsKt.k(r8.getClickJumpText()) == false) goto L25;
        String r2 = r8.getClickJumpLink();
        Intrinsics.checkNotNullExpressionValue(r2, "giftItemInfo.clickJumpLink");
        if (r2.length() <= 0) goto L16;
        boolean r3 = true;
    L17:
        if (r3 == false) goto L25;
        YYTextView r4 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnAction");
        com.yy.weight.extensions.k.Y(r4);
        this.f.c.setText(r8.getClickJumpText());
        this.f.c.setTextColor(com.yy.base.utils.i.e(r8.getBtnTextColor()));
        int r5 = com.yy.base.utils.i.e(r8.getBtnStartColor());
        int r6 = com.yy.base.utils.i.e(r8.getBtnEndColor());
        Drawable r7 = this.f.c.getBackground();
        if ((r7 instanceof GradientDrawable) == false) goto L21;
        GradientDrawable r9 = (GradientDrawable) r7;
    L22:
        if (r9 == null) goto L26;
        r9.setColors(new int[]{r5, r6});
    L26:
        this.f.c.setOnClickListener(new s(r8, this));
        this.f.getRoot().setOnClickListener(new t(r8, this));
        t3(r8.getPropsId());
        com.yy.hiyo.wallet.prop.common.pannel.x r10 = this.d;
        if (r10 == null) goto L30;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r10, r8, r8.getClickJumpLink(), 0, 4, null);
        return;
    L30:
        return;
    L21:
        r9 = null;
        goto L22
    L16:
        r3 = false;
    L25:
        YYTextView r11 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.btnAction");
        com.yy.weight.extensions.k.E(r11);
        goto L26
    L8:
        if (CommonExtensionsKt.k(r8.getStaticIcon()) == false) goto L10;
        RecycleImageView r12 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.giftImg");
        com.yy.weight.extensions.k.Y(r12);
        com.yy.base.imageloader.g.C(this.f.f, r8.getStaticIcon(), 55, 55);
        goto L11
    }
}
