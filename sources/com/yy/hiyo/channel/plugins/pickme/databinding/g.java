package com.yy.hiyo.channel.plugins.pickme.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    private g(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static g a(@NonNull View r3) {
        int r0 = R.id.cpUserListEmptyViewLy;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.cpUserListEmptyViewLy);
        if (r1 == null) goto L9;
        r0 = R.id.cpUserListViewLy;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.cpUserListViewLy);
        if (r2 == null) goto L9;
        return new g((ConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_pick_me_cp_user_list, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
