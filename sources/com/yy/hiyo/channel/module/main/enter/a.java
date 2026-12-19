package com.yy.hiyo.channel.module.main.enter;

import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static void a(@Nullable IRoomGameListCallback r1) {
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestGameList(r1);
    }
}
