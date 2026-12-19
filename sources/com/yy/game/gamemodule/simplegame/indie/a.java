package com.yy.game.gamemodule.simplegame.indie;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.bean.j;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements IGameCallAppHandler {

    @NotNull
    private final j a;

    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "gamePlayContext");
        this.a = r2;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r8, @NotNull IComGameCallAppCallBack r9) {
        Intrinsics.checkNotNullParameter(r9, "callback");
        Object r0 = this.a.getExtendValue("session_id", 0L);
        if ((r0 instanceof Long) == false) goto L5;
        Long r1 = (Long) r0;
    L6:
        if (r1 == null) goto L8;
        long r3 = r1.longValue();
    L10:
        if (r3 > 0) goto L12;
        int r2 = -1;
        String r4 = "";
    L13:
        Pair r5 = o.a(r2, r4);
        int r6 = ((Number) r5.component1()).intValue();
        String r7 = (String) r5.component2();
        m.l("GetSessionIdHandler", "reqJson: " + r8 + ", code: " + r6 + ", sessionId: " + r3, new Object[0]);
        com.google.gson.m r10 = new com.google.gson.m();
        r10.n("code", Integer.valueOf(r6));
        r10.o("sessionId", r7);
        r9.callGame(r10);
        return;
    L12:
        r2 = 0;
        r4 = String.valueOf(r3);
        goto L13
    L8:
        r3 = 0;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.getSessionId;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEventCallback() {
        return CocosProxyType.onGetSessionIdCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getSessionId";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getSessionId.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
