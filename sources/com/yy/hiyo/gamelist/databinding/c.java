package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.gamelist.main.titlebar.GameListTopRightH5EntryIcon;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CoordinatorLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final GameListTopRightH5EntryIcon d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYPlaceHolderView h;

    @NonNull
    public final AdaptiveSlidingTabLayout i;

    @NonNull
    public final CommonStatusLayout j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYViewPager n;

    private c(@NonNull View r1, @NonNull CoordinatorLayout r2, @NonNull YYView r3, @NonNull GameListTopRightH5EntryIcon r4, @NonNull YYPlaceHolderView r5, @NonNull YYImageView r6, @NonNull YYPlaceHolderView r7, @NonNull AdaptiveSlidingTabLayout r8, @NonNull CommonStatusLayout r9, @NonNull YYFrameLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYViewPager r13) {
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
    }

    @NonNull
    public static c a(@NonNull View r15) {
        int r0 = R.id.contentCoordinatorLayout;
        CoordinatorLayout r2 = (CoordinatorLayout) androidx.viewbinding.b.a(r15, R.id.contentCoordinatorLayout);
        if (r2 == null) goto L29;
        r0 = R.id.divideLine;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r15, R.id.divideLine);
        if (r3 == null) goto L29;
        r0 = R.id.h5EntryIcon;
        GameListTopRightH5EntryIcon r4 = (GameListTopRightH5EntryIcon) androidx.viewbinding.b.a(r15, R.id.h5EntryIcon);
        if (r4 == null) goto L29;
        r0 = R.id.networkLayout;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.networkLayout);
        if (r5 == null) goto L29;
        r0 = R.id.rightTopSearchV;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.rightTopSearchV);
        if (r6 == null) goto L29;
        r0 = R.id.sign_holder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.sign_holder);
        if (r7 == null) goto L29;
        r0 = R.id.slidingTabs;
        AdaptiveSlidingTabLayout r8 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r15, R.id.slidingTabs);
        if (r8 == null) goto L29;
        r0 = R.id.statusLayout;
        CommonStatusLayout r9 = (CommonStatusLayout) androidx.viewbinding.b.a(r15, R.id.statusLayout);
        if (r9 == null) goto L29;
        r0 = R.id.topSearchLayout;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.topSearchLayout);
        if (r10 == null) goto L29;
        r0 = R.id.tv_search;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_search);
        if (r11 == null) goto L29;
        r0 = R.id.tv_title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_title);
        if (r12 == null) goto L29;
        r0 = R.id.viewPager;
        YYViewPager r13 = (YYViewPager) androidx.viewbinding.b.a(r15, R.id.viewPager);
        if (r13 == null) goto L29;
        return new c(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.game_list_main, r2);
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
