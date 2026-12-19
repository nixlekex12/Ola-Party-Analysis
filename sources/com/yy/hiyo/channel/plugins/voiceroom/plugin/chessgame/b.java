package com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.r;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.ChessBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.seat.ChessSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends e0 {

    public static final class a implements r {
        a() {
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean Tc() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean k9() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean r9() {
            return false;
        }
    }

    public b(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.b U0(AbsChannelWindow r1) {
        return e1(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0
    protected void b1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r5, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        super.b1(r5, r6);
        ((ProfileCardPresenter) r6.getPresenter(ProfileCardPresenter.class)).yf(new a());
        if (w0.g(r6.getContext()) > 1920) goto L8;
        PublicScreenDragBarPresenter r1 = (PublicScreenDragBarPresenter) r6.getPresenter(PublicScreenDragBarPresenter.class);
        View r2 = r5.o().findViewById(R.id.chessGameCollapsedLayout);
        Intrinsics.checkNotNullExpressionValue(r2, "page.pageView.findViewBy…chessGameCollapsedLayout)");
        r1.Of((ConstraintLayout) r2);
        ((PublicScreenDragBarPresenter) r6.getPresenter(PublicScreenDragBarPresenter.class)).Lf(R.id.publicScreenExpandedTop);
        ((PublicScreenDragBarPresenter) r6.getPresenter(PublicScreenDragBarPresenter.class)).Hf(R.id.seat_bottom_line);
        YYPlaceHolderView r7 = r5.l(R.id.dragBarHolder);
        if (r7 == null) goto L9;
        ((PublicScreenDragBarPresenter) r6.getPresenter(PublicScreenDragBarPresenter.class)).ta(r7);
        return;
    L9:
        return;
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.a e1(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.a(r2, this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return e1(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, ChessSeatPresenter.class), o.a(BottomPresenter.class, ChessBottomPresenterV2.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }
}
