package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class k2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final SlidingTabLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    private k2(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull SlidingTabLayout r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static k2 a(@NonNull View r9) {
        int r0 = R.id.historyChannel;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.historyChannel);
        if (r4 == null) goto L15;
        r0 = R.id.lyTabs;
        SlidingTabLayout r5 = (SlidingTabLayout) androidx.viewbinding.b.a(r9, R.id.lyTabs);
        if (r5 == null) goto L15;
        r0 = R.id.navIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.navIcon);
        if (r6 == null) goto L15;
        r0 = R.id.partyIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.partyIcon);
        if (r7 == null) goto L15;
        r0 = R.id.searchIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.searchIcon);
        if (r8 == null) goto L15;
        return new k2(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.party_top_bar, r2);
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
