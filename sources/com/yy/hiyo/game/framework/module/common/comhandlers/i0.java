package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import com.yy.hiyo.game.framework.bean.IsFriendResBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 implements IGameCallAppHandler {
    public i0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if ((r4 instanceof String) == false) goto L18;
        long r0 = ((GetRelationBean) com.yy.base.utils.json.a.j((String) r4, GetRelationBean.class)).getUid();     // Catch: Throwable -> L13
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();     // Catch: Throwable -> L13
        if (r6 == null) goto L9;
        com.yy.hiyo.relation.base.a r7 = (com.yy.hiyo.relation.base.a) r6.U(com.yy.hiyo.relation.base.a.class);     // Catch: Throwable -> L13
        if (r7 == null) goto L9;
        RelationInfo r8 = r7.zE(r0);     // Catch: Throwable -> L13
    L10:
        if (r8 == null) goto L19;
        IsFriendResBean r2 = new IsFriendResBean();     // Catch: Throwable -> L13
        r2.relation = r8.getRelation().getValue();     // Catch: Throwable -> L13
        r2.uid = r0;     // Catch: Throwable -> L13
        r5.callGame(r2);     // Catch: Throwable -> L13
        return;
    L19:
        return;
    L9:
        r8 = null;
    L13:
        th = move-exception;
        com.yy.base.logger.m.e("GetRelationShipHandler", th);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.getRelationShip;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getRelationShipCallBack;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "";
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
