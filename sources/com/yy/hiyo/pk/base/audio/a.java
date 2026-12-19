package com.yy.hiyo.pk.base.audio;

import biz.UserInfo;
import com.yy.hiyo.pk.base.audio.bean.h;
import com.yy.hiyo.pk.base.audio.bean.i;
import com.yy.hiyo.pk.base.audio.bean.k;
import com.yy.hiyo.pk.base.audio.bean.m;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    @NotNull
    List<com.yy.hiyo.pk.base.audio.bean.a> getOtherContributionUsers();

    @NotNull
    List<UserInfo> getOtherLastJoinUsers();

    @Nullable
    i getOtherPkScore();

    @Nullable
    m getOtherTeam();

    @NotNull
    List<com.yy.hiyo.pk.base.audio.bean.a> getOwnContributionUsers();

    boolean getOwnIsJoin();

    @NotNull
    List<UserInfo> getOwnLastJoinUsers();

    @Nullable
    i getOwnPkScore();

    @Nullable
    m getOwnTeam();

    @Nullable
    com.yy.hiyo.pk.base.audio.bean.b getPkAgainState();

    long getPkFinishTime();

    @Nullable
    com.yy.hiyo.pk.base.audio.bean.d getPkGiftScore();

    @NotNull
    String getPkId();

    @Nullable
    h getPkPunishment();

    @Nullable
    String getPkResultCid();

    long getPkResultWinNumber();

    @Nullable
    k getPkSeatAlert();

    int getPkState();

    long getStateLeftSeconds();

    boolean isLegalPkState(int r1, int r2, boolean r3);

    void setPkAgainState(@Nullable com.yy.hiyo.pk.base.audio.bean.b r1);
}
