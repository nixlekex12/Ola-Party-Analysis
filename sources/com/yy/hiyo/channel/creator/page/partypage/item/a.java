package com.yy.hiyo.channel.creator.page.partypage.item;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.creator.bean.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemBinder.a<g> {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((g) r1);
    }

    public void v(@NotNull g r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        RecycleImageView r0 = (RecycleImageView) this.itemView.findViewById(R.id.mStartIcon);
        if (r3.g() == false) goto L6;
        int r4 = R.drawable.icon_channel_game_start;
    L5:
        com.yy.base.imageloader.g.P(r0, r4);
        return;
    L6:
        int r5 = r3.f();
        if (r5 != 10) goto L9;
        r4 = R.drawable.icon_channel_chat_start;
        goto L5
    L9:
        if (r5 != 11) goto L11;
        r4 = R.drawable.icon_channel_ktv_start;
        goto L5
    L11:
        if (r5 != 13) goto L13;
        r4 = R.drawable.icon_channel_date_start;
        goto L5
    L13:
        if (r5 != 18) goto L20;
        r4 = R.drawable.icon_channel_movie;
        goto L5
    }
}
