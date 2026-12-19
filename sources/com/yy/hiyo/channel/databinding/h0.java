package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final SimpleTitleBar d;

    @NonNull
    public final YYTextView f;

    private h0(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull SimpleTitleBar r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h0 a(@NonNull View r8) {
        int r0 = R.id.recycler_view;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.recycler_view);
        if (r4 == null) goto L13;
        r0 = R.id.smart_refresh_layout;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.smart_refresh_layout);
        if (r5 == null) goto L13;
        r0 = R.id.stb;
        SimpleTitleBar r6 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.stb);
        if (r6 == null) goto L13;
        r0 = R.id.tv_channel_notice_null;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_channel_notice_null);
        if (r7 == null) goto L13;
        return new h0((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_channel_notice_page_new, r3, false);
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
