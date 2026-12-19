package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 implements IGameCallAppHandler {
    public f0() {
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r8, @NotNull IComGameCallAppCallBack r9) {
        Intrinsics.checkNotNullParameter(r9, "callback");
        JSONObject r10 = com.yy.base.utils.json.a.e();
        if (com.yy.location.d.f(true) == null) goto L13;
        com.yy.location.e r1 = com.yy.location.d.f(true);
        Double r3 = null;
        if (r1 == null) goto L7;
        Double r4 = Double.valueOf(r1.e());
    L8:
        if (r1 == null) goto L10;
        r3 = Double.valueOf(r1.f());
    L10:
        if (r4 == null) goto L13;
        if (r3 == null) goto L13;
        r10.put("code", 0);
        r10.put("latitude", r4.doubleValue());
        r10.put("longitude", r3.doubleValue());
    L14:
        r9.callGame(r10.toString());
        return;
    L7:
        r4 = null;
    L13:
        r10.put("code", 1);
        goto L14
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.getLocation;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getLocationCallback;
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
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
