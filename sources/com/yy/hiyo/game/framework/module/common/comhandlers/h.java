package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements IGameCallAppHandler {

    @NotNull
    private final GameInfo a;

    public h(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        if ((r5 instanceof String) == false) goto L5;
        String r7 = (String) r5;
    L6:
        if (r7 == null) goto L18;
        int r8 = com.yy.base.utils.json.a.f((String) r5).optInt("showDialog");
        Message r9 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putString("gameId", this.a.gid);
        r9.setData(r0);
        if (r8 != 0) goto L10;
        r9.what = com.yy.appbase.growth.l.x;
    L16:
        com.yy.framework.core.v.r().v(r9);
        return;
    L10:
        if (r8 != 1) goto L12;
    L14:
        r9.what = com.yy.appbase.growth.l.v;
        r0.putString("trigger_type", "2");
        goto L16
    L12:
        if (r8 == 2) goto L14;
    L18:
        return;
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.createShortCut;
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
        return "hg.createShortCut";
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
