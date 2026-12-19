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
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final SimpleTitleBar g;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull SmartRefreshLayout r3, @NonNull YYRecyclerView r4, @NonNull CommonStatusLayout r5, @NonNull SimpleTitleBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static e a(@NonNull View r9) {
        int r0 = R.id.divider_line;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.divider_line);
        if (r4 == null) goto L15;
        r0 = R.id.ly_refresh;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.ly_refresh);
        if (r5 == null) goto L15;
        r0 = R.id.rv_list;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rv_list);
        if (r6 == null) goto L15;
        r0 = R.id.status_layout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.status_layout);
        if (r7 == null) goto L15;
        r0 = R.id.title_bar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r9, R.id.title_bar);
        if (r8 == null) goto L15;
        return new e((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_team_up_room_list, r3, false);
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
