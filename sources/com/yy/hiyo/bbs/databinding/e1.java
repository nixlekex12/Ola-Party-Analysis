package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final p1 d;

    @NonNull
    public final SmartRefreshLayout f;

    @NonNull
    public final YYPlaceHolderView g;

    private e1(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYPlaceHolderView r3, @NonNull p1 r4, @NonNull SmartRefreshLayout r5, @NonNull YYPlaceHolderView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static e1 a(@NonNull View r9) {
        int r0 = R.id.lndfp_guide;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.lndfp_guide);
        if (r4 == null) goto L15;
        r0 = R.id.lndfp_list_holder;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r9, R.id.lndfp_list_holder);
        if (r5 == null) goto L15;
        r0 = R.id.lndfp_post_refresh;
        View r1 = androidx.viewbinding.b.a(r9, R.id.lndfp_post_refresh);
        if (r1 == null) goto L15;
        p1 r6 = p1.a(r1);
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r7 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.lyRefresh);
        if (r7 == null) goto L15;
        r0 = R.id.progressHolder;
        YYPlaceHolderView r8 = (YYPlaceHolderView) androidx.viewbinding.b.a(r9, R.id.progressHolder);
        if (r8 == null) goto L15;
        return new e1((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_new_discovery_follow_page, r3, false);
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
