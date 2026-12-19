package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final SimpleTitleBar g;

    private a(@NonNull YYLinearLayout r1, @NonNull YYView r2, @NonNull SmartRefreshLayout r3, @NonNull CommonStatusLayout r4, @NonNull YYRecyclerView r5, @NonNull SimpleTitleBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a a(@NonNull View r9) {
        int r0 = R.id.divider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.divider);
        if (r4 == null) goto L15;
        r0 = R.id.familyOnlineRefreshLayout;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.familyOnlineRefreshLayout);
        if (r5 == null) goto L15;
        r0 = R.id.familyOnlineStatus;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.familyOnlineStatus);
        if (r6 == null) goto L15;
        r0 = R.id.familyOnlineStatusRv;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.familyOnlineStatusRv);
        if (r7 == null) goto L15;
        r0 = R.id.toolBar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r9, R.id.toolBar);
        if (r8 == null) goto L15;
        return new a((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.activity_my_family_member_online, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
