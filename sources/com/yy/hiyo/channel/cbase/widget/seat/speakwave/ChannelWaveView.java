package com.yy.hiyo.channel.cbase.widget.seat.speakwave;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.weight.WaveView;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelWaveView extends WaveView implements a {

    @NotNull
    private final b t;

    @NotNull
    private final j u;

    public ChannelWaveView(@NotNull Context r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.t = r3;
        this.u = k.b(new ChannelWaveView$kvoBinder$2(this));
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.u.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void B8() {
        o();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void Y() {
        q();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void destroy() {
        q();
    }

    @NotNull
    public final b getCallback() {
        return this.t;
    }

    @Override // com.yy.weight.WaveView, com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void p9(boolean r1) {
        p();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void setData(@NotNull SeatSpeakWaveBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }
}
