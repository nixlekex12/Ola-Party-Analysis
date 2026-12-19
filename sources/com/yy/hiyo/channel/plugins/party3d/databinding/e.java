package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private e(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull YYConstraintLayout r6, @NonNull YYTextView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull YYTextView r10, @NonNull RecycleImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static e a(@NonNull View r15) {
        int r0 = R.id.acceptTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.acceptTv);
        if (r2 == null) goto L29;
        r0 = R.id.bgSvga;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.bgSvga);
        if (r3 == null) goto L29;
        r0 = R.id.emptyRewardTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.emptyRewardTv);
        if (r4 == null) goto L29;
        r0 = R.id.levelBgImg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.levelBgImg);
        if (r5 == null) goto L29;
        r0 = R.id.rewardContainer;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.rewardContainer);
        if (r6 == null) goto L29;
        r0 = R.id.rewardCountTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.rewardCountTv);
        if (r7 == null) goto L29;
        r0 = R.id.rewardImg;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.rewardImg);
        if (r8 == null) goto L29;
        r0 = R.id.rewardPriceImg;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.rewardPriceImg);
        if (r9 == null) goto L29;
        r0 = R.id.rewardPriceTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.rewardPriceTv);
        if (r10 == null) goto L29;
        r0 = R.id.rewardTagImg;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.rewardTagImg);
        if (r11 == null) goto L29;
        r0 = R.id.rewardTagTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.rewardTagTv);
        if (r12 == null) goto L29;
        r0 = R.id.titleTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.titleTv);
        if (r13 == null) goto L29;
        return new e(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_box_reward_view, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
