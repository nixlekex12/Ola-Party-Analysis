package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYTextView g;

    private u0(@NonNull YYRelativeLayout r1, @NonNull YYView r2, @NonNull YYRecyclerView r3, @NonNull SmartRefreshLayout r4, @NonNull CommonStatusLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static u0 a(@NonNull View r9) {
        int r0 = R.id.divide;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.divide);
        if (r4 == null) goto L15;
        r0 = R.id.listView;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.listView);
        if (r5 == null) goto L15;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.refreshLayout);
        if (r6 == null) goto L15;
        r0 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.statusLayout);
        if (r7 == null) goto L15;
        r0 = R.id.titleCount;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleCount);
        if (r8 == null) goto L15;
        return new u0((YYRelativeLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_fans_follow_page, r3, false);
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
