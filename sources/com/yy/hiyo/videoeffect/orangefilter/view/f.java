package com.yy.hiyo.videoeffect.orangefilter.view;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.a<com.yy.hiyo.videoeffect.orangefilter.data.c> {

    @Nullable
    private ObjectAnimator b;

    public f(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.videoeffect.orangefilter.data.c) r1);
    }

    public void v(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.c r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        RecycleImageView r0 = (RecycleImageView) this.itemView.findViewById(R.id.mOrangeFilterIcon);
        ((YYTextView) this.itemView.findViewById(R.id.mOrangeFilterName)).setText(r8.c());
        g.K(r0, r8.e(), R.drawable.icon_default_photo);
        YYImageView r1 = (YYImageView) this.itemView.findViewById(R.id.mOrangeFilterStateIcon);
        r1.setRotation(0.0f);
        ObjectAnimator r2 = this.b;
        if (r2 == null) goto L5;
        r2.cancel();
    L5:
        this.b = null;
        int r3 = r8.a();
        Intrinsics.checkNotNullExpressionValue(r1, "stateIcon");
        if (r3 != 2) goto L11;
        if (r1.getVisibility() == 8) goto L22;
        r1.setVisibility(8);
    L22:
        YYView r4 = (YYView) this.itemView.findViewById(R.id.mFilterSelected);
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r8.d())) == false) goto L25;
        r4.setBackgroundResource(R.drawable.shape_filter_selected);
        ViewGroup.LayoutParams r9 = r0.getLayoutParams();
        Intrinsics.f(r9, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r10 = (ConstraintLayout.LayoutParams) r9;
        ((ViewGroup.MarginLayoutParams) r10).width = w0.d(50.0f);
        ((ViewGroup.MarginLayoutParams) r10).height = w0.d(50.0f);
        ((ViewGroup.MarginLayoutParams) r10).topMargin = w0.d(5.0f);
    L26:
        r0.setLayoutParams(r10);
        return;
    L25:
        r4.setBackground(null);
        ViewGroup.LayoutParams r11 = r0.getLayoutParams();
        Intrinsics.f(r11, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r10 = (ConstraintLayout.LayoutParams) r11;
        ((ViewGroup.MarginLayoutParams) r10).width = w0.d(60.0f);
        ((ViewGroup.MarginLayoutParams) r10).height = w0.d(60.0f);
        ((ViewGroup.MarginLayoutParams) r10).topMargin = 0;
        goto L26
    L11:
        if (r1.getVisibility() == 0) goto L14;
        r1.setVisibility(0);
    L14:
        if (r8.a() != 1) goto L21;
        r1.setImageResource(R.drawable.item_mask_down_loading);
        ObjectAnimator r5 = com.yy.base.ani.g.b(r1, "rotation", new float[]{0.0f, 359.0f});
        this.b = r5;
        if (r5 == null) goto L18;
        r5.setRepeatCount(-1);
        r5.setDuration(2000);
    L18:
        ObjectAnimator r6 = this.b;
        if (r6 == null) goto L22;
        r6.start();
        goto L22
    L21:
        r1.setImageResource(R.drawable.item_mask_download);
        goto L22
    }
}
