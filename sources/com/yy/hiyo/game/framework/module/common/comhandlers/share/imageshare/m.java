package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.service.bean.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public m(@NotNull com.yy.hiyo.game.service.bean.j r2) {
        Intrinsics.checkNotNullParameter(r2, "playContext");
        this.a = r2;
    }

    public static /* synthetic */ void a(Object r0, IComGameCallAppCallBack r1, m r2) {
        b(r0, r1, r2);
    }

    private static final void b(Object r1, IComGameCallAppCallBack r2, m r3) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        GameMediaShareData r4 = (GameMediaShareData) com.yy.base.utils.json.a.j((String) r1, GameMediaShareData.class);     // Catch: Exception -> L5
        r4.setCallback(r2);     // Catch: Exception -> L5
        r4.setPlayContext(r3.a);     // Catch: Exception -> L5
        v.r().e(com.yy.framework.core.d.SHOW_GAME_IMAGE_SHARE_WINDOW, r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("ImageShareHandler", "callApp, ex = " + e, new Object[0]);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r4, @NotNull final IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("ImageShareHandler", "callApp:" + r4, new Object[0]);
        if ((r4 instanceof String) == false) goto L5;
        u.q(new l(r4, r5, this));
    L5:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "photo_click");
        GameInfo r7 = this.a.getGameInfo();
        if (r7 == null) goto L8;
        String r8 = r7.gid;
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("game_id", r8).p("room_id", this.a.getPlayerSessionId()));
        return;
    L8:
        r8 = null;
        goto L9
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.shareMedia;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.shareMediaCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.shareMedia";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.shareMedia.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
