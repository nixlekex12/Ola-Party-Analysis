package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.record.view.NoSwipeViewPager;
import com.yy.hiyo.record.view.NoViewPagerTabLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final NoViewPagerTabLayout c;

    @NonNull
    public final YYView d;

    @NonNull
    public final NoSwipeViewPager f;

    private b(@NonNull View r1, @NonNull YYView r2, @NonNull NoViewPagerTabLayout r3, @NonNull YYView r4, @NonNull NoSwipeViewPager r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b a(@NonNull View r8) {
        int r0 = R.id.black_mask_layout;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.black_mask_layout);
        if (r4 == null) goto L13;
        r0 = R.id.stl_tab_layout;
        NoViewPagerTabLayout r5 = (NoViewPagerTabLayout) androidx.viewbinding.b.a(r8, R.id.stl_tab_layout);
        if (r5 == null) goto L13;
        r0 = R.id.trans_mask_layout;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r8, R.id.trans_mask_layout);
        if (r6 == null) goto L13;
        r0 = R.id.viewPager;
        NoSwipeViewPager r7 = (NoSwipeViewPager) androidx.viewbinding.b.a(r8, R.id.viewPager);
        if (r7 == null) goto L13;
        return new b(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_bbs_mainpage, r2);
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
