package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.live.party.R;
import com.yy.hiyo.camera.album.views.Breadcrumbs;
import com.yy.hiyo.camera.album.views.FastScroller;
import com.yy.hiyo.camera.album.views.MyFloatingActionButton;
import com.yy.hiyo.camera.album.views.MyRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final Breadcrumbs b;

    @NonNull
    public final MyFloatingActionButton c;

    @NonNull
    public final MyFloatingActionButton d;

    @NonNull
    public final FastScroller f;

    @NonNull
    public final MyRecyclerView g;

    private h(@NonNull CoordinatorLayout r1, @NonNull Breadcrumbs r2, @NonNull MyFloatingActionButton r3, @NonNull MyFloatingActionButton r4, @NonNull FastScroller r5, @NonNull MyRecyclerView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static h a(@NonNull View r9) {
        int r0 = R.id.filepicker_breadcrumbs;
        Breadcrumbs r4 = (Breadcrumbs) androidx.viewbinding.b.a(r9, R.id.filepicker_breadcrumbs);
        if (r4 == null) goto L15;
        r0 = R.id.filepicker_fab;
        MyFloatingActionButton r5 = (MyFloatingActionButton) androidx.viewbinding.b.a(r9, R.id.filepicker_fab);
        if (r5 == null) goto L15;
        r0 = R.id.filepicker_fab_show_hidden;
        MyFloatingActionButton r6 = (MyFloatingActionButton) androidx.viewbinding.b.a(r9, R.id.filepicker_fab_show_hidden);
        if (r6 == null) goto L15;
        r0 = R.id.filepicker_fastscroller;
        FastScroller r7 = (FastScroller) androidx.viewbinding.b.a(r9, R.id.filepicker_fastscroller);
        if (r7 == null) goto L15;
        r0 = R.id.filepicker_list;
        MyRecyclerView r8 = (MyRecyclerView) androidx.viewbinding.b.a(r9, R.id.filepicker_list);
        if (r8 == null) goto L15;
        return new h((CoordinatorLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_filepicker, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
