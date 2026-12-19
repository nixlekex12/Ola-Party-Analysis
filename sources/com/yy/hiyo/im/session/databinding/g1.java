package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SimpleTitleBar d;

    private g1(@NonNull YYConstraintLayout r1, @NonNull CommonStatusLayout r2, @NonNull YYRecyclerView r3, @NonNull SimpleTitleBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static g1 a(@NonNull View r4) {
        int r0 = R.id.loading_status;
        CommonStatusLayout r1 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.loading_status);
        if (r1 == null) goto L11;
        r0 = R.id.recycler_view;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.recycler_view);
        if (r2 == null) goto L11;
        r0 = R.id.title_bar;
        SimpleTitleBar r3 = (SimpleTitleBar) androidx.viewbinding.b.a(r4, R.id.title_bar);
        if (r3 == null) goto L11;
        return new g1((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_game_history_session_page, r3, false);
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
