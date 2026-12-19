package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SimpleTitleBar d;

    private e1(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYRecyclerView r3, @NonNull SimpleTitleBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static e1 a(@NonNull View r4) {
        int r0 = R.id.divider_line;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r4, R.id.divider_line);
        if (r1 == null) goto L11;
        r0 = R.id.rv_list;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rv_list);
        if (r2 == null) goto L11;
        r0 = R.id.title_bar;
        SimpleTitleBar r3 = (SimpleTitleBar) androidx.viewbinding.b.a(r4, R.id.title_bar);
        if (r3 == null) goto L11;
        return new e1((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_window_active_friends, r3, false);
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
