package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import androidx.annotation.Keep;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
@SourceDebugExtension
public final class DressGetDressInfoByIdHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @Keep
    public static final class Param {

        @NotNull
        private final List<com.duowan.hiyo.virtualmall.resource.a> ids;

        public Param() {
            this.ids = r.m();
        }

        @NotNull
        public final List<com.duowan.hiyo.virtualmall.resource.a> getIds() {
            return this.ids;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ DressGetDressInfoByIdHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;

        public a(DressGetDressInfoByIdHandler r1, String r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DressGetDressInfoByIdHandler.b(this.a, this.b, this.c);
        }
    }

    public DressGetDressInfoByIdHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    public static final /* synthetic */ void b(DressGetDressInfoByIdHandler r0, String r1, IComGameCallAppCallBack r2) {
        r0.c(r1, r2);
    }

    private final void c(String r5, final IComGameCallAppCallBack r6) {
        Param r0 = (Param) com.yy.base.utils.json.a.j(r5, Param.class);
        if (r0 == null) goto L15;
        List<com.duowan.hiyo.virtualmall.resource.a> r3 = r0.getIds();
        if (r3 != null) goto L7;
    L10:
        boolean r4 = true;
    L11:
        if (r4 == true) goto L15;
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).rr(r0.getIds(), new DressGetDressInfoByIdHandler$getDressById$1(r6));
        return;
    L7:
        if (r3.isEmpty() == true) goto L10;
        r4 = false;
    L15:
        m.d("DressGetDressInfoByIdHandler", "getDressById illegal reqJson: %s", new Object[]{r5});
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
        return "hg.dressGetById";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressGetById.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
