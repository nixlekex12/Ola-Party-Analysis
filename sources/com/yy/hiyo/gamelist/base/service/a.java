package com.yy.hiyo.gamelist.base.service;

import android.os.Message;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends com.hgrouter.service.b {
    void TA(@NotNull String r1);

    void cl(@NotNull GameInfo r1, @NotNull GameExtraInfo r2);

    void gb(@NotNull com.yy.hiyo.gamelist.base.bean.a r1);

    @NotNull
    IHomeTabModule k();

    void nx(@NotNull com.yy.hiyo.gamelist.base.bean.b r1);

    void uo(@NotNull com.yy.hiyo.gamelist.base.bean.e r1);

    void vL(@NotNull Message r1);
}
