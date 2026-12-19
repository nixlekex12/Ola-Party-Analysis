package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements IGameCallAppHandler {
    public w() {
    }

    public static /* synthetic */ void a(com.yy.hiyo.channel.base.service.j r0, JSONObject r1, String r2, ChannelInfo r3) {
        b(r0, r1, r2, r3);
    }

    private static final void b(com.yy.hiyo.channel.base.service.j r2, JSONObject r3, String r4, ChannelInfo r5) {
        Object r6 = r2.v().extra.get("JOIN_SESSION");     // Catch: Exception -> L10
        if ((r6 instanceof String) == false) goto L5;
        String r7 = (String) r6;     // Catch: Exception -> L10
    L6:
        if (r7 != null) goto L8;
        r7 = "";
    L8:
        r3.put("sessionId", r7);     // Catch: Exception -> L10
        r3.put("roomId", r5.getChannelId());     // Catch: Exception -> L10
        r3.put("vId", r5.cvid);     // Catch: Exception -> L10
        r3.put("roomName", r5.name);     // Catch: Exception -> L10
        r3.put("ownerId", r5.ownerUid);     // Catch: Exception -> L10
        r3.put("sceneId", r2.R2().yf().getPluginId());     // Catch: Exception -> L10
        return;
    L5:
        r7 = null;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("GetCurVoiceRoomDataHandler", e);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        final com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
        final JSONObject r0 = com.yy.base.utils.json.a.e();
        if (r6 == null) goto L5;
        r6.x().qa(new v(r6, r0));
    L6:
        r5.callGame(r0.toString());
        return;
    L5:
        com.yy.base.logger.m.l("GetCurVoiceRoomDataHandler", "当前无法获取到频道信息", new Object[0]);
        r0.put("roomId", "");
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
        return "hg.getCurVoiceRoomData";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getCurVoiceRoomData.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
