package com.yy.hiyo.game.base.callback;

import com.yy.hiyo.game.base.bean.BasicGameInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameDownloadCallback {
    void onDownloadBegin(BasicGameInfo r1);

    void onDownloadError(BasicGameInfo r1, int r2, String r3);

    void onDownloadSucceed(BasicGameInfo r1);
}
