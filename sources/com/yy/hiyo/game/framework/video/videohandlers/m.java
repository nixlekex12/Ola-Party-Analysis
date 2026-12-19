package com.yy.hiyo.game.framework.video.videohandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.framework.video.arloader.i a;

    public static final class a implements com.yy.hiyo.videorecord.k {
        final /* synthetic */ IComGameCallAppCallBack a;

        a(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void a(boolean r2) {
            this.a.callGame(null);
        }

        @Override // com.yy.hiyo.videorecord.k
        public void b(@NotNull String r10) {
            Intrinsics.checkNotNullParameter(r10, "filepath");
            JSONObject r1 = com.yy.base.utils.json.a.e();
            r1.put("filepath", r10);
            IComGameCallAppCallBack.DefaultImpls.notifyGame$default(this.a, r1.toString(), AppNotifyGameDefine.VideoRecordEnd, 0, 4, null);
        }

        @Override // com.yy.hiyo.videorecord.k
        public void c(float r10) {
            JSONObject r0 = com.yy.base.utils.json.a.e();
            r0.put("progress", Float.valueOf(r10));
            IComGameCallAppCallBack.DefaultImpls.notifyGame$default(this.a, r0.toString(), AppNotifyGameDefine.VideoRecordProgressNotify, 0, 4, null);
        }

        @Override // com.yy.hiyo.videorecord.k
        public void d(int r10) {
            JSONObject r0 = com.yy.base.utils.json.a.e();
            r0.put("code", r10);
            IComGameCallAppCallBack.DefaultImpls.notifyGame$default(this.a, r0.toString(), AppNotifyGameDefine.VideoRecordERROR, 0, 4, null);
        }
    }

    public m(@NotNull com.yy.hiyo.game.framework.video.arloader.i r2) {
        Intrinsics.checkNotNullParameter(r2, "videoRecorderLoader");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        int r1 = -1;
        if ((r3 instanceof String) == false) goto L5;
        r1 = com.yy.base.utils.json.a.f((String) r3).optInt("recordDuration", -1);
    L5:
        this.a.H(new a(r4), r1);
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
        return "hg.startRecord";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.onRecordStart.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
