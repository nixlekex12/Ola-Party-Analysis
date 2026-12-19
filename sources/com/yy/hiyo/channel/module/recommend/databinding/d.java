package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.NiceImageView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final NiceImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final SlidingTabLayout d;

    @NonNull
    public final YYViewPager f;

    private d(@NonNull View r1, @NonNull NiceImageView r2, @NonNull YYView r3, @NonNull SlidingTabLayout r4, @NonNull YYViewPager r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.banner;
        NiceImageView r4 = (NiceImageView) androidx.viewbinding.b.a(r8, R.id.banner);
        if (r4 == null) goto L13;
        r0 = R.id.divider;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r8, R.id.divider);
        if (r5 == null) goto L13;
        r0 = R.id.groupTab;
        SlidingTabLayout r6 = (SlidingTabLayout) androidx.viewbinding.b.a(r8, R.id.groupTab);
        if (r6 == null) goto L13;
        r0 = R.id.groupViewPage;
        YYViewPager r7 = (YYViewPager) androidx.viewbinding.b.a(r8, R.id.groupViewPage);
        if (r7 == null) goto L13;
        return new d(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_discovery_window_page, r2);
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
