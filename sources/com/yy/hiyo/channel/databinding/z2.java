package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class z2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYRecyclerView g;

    private z2(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYRecyclerView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static z2 a(@NonNull View r9) {
        int r0 = R.id.close;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.close);
        if (r4 == null) goto L15;
        r0 = R.id.satisfied_barrier;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.satisfied_barrier);
        if (r5 == null) goto L15;
        r0 = R.id.tvTip;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTip);
        if (r6 == null) goto L15;
        r0 = R.id.tvTipLong;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTipLong);
        if (r7 == null) goto L15;
        r0 = R.id.unsatisfied_barrier;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.unsatisfied_barrier);
        if (r8 == null) goto L15;
        return new z2((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z2 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static z2 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_join_barrier_dialog, r3, false);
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
