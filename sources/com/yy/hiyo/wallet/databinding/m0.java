package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.GiftViewPage;

/* JADX INFO: loaded from: classes9.dex */
public final class m0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SlidingTabLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final GiftViewPage f;

    private m0(@NonNull View r1, @NonNull SlidingTabLayout r2, @NonNull YYImageView r3, @NonNull YYView r4, @NonNull GiftViewPage r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static m0 a(@NonNull View r8) {
        int r0 = R.id.gift_panel_tabs;
        SlidingTabLayout r4 = (SlidingTabLayout) androidx.viewbinding.b.a(r8, R.id.gift_panel_tabs);
        if (r4 == null) goto L13;
        r0 = R.id.img_packet;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.img_packet);
        if (r5 == null) goto L13;
        r0 = R.id.top_divide_line;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r8, R.id.top_divide_line);
        if (r6 == null) goto L13;
        r0 = R.id.view_pager;
        GiftViewPage r7 = (GiftViewPage) androidx.viewbinding.b.a(r8, R.id.view_pager);
        if (r7 == null) goto L13;
        return new m0(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_new_all_gift_container, r2);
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
