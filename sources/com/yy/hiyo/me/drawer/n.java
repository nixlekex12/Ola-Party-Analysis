package com.yy.hiyo.me.drawer;

import com.yy.hiyo.channel.base.bean.e2;
import java.util.List;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.userlevel.GetPersonalCenterInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface n {
    void Aa();

    void J2(boolean r1);

    void N2(@NotNull r r1);

    void O7(@Nullable List<e2> r1);

    void P1(boolean r1);

    void P2(boolean r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5);

    void P6(boolean r1);

    void Pa(@NotNull List<j> r1);

    void c7(@NotNull CharSequence r1, boolean r2);

    @Nullable
    e eb(int r1);

    void p6(@Nullable GetActivityBannerInfoRsp r1, @Nullable com.yy.appbase.common.c r2);

    void setRightActivityHide(int r1);

    void w7(@NotNull GetPersonalCenterInfoRes r1);

    void z4(@NotNull List<j> r1);
}
