package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final YYTextView n;

    private v(@NonNull View r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull CircleImageView r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull CircleImageView r7, @NonNull YYTextView r8, @NonNull RecycleImageView r9, @NonNull CircleImageView r10, @NonNull YYTextView r11, @NonNull RecycleImageView r12, @NonNull YYTextView r13) {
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
    public static v a(@NonNull View r15) {
        int r0 = R.id.backgroundIv;
        RoundImageView r2 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.backgroundIv);
        if (r2 == null) goto L29;
        r0 = R.id.firstRankAvatarFrameIv;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.firstRankAvatarFrameIv);
        if (r3 == null) goto L29;
        r0 = R.id.firstRankIv;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.firstRankIv);
        if (r4 == null) goto L29;
        r0 = R.id.firstRankNickTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.firstRankNickTv);
        if (r5 == null) goto L29;
        r0 = R.id.secondRankAvatarFrameIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.secondRankAvatarFrameIv);
        if (r6 == null) goto L29;
        r0 = R.id.secondRankIv;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.secondRankIv);
        if (r7 == null) goto L29;
        r0 = R.id.secondRankNickTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.secondRankNickTv);
        if (r8 == null) goto L29;
        r0 = R.id.thirdRankAvatarFrameIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.thirdRankAvatarFrameIv);
        if (r9 == null) goto L29;
        r0 = R.id.thirdRankIv;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.thirdRankIv);
        if (r10 == null) goto L29;
        r0 = R.id.thirdRankNickTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.thirdRankNickTv);
        if (r11 == null) goto L29;
        r0 = R.id.titleBgIv;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.titleBgIv);
        if (r12 == null) goto L29;
        r0 = R.id.titleTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.titleTv);
        if (r13 == null) goto L29;
        return new v(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_rank_list_item_v1, r2);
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
