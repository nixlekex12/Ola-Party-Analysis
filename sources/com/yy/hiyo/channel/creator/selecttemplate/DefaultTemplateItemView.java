package com.yy.hiyo.channel.creator.selecttemplate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.d;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class DefaultTemplateItemView extends YYLinearLayout {

    @NotNull
    private final CircleImageView a;

    @NotNull
    private final YYTextView b;

    @JvmOverloads
    public DefaultTemplateItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DefaultTemplateItemView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.view_default_template_item, this);
        setBackgroundResource(R.drawable.shape_select_template_item);
        View r5 = findViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_icon)");
        this.a = (CircleImageView) r5;
        View r6 = findViewById(R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_description)");
        this.b = (YYTextView) r6;
    }

    public /* synthetic */ DefaultTemplateItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull ChannelTemplateData r5) {
        Intrinsics.checkNotNullParameter(r5, "template");
        if ((!h.C(r5.getIcon())) == false) goto L5;
        g.D(this.a, r5.getIcon(), 45, 45, R.drawable.icon_default_photo);
    L6:
        YYTextView r0 = this.b;
        if ((!h.C(r5.getDescription())) == false) goto L9;
        String r6 = r5.getDescription();
    L10:
        r0.setText(r6);
        return;
    L9:
        r6 = x0.k(R.string.tips_create_by_default);
        goto L10
    L5:
        g.Z(R.drawable.icon_default_template_avatar, this.a, d.a());
        goto L6
    }
}
