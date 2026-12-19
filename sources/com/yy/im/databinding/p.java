package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes9.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    private p(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static p a(@NonNull View r2) {
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r2, R.id.mRecyclerView);
        if (r1 == null) goto L7;
        return new p((YYLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.mRecyclerView)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bottom_menu_view, r3, false);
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
