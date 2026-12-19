package com.yy.hiyo.teamup.dialog;

import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends BaseItemBinder.ViewHolder<a> {

    @NotNull
    private final TextView b;

    @NotNull
    private final RecycleImageView c;

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.quick_match_text);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.quick_match_text)");
        this.b = (TextView) r0;
        View r4 = r3.findViewById(R.id.quick_match_icon);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.quick_match_icon)");
        this.c = (RecycleImageView) r4;
    }

    public void s(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.b.setText(r4.d());
        com.yy.base.imageloader.g.D(this.c, r4.b(), 60, 60, r4.c());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(a r1) {
        s(r1);
    }
}
