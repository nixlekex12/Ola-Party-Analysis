package com.yy.hiyo.wallet.gold.notify;

import net.ihago.money.api.gamecoin.GameCoinNotify;

/* JADX INFO: loaded from: classes9.dex */
public class a extends com.yy.hiyo.mvp.base.b<GameCoinNotify> {
    public a() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.money.api.gamecoin";
    }

    @Override // com.yy.hiyo.mvp.base.b
    protected /* bridge */ /* synthetic */ boolean i(GameCoinNotify r1) {
        return j(r1);
    }

    protected boolean j(GameCoinNotify r1) {
        return true;
    }
}
