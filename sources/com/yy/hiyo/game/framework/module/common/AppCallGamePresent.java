package com.yy.hiyo.game.framework.module.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class AppCallGamePresent extends BaseGamePresenter {
    private long i;

    @NotNull
    private final Map<Long, IAppCallGameCallback> j;

    public final class a implements IGameCallAppHandler {
        final /* synthetic */ AppCallGamePresent a;

        public a(AppCallGamePresent r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r5, @NotNull IComGameCallAppCallBack r6) {
            Intrinsics.checkNotNullParameter(r6, "callback");
            if ((r5 instanceof String) == false) goto L15;
            JSONObject r7 = com.yy.base.utils.json.a.f((String) r5);
            long r0 = r7.getLong("callbackId");
            JSONObject r8 = r7.getJSONObject(RemoteMessageConst.DATA);
            if (r0 > 0) goto L7;
        L13:
            m.d(com.yy.appbase.extensions.b.a(this), "ONGAME_CALLBACK game call app  gameCallbackId=" + r0, new Object[0]);
            return;
        L7:
            if (AppCallGamePresent.kf(this.a).get(Long.valueOf(r0)) == null) goto L13;
            IAppCallGameCallback r9 = (IAppCallGameCallback) AppCallGamePresent.kf(this.a).get(Long.valueOf(r0));
            if (r9 == null) goto L12;
            String r10 = r8.toString();
            Intrinsics.checkNotNullExpressionValue(r10, "data.toString()");
            r9.onCallback(r10);
        L12:
            AppCallGamePresent.kf(this.a).remove(Long.valueOf(r0));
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
            return "hg.onGameCallback";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return IGameCallAppHandler.DefaultImpls.isBypass(this);
        }
    }

    public AppCallGamePresent() {
        this.i = 10000;
        this.j = new LinkedHashMap();
    }

    public static final /* synthetic */ Map kf(AppCallGamePresent r0) {
        return r0.j;
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new a(this)};
    }

    public final synchronized void lf(@NotNull String r5, @NotNull AppNotifyGameDefine r6, @NotNull IAppCallGameCallback r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "params");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r6, "baseGameNotify");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r7, "callback");     // Catch: Throwable -> L6
        long r0 = this.i + 1;     // Catch: Throwable -> L6
        this.i = r0;     // Catch: Throwable -> L6
        this.j.put(Long.valueOf(r0), r7);     // Catch: Throwable -> L6
        JSONObject r8 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L6
        r8.put("callbackId", this.i);     // Catch: Throwable -> L6
        r8.put(RemoteMessageConst.DATA, com.yy.base.utils.json.a.f(r5));     // Catch: Throwable -> L6
        Ye().a(r8.toString(), r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.j.clear();
    }
}
