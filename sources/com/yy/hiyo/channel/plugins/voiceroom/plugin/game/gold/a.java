package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameGoldChangeBean;
import com.yy.hiyo.wallet.base.gold.GameGoldBusiness;
import com.yy.hiyo.wallet.base.gold.b;
import com.yy.hiyo.wallet.base.gold.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.yy.hiyo.wallet.base.gold.a {

    @NotNull
    private final RoomGamePresenter a;

    @NotNull
    private final b b;

    public a(@NotNull RoomGamePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "gamePresenter");
        this.a = r2;
        this.b = ((c) ServiceManagerProxy.getService(c.class)).A7(GameGoldBusiness.ROOM_GAME, this);
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public ViewGroup a() {
        RelativeLayout r0 = this.a.ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "gamePresenter.window.extLayer");
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @Nullable
    public CocoViewBean b() {
        return ((GamePlayPresenter) this.a.getPresenter(GamePlayPresenter.class)).Wf("chess_gold");
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    public void c(@NotNull GameGoldChangeBean r3) {
        Intrinsics.checkNotNullParameter(r3, "bean");
        ((GamePlayPresenter) this.a.getPresenter(GamePlayPresenter.class)).bg(r3);
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    public boolean d() {
        if ((((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getEnv().k2().f() instanceof ChannelWindow) == true) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.hiyo.channel.plugins.voiceroom.plugin.a.a.a(this.a.getChannel()) == false) goto L7;
        return true;
    }

    public final void e() {
        ((c) ServiceManagerProxy.getService(c.class)).Jo(GameGoldBusiness.ROOM_GAME);
    }

    public final void f() {
        this.b.c();
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public Context getContext() {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "gamePresenter.mvpContext.context");
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public String getGameId() {
        return this.a.cf();
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public String getRoomId() {
        return this.a.e();
    }
}
