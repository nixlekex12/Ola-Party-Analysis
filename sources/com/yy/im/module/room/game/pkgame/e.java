package com.yy.im.module.room.game.pkgame;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.im.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    private final d a;

    public e(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "iView");
        this.a = r2;
    }

    public void a() {
        List<GameInfo> r0 = ImRecommendGameInfoManager.INSTANCE.getImRecommendGameInfoList(((r) ServiceManagerProxy.getService(r.class)).Sh());
        if (r0 != null) goto L5;
    L8:
        r0 = ((i) ServiceManagerProxy.getService(i.class)).getIMGameInfoList();
    L9:
        if (r0 != null) goto L11;
    L13:
        m.l("ImBottomGameListPresenter", "requestGameData is null", new Object[0]);
        return;
    L11:
        if ((!r0.isEmpty()) == false) goto L13;
        m.l("ImBottomGameListPresenter", "onImGameInfoGet,[list:" + r0, new Object[0]);
        this.a.O1(r0);
        return;
    L5:
        if (r0.size() == 0) goto L8;
        m.l("ImBottomGameListPresenter", "imRecommendGameInfoList", new Object[0]);
        goto L9
    }
}
