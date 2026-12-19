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

/* JADX INFO: loaded from: classes7.dex */
public final class s0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final NoTouchMaxHeightRecyclerView c;

    @NonNull
    public final YYTextView d;

    private s0(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull NoTouchMaxHeightRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static s0 a(@NonNull View r4) {
        int r0 = R.id.ivMoreArrow;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.ivMoreArrow);
        if (r1 == null) goto L11;
        r0 = R.id.rvList;
        NoTouchMaxHeightRecyclerView r2 = (NoTouchMaxHeightRecyclerView) androidx.viewbinding.b.a(r4, R.id.rvList);
        if (r2 == null) goto L11;
        r0 = R.id.tvGroupName;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvGroupName);
        if (r3 == null) goto L11;
        return new s0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_group_friend_broadcast, r3, false);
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
