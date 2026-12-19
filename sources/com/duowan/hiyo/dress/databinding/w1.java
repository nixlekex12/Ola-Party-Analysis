package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class w1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final CommonStatusLayout f;

    private w1(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull YYTextView r4, @NonNull CommonStatusLayout r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static w1 a(@NonNull View r8) {
        int r0 = R.id.recyclerView;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.recyclerView);
        if (r4 == null) goto L13;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.refreshLayout);
        if (r5 == null) goto L13;
        r0 = R.id.shopping_history_title_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.shopping_history_title_tv);
        if (r6 == null) goto L13;
        r0 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.statusLayout);
        if (r7 == null) goto L13;
        return new w1((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_shopping_history, r3, false);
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
