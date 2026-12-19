package com.yy.hiyo.game.framework.bean;

import androidx.annotation.MainThread;
import com.yy.hiyo.game.base.bean.GameMatchNotifyRes;
import com.yy.hiyo.game.base.bean.MatchPoolAnswerNotifyRes;
import com.yy.hiyo.game.base.bean.MatchPoolInviteNotifyRes;

/* JADX INFO: loaded from: classes8.dex */
public interface r {
    void Vl(int r1);

    void ct(MatchPoolAnswerNotifyRes r1);

    @MainThread
    void h7();

    void uh(GameMatchNotifyRes r1);

    void zm(MatchPoolInviteNotifyRes r1);
}
