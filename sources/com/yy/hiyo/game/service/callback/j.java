package com.yy.hiyo.game.service.callback;

import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface j {
    void a(IMGamePkCancelNotifyBean r1);

    void b(IMPKAcceptResBean r1);

    void c(IMGamePkAcceptNotifyBean r1);

    void d(IMGamePkNotifyBean r1);

    void e(IMGameResBean r1, boolean r2, Map<String, Object> r3);

    void f();

    void g(BaseGameReqBean r1);

    void h(IMGameResBean r1);
}
