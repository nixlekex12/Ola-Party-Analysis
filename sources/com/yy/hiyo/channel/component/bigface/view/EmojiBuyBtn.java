package com.yy.hiyo.channel.component.bigface.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privilegemall.PriceGear;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class EmojiBuyBtn extends YYConstraintLayout {

    @NotNull
    private final YYImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final RoundImageView i;

    public EmojiBuyBtn(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attributeSet");
        super(r3, r4);
        LayoutInflater.from(r3).inflate(R.layout.layout_emoji_pirce_item, this);
        View r5 = findViewById(R.id.diamondImg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.diamondImg)");
        this.d = (YYImageView) r5;
        View r6 = findViewById(R.id.currentPriceTv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.currentPriceTv)");
        YYTextView r7 = (YYTextView) r6;
        this.f = r7;
        View r8 = findViewById(R.id.expirationTv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.expirationTv)");
        YYTextView r9 = (YYTextView) r8;
        this.g = r9;
        View r0 = findViewById(R.id.tagTv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.tagTv)");
        this.h = (YYTextView) r0;
        View r1 = findViewById(R.id.emojiTagView);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.emojiTagView)");
        this.i = (RoundImageView) r1;
        FontUtils.d(r9, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(r7, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3() {
        this.h.setVisibility(0);
        this.i.setVisibility(0);
    }

    public final void setData(@NotNull PriceGear r5) {
        Intrinsics.checkNotNullParameter(r5, "priceGear");
        this.h.setVisibility(4);
        this.i.setVisibility(4);
        this.f.setText(String.valueOf(r5.real_price));
        YYTextView r0 = this.g;
        com.yy.hiyo.channel.component.bigface.a r1 = com.yy.hiyo.channel.component.bigface.a.a;
        Long r6 = r5.amount;
        Intrinsics.checkNotNullExpressionValue(r6, "priceGear.amount");
        r0.setText(r1.a(r6.longValue()));
    }
}
