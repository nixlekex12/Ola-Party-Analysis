package com.duowan.hiyo.furniture.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.LoadingView;
import com.yy.weight.viewpager.ViewPagerFixed;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final LoadingView c;

    @NonNull
    public final SlidingTabLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final View j;

    @NonNull
    public final ViewPagerFixed k;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull LoadingView r3, @NonNull SlidingTabLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull View r9, @NonNull ViewPagerFixed r10) {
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
    public static c a(@NonNull View r13) {
        int r0 = R.id.ll_button;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_button);
        if (r4 == null) goto L23;
        r0 = R.id.lv_loading;
        LoadingView r5 = (LoadingView) androidx.viewbinding.b.a(r13, R.id.lv_loading);
        if (r5 == null) goto L23;
        r0 = R.id.stl_fur_name;
        SlidingTabLayout r6 = (SlidingTabLayout) androidx.viewbinding.b.a(r13, R.id.stl_fur_name);
        if (r6 == null) goto L23;
        r0 = R.id.tv_button_bottom;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_button_bottom);
        if (r7 == null) goto L23;
        r0 = R.id.tv_button_top;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_button_top);
        if (r8 == null) goto L23;
        r0 = R.id.tv_introduction;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.tv_introduction);
        if (r9 == null) goto L23;
        r0 = R.id.tv_title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_title);
        if (r10 == null) goto L23;
        r0 = R.id.view_divider;
        View r11 = androidx.viewbinding.b.a(r13, R.id.view_divider);
        if (r11 == null) goto L23;
        r0 = R.id.vp_fur_levels;
        ViewPagerFixed r12 = (ViewPagerFixed) androidx.viewbinding.b.a(r13, R.id.vp_fur_levels);
        if (r12 == null) goto L23;
        return new c((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_upgrade_furniture, r3, false);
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
