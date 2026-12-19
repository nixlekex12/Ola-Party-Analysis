package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.FriendBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements IGameCallAppHandler {

    public static final class a implements com.yy.hiyo.game.framework.bean.b.c {
        final /* synthetic */ IComGameCallAppCallBack a;

        a(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(List r0, IComGameCallAppCallBack r1) {
            c(r0, r1);
        }

        private static final void c(List r3, IComGameCallAppCallBack r4) {
            Intrinsics.checkNotNullParameter(r3, "$friendList");
            Intrinsics.checkNotNullParameter(r4, "$callback");
            JSONObject r0 = com.yy.base.utils.json.a.e();
            r0.put("errMsg", "");
            r0.put("errCode", 0);
            r0.put("users", com.yy.base.utils.json.a.o(r3));
            r4.callGame(r0.toString());
        }

        @Override // com.yy.hiyo.game.framework.bean.b.c
        public void a() {
            if ((this.a instanceof com.yy.hiyo.game.framework.msg.controller.g) == false) goto L5;
            JSONObject r0 = com.yy.base.utils.json.a.e();
            r0.put("errMsg", "requestFriendList onFail");
            r0.put("errCode", -1);
            this.a.callGame(r0);
        L5:
            com.yy.base.logger.m.d("GetFriendListHandler", "requestFriendList failed", new Object[0]);
        }

        @Override // com.yy.hiyo.game.framework.bean.b.c
        public void onSuccess(@NotNull final List<? extends FriendBean> r3) {
            Intrinsics.checkNotNullParameter(r3, "friendList");
            final IComGameCallAppCallBack r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.game.framework.msg.controller.f) == false) goto L6;
            r0.callGame(r3);
            return;
        L6:
            if ((r0 instanceof com.yy.hiyo.game.framework.msg.controller.g) == false) goto L10;
            com.yy.base.taskexecutor.u.q(new x(r3, r0));
            return;
        }
    }

    public y() {
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.game.framework.bean.b.d().h(new a(r3));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.getFriendList;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getFriendListCallBack;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getFriendInfos";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getFriendInfos.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
