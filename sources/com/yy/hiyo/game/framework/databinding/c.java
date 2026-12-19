package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final com.yy.appbase.databinding.d b;

    @NonNull
    public final YYRecyclerView c;

    private c(@NonNull YYFrameLayout r1, @NonNull com.yy.appbase.databinding.d r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c a(@NonNull View r3) {
        int r0 = R.id.layoutError;
        View r1 = androidx.viewbinding.b.a(r3, R.id.layoutError);
        if (r1 == null) goto L10;
        com.yy.appbase.databinding.d r2 = com.yy.appbase.databinding.d.a(r1);
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.rv);
        if (r4 != null) goto L7;
        r0 = R.id.rv;
        goto L10
    L7:
        return new c((YYFrameLayout) r3, r2, r4);
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_only_recycleview, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
