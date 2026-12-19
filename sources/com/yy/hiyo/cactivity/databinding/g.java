package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final SlidingTabLayout d;

    @NonNull
    public final SimpleTitleBar f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYViewPager h;

    private g(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull CommonStatusLayout r3, @NonNull SlidingTabLayout r4, @NonNull SimpleTitleBar r5, @NonNull YYTextView r6, @NonNull YYViewPager r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static g a(@NonNull View r10) {
        int r0 = R.id.mineLayout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.mineLayout);
        if (r4 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r5 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r5 == null) goto L17;
        r0 = R.id.tabLayout;
        SlidingTabLayout r6 = (SlidingTabLayout) androidx.viewbinding.b.a(r10, R.id.tabLayout);
        if (r6 == null) goto L17;
        r0 = R.id.titleBar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r10, R.id.titleBar);
        if (r7 == null) goto L17;
        r0 = R.id.tvRedDot;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvRedDot);
        if (r8 == null) goto L17;
        r0 = R.id.viewPager;
        YYViewPager r9 = (YYViewPager) androidx.viewbinding.b.a(r10, R.id.viewPager);
        if (r9 == null) goto L17;
        return new g((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_act_hall_window, r3, false);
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
