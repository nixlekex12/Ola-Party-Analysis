package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.BaseRoomGameData;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    @Nullable
    BaseRoomGameData Ac();

    @Nullable
    BaseRoomGameContext B6();

    @Nullable
    BaseRoomGameData Pf(@Nullable com.yy.appbase.callback.b<BaseRoomGameData> r1);

    @Nullable
    BaseRoomGameContext T(@Nullable String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void X2(@NotNull List<String> r1, @Nullable com.yy.appbase.callback.b<Map<String, String>> r2);

    void n();

    void onLeave();

    @Nullable
    BaseRoomGameContext s4(@Nullable String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);
}
