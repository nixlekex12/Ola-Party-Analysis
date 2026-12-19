package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements IGameCallAppHandler {

    @NotNull
    private final GameInfo a;

    public f(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        this.a = r2;
    }

    public static /* synthetic */ void a(int r0, String r1, IComGameCallAppCallBack r2) {
        c(r0, r1, r2);
    }

    private final void b(final int r2, final IComGameCallAppCallBack r3, final String r4) {
        com.yy.base.taskexecutor.u.q(new e(r2, r4, r3));
    }

    private static final void c(int r2, String r3, IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r3, "$msg");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        r4.callGame(com.yy.appbase.data.f.e().f("code", Integer.valueOf(r2)).f(RemoteMessageConst.MessageBody.MSG, r3).a());
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        b(0, r3, "");
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.checkCreateShortCut;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.checkCreateShortCutCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.checkCreateShortCut";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.checkCreateShortCut.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
