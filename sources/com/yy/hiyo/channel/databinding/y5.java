package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.widget.seat.speakwave.SeatSpeakWaveContainer;
import com.yy.hiyo.channel.component.hat.HatView;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class y5 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final HeadFrameImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final HagoOfficialLabel f;

    @NonNull
    public final HatView g;

    @NonNull
    public final YYPlaceHolderView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYPlaceHolderView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final StrokeTextView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final SeatSpeakWaveContainer p;

    @NonNull
    public final YYSvgaImageView q;

    @NonNull
    public final YYSvgaImageView r;

    @NonNull
    public final YYSvgaImageView s;

    @NonNull
    public final YYSvgaImageView t;

    private y5(@NonNull YYConstraintLayout r3, @NonNull HeadFrameImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYSvgaImageView r6, @NonNull HagoOfficialLabel r7, @NonNull HatView r8, @NonNull YYPlaceHolderView r9, @NonNull YYSvgaImageView r10, @NonNull YYPlaceHolderView r11, @NonNull RecycleImageView r12, @NonNull StrokeTextView r13, @NonNull RecycleImageView r14, @NonNull RecycleImageView r15, @NonNull YYTextView r16, @NonNull SeatSpeakWaveContainer r17, @NonNull YYSvgaImageView r18, @NonNull YYSvgaImageView r19, @NonNull YYSvgaImageView r20, @NonNull YYSvgaImageView r21) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
    }

    @NonNull
    public static y5 a(@NonNull View r23) {
        int r1 = R.id.avatar;
        HeadFrameImageView r5 = (HeadFrameImageView) androidx.viewbinding.b.a(r23, R.id.avatar);
        if (r5 == null) goto L39;
        YYConstraintLayout r6 = (YYConstraintLayout) r23;
        r1 = R.id.golden_bean_svga;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.golden_bean_svga);
        if (r7 == null) goto L39;
        r1 = R.id.hagoOfficialIv;
        HagoOfficialLabel r8 = (HagoOfficialLabel) androidx.viewbinding.b.a(r23, R.id.hagoOfficialIv);
        if (r8 == null) goto L39;
        r1 = R.id.hat;
        HatView r9 = (HatView) androidx.viewbinding.b.a(r23, R.id.hat);
        if (r9 == null) goto L39;
        r1 = R.id.header_place;
        YYPlaceHolderView r10 = (YYPlaceHolderView) androidx.viewbinding.b.a(r23, R.id.header_place);
        if (r10 == null) goto L39;
        r1 = R.id.level_up_svga;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.level_up_svga);
        if (r11 == null) goto L39;
        r1 = R.id.ll_calculator;
        YYPlaceHolderView r12 = (YYPlaceHolderView) androidx.viewbinding.b.a(r23, R.id.ll_calculator);
        if (r12 == null) goto L39;
        r1 = R.id.micIcon;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.micIcon);
        if (r13 == null) goto L39;
        r1 = R.id.nick_name;
        StrokeTextView r14 = (StrokeTextView) androidx.viewbinding.b.a(r23, R.id.nick_name);
        if (r14 == null) goto L39;
        r1 = R.id.pick_hat;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.pick_hat);
        if (r15 == null) goto L39;
        r1 = R.id.ready_icon;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.ready_icon);
        if (r16 == null) goto L39;
        r1 = R.id.seat_index;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.seat_index);
        if (r17 == null) goto L39;
        r1 = R.id.speak_anim;
        SeatSpeakWaveContainer r18 = (SeatSpeakWaveContainer) androidx.viewbinding.b.a(r23, R.id.speak_anim);
        if (r18 == null) goto L39;
        r1 = R.id.svga_change_face;
        YYSvgaImageView r19 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.svga_change_face);
        if (r19 == null) goto L39;
        r1 = R.id.svga_cp_effect;
        YYSvgaImageView r20 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.svga_cp_effect);
        if (r20 == null) goto L39;
        r1 = R.id.svga_header;
        YYSvgaImageView r21 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.svga_header);
        if (r21 == null) goto L39;
        r1 = R.id.svga_seat;
        YYSvgaImageView r22 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.svga_seat);
        if (r22 == null) goto L39;
        return new y5(r6, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static y5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.voice_room_stage_item_channel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
