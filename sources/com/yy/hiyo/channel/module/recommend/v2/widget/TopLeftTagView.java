package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Space;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.k1;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class TopLeftTagView extends YYConstraintLayout {

    @NotNull
    private final NinePatchImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYSvgaImageView g;

    @NotNull
    private final YYSvgaImageView h;

    @NotNull
    private final Space i;

    public TopLeftTagView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        View.inflate(r2, R.layout.layout_top_left_tag, this);
        View r4 = findViewById(R.id.bgNinePatchImg);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.bgNinePatchImg)");
        this.d = (NinePatchImageView) r4;
        View r5 = findViewById(R.id.tvContent);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tvContent)");
        YYTextView r6 = (YYTextView) r5;
        this.f = r6;
        View r7 = findViewById(R.id.rightSvga);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.rightSvga)");
        this.g = (YYSvgaImageView) r7;
        View r8 = findViewById(R.id.sweepSvga);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.sweepSvga)");
        this.h = (YYSvgaImageView) r8;
        View r9 = findViewById(R.id.space);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.space)");
        this.i = (Space) r9;
        setPadding(0, 0, com.yy.appbase.f.a, 0);
        FontUtils.d(r6, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull k1 r6) {
        Intrinsics.checkNotNullParameter(r6, "tagMeta");
        this.i.setVisibility(8);
        Map<String, String> r0 = r6.e();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L18;
        YYTextView r2 = this.f;
        Map<String, String> r3 = r6.e();
        if (r3 == null) goto L15;
        String r4 = r3.get(SystemUtils.f());
        if (r4 == null) goto L15;
    L16:
        r2.setText(r4);
    L15:
        r4 = "";
    L18:
        if (CommonExtensionsKt.k(r6.c()) == false) goto L21;
        this.f.setTextColor(i.f(r6.c(), -1));
    L21:
        if (CommonExtensionsKt.k(r6.d()) == false) goto L24;
        this.i.setVisibility(0);
        com.yy.framework.core.ui.svga.i.m(this.g, r6.d(), true);
    L24:
        if (CommonExtensionsKt.k(r6.b()) == false) goto L26;
        this.d.q(r6.b(), R.drawable.icon_pk_official_flag);
    L26:
        r6.f();
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }
}
