package com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game;

import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGameContainer;
import com.yy.hiyo.channel.service.bocaigame.b;
import com.yy.hiyo.mvp.base.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class BocaiGameRoomPresenter extends AssistGameRoomPresenter {

    @NotNull
    private final j H;

    public BocaiGameRoomPresenter() {
        this.H = k.b(new BocaiGameRoomPresenter$mPropBroadcast$2(this));
    }

    private final BocaiGameRoomPresenter$mPropBroadcast$2.a zg() {
        return (BocaiGameRoomPresenter$mPropBroadcast$2.a) this.H.getValue();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter
    @NotNull
    public RoomGameContainer ag() {
        if (this.u != null) goto L5;
        FragmentActivity r2 = ((c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        this.u = new RoomGameContainer(r2, new a(), null, 4, null);
    L5:
        RoomGameContainer r0 = this.u;
        Intrinsics.checkNotNullExpressionValue(r0, "roomGameContainer");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).Ug(zg());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).cA(zg());
        b r0 = (b) getChannel().c3(b.class);
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((c) r1);
    }
}
