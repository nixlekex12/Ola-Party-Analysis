package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.giftpanel.GiftSvgDesc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class p extends YYConstraintLayout {

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @NotNull
    private final YYSvgaImageView f;

    @NotNull
    private final YYSvgaImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private String j;

    @Nullable
    private GiftItemInfo k;

    public p(@NotNull Context r2, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.d = r3;
        this.j = "";
        View.inflate(r2, R.layout.layout_gift_desc_svga, this);
        View r4 = findViewById(R.id.bgImg);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.bgImg)");
        this.f = (YYSvgaImageView) r4;
        View r5 = findViewById(R.id.imgLeft);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.imgLeft)");
        this.g = (YYSvgaImageView) r5;
        View r6 = findViewById(R.id.tvDesc);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tvDesc)");
        YYTextView r7 = (YYTextView) r6;
        this.h = r7;
        View r8 = findViewById(R.id.progressTv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.progressTv)");
        YYTextView r9 = (YYTextView) r8;
        this.i = r9;
        FontUtils.d(r7, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        FontUtils.d(r9, FontUtils.b(FontUtils.FontType.HagoNumber));
        setOnClickListener(new o(this));
    }

    public static /* synthetic */ void r3(p r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(p r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L7;
        i0 r10 = (i0) r9.U(i0.class);
        if (r10 == null) goto L7;
        r10.nO(r7.j);
    L7:
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r7.d;
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7.k, r7.j, 0, 4, null);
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

    public final void u3(@NotNull GiftItemInfo r7, @NotNull GiftSvgDesc r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "giftItemInfo");
        Intrinsics.checkNotNullParameter(r8, "svgDesc");
        Intrinsics.checkNotNullParameter(r9, "jumpUrl");
        this.j = r9;
        this.k = r7;
        com.yy.framework.core.ui.svga.i.m(this.f, r8.bg_pic, true);
        com.yy.framework.core.ui.svga.i.m(this.g, r8.left_pic, true);
        this.h.setText(r8.middle_text);
        this.h.setSelected(true);
        Long r10 = r8.progress;
        Intrinsics.checkNotNullExpressionValue(r10, "svgDesc.progress");
        String r11 = v3(r10.longValue());
        StringBuilder r1 = new StringBuilder();
        r1.append(r11);
        r1.append('/');
        Long r2 = r8.target;
        Intrinsics.checkNotNullExpressionValue(r2, "svgDesc.target");
        r1.append(v3(r2.longValue()));
        SpannableStringBuilder r3 = new SpannableStringBuilder(r1.toString());
        r3.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ffc102")), 0, r11.length(), 17);
        Long r12 = r8.progress;
        Intrinsics.checkNotNullExpressionValue(r12, "svgDesc.progress");
        if (r12.longValue() > 0) goto L7;
        Long r13 = r8.target;
        Intrinsics.checkNotNullExpressionValue(r13, "svgDesc.target");
        if (r13.longValue() > 0) goto L7;
        com.yy.weight.extensions.k.E(this.i);
    L8:
        this.i.setText(r3);
        t3(r7.getPropsId());
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L12;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r0, r7, "", 0, 4, null);
        return;
    L12:
        return;
    L7:
        com.yy.weight.extensions.k.Y(this.i);
        goto L8
    }
}
