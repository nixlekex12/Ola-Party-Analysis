package com.yy.hiyo.channel.module.anchorlevel.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.module.anchorlevel.data.a> {

    @NotNull
    private RecycleImageView b;

    @NotNull
    private YYTextView c;

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.rewardIcon);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.rewardIcon)");
        this.b = (RecycleImageView) r0;
        View r4 = r3.findViewById(R.id.rewardName);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.rewardName)");
        this.c = (YYTextView) r4;
    }

    public void s(@NotNull com.yy.hiyo.channel.module.anchorlevel.data.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.c.setText(r3.a());
        g.Q(this.b, r3.b());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.module.anchorlevel.data.a r1) {
        s(r1);
    }
}
