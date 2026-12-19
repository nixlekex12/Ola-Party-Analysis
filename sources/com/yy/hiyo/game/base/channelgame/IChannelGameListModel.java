package com.yy.hiyo.game.base.channelgame;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface IChannelGameListModel {
    void requestGameList(@Nullable IRoomGameListCallback r1);

    void requestInVoiceRoomGameList(@Nullable IRoomGameListCallback r1);
}
