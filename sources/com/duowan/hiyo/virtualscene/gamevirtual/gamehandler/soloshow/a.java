package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow;

import com.duowan.hiyo.soloshow.base.e;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final String c;

    public a(@NotNull VirtualSceneMvpContext r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        super(r2);
        this.b = r2;
        this.c = r3;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r9, @NotNull IComGameCallAppCallBack r10) {
        Intrinsics.checkNotNullParameter(r9, "reqJson");
        Intrinsics.checkNotNullParameter(r10, "callback");
        int r2 = 0;
        m.l("EnterShowEventHandler", "reqJson:" + r9, new Object[0]);
        long r3 = new JSONObject(r9).optLong("uid", 0);     // Catch: JSONException -> L17
        String r11 = new JSONObject(r9).optString("token", "");     // Catch: JSONException -> L17
        int r5 = new JSONObject(r9).optInt("state", 0);     // Catch: JSONException -> L17
        String r12 = new JSONObject(r9).optString(RemoteMessageConst.MessageBody.MSG, "");     // Catch: JSONException -> L17
        if (g.e() == false) goto L9;
        if (r5 != 3) goto L9;
        ToastUtils.n(com.yy.base.g.b, "进场秀播放错误:" + r12);     // Catch: JSONException -> L17
    L9:
        if (r5 != 1) goto L11;
    L14:
        if (r2 == (-1)) goto L22;
        e r13 = (e) ServiceManagerProxy.getService(e.class);     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r11, "token");     // Catch: JSONException -> L17
        r13.Q1(r2, r3, r11);     // Catch: JSONException -> L17
        return;
    L22:
        return;
    L11:
        if (r5 == 4) goto L13;
        r2 = -1;
        goto L14
    L13:
        r2 = 1;
    L17:
        e = move-exception;
        e.printStackTrace();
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
    @NotNull
    public String getType() {
        return "hg.playEnterShowEvent";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
