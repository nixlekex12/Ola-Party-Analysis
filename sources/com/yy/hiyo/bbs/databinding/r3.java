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

/* JADX INFO: loaded from: classes6.dex */
public final class r3 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final SimpleTitleBar f;

    private r3(@NonNull YYLinearLayout r1, @NonNull SmartRefreshLayout r2, @NonNull CommonStatusLayout r3, @NonNull YYRecyclerView r4, @NonNull SimpleTitleBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static r3 a(@NonNull View r8) {
        int r0 = R.id.lyRefreshLayout;
        SmartRefreshLayout r4 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.lyRefreshLayout);
        if (r4 == null) goto L13;
        r0 = R.id.lyStatusLayout;
        CommonStatusLayout r5 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.lyStatusLayout);
        if (r5 == null) goto L13;
        r0 = R.id.notice_list;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.notice_list);
        if (r6 == null) goto L13;
        r0 = R.id.stb_title;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.stb_title);
        if (r7 == null) goto L13;
        return new r3((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static r3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_suggest_user_page, r3, false);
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
