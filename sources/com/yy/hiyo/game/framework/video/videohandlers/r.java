package com.yy.hiyo.game.framework.video.videohandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.videorecord.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.framework.video.arloader.i a;

    public static final class a implements t.c {
        final /* synthetic */ IComGameCallAppCallBack a;

        a(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.t.c
        public void a(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "path");
            JSONObject r1 = com.yy.base.utils.json.a.e();
            r1.put("code", r4);
            r1.put("path", r5);
            this.a.callGame(r1.toString());
        }
    }

    public r(@NotNull com.yy.hiyo.game.framework.video.arloader.i r2) {
        Intrinsics.checkNotNullParameter(r2, "videoRecorderLoader");
        this.a = r2;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a.K(new a(r3));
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
        return "hg.takeSnapshot";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.onScreenSnapshot.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
