package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final SimpleTitleBar g;

    @NonNull
    public final YYTextView h;

    private k1(@NonNull YYLinearLayout r1, @NonNull YYLinearLayout r2, @NonNull YYRecyclerView r3, @NonNull YYLinearLayout r4, @NonNull CommonStatusLayout r5, @NonNull SimpleTitleBar r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static k1 a(@NonNull View r10) {
        int r0 = R.id.no_data_layout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.no_data_layout);
        if (r4 == null) goto L15;
        r0 = R.id.recycler_view;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.recycler_view);
        if (r5 == null) goto L15;
        YYLinearLayout r6 = (YYLinearLayout) r10;
        r0 = R.id.status_layout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.status_layout);
        if (r7 == null) goto L15;
        r0 = R.id.title_bar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r10, R.id.title_bar);
        if (r8 == null) goto L15;
        r0 = R.id.tv_no_data_btn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_no_data_btn);
        if (r9 == null) goto L15;
        return new k1(r6, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_who_has_seen_me_list_page, r3, false);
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
