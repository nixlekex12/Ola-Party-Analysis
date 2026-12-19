package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class c2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final SimpleTitleBar f;

    private c2(@NonNull YYConstraintLayout r1, @NonNull CommonStatusLayout r2, @NonNull YYRecyclerView r3, @NonNull SmartRefreshLayout r4, @NonNull SimpleTitleBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static c2 a(@NonNull View r8) {
        int r0 = R.id.container_layout;
        CommonStatusLayout r4 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.container_layout);
        if (r4 == null) goto L13;
        r0 = R.id.recyclerView;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.recyclerView);
        if (r5 == null) goto L13;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.refreshLayout);
        if (r6 == null) goto L13;
        r0 = R.id.titlebar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.titlebar);
        if (r7 == null) goto L13;
        return new c2((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party_master_list_page, r3, false);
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
