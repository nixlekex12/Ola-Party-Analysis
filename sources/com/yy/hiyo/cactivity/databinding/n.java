package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final m d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final SmartRefreshLayout i;

    @NonNull
    public final SimpleTitleBar j;

    @NonNull
    public final YYTextView k;

    private n(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYConstraintLayout r3, @NonNull m r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYRecyclerView r7, @NonNull SmartRefreshLayout r8, @NonNull SimpleTitleBar r9, @NonNull YYTextView r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static n a(@NonNull View r13) {
        int r0 = R.id.btnCreate;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r13, R.id.btnCreate);
        if (r4 == null) goto L23;
        r0 = R.id.createLayout;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.createLayout);
        if (r5 == null) goto L23;
        r0 = R.id.emptyLayout;
        View r1 = androidx.viewbinding.b.a(r13, R.id.emptyLayout);
        if (r1 == null) goto L23;
        m r6 = m.a(r1);
        r0 = R.id.ivCreatePre;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivCreatePre);
        if (r7 == null) goto L23;
        r0 = R.id.iv_help;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iv_help);
        if (r8 == null) goto L23;
        r0 = R.id.recyclerView;
        YYRecyclerView r9 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.recyclerView);
        if (r9 == null) goto L23;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r10 = (SmartRefreshLayout) androidx.viewbinding.b.a(r13, R.id.refreshLayout);
        if (r10 == null) goto L23;
        r0 = R.id.title_bar;
        SimpleTitleBar r11 = (SimpleTitleBar) androidx.viewbinding.b.a(r13, R.id.title_bar);
        if (r11 == null) goto L23;
        r0 = R.id.tvCreate;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvCreate);
        if (r12 == null) goto L23;
        return new n((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_activity_list_window, r3, false);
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
