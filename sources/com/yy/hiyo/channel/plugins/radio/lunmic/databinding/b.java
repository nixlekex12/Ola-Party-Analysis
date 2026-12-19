package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final AdaptiveSlidingTabLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final SimpleTitleBar d;

    @NonNull
    public final YYViewPager f;

    private b(@NonNull YYConstraintLayout r1, @NonNull AdaptiveSlidingTabLayout r2, @NonNull YYView r3, @NonNull SimpleTitleBar r4, @NonNull YYViewPager r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b a(@NonNull View r8) {
        int r0 = R.id.dateTabs;
        AdaptiveSlidingTabLayout r4 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r8, R.id.dateTabs);
        if (r4 == null) goto L13;
        r0 = R.id.gapView;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r8, R.id.gapView);
        if (r5 == null) goto L13;
        r0 = R.id.titleBar;
        SimpleTitleBar r6 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.titleBar);
        if (r6 == null) goto L13;
        r0 = R.id.viewPager;
        YYViewPager r7 = (YYViewPager) androidx.viewbinding.b.a(r8, R.id.viewPager);
        if (r7 == null) goto L13;
        return new b((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_anchor_schedule, r3, false);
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
