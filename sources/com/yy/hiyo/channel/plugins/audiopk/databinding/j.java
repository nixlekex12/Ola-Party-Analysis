package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.widget.seat.speakwave.SeatSpeakWaveContainer;
import com.yy.hiyo.channel.component.hat.HatView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final HeadFrameImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final HatView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final YYPlaceHolderView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYSvgaImageView m;

    @NonNull
    public final SeatSpeakWaveContainer n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYSvgaImageView p;

    @NonNull
    public final YYSvgaImageView q;

    @NonNull
    public final YYSvgaImageView r;

    @NonNull
    public final YYLinearLayout s;

    @NonNull
    public final YYView t;

    @NonNull
    public final YYSvgaImageView u;

    @NonNull
    public final Guideline v;

    @NonNull
    public final YYSvgaImageView w;

    private j(@NonNull View r3, @NonNull HeadFrameImageView r4, @NonNull YYSvgaImageView r5, @NonNull HatView r6, @NonNull YYSvgaImageView r7, @NonNull YYPlaceHolderView r8, @NonNull RecycleImageView r9, @NonNull YYTextView r10, @NonNull RecycleImageView r11, @NonNull RecycleImageView r12, @NonNull YYTextView r13, @NonNull YYSvgaImageView r14, @NonNull SeatSpeakWaveContainer r15, @NonNull YYTextView r16, @NonNull YYSvgaImageView r17, @NonNull YYSvgaImageView r18, @NonNull YYSvgaImageView r19, @NonNull YYLinearLayout r20, @NonNull YYView r21, @NonNull YYSvgaImageView r22, @NonNull Guideline r23, @NonNull YYSvgaImageView r24) {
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
        this.u = r22;
        this.v = r23;
        this.w = r24;
    }

    @NonNull
    public static j a(@NonNull View r24) {
        int r0 = R.id.avatar;
        HeadFrameImageView r2 = (HeadFrameImageView) androidx.viewbinding.b.a(r24, R.id.avatar);
        if (r2 == null) goto L47;
        r0 = R.id.golden_bean_svga;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.golden_bean_svga);
        if (r3 == null) goto L47;
        r0 = R.id.hatCap;
        HatView r4 = (HatView) androidx.viewbinding.b.a(r24, R.id.hatCap);
        if (r4 == null) goto L47;
        r0 = R.id.level_up_svga;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.level_up_svga);
        if (r5 == null) goto L47;
        r0 = R.id.ll_calculator;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r24, R.id.ll_calculator);
        if (r6 == null) goto L47;
        r0 = R.id.micIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.micIcon);
        if (r7 == null) goto L47;
        r0 = R.id.nick_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.nick_name);
        if (r8 == null) goto L47;
        r0 = R.id.pick_hat;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.pick_hat);
        if (r9 == null) goto L47;
        r0 = R.id.ready_icon;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.ready_icon);
        if (r10 == null) goto L47;
        r0 = R.id.seat_index;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.seat_index);
        if (r11 == null) goto L47;
        r0 = R.id.seat_lose_anim;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.seat_lose_anim);
        if (r12 == null) goto L47;
        r0 = R.id.speak_anim;
        SeatSpeakWaveContainer r13 = (SeatSpeakWaveContainer) androidx.viewbinding.b.a(r24, R.id.speak_anim);
        if (r13 == null) goto L47;
        r0 = R.id.surrender_state;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.surrender_state);
        if (r14 == null) goto L47;
        r0 = R.id.svga_change_face;
        YYSvgaImageView r15 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.svga_change_face);
        if (r15 == null) goto L47;
        r0 = R.id.svga_header;
        YYSvgaImageView r16 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.svga_header);
        if (r16 == null) goto L47;
        r0 = R.id.svga_seat;
        YYSvgaImageView r17 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.svga_seat);
        if (r17 == null) goto L47;
        r0 = R.id.warning_top_view;
        YYLinearLayout r18 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.warning_top_view);
        if (r18 == null) goto L47;
        r0 = R.id.warning_view;
        YYView r19 = (YYView) androidx.viewbinding.b.a(r24, R.id.warning_view);
        if (r19 == null) goto L47;
        r0 = R.id.weapon_anim;
        YYSvgaImageView r20 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.weapon_anim);
        if (r20 == null) goto L47;
        r0 = R.id.weapon_refer_line;
        Guideline r21 = (Guideline) androidx.viewbinding.b.a(r24, R.id.weapon_refer_line);
        if (r21 == null) goto L47;
        r0 = R.id.weapon_upgrade_anim;
        YYSvgaImageView r22 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.weapon_upgrade_anim);
        if (r22 == null) goto L47;
        return new j(r24, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_audio_pk_seat_item, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
