package com.yy.hiyo.channel.module.main;

import android.os.Message;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.game.base.FilterRunnable;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface z {

    public interface a {
        boolean a(z r1, FilterRunnable r2);
    }

    void Jn(a r1);

    z Y3();

    void cz(boolean r1, com.yy.appbase.callback.c r2, Map<String, Object> r3, boolean r4, String r5, int r6);

    String e();

    com.yy.hiyo.channel.base.service.j getChannel();

    void handleMessage(Message r1);

    Object handleMessageSync(Message r1);

    boolean isDestroyed();

    void mA(EnterParam r1, boolean r2, boolean r3);

    String mj();

    void notify(com.yy.framework.core.y r1);

    EnterParam qL();

    void rE(boolean r1);

    EnterParam tB();

    void tI(EnterParam r1);

    void x4(boolean r1);
}
