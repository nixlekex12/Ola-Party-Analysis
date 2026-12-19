package com.yy.hiyo.videoeffect.orangefilter.view;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseItemBinder.a<com.yy.hiyo.videoeffect.orangefilter.data.a> {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.videoeffect.orangefilter.data.a) r1);
    }

    public void v(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.itemView.findViewById(R.id.mMaskIcon).setSelected(r3.a);
    }
}
