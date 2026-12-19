package com.yy.hiyo.channel.cbase.tools;

import com.yy.hiyo.channel.base.bean.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    @Nullable
    String A(int r1);

    void C0();

    void c(@NotNull l0 r1);

    void destroy();

    void setHatOpen(boolean r1);

    void setOnSeatItemListener(@Nullable com.yy.hiyo.channel.base.callback.b r1);

    void setRoomId(@Nullable String r1);
}
