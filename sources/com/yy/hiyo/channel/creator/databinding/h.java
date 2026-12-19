package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.base.widget.NoSwipeViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final SlidingTabLayout b;

    @NonNull
    public final NoSwipeViewPager c;

    private h(@NonNull YYConstraintLayout r1, @NonNull SlidingTabLayout r2, @NonNull NoSwipeViewPager r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static h a(@NonNull View r3) {
        int r0 = R.id.createRoomSlidingTabs;
        SlidingTabLayout r1 = (SlidingTabLayout) androidx.viewbinding.b.a(r3, R.id.createRoomSlidingTabs);
        if (r1 == null) goto L9;
        r0 = R.id.createRoomViewPager;
        NoSwipeViewPager r2 = (NoSwipeViewPager) androidx.viewbinding.b.a(r3, R.id.createRoomViewPager);
        if (r2 == null) goto L9;
        return new h((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_base_room_create, r3, false);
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
