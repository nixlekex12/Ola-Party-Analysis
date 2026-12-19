package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYTextView g;

    private k(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYRecyclerView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static k a(@NonNull View r9) {
        int r0 = R.id.guideline;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r9, R.id.guideline);
        if (r4 == null) goto L15;
        r0 = R.id.ivGroupIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.ivGroupIcon);
        if (r5 == null) goto L15;
        r0 = R.id.ivMoreArrow;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.ivMoreArrow);
        if (r6 == null) goto L15;
        r0 = R.id.rvList;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rvList);
        if (r7 == null) goto L15;
        r0 = R.id.tvGroupName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvGroupName);
        if (r8 == null) goto L15;
        return new k((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_group_multi_video_room, r3, false);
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
