package com.yy.game.component.handlers.roomhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.x a;

    public e(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r12, @NotNull IComGameCallAppCallBack r13) {
        Intrinsics.checkNotNullParameter(r13, "callback");
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.String");
        JSONObject r14 = com.yy.base.utils.json.a.f((String) r12);
        String r1 = r14.optString("team", "");
        long r7 = r14.optLong("uid", 0);
        JSONObject r15 = r14.optJSONObject("score");
        if (r15 == null) goto L5;
        int r9 = r15.optInt("blue", 0);
    L6:
        if (r15 == null) goto L8;
        int r10 = r15.optInt("red", 0);
    L9:
        Intrinsics.checkNotNullExpressionValue(r1, "team");
        if (r1.length() != 0) goto L12;
        boolean r16 = true;
    L13:
        if (r16 == false) goto L15;
    L23:
        com.yy.base.logger.m.w("CampNotifyStartGoalHandler", "hg.notifyStartGoal illegal: " + r12, new Object[0]);
        return;
    L15:
        if (r7 == 0) goto L23;
        com.yy.hiyo.game.service.callback.t r17 = this.a.getRoomGameBridge();
        if (r17 == null) goto L25;
        com.yy.hiyo.game.service.callback.a r5 = r17.h1();
        if (r5 == null) goto L26;
        r5.Yb(Intrinsics.c(r1, "blue"), r7, r9, r10);
        return;
    L26:
        return;
    L25:
        return;
    L12:
        r16 = false;
        goto L13
    L8:
        r10 = 0;
        goto L9
    L5:
        r9 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.notifyStartGoal";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
