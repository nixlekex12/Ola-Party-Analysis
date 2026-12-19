package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final FlexboxLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYScrollView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final SeekBar k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final RecycleImageView p;

    @NonNull
    public final CommonStatusLayout q;

    @NonNull
    public final SimpleTitleBar r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final HeadFrameImageView u;

    private q(@NonNull View r3, @NonNull FlexboxLayout r4, @NonNull YYTextView r5, @NonNull YYConstraintLayout r6, @NonNull YYScrollView r7, @NonNull YYImageView r8, @NonNull RecycleImageView r9, @NonNull RecycleImageView r10, @NonNull YYConstraintLayout r11, @NonNull SeekBar r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull RecycleImageView r17, @NonNull CommonStatusLayout r18, @NonNull SimpleTitleBar r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull HeadFrameImageView r22) {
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
    }

    @NonNull
    public static q a(@NonNull View r22) {
        int r0 = R.id.avatarFl;
        FlexboxLayout r2 = (FlexboxLayout) androidx.viewbinding.b.a(r22, R.id.avatarFl);
        if (r2 == null) goto L43;
        r0 = R.id.avatarTitle;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.avatarTitle);
        if (r3 == null) goto L43;
        r0 = R.id.boost_container;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.boost_container);
        if (r4 == null) goto L43;
        r0 = R.id.data_view;
        YYScrollView r5 = (YYScrollView) androidx.viewbinding.b.a(r22, R.id.data_view);
        if (r5 == null) goto L43;
        r0 = R.id.iv_boost;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.iv_boost);
        if (r6 == null) goto L43;
        r0 = R.id.labelBg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.labelBg);
        if (r7 == null) goto L43;
        r0 = R.id.labelPre;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.labelPre);
        if (r8 == null) goto L43;
        r0 = R.id.labelView;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.labelView);
        if (r9 == null) goto L43;
        r0 = R.id.levelPb;
        SeekBar r10 = (SeekBar) androidx.viewbinding.b.a(r22, R.id.levelPb);
        if (r10 == null) goto L43;
        r0 = R.id.levelTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.levelTv);
        if (r11 == null) goto L43;
        r0 = R.id.lvTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.lvTv);
        if (r12 == null) goto L43;
        r0 = R.id.medalTitle;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.medalTitle);
        if (r13 == null) goto L43;
        r0 = R.id.progressTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.progressTv);
        if (r14 == null) goto L43;
        r0 = R.id.rewardIv;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.rewardIv);
        if (r15 == null) goto L43;
        r0 = R.id.statusLayout;
        CommonStatusLayout r16 = (CommonStatusLayout) androidx.viewbinding.b.a(r22, R.id.statusLayout);
        if (r16 == null) goto L43;
        r0 = R.id.title_bar;
        SimpleTitleBar r17 = (SimpleTitleBar) androidx.viewbinding.b.a(r22, R.id.title_bar);
        if (r17 == null) goto L43;
        r0 = R.id.tv_boost;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_boost);
        if (r18 == null) goto L43;
        r0 = R.id.tv_count_down;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_count_down);
        if (r19 == null) goto L43;
        r0 = R.id.userAvatar;
        HeadFrameImageView r20 = (HeadFrameImageView) androidx.viewbinding.b.a(r22, R.id.userAvatar);
        if (r20 == null) goto L43;
        return new q(r22, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_user_level_page, r2);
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
