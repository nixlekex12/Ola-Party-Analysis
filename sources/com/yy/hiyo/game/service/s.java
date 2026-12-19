package com.yy.hiyo.game.service;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface s {
    void Hp(String r1, String r2, long r3, com.yy.hiyo.game.service.callback.k r5);

    void Lz(GameInfo r1, int r2, UserInfoKS r3, long r4, com.yy.hiyo.game.service.callback.k r6, boolean r7);

    void Rr(com.yy.hiyo.game.service.callback.k r1);

    void fw(String r1, String r2, long r3, boolean r5, com.yy.hiyo.game.service.callback.k r6);

    void nM(com.yy.hiyo.game.service.callback.k r1);

    void pc(String r1, String r2, int r3, long r4);

    void y6(String r1, int r2, String r3, boolean r4, long r5, com.yy.hiyo.game.service.callback.k r7);
}
