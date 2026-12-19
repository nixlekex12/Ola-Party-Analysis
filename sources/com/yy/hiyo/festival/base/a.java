package com.yy.hiyo.festival.base;

import com.yy.appbase.service.x;
import java.util.List;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends x<ScreenData> {
    void AN(@NotNull String r1, @Nullable com.yy.appbase.callback.b<GetRoomBackgroundListRes> r2);

    void Dv(int r1);

    @NotNull
    List<String> GE();

    void VH(int r1);

    void Xa(@NotNull b r1);

    @NotNull
    List<String> gN();

    boolean p5();

    boolean xI();
}
