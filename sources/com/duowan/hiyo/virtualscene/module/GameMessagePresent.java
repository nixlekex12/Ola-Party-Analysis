package com.duowan.hiyo.virtualscene.module;

import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.duowan.hiyo.virtualscene.gamevirtual.ad.e;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.commodity.GetCommoditiesHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.commodity.GetCommodityPathHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.diy.GetUserDiyResourceHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressCheckGenderHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressCheckUserHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressGetDressInfoByIdHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressGetResourceHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressGetUserDressingHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressResourceFail;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.f;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture.GetFurnitureInfoHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture.GetFurnitureResourceHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.FetchPropInfoHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.PropResourceHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.SendPropHandler;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.b;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.c;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.d;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class GameMessagePresent extends BaseVirtualScenePresent implements ISupportHandler {

    @Nullable
    private a c;

    public interface a {
        void d(@NotNull String r1, @NotNull AppNotifyGameDefine r2, @NotNull IAppCallGameCallback r3);

        void g(@NotNull String r1, @NotNull AppNotifyGameDefine r2);
    }

    public GameMessagePresent() {
    }

    public final void af(@NotNull String r2, @NotNull AppNotifyGameDefine r3, @NotNull IAppCallGameCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "params");
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        Intrinsics.checkNotNullParameter(r4, "callback");
        a r0 = this.c;
        if (r0 == null) goto L6;
        r0.d(r2, r3, r4);
        return;
    }

    public final void bf(@NotNull String r2, @NotNull AppNotifyGameDefine r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        a r0 = this.c;
        if (r0 == null) goto L6;
        r0.g(r2, r3);
        return;
    }

    public final void cf(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c = r2;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new FetchPropInfoHandler(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.a(getMvpContext()), new PropResourceHandler(getMvpContext()), new SendPropHandler(getMvpContext(), Xe().a()), new c(getMvpContext()), new b(getMvpContext()), new d(getMvpContext()), new f(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.b(getMvpContext()), new GetCommoditiesHandler(getMvpContext()), new DressGetUserDressingHandler(getMvpContext(), Xe().a()), new DressGetDressInfoByIdHandler(getMvpContext()), new DressGetResourceHandler(getMvpContext()), new DressCheckGenderHandler(getMvpContext(), Xe().a()), new DressResourceFail(getMvpContext()), new GetFurnitureInfoHandler(getMvpContext()), new GetFurnitureResourceHandler(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common.b(Xe()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture.b(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture.a(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.reward.a(getMvpContext(), Xe().d()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow.d(getMvpContext(), Xe().d()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow.a(getMvpContext(), Xe().d()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow.c(getMvpContext(), Xe().d()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.diy.a(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.diy.b(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.gamebubble.a(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.gamebubble.b(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.diy.c(getMvpContext()), new GetUserDiyResourceHandler(getMvpContext()), new DressCheckUserHandler(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.a(getMvpContext()), new GetCommodityPathHandler(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common.a(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common.d(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common.c(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow.b(getMvpContext()), new e(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.ad.f(getMvpContext()), new com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.c(getMvpContext())};
    }
}
