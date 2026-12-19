package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    private q(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull RoundImageView r3, @NonNull RecycleImageView r4, @NonNull CircleImageView r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static q a(@NonNull View r10) {
        int r0 = R.id.descTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.descTv);
        if (r4 == null) goto L17;
        r0 = R.id.moduleBg;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.moduleBg);
        if (r5 == null) goto L17;
        r0 = R.id.moreIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.moreIv);
        if (r6 == null) goto L17;
        r0 = R.id.moreIvShadow;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.moreIvShadow);
        if (r7 == null) goto L17;
        r0 = R.id.recyclerView;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.recyclerView);
        if (r8 == null) goto L17;
        r0 = R.id.titleTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.titleTv);
        if (r9 == null) goto L17;
        return new q((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_group_style_4, r3, false);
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
