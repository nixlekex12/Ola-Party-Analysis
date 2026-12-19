package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final YYRecyclerView c;

    private b(@NonNull View r1, @NonNull SmartRefreshLayout r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static b a(@NonNull View r3) {
        int r0 = R.id.groupChatLayout;
        SmartRefreshLayout r1 = (SmartRefreshLayout) androidx.viewbinding.b.a(r3, R.id.groupChatLayout);
        if (r1 == null) goto L9;
        r0 = R.id.groupChatStatusRv;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.groupChatStatusRv);
        if (r2 == null) goto L9;
        return new b(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_discovery_group_chat_page, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
