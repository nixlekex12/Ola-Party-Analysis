package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.mall.widget.NoSwipeAnimViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class t0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final AdaptiveSlidingTabLayout b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final NoSwipeAnimViewPager d;

    private t0(@NonNull View r1, @NonNull AdaptiveSlidingTabLayout r2, @NonNull CommonStatusLayout r3, @NonNull NoSwipeAnimViewPager r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static t0 a(@NonNull View r4) {
        int r0 = R.id.layout_top_tab;
        AdaptiveSlidingTabLayout r1 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r4, R.id.layout_top_tab);
        if (r1 == null) goto L11;
        r0 = R.id.statusLayout;
        CommonStatusLayout r2 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.statusLayout);
        if (r2 == null) goto L11;
        r0 = R.id.vp_product_list;
        NoSwipeAnimViewPager r3 = (NoSwipeAnimViewPager) androidx.viewbinding.b.a(r4, R.id.vp_product_list);
        if (r3 == null) goto L11;
        return new t0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_mall, r2);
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
