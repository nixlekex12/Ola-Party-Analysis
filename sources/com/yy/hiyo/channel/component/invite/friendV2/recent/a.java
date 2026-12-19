package com.yy.hiyo.channel.component.invite.friendV2.recent;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends com.hgrouter.service.b {
    void U2(long r1, @NotNull com.yy.hiyo.channel.component.invite.friend.behavior.g r3, @NotNull com.yy.hiyo.channel.component.invite.friend.b r4);

    void Xq();

    @NotNull
    ShareRecentPlayerData getData();

    void loadMore();

    void refresh(@NotNull String r1);
}
