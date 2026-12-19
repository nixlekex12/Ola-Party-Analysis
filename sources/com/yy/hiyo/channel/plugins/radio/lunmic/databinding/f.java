package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final SlidingTabLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYViewPager d;

    private f(@NonNull YYConstraintLayout r1, @NonNull SlidingTabLayout r2, @NonNull YYView r3, @NonNull YYViewPager r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static f a(@NonNull View r4) {
        int r0 = R.id.tabs;
        SlidingTabLayout r1 = (SlidingTabLayout) androidx.viewbinding.b.a(r4, R.id.tabs);
        if (r1 == null) goto L11;
        r0 = R.id.top_divide_line;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r4, R.id.top_divide_line);
        if (r2 == null) goto L11;
        r0 = R.id.view_pager;
        YYViewPager r3 = (YYViewPager) androidx.viewbinding.b.a(r4, R.id.view_pager);
        if (r3 == null) goto L11;
        return new f((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_loop_mic_container, r3, false);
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
