package com.yy.hiyo.teamup.list.databinding;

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

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final SimpleTitleBar f;

    private d(@NonNull YYConstraintLayout r1, @NonNull SmartRefreshLayout r2, @NonNull YYRecyclerView r3, @NonNull CommonStatusLayout r4, @NonNull SimpleTitleBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.ly_refresh;
        SmartRefreshLayout r4 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.ly_refresh);
        if (r4 == null) goto L13;
        r0 = R.id.rv_list;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.rv_list);
        if (r5 == null) goto L13;
        r0 = R.id.status_layout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.status_layout);
        if (r6 == null) goto L13;
        r0 = R.id.title_bar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.title_bar);
        if (r7 == null) goto L13;
        return new d((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_team_up_player, r3, false);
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
