package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SlidingTabLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final SimpleTitleBar f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYViewPager h;

    private s(@NonNull View r1, @NonNull SlidingTabLayout r2, @NonNull YYView r3, @NonNull CommonStatusLayout r4, @NonNull SimpleTitleBar r5, @NonNull YYTextView r6, @NonNull YYViewPager r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static s a(@NonNull View r10) {
        int r0 = R.id.channelSlidingTabs;
        SlidingTabLayout r4 = (SlidingTabLayout) androidx.viewbinding.b.a(r10, R.id.channelSlidingTabs);
        if (r4 == null) goto L17;
        r0 = R.id.divideLine;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r10, R.id.divideLine);
        if (r5 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r6 == null) goto L17;
        r0 = R.id.title_bar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r10, R.id.title_bar);
        if (r7 == null) goto L17;
        r0 = R.id.tvMine;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvMine);
        if (r8 == null) goto L17;
        r0 = R.id.viewPager;
        YYViewPager r9 = (YYViewPager) androidx.viewbinding.b.a(r10, R.id.viewPager);
        if (r9 == null) goto L17;
        return new s(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_theme_list, r2);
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
