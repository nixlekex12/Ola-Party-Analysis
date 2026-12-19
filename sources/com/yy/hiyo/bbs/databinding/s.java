package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPagerNew;
import com.yy.weight.indicator.CircleIndicatorView;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final ImageListViewPagerNew b;

    @NonNull
    public final CircleIndicatorView c;

    @NonNull
    public final YYTextView d;

    private s(@NonNull YYRelativeLayout r1, @NonNull ImageListViewPagerNew r2, @NonNull CircleIndicatorView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static s a(@NonNull View r4) {
        int r0 = R.id.imageListViewPager;
        ImageListViewPagerNew r1 = (ImageListViewPagerNew) androidx.viewbinding.b.a(r4, R.id.imageListViewPager);
        if (r1 == null) goto L11;
        r0 = R.id.pageIndicator;
        CircleIndicatorView r2 = (CircleIndicatorView) androidx.viewbinding.b.a(r4, R.id.pageIndicator);
        if (r2 == null) goto L11;
        r0 = R.id.tv_num;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_num);
        if (r3 == null) goto L11;
        return new s((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.image_list_viewpagernew, r3, false);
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
