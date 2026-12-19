package com.yy.hiyo.newchannellist.v5.itemtab;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.p;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.data.TabItemInfo;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    private final TabItemInfo d;
    private final GradientDrawable f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;
    private float h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYImageView j;

    public b(@NotNull Context r5, @NotNull TabItemInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super(r5);
        this.d = r6;
        GradientDrawable r7 = p.b(w0.d(2.0f));
        this.f = r7;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.g = r0;
        X2CUtils.mergeInflate(getContext(), R.layout.new_channel_list_sliding_tab_item, this);
        View r1 = findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.tvTitle)");
        YYTextView r2 = (YYTextView) r1;
        this.i = r2;
        View r3 = findViewById(R.id.imgArrow);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.imgArrow)");
        this.j = (YYImageView) r3;
        r2.setText(r6.getName());
        FontUtils.d(r2, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r7.setColor(i.f(r6.getUnselectColor(), -1));
        setBackground(r7);
        r0.d(r6);
    }

    public final void g() {
        if (this.d.getHasArrow() == false) goto L5;
        k.Y(this.j);
    L6:
        this.f.setColor(i.f(this.d.getSelectColor(), -1));
        setBackground(this.f);
        return;
    L5:
        k.E(this.j);
        goto L6
    }

    @NotNull
    public final TabItemInfo getData() {
        return this.d;
    }

    public final int getItemWidth() {
        float r0 = this.h;
        ViewGroup.LayoutParams r1 = getLayoutParams();
        int r3 = 0;
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        int r2 = u.b((ViewGroup.MarginLayoutParams) r1);
    L6:
        float r4 = r0 + r2;
        ViewGroup.LayoutParams r5 = getLayoutParams();
        if ((r5 instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        int r6 = u.a((ViewGroup.MarginLayoutParams) r5);
    L10:
        float r7 = r4 + r6;
        if (this.j.getVisibility() != 0) goto L13;
        boolean r8 = true;
    L14:
        if (r8 == false) goto L17;
        r3 = w0.d(12);
    L17:
        return (int) (r7 + r3);
    L13:
        r8 = false;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void j0() {
        k.E(this.j);
        this.f.setColor(i.f(this.d.getUnselectColor(), -1));
        setBackground(this.f);
    }

    @KvoMethodAnnotation(name = "kvo_expand", sourceClass = TabItemInfo.class)
    public final void onTabInfoChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c(r2.o(), Boolean.TRUE) == false) goto L5;
        YYImageView r3 = this.j;
        float r0 = 0.0f;
    L6:
        r3.setRotation(r0);
        return;
    L5:
        r3 = this.j;
        r0 = 180.0f;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_title", sourceClass = TabItemInfo.class)
    public final void onTabTitleChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.i.setText(this.d.getName());
        this.h = this.i.getPaint().measureText(this.d.getName());
    }
}
