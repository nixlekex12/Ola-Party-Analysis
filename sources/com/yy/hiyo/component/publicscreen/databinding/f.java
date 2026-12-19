package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.module.main.game.NoTouchMaxHeightRecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final NoTouchMaxHeightRecyclerView d;

    private f(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull NoTouchMaxHeightRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static f a(@NonNull View r4) {
        int r0 = R.id.iconExpand;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.iconExpand);
        if (r1 == null) goto L11;
        r0 = R.id.muskView;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r4, R.id.muskView);
        if (r2 == null) goto L11;
        r0 = R.id.rvList;
        NoTouchMaxHeightRecyclerView r3 = (NoTouchMaxHeightRecyclerView) androidx.viewbinding.b.a(r4, R.id.rvList);
        if (r3 == null) goto L11;
        return new f((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_collapsed_pb_view, r3, false);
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
