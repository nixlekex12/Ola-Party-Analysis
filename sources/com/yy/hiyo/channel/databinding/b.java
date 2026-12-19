package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYRecyclerView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private b(@NonNull YYLinearLayout r1, @NonNull CircleImageView r2, @NonNull YYFrameLayout r3, @NonNull YYFrameLayout r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull YYLinearLayout r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull YYRecyclerView r10, @NonNull YYTextView r11, @NonNull YYRecyclerView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static b a(@NonNull View r18) {
        int r1 = R.id.avatarIv;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.avatarIv);
        if (r5 == null) goto L31;
        r1 = R.id.avatarLayout;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.avatarLayout);
        if (r6 == null) goto L31;
        r1 = R.id.avatarLevelIconLayout;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.avatarLevelIconLayout);
        if (r7 == null) goto L31;
        r1 = R.id.bigLevelIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.bigLevelIcon);
        if (r8 == null) goto L31;
        r1 = R.id.closeIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.closeIv);
        if (r9 == null) goto L31;
        r1 = R.id.congratulationsLayout;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.congratulationsLayout);
        if (r10 == null) goto L31;
        r1 = R.id.levelIcon;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.levelIcon);
        if (r11 == null) goto L31;
        r1 = R.id.lightIv;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.lightIv);
        if (r12 == null) goto L31;
        r1 = R.id.nextRewardListRecyclerView;
        YYRecyclerView r13 = (YYRecyclerView) androidx.viewbinding.b.a(r18, R.id.nextRewardListRecyclerView);
        if (r13 == null) goto L31;
        r1 = R.id.nextRewardTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.nextRewardTv);
        if (r14 == null) goto L31;
        r1 = R.id.rewardListRecyclerView;
        YYRecyclerView r15 = (YYRecyclerView) androidx.viewbinding.b.a(r18, R.id.rewardListRecyclerView);
        if (r15 == null) goto L31;
        r1 = R.id.rewardTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.rewardTv);
        if (r16 == null) goto L31;
        r1 = R.id.upgradeLevelTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.upgradeLevelTv);
        if (r17 == null) goto L31;
        return new b((YYLinearLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.anchor_level_upgrade, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
