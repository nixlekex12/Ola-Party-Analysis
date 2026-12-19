package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final SlidingTabLayout c;

    @NonNull
    public final YYViewPager d;

    private p(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull SlidingTabLayout r3, @NonNull YYViewPager r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static p a(@NonNull View r4) {
        YYConstraintLayout r0 = (YYConstraintLayout) r4;
        int r1 = R.id.tabLayout;
        SlidingTabLayout r2 = (SlidingTabLayout) androidx.viewbinding.b.a(r4, R.id.tabLayout);
        if (r2 == null) goto L9;
        r1 = R.id.viewPager;
        YYViewPager r3 = (YYViewPager) androidx.viewbinding.b.a(r4, R.id.viewPager);
        if (r3 == null) goto L9;
        return new p(r0, r0, r2, r3);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party_panel, r3, false);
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
