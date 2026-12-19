package com.yy.game.module.jscallappmodule.handlers.pkhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements IGameCallAppHandler {

    @NotNull
    private final com.yy.game.gamemodule.pkgame.b.a a;

    public static final class a extends u.i {
        final /* synthetic */ c a;
        final /* synthetic */ IComGameCallAppCallBack b;

        a(c r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();     // Catch: Exception -> L12
            Iterator<RoomUserMicStatus> r1 = this.a.a().g8().a.getRoomUserMicStatusList().iterator();     // Catch: Exception -> L12
        L4:
            if (r1.hasNext() == false) goto L10;
            RoomUserMicStatus r2 = r1.next();     // Catch: Exception -> L12
            Long r4 = Long.valueOf(r2.getUid());     // Catch: Exception -> L12
            if (r2.isMicOpen() == false) goto L8;
            int r3 = 1;
        L9:
            r0.add(new MicStatusBean(r4, r3));     // Catch: Exception -> L12
            goto L4
        L8:
            r3 = 0;
            goto L9
        L10:
            this.b.callGame(r0);     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            m.e("MicStatusQueryWebHandler", e);
        }
    }

    public c(@NotNull com.yy.game.gamemodule.pkgame.b.a r2) {
        Intrinsics.checkNotNullParameter(r2, "iPkGameCallAppCallback");
        this.a = r2;
    }

    @NotNull
    public final com.yy.game.gamemodule.pkgame.b.a a() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r1, @NotNull IComGameCallAppCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        u.q(new a(this, r2));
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
        return "hg.queryMicState";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.channel.micState.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
