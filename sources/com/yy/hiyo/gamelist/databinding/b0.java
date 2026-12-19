package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.game.base.widget.GameLabelView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final GameLabelView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final CircleImageView j;

    @NonNull
    public final RoundImageView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final CustomViewFlipper m;

    @NonNull
    public final YYSvgaImageView n;

    @NonNull
    public final YYPlaceHolderView o;

    @NonNull
    public final YYPlaceHolderView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final RecycleImageView v;

    private b0(@NonNull YYConstraintLayout r3, @NonNull RoundImageView r4, @NonNull YYLinearLayout r5, @NonNull YYPlaceHolderView r6, @NonNull GameLabelView r7, @NonNull RoundImageView r8, @NonNull YYConstraintLayout r9, @NonNull CircleImageView r10, @NonNull CircleImageView r11, @NonNull RoundImageView r12, @NonNull RecycleImageView r13, @NonNull CustomViewFlipper r14, @NonNull YYSvgaImageView r15, @NonNull YYPlaceHolderView r16, @NonNull YYPlaceHolderView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull RecycleImageView r23) {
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
    }

    @NonNull
    public static b0 a(@NonNull View r25) {
        int r1 = R.id.bottom_card_bg;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r25, R.id.bottom_card_bg);
        if (r5 == null) goto L45;
        r1 = R.id.desc_container;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r25, R.id.desc_container);
        if (r6 == null) goto L45;
        r1 = R.id.game_download_view_holder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.game_download_view_holder);
        if (r7 == null) goto L45;
        r1 = R.id.game_label;
        GameLabelView r8 = (GameLabelView) androidx.viewbinding.b.a(r25, R.id.game_label);
        if (r8 == null) goto L45;
        r1 = R.id.icon_card_bg;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r25, R.id.icon_card_bg);
        if (r9 == null) goto L45;
        r1 = R.id.icon_card_fl;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r25, R.id.icon_card_fl);
        if (r10 == null) goto L45;
        r1 = R.id.icon_circle_left;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r25, R.id.icon_circle_left);
        if (r11 == null) goto L45;
        r1 = R.id.icon_circle_right;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r25, R.id.icon_circle_right);
        if (r12 == null) goto L45;
        r1 = R.id.icon_tag;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r25, R.id.icon_tag);
        if (r13 == null) goto L45;
        r1 = R.id.iv_coin_logo;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.iv_coin_logo);
        if (r14 == null) goto L45;
        r1 = R.id.play_num_flipper;
        CustomViewFlipper r15 = (CustomViewFlipper) androidx.viewbinding.b.a(r25, R.id.play_num_flipper);
        if (r15 == null) goto L45;
        r1 = R.id.svga;
        YYSvgaImageView r16 = (YYSvgaImageView) androidx.viewbinding.b.a(r25, R.id.svga);
        if (r16 == null) goto L45;
        r1 = R.id.svga_bg;
        YYPlaceHolderView r17 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.svga_bg);
        if (r17 == null) goto L45;
        r1 = R.id.tagHolder;
        YYPlaceHolderView r18 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.tagHolder);
        if (r18 == null) goto L45;
        r1 = R.id.tv_desc;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.tv_desc);
        if (r19 == null) goto L45;
        r1 = R.id.tv_key_note_desc;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.tv_key_note_desc);
        if (r20 == null) goto L45;
        r1 = R.id.tv_name;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.tv_name);
        if (r21 == null) goto L45;
        r1 = R.id.tv_play;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.tv_play);
        if (r22 == null) goto L45;
        r1 = R.id.tvTagFlagIcon;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.tvTagFlagIcon);
        if (r23 == null) goto L45;
        r1 = R.id.tvTagFlagLeftDrawable;
        RecycleImageView r24 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.tvTagFlagLeftDrawable);
        if (r24 == null) goto L45;
        return new b0((YYConstraintLayout) r25, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    L45:
        throw new NullPointerException("Missing required view with ID: ".concat(r25.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_home_top_chart_latesd_normal_tiem, r3, false);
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
