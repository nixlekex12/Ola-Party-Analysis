package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import android.text.TextUtils;
import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    public final class a {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;
        final /* synthetic */ c c;

        public a(c r1) {
            this.c = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public c(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (this.b.isDestroy() == false) goto L6;
        m.d("DressFaceBSListOperateHandler", "isDestroy", new Object[0]);
        return;
    L6:
        m.l("DressFaceBSListOperateHandler", "callApp reqJson: " + r6, new Object[0]);
        a r0 = new a(this);
        if (TextUtils.isEmpty(r6) == false) goto L15;
        r0.a(-1);
        r0.b("paramJson is empty");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L15:
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).e1((DressCustomizationOperationInfo) com.yy.base.utils.json.a.j(r6, DressCustomizationOperationInfo.class));     // Catch: Exception -> L12
        r7.callGame(com.yy.base.utils.json.a.o(r0));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        StringBuilder r3 = new StringBuilder();
        r3.append("e: ");
        e.printStackTrace();
        r3.append(Unit.a);
        m.d("DressFaceBSListOperateHandler", r3.toString(), new Object[0]);
        r0.a(-2);
        r0.b("unknow error");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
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
        return "hg.customizationOp";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.customizationOp.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
