package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.item.b<?>> {
    public m() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.item.b<?> g(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        if (r5 != 20058) goto L5;
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.item_home_room_category_multivideo, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(parent.context, …ultivideo, parent, false)");
        return new MultiVideoRoomViewHolder(r6);
    L5:
        if (r5 == 20059) goto L7;
        View r7 = X2CUtils.inflate(r4.getContext(), R.layout.item_home_room_category_normal, r4, false);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(parent.context, …ry_normal, parent, false)");
        return new NewNormalRoomViewHolder(r7);
    L7:
        View r8 = X2CUtils.inflate(r4.getContext(), R.layout.item_home_room_category_game, r4, false);
        Intrinsics.checkNotNullExpressionValue(r8, "inflate(parent.context, …gory_game, parent, false)");
        return new NewGameRoomViewHolder(r8);
    }
}
