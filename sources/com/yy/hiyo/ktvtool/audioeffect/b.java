package com.yy.hiyo.ktvtool.audioeffect;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends BaseItemBinder.a<a> {
    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((a) r1);
    }

    public void v(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, "bean");
        super.setData(r4);
        RecycleImageView r0 = (RecycleImageView) this.itemView.findViewById(R.id.mAudioEffectIcon);
        ((YYTextView) this.itemView.findViewById(R.id.mAudioEffectName)).setText(r4.a());
        g.K(r0, r4.b() + x1.j(75), R.drawable.icon_default_photo);
        YYView r1 = (YYView) this.itemView.findViewById(R.id.mEffectSelected);
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r4.d())) == false) goto L5;
        r1.setBackgroundResource(R.drawable.shape_filter_selected);
        ViewGroup.LayoutParams r5 = r0.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        ((ViewGroup.MarginLayoutParams) r6).width = w0.d(50.0f);
        ((ViewGroup.MarginLayoutParams) r6).height = w0.d(50.0f);
        int r2 = w0.d(5.0f);
    L6:
        ((ViewGroup.MarginLayoutParams) r6).topMargin = r2;
        r0.setLayoutParams(r6);
        return;
    L5:
        r1.setBackground(null);
        ViewGroup.LayoutParams r7 = r0.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r6 = (ConstraintLayout.LayoutParams) r7;
        ((ViewGroup.MarginLayoutParams) r6).width = w0.d(60.0f);
        ((ViewGroup.MarginLayoutParams) r6).height = w0.d(60.0f);
        r2 = 0;
        goto L6
    }
}
