package com.yy.hiyo.channel.cbase.widget.seat.speakwave;

import android.content.Context;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class SvgaSpeakWaveView extends YYSvgaImageView implements a, com.opensource.svgaplayer.e {

    @NotNull
    private final b H;

    @NotNull
    private final j I;

    public SvgaSpeakWaveView(@NotNull Context r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "waveCallback");
        super(r2);
        this.H = r3;
        this.I = k.b(new SvgaSpeakWaveView$kvoBinder$2(this));
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-1, -1);
        setScaleX(1.5f);
        setScaleY(1.5f);
        setLoops(1);
        setCallback(this);
        setLayoutParams(r4);
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.I.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void B8() {
        if (m() == false) goto L5;
        return;
    L5:
        A();
        setVisibility(0);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void Y() {
        I();
    }

    @Override // com.opensource.svgaplayer.e
    public void b(int r1, double r2) {
    }

    @Override // com.opensource.svgaplayer.e
    public void d() {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void destroy() {
        I();
    }

    @NotNull
    public final b getWaveCallback() {
        return this.H;
    }

    @Override // com.opensource.svgaplayer.e
    public void onFinished() {
        setVisibility(4);
    }

    @Override // com.opensource.svgaplayer.e
    public void onPause() {
    }

    @KvoMethodAnnotation(name = "key_speak_svga_url", sourceClass = SeatSpeakWaveBean.class, thread = 1)
    public final void onSvgaChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        String r3 = (String) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (CommonExtensionsKt.k(r3) == false) goto L7;
        i.k(this, r3);
    L7:
        setVisibility(4);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void p9(boolean r1) {
        if (r1 == true) goto L5;
        I();
        setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.widget.seat.speakwave.a
    public void setData(@NotNull SeatSpeakWaveBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        getKvoBinder().a();
        getKvoBinder().d(r2);
    }
}
