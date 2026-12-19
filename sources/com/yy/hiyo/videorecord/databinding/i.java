package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final SlidingTabLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYViewPager k;

    private i(@NonNull View r1, @NonNull CommonStatusLayout r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYLinearLayout r6, @NonNull YYConstraintLayout r7, @NonNull SlidingTabLayout r8, @NonNull YYTextView r9, @NonNull YYViewPager r10) {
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
    }

    @NonNull
    public static i a(@NonNull View r13) {
        int r0 = R.id.csl_status;
        CommonStatusLayout r4 = (CommonStatusLayout) androidx.viewbinding.b.a(r13, R.id.csl_status);
        if (r4 == null) goto L23;
        r0 = R.id.iv_help;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iv_help);
        if (r5 == null) goto L23;
        r0 = R.id.iv_upload;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iv_upload);
        if (r6 == null) goto L23;
        r0 = R.id.ll_container;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.ll_container);
        if (r7 == null) goto L23;
        r0 = R.id.ll_search;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_search);
        if (r8 == null) goto L23;
        r0 = R.id.searchheader;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.searchheader);
        if (r9 == null) goto L23;
        r0 = R.id.stl_tab_layout;
        SlidingTabLayout r10 = (SlidingTabLayout) androidx.viewbinding.b.a(r13, R.id.stl_tab_layout);
        if (r10 == null) goto L23;
        r0 = R.id.tv_outside;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_outside);
        if (r11 == null) goto L23;
        r0 = R.id.vp_pagers;
        YYViewPager r12 = (YYViewPager) androidx.viewbinding.b.a(r13, R.id.vp_pagers);
        if (r12 == null) goto L23;
        return new i(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_music_library_page, r2);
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
