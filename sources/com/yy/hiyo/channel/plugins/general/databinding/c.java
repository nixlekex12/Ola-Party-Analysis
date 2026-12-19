package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYRecyclerView c;

    private c(@NonNull View r1, @NonNull YYFrameLayout r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c a(@NonNull View r3) {
        int r0 = R.id.dragLayout;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r3, R.id.dragLayout);
        if (r1 == null) goto L9;
        r0 = R.id.rvList;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.rvList);
        if (r2 == null) goto L9;
        return new c(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.general_online_bar_layout, r2);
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
