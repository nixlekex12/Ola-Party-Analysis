package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import androidx.annotation.Keep;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressGetUserDressingHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final String c;

    @Keep
    public static final class Param {
        private final boolean forceReq;

        @NotNull
        private final List<Long> uids;

        public Param() {
            this.uids = r.m();
        }

        public final boolean getForceReq() {
            return this.forceReq;
        }

        @NotNull
        public final List<Long> getUids() {
            return this.uids;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ DressGetUserDressingHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;

        public a(DressGetUserDressingHandler r1, String r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DressGetUserDressingHandler.b(this.a, this.b, this.c);
        }
    }

    public DressGetUserDressingHandler(@NotNull VirtualSceneMvpContext r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r2);
        this.b = r2;
        this.c = r3;
    }

    public static final /* synthetic */ void b(DressGetUserDressingHandler r0, String r1, IComGameCallAppCallBack r2) {
        r0.c(r1, r2);
    }

    private final void c(String r5, final IComGameCallAppCallBack r6) {
        Param r0 = (Param) com.yy.base.utils.json.a.j(r5, Param.class);
        if (r0 == null) goto L15;
        List<Long> r3 = r0.getUids();
        if (r3 != null) goto L7;
    L10:
        boolean r4 = true;
    L11:
        if (r4 == true) goto L15;
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Xz(this.c, r0.getUids(), r0.getForceReq(), new DressGetUserDressingHandler$getUserDress$1(r6));
        return;
    L7:
        if (r3.isEmpty() == true) goto L10;
        r4 = false;
    L15:
        m.d("DressGetUserDressingHandler", "getUserDress illegal reqJson: %s", new Object[]{r5});
        r6.callGame(JsonParam.Companion.b(-1, "illegal req param"));
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (u.O() == false) goto L5;
        u.S(new a(this, r2, r3));
        return;
    L5:
        b(this, r2, r3);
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
        return "hg.dressGetUserDressing";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressGetUserDressing.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
