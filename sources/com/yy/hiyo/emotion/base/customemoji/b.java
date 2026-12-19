package com.yy.hiyo.emotion.base.customemoji;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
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
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        int r5 = (w0.j(this.itemView.getContext()) - w0.d(15.0f)) / 4;
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L11;
        r2.width = r5;
        r2.height = r5;
        r1.setLayoutParams(r2);
        View r3 = this.itemView.findViewById(R.id.mEditAdd);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById<View>(R.id.mEditAdd)");
        ViewGroup.LayoutParams r6 = r3.getLayoutParams();
        if (r6 == null) goto L9;
        FrameLayout.LayoutParams r7 = (FrameLayout.LayoutParams) r6;
        int r8 = ((r5 - w0.d(15.0f)) - w0.d(25.0f)) / 2;
        r7.topMargin = r8;
        r7.rightMargin = r8;
        u.c(r7, r8);
        r3.setLayoutParams(r7);
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
