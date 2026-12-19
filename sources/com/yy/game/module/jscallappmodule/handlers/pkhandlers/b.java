package com.yy.game.module.jscallappmodule.handlers.pkhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements IGameCallAppHandler {

    @NotNull
    private final com.yy.game.gamemodule.pkgame.b.a a;

    public static final class a extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ b b;
        final /* synthetic */ IComGameCallAppCallBack c;

        a(String r1, b r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = ((GetRelationBean) com.yy.base.utils.json.a.j(this.a, GetRelationBean.class)).getUid();     // Catch: Exception -> L15
            Iterator<RoomUserMicStatus> r2 = this.b.a().g8().a.getRoomUserMicStatusList().iterator();     // Catch: Exception -> L15
            boolean r5 = false;
        L4:
            if (r2.hasNext() == false) goto L12;
            RoomUserMicStatus r6 = r2.next();     // Catch: Exception -> L15
            if (r6.getUid() != r0) goto L4;
            Long r7 = Long.valueOf(r6.getUid());     // Catch: Exception -> L15
            if (r6.isMicOpen() == false) goto L10;
            int r8 = 1;
        L11:
            MicStatusBean r9 = new MicStatusBean(r7, r8);     // Catch: Exception -> L15
            this.c.callGame(r9);     // Catch: Exception -> L15
            r5 = true;
            goto L4
        L10:
            r8 = 0;
            goto L11
        L12:
            if (r5 == true) goto L25;
            MicStatusBean r3 = new MicStatusBean(Long.valueOf(r0), 0);     // Catch: Exception -> L15
            this.c.callGame(r3);     // Catch: Exception -> L15
            return;
        L25:
            return;
        L15:
            e = move-exception;
            m.e("MicStatusQueryHandler", e);
        }
    }

    public b(@NotNull com.yy.game.gamemodule.pkgame.b.a r2) {
        Intrinsics.checkNotNullParameter(r2, "iPkGameCallAppCallback");
        this.a = r2;
    }

    @NotNull
    public final com.yy.game.gamemodule.pkgame.b.a a() {
        return this.a;
    }

    public final void b(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        u.q(new a(r2, this, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        b((String) r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.micStatusQuery;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.micStatusQueryCallBack;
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
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
