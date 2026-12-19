package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.n0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftpanel.GiftSvgDescV2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class x extends YYConstraintLayout {

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @NotNull
    private String f;

    @Nullable
    private GiftItemInfo g;

    @NotNull
    private String h;

    @NotNull
    private final n0 i;

    public x(@NotNull Context r3, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.f = "";
        this.h = "";
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        n0 r6 = n0.b(r5, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …DescSvgaBinding::inflate)");
        this.i = r6;
        YYTextView r7 = r6.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.giftDesc");
        com.yy.weight.extensions.k.Q(r7);
        YYTextView r8 = r6.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.progressTv");
        com.yy.weight.extensions.k.H(r8);
        setOnClickListener(new w(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r6 = n0.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(x r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(x r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L7;
        i0 r10 = (i0) r9.U(i0.class);
        if (r10 == null) goto L7;
        r10.nO(r7.f);
    L7:
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r7.d;
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7.g, r7.f, 0, 4, null);
        return;
    }

    private final void t3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    private final String v3(long r2) {
        return s0.a.c(r2);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void u3(@NotNull GiftItemInfo r8, @NotNull GiftSvgDescV2 r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r8, "giftItemInfo");
        Intrinsics.checkNotNullParameter(r9, "svgDesc");
        Intrinsics.checkNotNullParameter(r10, "jumpUrl");
        this.f = r10;
        this.g = r8;
        if (Intrinsics.c(this.h, r9.bg_pic) == true) goto L5;
        com.yy.framework.core.ui.svga.i.m(this.i.b, r9.bg_pic, true);
        String r11 = r9.bg_pic;
        Intrinsics.checkNotNullExpressionValue(r11, "svgDesc.bg_pic");
        this.h = r11;
    L5:
        com.yy.framework.core.ui.svga.i.m(this.i.d, r9.left_pic, true);
        this.i.c.setText(r9.middle_text);
        this.i.c.setSelected(true);
        Long r12 = r9.progress;
        Intrinsics.checkNotNullExpressionValue(r12, "svgDesc.progress");
        String r13 = v3(r12.longValue());
        StringBuilder r1 = new StringBuilder();
        r1.append(r13);
        r1.append('/');
        Long r2 = r9.target;
        Intrinsics.checkNotNullExpressionValue(r2, "svgDesc.target");
        r1.append(v3(r2.longValue()));
        SpannableStringBuilder r3 = new SpannableStringBuilder(r1.toString());
        r3.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ffc102")), 0, r13.length(), 17);
        Long r14 = r9.progress;
        Intrinsics.checkNotNullExpressionValue(r14, "svgDesc.progress");
        if (r14.longValue() > 0) goto L10;
        Long r15 = r9.target;
        Intrinsics.checkNotNullExpressionValue(r15, "svgDesc.target");
        if (r15.longValue() > 0) goto L10;
        YYTextView r16 = this.i.i;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.progressTv");
        com.yy.weight.extensions.k.E(r16);
    L11:
        this.i.i.setText(r3);
        t3(r8.getPropsId());
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L15;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r0, r8, "", 0, 4, null);
        return;
    L15:
        return;
    L10:
        YYTextView r17 = this.i.i;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.progressTv");
        com.yy.weight.extensions.k.Y(r17);
        goto L11
    }
}
