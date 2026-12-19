package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import com.yy.weight.DotProgressBar;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CheckBox b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final InheritedSeekBar f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final DotProgressBar j;

    @NonNull
    public final YYRelativeLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYViewPager o;

    private k(@NonNull YYConstraintLayout r1, @NonNull CheckBox r2, @NonNull YYConstraintLayout r3, @NonNull YYRecyclerView r4, @NonNull InheritedSeekBar r5, @NonNull RecycleImageView r6, @NonNull YYView r7, @NonNull YYTextView r8, @NonNull DotProgressBar r9, @NonNull YYRelativeLayout r10, @NonNull YYTextView r11, @NonNull YYImageView r12, @NonNull YYTextView r13, @NonNull YYViewPager r14) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
    }

    @NonNull
    public static k a(@NonNull View r18) {
        int r1 = R.id.check_all;
        CheckBox r5 = (CheckBox) androidx.viewbinding.b.a(r18, R.id.check_all);
        if (r5 == null) goto L31;
        r1 = R.id.filter_layout;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.filter_layout);
        if (r6 == null) goto L31;
        r1 = R.id.filterRecyclerView;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r18, R.id.filterRecyclerView);
        if (r7 == null) goto L31;
        r1 = R.id.filterSb;
        InheritedSeekBar r8 = (InheritedSeekBar) androidx.viewbinding.b.a(r18, R.id.filterSb);
        if (r8 == null) goto L31;
        r1 = R.id.filterUnableIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.filterUnableIcon);
        if (r9 == null) goto L31;
        r1 = R.id.filterUnableSeek;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r18, R.id.filterUnableSeek);
        if (r10 == null) goto L31;
        r1 = R.id.loadFailedTextView;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.loadFailedTextView);
        if (r11 == null) goto L31;
        r1 = R.id.loadingView;
        DotProgressBar r12 = (DotProgressBar) androidx.viewbinding.b.a(r18, R.id.loadingView);
        if (r12 == null) goto L31;
        r1 = R.id.rl_top;
        YYRelativeLayout r13 = (YYRelativeLayout) androidx.viewbinding.b.a(r18, R.id.rl_top);
        if (r13 == null) goto L31;
        r1 = R.id.simple_title_center_text;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.simple_title_center_text);
        if (r14 == null) goto L31;
        r1 = R.id.simple_title_left_image;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.simple_title_left_image);
        if (r15 == null) goto L31;
        r1 = R.id.simple_title_right_txt;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.simple_title_right_txt);
        if (r16 == null) goto L31;
        r1 = R.id.viewPager;
        YYViewPager r17 = (YYViewPager) androidx.viewbinding.b.a(r18, R.id.viewPager);
        if (r17 == null) goto L31;
        return new k((YYConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_new_image_edit, r3, false);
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
