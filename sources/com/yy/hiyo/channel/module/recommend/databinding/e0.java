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
public final class e0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final z c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    private e0(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull z r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static e0 a(@NonNull View r10) {
        int r0 = R.id.guideline;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r10, R.id.guideline);
        if (r4 == null) goto L17;
        r0 = R.id.icOfficial;
        View r1 = androidx.viewbinding.b.a(r10, R.id.icOfficial);
        if (r1 == null) goto L17;
        z r5 = z.a(r1);
        r0 = R.id.ivGroupIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.ivGroupIcon);
        if (r6 == null) goto L17;
        r0 = R.id.ivMoreArrow;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.ivMoreArrow);
        if (r7 == null) goto L17;
        r0 = R.id.rvList;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.rvList);
        if (r8 == null) goto L17;
        r0 = R.id.tvGroupName;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvGroupName);
        if (r9 == null) goto L17;
        return new e0((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_same_city, r3, false);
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
