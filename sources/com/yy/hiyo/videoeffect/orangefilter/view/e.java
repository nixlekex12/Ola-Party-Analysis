package com.yy.hiyo.videoeffect.orangefilter.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends BaseItemBinder.a<com.yy.hiyo.videoeffect.orangefilter.data.d> {
    private final RecycleImageView b;
    private final YYView c;

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.mOrangeFilterIcon);
        this.c = (YYView) r2.findViewById(R.id.mFilterSelected);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.videoeffect.orangefilter.data.d) r1);
    }

    public void v(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.d r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r3.a())) == false) goto L5;
        this.c.setBackgroundResource(R.drawable.shape_filter_selected);
        ViewGroup.LayoutParams r4 = this.b.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
        ((ViewGroup.MarginLayoutParams) r5).width = w0.d(50.0f);
        ((ViewGroup.MarginLayoutParams) r5).height = w0.d(50.0f);
        int r0 = w0.d(5.0f);
    L6:
        ((ViewGroup.MarginLayoutParams) r5).topMargin = r0;
        this.b.setLayoutParams(r5);
        return;
    L5:
        this.c.setBackground(null);
        ViewGroup.LayoutParams r6 = this.b.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r5 = (ConstraintLayout.LayoutParams) r6;
        ((ViewGroup.MarginLayoutParams) r5).width = w0.d(60.0f);
        ((ViewGroup.MarginLayoutParams) r5).height = w0.d(60.0f);
        r0 = 0;
        goto L6
    }
}
