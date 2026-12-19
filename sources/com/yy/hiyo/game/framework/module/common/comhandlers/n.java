package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.GameMsgBean;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public n() {
    }

    public static /* synthetic */ void a(GameMsgBean r0) {
        d(r0);
    }

    public static /* synthetic */ void b(Object r0) {
        c(r0);
    }

    private static final void c(Object r7) {
        com.yy.base.logger.m.l("GameInviteHandler", "reqJson=" + r7, new Object[0]);
        if ((r7 instanceof String) == false) goto L9;
        final GameMsgBean r8 = (GameMsgBean) com.yy.base.utils.json.a.j((String) r7, GameMsgBean.class);
        if (r8 == null) goto L7;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "3").p("gid", r8.getGameId()).p("act_uid", String.valueOf(r8.getToUserId())));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "start_game_invite_click").p("gid", r8.getGameId()).p("invite_source", "3").p("invite_type", "1"));
    L7:
        com.yy.base.taskexecutor.u.W(new m(r8));
        return;
    }

    private static final void d(GameMsgBean r1) {
        ((com.yy.hiyo.game.service.j) ServiceManagerProxy.getService(com.yy.hiyo.game.service.j.class)).gl().pG(r1);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.base.taskexecutor.u.q(new l(r2));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.inviteGame;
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
        return "hg.gameInvite";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
