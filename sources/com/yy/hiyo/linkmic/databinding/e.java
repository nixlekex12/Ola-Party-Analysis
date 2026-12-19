package com.yy.hiyo.linkmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final c b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final SlidingTabLayout d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYViewPager g;

    @NonNull
    public final YYTextView h;

    private e(@NonNull YYConstraintLayout r1, @NonNull c r2, @NonNull RecycleImageView r3, @NonNull SlidingTabLayout r4, @NonNull YYView r5, @NonNull YYViewPager r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static e a(@NonNull View r10) {
        int r0 = R.id.llHeader;
        View r1 = androidx.viewbinding.b.a(r10, R.id.llHeader);
        if (r1 == null) goto L17;
        c r4 = c.a(r1);
        r0 = R.id.pay_settings_iv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.pay_settings_iv);
        if (r5 == null) goto L17;
        r0 = R.id.tabs;
        SlidingTabLayout r6 = (SlidingTabLayout) androidx.viewbinding.b.a(r10, R.id.tabs);
        if (r6 == null) goto L17;
        r0 = R.id.tabs_divide_line;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r10, R.id.tabs_divide_line);
        if (r7 == null) goto L17;
        r0 = R.id.view_pager;
        YYViewPager r8 = (YYViewPager) androidx.viewbinding.b.a(r10, R.id.view_pager);
        if (r8 == null) goto L17;
        r0 = R.id.waitingList;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.waitingList);
        if (r9 == null) goto L17;
        return new e((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_link_invite_container, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
