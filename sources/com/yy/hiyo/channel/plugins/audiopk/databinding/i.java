package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final SlidingTabLayout g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYViewPager j;

    private i(@NonNull YYConstraintLayout r1, @NonNull YYEditText r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYView r5, @NonNull SlidingTabLayout r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull YYViewPager r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static i a(@NonNull View r12) {
        int r0 = R.id.et_input;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r12, R.id.et_input);
        if (r4 == null) goto L21;
        r0 = R.id.iv_back;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.iv_back);
        if (r5 == null) goto L21;
        r0 = R.id.iv_clear;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.iv_clear);
        if (r6 == null) goto L21;
        r0 = R.id.status_bar;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r12, R.id.status_bar);
        if (r7 == null) goto L21;
        r0 = R.id.tab_layout;
        SlidingTabLayout r8 = (SlidingTabLayout) androidx.viewbinding.b.a(r12, R.id.tab_layout);
        if (r8 == null) goto L21;
        r0 = R.id.tab_layout_line;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r12, R.id.tab_layout_line);
        if (r9 == null) goto L21;
        r0 = R.id.titleBg;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.titleBg);
        if (r10 == null) goto L21;
        r0 = R.id.viewpager;
        YYViewPager r11 = (YYViewPager) androidx.viewbinding.b.a(r12, R.id.viewpager);
        if (r11 == null) goto L21;
        return new i((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_audio_pk_search_panel, r3, false);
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
