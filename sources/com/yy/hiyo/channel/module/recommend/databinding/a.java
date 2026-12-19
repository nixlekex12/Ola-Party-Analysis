package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.hiyo.channel.module.recommend.mixmodule.MixViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final SlidingTabLayout b;

    @NonNull
    public final YYToolBar c;

    @NonNull
    public final MixViewPager d;

    private a(@NonNull YYLinearLayout r1, @NonNull SlidingTabLayout r2, @NonNull YYToolBar r3, @NonNull MixViewPager r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a a(@NonNull View r4) {
        int r0 = R.id.tabLayout;
        SlidingTabLayout r1 = (SlidingTabLayout) androidx.viewbinding.b.a(r4, R.id.tabLayout);
        if (r1 == null) goto L11;
        r0 = R.id.titleBar;
        YYToolBar r2 = (YYToolBar) androidx.viewbinding.b.a(r4, R.id.titleBar);
        if (r2 == null) goto L11;
        r0 = R.id.viewPager;
        MixViewPager r3 = (MixViewPager) androidx.viewbinding.b.a(r4, R.id.viewPager);
        if (r3 == null) goto L11;
        return new a((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_channel_mix_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
