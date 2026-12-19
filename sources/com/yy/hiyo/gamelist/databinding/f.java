package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final SlidingTabLayout f;

    @NonNull
    public final YYToolBar g;

    @NonNull
    public final YYViewPager h;

    private f(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull YYFrameLayout r3, @NonNull CommonStatusLayout r4, @NonNull SlidingTabLayout r5, @NonNull YYToolBar r6, @NonNull YYViewPager r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static f a(@NonNull View r10) {
        int r0 = R.id.contentLayout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.contentLayout);
        if (r4 == null) goto L17;
        r0 = R.id.moreTagBtn;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r10, R.id.moreTagBtn);
        if (r5 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r6 == null) goto L17;
        r0 = R.id.tabLayout;
        SlidingTabLayout r7 = (SlidingTabLayout) androidx.viewbinding.b.a(r10, R.id.tabLayout);
        if (r7 == null) goto L17;
        r0 = R.id.titleBar;
        YYToolBar r8 = (YYToolBar) androidx.viewbinding.b.a(r10, R.id.titleBar);
        if (r8 == null) goto L17;
        r0 = R.id.viewPager;
        YYViewPager r9 = (YYViewPager) androidx.viewbinding.b.a(r10, R.id.viewPager);
        if (r9 == null) goto L17;
        return new f(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.home_game_tag_page, r2);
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
