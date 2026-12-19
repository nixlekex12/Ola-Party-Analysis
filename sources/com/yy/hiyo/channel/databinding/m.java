package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final SlidingTabLayout h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYViewPager k;

    private m(@NonNull View r1, @NonNull CircleImageView r2, @NonNull YYView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYConstraintLayout r6, @NonNull SlidingTabLayout r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull YYViewPager r10) {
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
    }

    @NonNull
    public static m a(@NonNull View r13) {
        int r0 = R.id.avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.avatar);
        if (r4 == null) goto L23;
        r0 = R.id.divide;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r13, R.id.divide);
        if (r5 == null) goto L23;
        r0 = R.id.img_rank;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.img_rank);
        if (r6 == null) goto L23;
        r0 = R.id.ivBack;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivBack);
        if (r7 == null) goto L23;
        r0 = R.id.ll_avatar;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.ll_avatar);
        if (r8 == null) goto L23;
        r0 = R.id.tabs;
        SlidingTabLayout r9 = (SlidingTabLayout) androidx.viewbinding.b.a(r13, R.id.tabs);
        if (r9 == null) goto L23;
        r0 = R.id.titleLayout;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.titleLayout);
        if (r10 == null) goto L23;
        r0 = R.id.tvTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvTitle);
        if (r11 == null) goto L23;
        r0 = R.id.view_pager;
        YYViewPager r12 = (YYViewPager) androidx.viewbinding.b.a(r13, R.id.view_pager);
        if (r12 == null) goto L23;
        return new m(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_game_paly_tab, r2);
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
