package com.yy.hiyo.channel.plugins.chat.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final CardView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final CardView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYViewPager k;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull CardView r3, @NonNull YYRecyclerView r4, @NonNull CardView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYViewPager r10) {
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
    public static b a(@NonNull View r13) {
        int r0 = R.id.list_bigface_lv;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.list_bigface_lv);
        if (r4 == null) goto L23;
        r0 = R.id.list_bigface_ly;
        CardView r5 = (CardView) androidx.viewbinding.b.a(r13, R.id.list_bigface_ly);
        if (r5 == null) goto L23;
        r0 = R.id.list_gift_lv;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.list_gift_lv);
        if (r6 == null) goto L23;
        r0 = R.id.list_gift_ly;
        CardView r7 = (CardView) androidx.viewbinding.b.a(r13, R.id.list_gift_ly);
        if (r7 == null) goto L23;
        r0 = R.id.theme_room_panel_content_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.theme_room_panel_content_tv);
        if (r8 == null) goto L23;
        r0 = R.id.theme_room_panel_empty_v;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.theme_room_panel_empty_v);
        if (r9 == null) goto L23;
        r0 = R.id.theme_room_panel_rule_btn;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.theme_room_panel_rule_btn);
        if (r10 == null) goto L23;
        r0 = R.id.theme_room_panel_title_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.theme_room_panel_title_tv);
        if (r11 == null) goto L23;
        r0 = R.id.theme_room_panel_viewpager;
        YYViewPager r12 = (YYViewPager) androidx.viewbinding.b.a(r13, R.id.theme_room_panel_viewpager);
        if (r12 == null) goto L23;
        return new b((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.panel_theme_room_selecter, r3, false);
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
