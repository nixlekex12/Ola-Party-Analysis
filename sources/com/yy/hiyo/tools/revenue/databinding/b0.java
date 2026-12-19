package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.tools.revenue.actweb.ui.WebScrollerViewPager;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final AdaptiveSlidingTabLayout c;

    @NonNull
    public final WebScrollerViewPager d;

    private b0(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull AdaptiveSlidingTabLayout r3, @NonNull WebScrollerViewPager r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b0 a(@NonNull View r4) {
        int r0 = R.id.expand_btn;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.expand_btn);
        if (r1 == null) goto L11;
        r0 = R.id.panel_tabs;
        AdaptiveSlidingTabLayout r2 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r4, R.id.panel_tabs);
        if (r2 == null) goto L11;
        r0 = R.id.view_pager;
        WebScrollerViewPager r3 = (WebScrollerViewPager) androidx.viewbinding.b.a(r4, R.id.view_pager);
        if (r3 == null) goto L11;
        return new b0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_web_act_container, r3, false);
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
