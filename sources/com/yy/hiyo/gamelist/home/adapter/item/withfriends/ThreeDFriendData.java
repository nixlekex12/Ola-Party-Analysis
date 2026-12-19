package com.yy.hiyo.gamelist.home.adapter.item.withfriends;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.FriendInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ThreeDFriendData extends AItemData {

    @NotNull
    private final FriendInfo userInfo;

    public ThreeDFriendData(@NotNull FriendInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        this.userInfo = r2;
    }

    @NotNull
    public final FriendInfo getUserInfo() {
        return this.userInfo;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20064;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
