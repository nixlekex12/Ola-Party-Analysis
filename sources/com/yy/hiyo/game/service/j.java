package com.yy.hiyo.game.service;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface j extends com.hgrouter.service.b {
    void Ct(long r1);

    void DI(String r1);

    void DL(com.yy.hiyo.game.service.callback.h.a r1);

    boolean Ei(String r1);

    void Hk(com.yy.hiyo.game.service.callback.h.a r1);

    s I0();

    void IM(String r1, long r2, @NonNull String r4, @Nullable com.yy.hiyo.game.service.callback.j r5);

    void KD(String r1);

    void KN(com.yy.hiyo.game.service.callback.d r1);

    k Ya();

    void ZF(GameInfo r1, long r2, long r4, String r6, int r7, long r8, int r10, boolean r11);

    void ck(com.yy.hiyo.game.service.callback.h r1);

    u gl();

    String h3();

    void ii(long r1, String r3, String r4);

    void qb(GameInfo r1, long r2, String r4, String r5, int r6, long r7);

    void tz(com.yy.hiyo.game.service.callback.h r1);

    void vx(com.yy.hiyo.game.service.callback.d r1);

    w yn();

    List<GameInviteData> yw(long r1, long r3);
}
