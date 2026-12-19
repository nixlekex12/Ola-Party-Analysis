package com.yy.hiyo.channel.cbase.widget.seat.speakwave;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.weight.WaveView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class SeatSpeakWaveContainer extends YYFrameLayout implements b {

    @NotNull
    public static final a i = null;

    @NotNull
    private final j a;

    @Nullable
    private com.yy.hiyo.channel.cbase.widget.seat.speakwave.a b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @Nullable
    private SeatSpeakWaveBean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public SeatSpeakWaveContainer(@NotNull final Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.a = k.b(new SeatSpeakWaveContainer$kvoBinder$2(this));
        this.c = k.b(new SeatSpeakWaveContainer$normalWaveView$2(r2, this));
        this.d = k.b(new SeatSpeakWaveContainer$themeWaveView$2(r2, this));
        this.f = k.b(new SeatSpeakWaveContainer$svgaWaveView$2(r2, this));
        this.g = k.b(new SeatSpeakWaveContainer$pickMeWaveView$2(r2, this));
        setClipChildren(false);
        setClipToPadding(false);
    }

    private final com.yy.hiyo.channel.cbase.widget.seat.speakwave.a gc(int r2) {
        if (r2 == 0) goto L14;
        if (r2 == 1) goto L17;
        if (r2 == 2) goto L16;
        if (r2 != 3) goto L14;
        return getPickMeWaveView();
    L16:
        return getSvgaWaveView();
    L17:
        return getThemeWaveView();
    L14:
        return getNormalWaveView();
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.a.getValue();
    }

    private final ChannelWaveView getNormalWaveView() {
        return (ChannelWaveView) this.c.getValue();
    }

    private final PickMeWaveView getPickMeWaveView() {
        return (PickMeWaveView) this.g.getValue();
    }

    private final SvgaSpeakWaveView getSvgaWaveView() {
        return (SvgaSpeakWaveView) this.f.getValue();
    }

    private final e getThemeWaveView() {
        return (e) this.d.getValue();
    }

    public final void B8() {
        com.yy.hiyo.channel.cbase.widget.seat.speakwave.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.B8();
        return;
    }

    public final void Y() {
        com.yy.hiyo.channel.cbase.widget.seat.speakwave.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.Y();
        return;
    }

    public final void destroy() {
        getKvoBinder().a();
        com.yy.hiyo.channel.cbase.widget.seat.speakwave.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Nullable
    public final SeatSpeakWaveBean getData() {
        return this.h;
    }

    @NotNull
    public final WaveView getWaveView() {
        return getNormalWaveView();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_speak_wave_style", sourceClass = SeatSpeakWaveBean.class, thread = 1)
    public final void onWaveStyleChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        Integer r0 = (Integer) r5.o();
        if (r0 == null) goto L9;
        m.l("SeatSpeakWaveContainer", "onWaveStyleChange " + r0.intValue(), new Object[0]);
        this.b = gc(r0.intValue());
        removeAllViews();
        com.yy.hiyo.channel.cbase.widget.seat.speakwave.a r1 = this.b;
        if (r1 == null) goto L7;
        com.yy.base.event.kvo.e r6 = r5.t();
        Intrinsics.checkNotNullExpressionValue(r6, "event.source()");
        r1.setData((SeatSpeakWaveBean) r6);
    L7:
        Object r7 = this.b;
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.View");
        addView((View) r7);
        return;
    }

    public final void p9(boolean r2) {
        com.yy.hiyo.channel.cbase.widget.seat.speakwave.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.p9(r2);
        return;
    }

    public final void setData(@Nullable SeatSpeakWaveBean r2) {
        getKvoBinder().a();
        if (r2 != null) goto L9;
        com.yy.hiyo.channel.cbase.widget.seat.speakwave.a r3 = this.b;
        if (r3 == null) goto L7;
        r3.destroy();
    L7:
        removeAllViews();
        return;
    L9:
        getKvoBinder().d(r2);
    }
}
