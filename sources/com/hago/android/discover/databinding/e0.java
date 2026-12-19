package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final SlidingTabLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYViewPager i;

    private e0(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull CircleImageView r4, @NonNull SlidingTabLayout r5, @NonNull YYLinearLayout r6, @NonNull YYLinearLayout r7, @NonNull YYViewPager r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static e0 a(@NonNull View r11) {
        int r0 = R.id.arrowIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.arrowIv);
        if (r4 == null) goto L19;
        r0 = R.id.backIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.backIv);
        if (r5 == null) goto L19;
        r0 = R.id.countryIv;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.countryIv);
        if (r6 == null) goto L19;
        r0 = R.id.slidingTabLayout;
        SlidingTabLayout r7 = (SlidingTabLayout) androidx.viewbinding.b.a(r11, R.id.slidingTabLayout);
        if (r7 == null) goto L19;
        r0 = R.id.tabContainer;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.tabContainer);
        if (r8 == null) goto L19;
        r0 = R.id.titleContainer;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.titleContainer);
        if (r9 == null) goto L19;
        r0 = R.id.viewPager;
        YYViewPager r10 = (YYViewPager) androidx.viewbinding.b.a(r11, R.id.viewPager);
        if (r10 == null) goto L19;
        return new e0((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_master_square, r3, false);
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
