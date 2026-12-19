package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.base.singlegame.indie.GameAction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i implements IGameCallAppHandler {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ IComGameCallAppCallBack a;

        public a(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        /* JADX WARN: Type inference failed for: r1v8, types: [T, com.yy.hiyo.game.base.singlegame.indie.GameAction] */
        /* JADX WARN: Type inference failed for: r1v9, types: [T, com.yy.hiyo.game.base.singlegame.indie.GameAction] */
        @Override // java.lang.Runnable
        public final void run() {
            Ref$ObjectRef r0 = new Ref$ObjectRef();
            String r1 = com.yy.base.utils.d1.o("key_game_action");
            if (r1 != null) goto L5;
        L8:
            boolean r3 = true;
        L9:
            if (r3 == true) goto L11;
            GameAction.Companion r2 = GameAction.Companion;
            Intrinsics.checkNotNullExpressionValue(r1, "gameActionJson");
            r0.element = r2.fromJson(r1);
        L13:
            if (r0.element != 0) goto L16;
            r0.element = GameAction.Companion.getDEFAULT();
        L16:
            if (com.yy.base.taskexecutor.u.O() == false) goto L18;
            this.a.callGame(r0.element);
            return;
        L18:
            com.yy.base.taskexecutor.u.W(new b(this.a, r0));
            return;
        L11:
            com.yy.base.logger.m.l("GameActionHandler", "get KEY_GAME_ACTION null or empty", new Object[0]);
            goto L13
        L5:
            if (r1.length() == 0) goto L8;
            r3 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ IComGameCallAppCallBack a;
        final /* synthetic */ Ref$ObjectRef b;

        public b(IComGameCallAppCallBack r1, Ref$ObjectRef r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.callGame(this.b.element);
        }
    }

    public i() {
    }

    /* JADX WARN: Type inference failed for: r6v15, types: [T, com.yy.hiyo.game.base.singlegame.indie.GameAction] */
    /* JADX WARN: Type inference failed for: r6v17, types: [T, com.yy.hiyo.game.base.singlegame.indie.GameAction] */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
        String r0 = null;
        if (r8 == null) goto L7;
        com.yy.hiyo.game.service.f r9 = (com.yy.hiyo.game.service.f) r8.U(com.yy.hiyo.game.service.f.class);
        if (r9 == null) goto L7;
        com.yy.hiyo.game.service.bean.j r10 = r9.Xj();
    L8:
        if (r10 == null) goto L10;
        Object r11 = r10.getExtendValue("extend_game_action", "");
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.String");
        r0 = (String) r11;
    L10:
        com.yy.base.logger.m.l("GameActionHandler", "callApp extend: " + r0, new Object[0]);
        boolean r12 = true;
        if (r0 != null) goto L13;
    L16:
        boolean r2 = true;
    L17:
        if (r2 == true) goto L19;
        r7.callGame(r0);
        return;
    L19:
        if (com.yy.base.taskexecutor.u.O() == false) goto L21;
        com.yy.base.taskexecutor.u.S(new a(r7));
        return;
    L21:
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        String r3 = com.yy.base.utils.d1.o("key_game_action");
        if (r3 != null) goto L24;
    L27:
        if (r12 == true) goto L29;
        GameAction.Companion r13 = GameAction.Companion;
        Intrinsics.checkNotNullExpressionValue(r3, "gameActionJson");
        r1.element = r13.fromJson(r3);
    L31:
        if (r1.element != 0) goto L34;
        r1.element = GameAction.Companion.getDEFAULT();
    L34:
        if (com.yy.base.taskexecutor.u.O() == false) goto L36;
        r7.callGame(r1.element);
        return;
    L36:
        com.yy.base.taskexecutor.u.W(new b(r7, r1));
        return;
    L29:
        com.yy.base.logger.m.l("GameActionHandler", "get KEY_GAME_ACTION null or empty", new Object[0]);
        goto L31
    L24:
        if (r3.length() == 0) goto L27;
        r12 = false;
        goto L27
    L13:
        if (r0.length() == 0) goto L16;
        r2 = false;
    L7:
        r10 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.gameAction;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEventCallback() {
        return CocosProxyType.onGameActionCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.gameAction";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.gameAction.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
