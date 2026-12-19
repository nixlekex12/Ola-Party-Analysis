package com.yy.hiyo.channel.module.anchorlevel.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.module.anchorlevel.data.a> {

    @NotNull
    private RecycleImageView b;

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r3 = r2.findViewById(R.id.nextRewardIcon);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.nextRewardIcon)");
        this.b = (RecycleImageView) r3;
    }

    public void s(@NotNull com.yy.hiyo.channel.module.anchorlevel.data.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        g.Q(this.b, r2.b());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.module.anchorlevel.data.a r1) {
        s(r1);
    }
}
