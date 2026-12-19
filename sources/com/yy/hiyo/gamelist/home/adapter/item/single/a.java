package com.yy.hiyo.gamelist.home.adapter.item.single;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.adapter.item.e;
import com.yy.hiyo.gamelist.home.ui.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class a extends c {
    public a(@NotNull View r3, @Nullable e r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, r4);
        r3.getLayoutParams().width = (int) (k.d() * 0.9166667f);
        View r5 = r3.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.Notification.ICON);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L7;
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
        r7.setMarginStart(0);
        r5.setLayoutParams(r7);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
