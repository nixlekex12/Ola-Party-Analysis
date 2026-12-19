package com.yy.hiyo.channel.component.setting.adapter.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.component.setting.data.d> {

    @NotNull
    private RecycleImageView b;

    @NotNull
    private YYView c;

    @NotNull
    private RecycleImageView d;

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.image)");
        this.b = (RecycleImageView) r0;
        View r1 = r3.findViewById(R.id.coverView);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.coverView)");
        this.c = (YYView) r1;
        View r4 = r3.findViewById(R.id.playIv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.playIv)");
        this.d = (RecycleImageView) r4;
    }

    public void s(@NotNull com.yy.hiyo.channel.component.setting.data.d r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        com.yy.base.imageloader.g.Q(this.b, r3.a());
        if (r3.b() == false) goto L5;
        YYView r4 = this.c;
        int r0 = 0;
    L6:
        r4.setVisibility(r0);
        this.d.setVisibility(r0);
        return;
    L5:
        r4 = this.c;
        r0 = 8;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.component.setting.data.d r1) {
        s(r1);
    }
}
