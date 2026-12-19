package com.yy.hiyo.channel.plugins.audiopk.room.bottombar;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkBottomPresenter extends VoiceRoomBottomPresenterV2 {

    @Nullable
    private Runnable O;
    private int P;

    public AudioPkBottomPresenter() {
    }

    public static /* synthetic */ void uj(AudioPkBottomPresenter r0) {
        wj(r0);
    }

    private static final void wj(AudioPkBottomPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.ej() != r3.P) goto L5;
        r3.kj(0);
    L5:
        r3.P = 0;
        r3.nj(false);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    @NotNull
    protected h1 Bg() {
        h1 r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Qf();
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(SeatPresent…::class.java).seatService");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        Runnable r0 = this.O;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        super.onDestroy();
    }

    public final void vj(@Nullable String r7, int r8) {
        this.P = r8;
        kj(r8);
        nj(true);
        oi(r7, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, 1500);
        Runnable r9 = this.O;
        if (r9 == null) goto L5;
        u.Y(r9);
    L5:
        Runnable r10 = new a(this);
        this.O = r10;
        u.X(r10, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }
}
