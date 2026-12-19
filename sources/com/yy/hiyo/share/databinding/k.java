package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.widget.AZSidebar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final AZSidebar c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final SimpleTitleBar f;

    private k(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull AZSidebar r3, @NonNull CommonStatusLayout r4, @NonNull SimpleTitleBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static k a(@NonNull View r8) {
        int r0 = R.id.friendListView;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.friendListView);
        if (r4 == null) goto L13;
        r0 = R.id.slideBarView;
        AZSidebar r5 = (AZSidebar) androidx.viewbinding.b.a(r8, R.id.slideBarView);
        if (r5 == null) goto L13;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.statusLayout);
        if (r6 == null) goto L13;
        r0 = R.id.topBarView;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.topBarView);
        if (r7 == null) goto L13;
        return new k((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_select_friends, r3, false);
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
