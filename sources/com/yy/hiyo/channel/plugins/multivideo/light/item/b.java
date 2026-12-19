package com.yy.hiyo.channel.plugins.multivideo.light.item;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseItemBinder.a<x7> {
    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((x7) r1);
    }

    public void v(@NotNull x7 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        g.Q((RecycleImageView) this.itemView.findViewById(R.id.mLightIcon), r3.b());
    }
}
