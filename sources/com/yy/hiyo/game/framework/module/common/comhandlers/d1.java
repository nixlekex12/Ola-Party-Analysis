package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.b a;

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ IComGameCallAppCallBack a;

        a(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            JSONObject r4 = com.yy.base.utils.json.a.e();
            r4.put("hasPermission", false);
            this.a.callGame(r4.toString());
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            JSONObject r4 = com.yy.base.utils.json.a.e();
            r4.put("hasPermission", true);
            this.a.callGame(r4.toString());
        }
    }

    public d1(@NotNull com.yy.hiyo.game.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (com.yy.appbase.permission.helper.e.v(this.a.getContext()) == false) goto L5;
        JSONObject r5 = com.yy.base.utils.json.a.e();
        r5.put("hasPermission", true);
        r4.callGame(r5.toString());
        return;
    L5:
        com.yy.appbase.permission.helper.e.H(this.a.getContext(), new a(r4), true);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.requestLocationPermission;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.requestLocationPermissionCallback;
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
