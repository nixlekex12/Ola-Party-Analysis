package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.seat.followbubble;

import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.e1;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GameFollowBubblePresenter extends SeatFollowPresenter {

    @NotNull
    private final String u;

    @Nullable
    private com.yy.hiyo.game.service.protocol.a v;

    public GameFollowBubblePresenter() {
        String r0 = x0.k(R.string.short_tips_game_seat_follow);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short_tips_game_seat_follow)");
        this.u = r0;
    }

    public static final /* synthetic */ void Gf(GameFollowBubblePresenter r0, Function2 r1) {
        r0.pf(r1);
    }

    public static final /* synthetic */ void Hf(GameFollowBubblePresenter r0, List r1, List r2) {
        r0.Jf(r1, r2);
    }

    private final void If() {
        com.yy.hiyo.game.service.protocol.a r0 = this.v;
        if (r0 == null) goto L6;
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).unRegisterGameLifecycle(r0);
        this.v = null;
        return;
    }

    private final void Jf(List<Long> r7, List<Long> r8) {
        m.l(" GameFollowBubble", "selectBubbleUid " + r7 + ", seat " + r8, new Object[0]);
        List r9 = r.X0(r8);
        r9.removeAll(r7);
        r9.remove(Long.valueOf(b.n()));
        m.l(" GameFollowBubble", "selectBubbleUid not followed: " + r9, new Object[0]);
        if ((!r9.isEmpty()) == false) goto L5;
        Kf(((Number) r9.get(CommonExtensionsKt.r(l.o(0, r9.size())))).longValue());
    L5:
        If();
    }

    private final void Kf(long r1) {
        Ff(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    @NotNull
    public String getFollowText() {
        return this.u;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    protected boolean nf(@NotNull e1.b r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        e1.c r5 = r3.a();
        if (r5.c().contains(cf()) == true) goto L5;
    L9:
        return false;
    L5:
        if (r5.b() <= r4) goto L9;
        if (r5.a() <= rf()) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    @NotNull
    public String sf() {
        return "game_" + cf();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    protected void xf() {
        super.xf();
        If();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    public void zf(@NotNull e1.b r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "config");
        this.v = new GameFollowBubblePresenter$onInitFollowGuide$1(this);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).registerGameLifecycle(this.v);
    }
}
