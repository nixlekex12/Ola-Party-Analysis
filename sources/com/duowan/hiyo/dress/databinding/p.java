package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final AdaptiveSlidingTabLayout c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYViewPager f;

    private p(@NonNull YYRelativeLayout r1, @NonNull YYView r2, @NonNull AdaptiveSlidingTabLayout r3, @NonNull CommonStatusLayout r4, @NonNull YYViewPager r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static p a(@NonNull View r8) {
        int r0 = R.id.divider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.divider);
        if (r4 == null) goto L13;
        r0 = R.id.layout_tab;
        AdaptiveSlidingTabLayout r5 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r8, R.id.layout_tab);
        if (r5 == null) goto L13;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.statusLayout);
        if (r6 == null) goto L13;
        r0 = R.id.vp_product_list;
        YYViewPager r7 = (YYViewPager) androidx.viewbinding.b.a(r8, R.id.vp_product_list);
        if (r7 == null) goto L13;
        return new p((YYRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_mall_second_tab_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
