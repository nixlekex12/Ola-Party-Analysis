package com.yy.hiyo.channel.plugins.ktv.seat;

import com.live.party.R;
import com.yy.appbase.unifyconfig.config.e1;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.plugins.ktv.KTVPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class KtvFollowBubblePresenter extends SeatFollowPresenter {

    @NotNull
    private final String u;

    public KtvFollowBubblePresenter() {
        String r0 = x0.k(R.string.short_tips_ktv_seat_follow);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short_tips_ktv_seat_follow)");
        this.u = r0;
    }

    public static /* synthetic */ void Gf(KtvFollowBubblePresenter r0) {
        If(r0);
    }

    public static final /* synthetic */ void Hf(KtvFollowBubblePresenter r0, long r1) {
        r0.Jf(r1);
    }

    private static final void If(final KtvFollowBubblePresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        KTVPresenter r0 = (KTVPresenter) r3.getPresenter(KTVPresenter.class);
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.cbase.module.ktv.room.b r1 = r0.Ff();
        if (r1 == null) goto L7;
        KTVRoomData r2 = r1.getCurrentKTVRoomData();
    L8:
        if (r2 == null) goto L13;
        KTVRoomSongInfo r4 = r2.getCurrentSongInfo();
        if (r4 == null) goto L14;
        final long r5 = r4.getUid();
        r3.pf(new KtvFollowBubblePresenter$onInitFollowGuide$1$1$1(r5, r3));
        return;
    L14:
        return;
    L13:
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void Jf(long r1) {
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
        if (r3.b().c() == true) goto L5;
    L9:
        return false;
    L5:
        if (r3.b().a() <= rf()) goto L9;
        if (r3.b().b() <= r4) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    @NotNull
    public String sf() {
        return "ktv";
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    public void zf(@NotNull e1.b r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "config");
        u.X(n.f(this, new d(this)), ((long) r5.b().d()) * 1000);
    }
}
