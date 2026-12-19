package com.yy.hiyo.channel.plugins.micup.seat;

import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.e1;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.impl.MicUpPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class MicupFollowBubblePresenter extends SeatFollowPresenter {

    @NotNull
    private final String u;

    public MicupFollowBubblePresenter() {
        String r0 = x0.k(R.string.short_tips_game_seat_follow);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short_tips_game_seat_follow)");
        this.u = r0;
    }

    public static final /* synthetic */ void Gf(MicupFollowBubblePresenter r0, Function2 r1) {
        r0.pf(r1);
    }

    public static final /* synthetic */ void Hf(MicupFollowBubblePresenter r0, List r1, List r2) {
        r0.If(r1, r2);
    }

    private final void If(List<Long> r7, List<Long> r8) {
        m.l("MicupFollowBubble", "selectBubbleUid " + r7 + ", seat " + r8, new Object[0]);
        List r9 = r.X0(r8);
        r9.removeAll(r7);
        r9.remove(Long.valueOf(b.n()));
        m.l("MicupFollowBubble", "selectBubbleUid not followed: " + r9, new Object[0]);
        if ((!r9.isEmpty()) == false) goto L6;
        Ff(((Number) r9.get(CommonExtensionsKt.r(l.o(0, r9.size())))).longValue());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    @NotNull
    public String getFollowText() {
        return this.u;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    protected boolean nf(@NotNull e1.b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        e1.e r4 = r2.c();
        if (r4.c() == true) goto L5;
    L9:
        return false;
    L5:
        if (r3 >= r4.b()) goto L9;
        if (rf() >= r4.a()) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    @NotNull
    public String sf() {
        return "micup";
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    public void zf(@NotNull e1.b r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "config");
        ((MicUpPresenter) getPresenter(MicUpPresenter.class)).Hf(new MicupFollowBubblePresenter$onInitFollowGuide$1(this));
    }
}
