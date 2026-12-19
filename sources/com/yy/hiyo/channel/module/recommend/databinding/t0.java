package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.module.recommend.v6.widget.NoTouchMaxHeightRecyclerView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final NoTouchMaxHeightRecyclerView d;

    @NonNull
    public final YYTextView f;

    private t0(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull NoTouchMaxHeightRecyclerView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static t0 a(@NonNull View r8) {
        int r0 = R.id.ivBackground;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r8, R.id.ivBackground);
        if (r4 == null) goto L13;
        r0 = R.id.ivMoreArrow;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.ivMoreArrow);
        if (r5 == null) goto L13;
        r0 = R.id.rvList;
        NoTouchMaxHeightRecyclerView r6 = (NoTouchMaxHeightRecyclerView) androidx.viewbinding.b.a(r8, R.id.rvList);
        if (r6 == null) goto L13;
        r0 = R.id.tvGroupName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvGroupName);
        if (r7 == null) goto L13;
        return new t0((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_group_style_8, r3, false);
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
