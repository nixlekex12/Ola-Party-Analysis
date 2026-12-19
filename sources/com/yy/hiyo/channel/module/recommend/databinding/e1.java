package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.module.recommend.v6.widget.CarouselImageView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final Guideline D;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final Group c;

    @NonNull
    public final Group d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final Guideline i;

    @NonNull
    public final Guideline j;

    @NonNull
    public final Guideline k;

    @NonNull
    public final YYSvgaImageView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final CarouselImageView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final NiceImageView p;

    @NonNull
    public final NiceImageView q;

    @NonNull
    public final RecycleImageView r;

    @NonNull
    public final NiceImageView s;

    @NonNull
    public final NiceImageView t;

    @NonNull
    public final NiceImageView u;

    @NonNull
    public final NiceImageView v;

    @NonNull
    public final YYImageView w;

    @NonNull
    public final RecycleImageView x;

    @NonNull
    public final RecycleImageView y;

    @NonNull
    public final YYTextView z;

    private e1(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull Group r5, @NonNull Group r6, @NonNull Guideline r7, @NonNull Guideline r8, @NonNull Guideline r9, @NonNull Guideline r10, @NonNull Guideline r11, @NonNull Guideline r12, @NonNull YYSvgaImageView r13, @NonNull RecycleImageView r14, @NonNull CarouselImageView r15, @NonNull RecycleImageView r16, @NonNull NiceImageView r17, @NonNull NiceImageView r18, @NonNull RecycleImageView r19, @NonNull NiceImageView r20, @NonNull NiceImageView r21, @NonNull NiceImageView r22, @NonNull NiceImageView r23, @NonNull YYImageView r24, @NonNull RecycleImageView r25, @NonNull RecycleImageView r26, @NonNull YYTextView r27, @NonNull YYTextView r28, @NonNull YYTextView r29, @NonNull YYTextView r30, @NonNull Guideline r31) {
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
        this.x = r25;
        this.y = r26;
        this.z = r27;
        this.A = r28;
        this.B = r29;
        this.C = r30;
        this.D = r31;
    }

    @NonNull
    public static e1 a(@NonNull View r33) {
        int r1 = R.id.bgTopRightLabel;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.bgTopRightLabel);
        if (r5 == null) goto L61;
        r1 = R.id.groupLabel;
        Group r6 = (Group) androidx.viewbinding.b.a(r33, R.id.groupLabel);
        if (r6 == null) goto L61;
        r1 = R.id.groupTopRightLabel;
        Group r7 = (Group) androidx.viewbinding.b.a(r33, R.id.groupTopRightLabel);
        if (r7 == null) goto L61;
        r1 = R.id.guide_line_left_for_anim;
        Guideline r8 = (Guideline) androidx.viewbinding.b.a(r33, R.id.guide_line_left_for_anim);
        if (r8 == null) goto L61;
        r1 = R.id.guide_line_right_for_anim;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r33, R.id.guide_line_right_for_anim);
        if (r9 == null) goto L61;
        r1 = R.id.horizontal_guide_line;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r33, R.id.horizontal_guide_line);
        if (r10 == null) goto L61;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r11 = (Guideline) androidx.viewbinding.b.a(r33, R.id.horizontal_guide_line_2);
        if (r11 == null) goto L61;
        r1 = R.id.horizontal_guide_line_3;
        Guideline r12 = (Guideline) androidx.viewbinding.b.a(r33, R.id.horizontal_guide_line_3);
        if (r12 == null) goto L61;
        r1 = R.id.horizontal_guide_line_4;
        Guideline r13 = (Guideline) androidx.viewbinding.b.a(r33, R.id.horizontal_guide_line_4);
        if (r13 == null) goto L61;
        r1 = R.id.ivAnim;
        YYSvgaImageView r14 = (YYSvgaImageView) androidx.viewbinding.b.a(r33, R.id.ivAnim);
        if (r14 == null) goto L61;
        r1 = R.id.ivBackground;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.ivBackground);
        if (r15 == null) goto L61;
        r1 = R.id.ivFilm;
        CarouselImageView r16 = (CarouselImageView) androidx.viewbinding.b.a(r33, R.id.ivFilm);
        if (r16 == null) goto L61;
        r1 = R.id.ivFlag;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.ivFlag);
        if (r17 == null) goto L61;
        r1 = R.id.iv_header_big_one;
        NiceImageView r18 = (NiceImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_big_one);
        if (r18 == null) goto L61;
        r1 = R.id.iv_header_big_two;
        NiceImageView r19 = (NiceImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_big_two);
        if (r19 == null) goto L61;
        r1 = R.id.iv_header_big_two_place_holder;
        RecycleImageView r20 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_big_two_place_holder);
        if (r20 == null) goto L61;
        r1 = R.id.iv_header_small_four;
        NiceImageView r21 = (NiceImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_small_four);
        if (r21 == null) goto L61;
        r1 = R.id.iv_header_small_one;
        NiceImageView r22 = (NiceImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_small_one);
        if (r22 == null) goto L61;
        r1 = R.id.iv_header_small_three;
        NiceImageView r23 = (NiceImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_small_three);
        if (r23 == null) goto L61;
        r1 = R.id.iv_header_small_two;
        NiceImageView r24 = (NiceImageView) androidx.viewbinding.b.a(r33, R.id.iv_header_small_two);
        if (r24 == null) goto L61;
        r1 = R.id.ivOnlineIcon;
        YYImageView r25 = (YYImageView) androidx.viewbinding.b.a(r33, R.id.ivOnlineIcon);
        if (r25 == null) goto L61;
        r1 = R.id.ivTag;
        RecycleImageView r26 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.ivTag);
        if (r26 == null) goto L61;
        r1 = R.id.rivLabel;
        RecycleImageView r27 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.rivLabel);
        if (r27 == null) goto L61;
        r1 = R.id.tvLabel;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tvLabel);
        if (r28 == null) goto L61;
        r1 = R.id.tvName;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tvName);
        if (r29 == null) goto L61;
        r1 = R.id.tvOnlineCount;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tvOnlineCount);
        if (r30 == null) goto L61;
        r1 = R.id.tvTopRightLabel;
        YYTextView r31 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tvTopRightLabel);
        if (r31 == null) goto L61;
        r1 = R.id.vertical_guide_line;
        Guideline r32 = (Guideline) androidx.viewbinding.b.a(r33, R.id.vertical_guide_line);
        if (r32 == null) goto L61;
        return new e1((YYConstraintLayout) r33, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32);
    L61:
        throw new NullPointerException("Missing required view with ID: ".concat(r33.getResources().getResourceName(r1)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_recommend_multivideo, r3, false);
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
