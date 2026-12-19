package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.component.familygroup.setting.ui.search.FamilySearchView;

/* JADX INFO: loaded from: classes7.dex */
public final class b3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final FamilySearchView b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final SmartRefreshLayout f;

    @NonNull
    public final YYView g;

    private b3(@NonNull YYConstraintLayout r1, @NonNull FamilySearchView r2, @NonNull CommonStatusLayout r3, @NonNull YYRecyclerView r4, @NonNull SmartRefreshLayout r5, @NonNull YYView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static b3 a(@NonNull View r9) {
        int r0 = R.id.channel_topbar;
        FamilySearchView r4 = (FamilySearchView) androidx.viewbinding.b.a(r9, R.id.channel_topbar);
        if (r4 == null) goto L15;
        r0 = R.id.loading_status;
        CommonStatusLayout r5 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.loading_status);
        if (r5 == null) goto L15;
        r0 = R.id.member_recycler_view;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.member_recycler_view);
        if (r6 == null) goto L15;
        r0 = R.id.refresh_layout;
        SmartRefreshLayout r7 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.refresh_layout);
        if (r7 == null) goto L15;
        r0 = R.id.searchShadowView;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r9, R.id.searchShadowView);
        if (r8 == null) goto L15;
        return new b3((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_member_page, r3, false);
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
