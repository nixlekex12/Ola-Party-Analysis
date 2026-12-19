package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import androidx.annotation.Keep;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressResourceFail extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @Keep
    private static final class Param {
        private final int code;

        @NotNull
        private final String msg;

        @NotNull
        private final String resourceUrl;

        public Param() {
            this.resourceUrl = "";
            this.msg = "";
        }

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final String getResourceUrl() {
            return this.resourceUrl;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ DressResourceFail a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;

        public a(DressResourceFail r1, String r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DressResourceFail.b(this.a, this.b, this.c);
        }
    }

    public DressResourceFail(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    public static final /* synthetic */ void b(DressResourceFail r0, String r1, IComGameCallAppCallBack r2) {
        r0.c(r1, r2);
    }

    private final void c(String r4, IComGameCallAppCallBack r5) {
        Param r6 = (Param) com.yy.base.utils.json.a.j(r4, Param.class);
        if (r6 != null) goto L7;
        JsonParam<?> r7 = JsonParam.Companion.b(1, "illegal param");
    L5:
        r5.callGame(r7);
        return;
    L7:
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).FF(r6.getCode(), r6.getMsg(), r6.getResourceUrl());
        r7 = JsonParam.Companion.c("");
        goto L5
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r4, "reqJson");
        Intrinsics.checkNotNullParameter(r5, "callback");
        m.d("DressResourceFail", "reqJson: " + r4, new Object[0]);
        if (u.O() == false) goto L5;
        u.S(new a(this, r4, r5));
        return;
    L5:
        b(this, r4, r5);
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
        return "hg.dressResourceFail";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
