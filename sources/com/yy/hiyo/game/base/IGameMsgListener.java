package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameMsgListener {
    void onBarrageNotify(BarrageInfo r1, String r2, int r3);

    void onExpressBrocstNotify(String r1, long r2, String r4);

    void onExpressNotify(long r1, String r3);

    void onJoinRoomFail(long r1);

    void onJoinRoomSuccess();

    void onSendMsgRes();
}
