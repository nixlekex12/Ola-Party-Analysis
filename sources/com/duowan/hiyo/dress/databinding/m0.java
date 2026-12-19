package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final SlidingTabLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYViewPager g;

    private m0(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull SlidingTabLayout r3, @NonNull YYTextView r4, @NonNull YYView r5, @NonNull YYViewPager r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static m0 a(@NonNull View r9) {
        int r0 = R.id.iconBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iconBack);
        if (r4 == null) goto L15;
        r0 = R.id.tabLayout;
        SlidingTabLayout r5 = (SlidingTabLayout) androidx.viewbinding.b.a(r9, R.id.tabLayout);
        if (r5 == null) goto L15;
        r0 = R.id.title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.title);
        if (r6 == null) goto L15;
        r0 = R.id.topBar;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r9, R.id.topBar);
        if (r7 == null) goto L15;
        r0 = R.id.viewpager;
        YYViewPager r8 = (YYViewPager) androidx.viewbinding.b.a(r9, R.id.viewpager);
        if (r8 == null) goto L15;
        return new m0((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_coupon_history_window, r3, false);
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
