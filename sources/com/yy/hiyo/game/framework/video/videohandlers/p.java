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
public final class p implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.framework.video.arloader.i a;

    public static final class a implements t.b {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ IComGameCallAppCallBack b;

        a(JSONObject r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.videorecord.t.b
        public void a(int r3) {
            this.a.put("code", 1);
            this.b.callGame(this.a.toString());
        }

        @Override // com.yy.hiyo.videorecord.t.b
        public void onSuccess(int r4) {
            this.a.put("code", 0);
            this.a.put("id", r4);
            this.b.callGame(this.a.toString());
        }
    }

    public p(@NotNull com.yy.hiyo.game.framework.video.arloader.i r2) {
        Intrinsics.checkNotNullParameter(r2, "videoRecorderLoader");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if ((r4 instanceof String) == false) goto L6;
        String r6 = com.yy.base.utils.json.a.f((String) r4).optString("path");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        com.yy.hiyo.game.framework.video.arloader.i r1 = this.a;
        Intrinsics.checkNotNullExpressionValue(r6, "key");
        r1.A(r6, new a(r0, r5));
        return;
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
        return "hg.addPlayEffect";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.addPlayEffect";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
