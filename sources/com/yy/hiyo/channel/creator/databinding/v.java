package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.NoSwipeViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final NoSwipeViewPager c;

    @NonNull
    public final SlidingTabLayout d;

    private v(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull NoSwipeViewPager r3, @NonNull SlidingTabLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static v a(@NonNull View r4) {
        int r0 = R.id.confirmBtn;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.confirmBtn);
        if (r1 == null) goto L11;
        r0 = R.id.seatViewPager;
        NoSwipeViewPager r2 = (NoSwipeViewPager) androidx.viewbinding.b.a(r4, R.id.seatViewPager);
        if (r2 == null) goto L11;
        r0 = R.id.selectSeatSlidingTabs;
        SlidingTabLayout r3 = (SlidingTabLayout) androidx.viewbinding.b.a(r4, R.id.selectSeatSlidingTabs);
        if (r3 == null) goto L11;
        return new v((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_select_seat_panel, r3, false);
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
