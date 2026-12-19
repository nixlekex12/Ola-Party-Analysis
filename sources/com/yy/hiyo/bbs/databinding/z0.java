package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.widget.BbsViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final SlidingTabLayout c;

    @NonNull
    public final YYView d;

    @NonNull
    public final BbsViewPager f;

    private z0(@NonNull View r1, @NonNull YYImageView r2, @NonNull SlidingTabLayout r3, @NonNull YYView r4, @NonNull BbsViewPager r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static z0 a(@NonNull View r8) {
        int r0 = R.id.close;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.close);
        if (r4 == null) goto L13;
        r0 = R.id.tabLayout;
        SlidingTabLayout r5 = (SlidingTabLayout) androidx.viewbinding.b.a(r8, R.id.tabLayout);
        if (r5 == null) goto L13;
        r0 = R.id.viewDivider;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r8, R.id.viewDivider);
        if (r6 == null) goto L13;
        r0 = R.id.viewPager;
        BbsViewPager r7 = (BbsViewPager) androidx.viewbinding.b.a(r8, R.id.viewPager);
        if (r7 == null) goto L13;
        return new z0(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_like_and_comment, r2);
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
