package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.component.spaceroomprofile.SpaceRoomProfileIndicator;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class o5 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final SpaceRoomProfileIndicator b;

    @NonNull
    public final YYViewPager c;

    private o5(@NonNull YYLinearLayout r1, @NonNull SpaceRoomProfileIndicator r2, @NonNull YYViewPager r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static o5 a(@NonNull View r3) {
        int r0 = R.id.vsrp_indicator;
        SpaceRoomProfileIndicator r1 = (SpaceRoomProfileIndicator) androidx.viewbinding.b.a(r3, R.id.vsrp_indicator);
        if (r1 == null) goto L9;
        r0 = R.id.vsrp_pager;
        YYViewPager r2 = (YYViewPager) androidx.viewbinding.b.a(r3, R.id.vsrp_pager);
        if (r2 == null) goto L9;
        return new o5((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_profile, r3, false);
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
