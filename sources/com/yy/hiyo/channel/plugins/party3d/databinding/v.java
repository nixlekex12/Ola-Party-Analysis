package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.channel.plugins.party3d.threedguide.EnterRoomGuideIndicator;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final EnterRoomGuideIndicator c;

    @NonNull
    public final YYViewPager d;

    private v(@NonNull YYRelativeLayout r1, @NonNull YYImageView r2, @NonNull EnterRoomGuideIndicator r3, @NonNull YYViewPager r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static v a(@NonNull View r4) {
        int r0 = R.id.verg_close;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.verg_close);
        if (r1 == null) goto L11;
        r0 = R.id.verg_indicator;
        EnterRoomGuideIndicator r2 = (EnterRoomGuideIndicator) androidx.viewbinding.b.a(r4, R.id.verg_indicator);
        if (r2 == null) goto L11;
        r0 = R.id.verg_pager;
        YYViewPager r3 = (YYViewPager) androidx.viewbinding.b.a(r4, R.id.verg_pager);
        if (r3 == null) goto L11;
        return new v((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_enter_room_guide, r3, false);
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
