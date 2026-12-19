package com.yy.hiyo.channel.plugins.multivideo.mask.item;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.a<com.yy.hiyo.videoeffect.orangefilter.data.b> {
    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.videoeffect.orangefilter.data.b) r1);
    }

    public void v(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        g.Q((RecycleImageView) this.itemView.findViewById(R.id.mMaskIcon), r6.f());
        YYImageView r0 = (YYImageView) this.itemView.findViewById(R.id.mMaskStateIcon);
        boolean r2 = true;
        if (r6.a() != 2) goto L5;
        boolean r1 = true;
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, "stateIcon");
        if (r1 == false) goto L12;
        if (r0.getVisibility() == 8) goto L23;
        r0.setVisibility(8);
        return;
    L23:
        return;
    L12:
        if (r0.getVisibility() == 0) goto L15;
        r0.setVisibility(0);
    L15:
        if (r6.a() == 1) goto L18;
        r2 = false;
    L18:
        if (r2 == false) goto L20;
        int r7 = R.drawable.item_mask_down_loading;
    L21:
        r0.setImageResource(r7);
        return;
    L20:
        r7 = R.drawable.item_mask_download;
        goto L21
    L5:
        r1 = false;
        goto L6
    }
}
