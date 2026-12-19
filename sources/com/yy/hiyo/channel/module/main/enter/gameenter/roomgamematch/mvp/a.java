package com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp;

import android.os.Bundle;
import android.os.CountDownTimer;
import com.yy.base.logger.m;
import com.yy.base.utils.network.g;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes7.dex */
public class a implements c {
    private CountDownTimer a;
    private GameInfo b;
    private Bundle c;

    public a() {
    }

    private void c() {
        CountDownTimer r0 = this.a;
        if (r0 == null) goto L6;
        r0.cancel();
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp.c
    public void a() {
        m.l("RoomGameMatchModel", "cancelMatch", new Object[0]);
        c();
    }

    @Override // com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.mvp.c
    public void b(GameInfo r5, Bundle r6, b<String, Integer, Integer> r7) {
        m.l("RoomGameMatchModel", "startMatch", new Object[0]);
        if (g.N(com.yy.base.g.b) == true) goto L6;
        r7.a("net error");
        m.l("RoomGameMatchModel", "startMatch net error", new Object[0]);
        return;
    L6:
        this.b = r5;
        this.c = r6;
    }
}
