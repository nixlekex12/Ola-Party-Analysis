package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.module.dressup.DressPresent;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public b(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        m.l("DressClosePageHandler", "callApp close dress page", new Object[0]);
        ((DressPresent) this.b.getPresenter(DressPresent.class)).Af();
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
        return "hg.dressOnPageClose";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressOnPageClose.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
