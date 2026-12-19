package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.textview.MarqueeTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final MarqueeTextView h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private h(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull RecycleImageView r3, @NonNull CircleImageView r4, @NonNull YYView r5, @NonNull RoundImageView r6, @NonNull MarqueeTextView r7, @NonNull RoundImageView r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
    public static h a(@NonNull View r18) {
        int r1 = R.id.actionArea;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.actionArea);
        if (r5 == null) goto L31;
        r1 = R.id.arrowIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.arrowIv);
        if (r6 == null) goto L31;
        r1 = R.id.avatarIv;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.avatarIv);
        if (r7 == null) goto L31;
        r1 = R.id.divider;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r18, R.id.divider);
        if (r8 == null) goto L31;
        r1 = R.id.gameIconIv;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r18, R.id.gameIconIv);
        if (r9 == null) goto L31;
        r1 = R.id.gameNameTv;
        MarqueeTextView r10 = (MarqueeTextView) androidx.viewbinding.b.a(r18, R.id.gameNameTv);
        if (r10 == null) goto L31;
        r1 = R.id.medalIv;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r18, R.id.medalIv);
        if (r11 == null) goto L31;
        r1 = R.id.nickTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.nickTv);
        if (r12 == null) goto L31;
        r1 = R.id.sexIv;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.sexIv);
        if (r13 == null) goto L31;
        r1 = R.id.timeTitleTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.timeTitleTv);
        if (r14 == null) goto L31;
        r1 = R.id.timeTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.timeTv);
        if (r15 == null) goto L31;
        r1 = R.id.winTitleTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.winTitleTv);
        if (r16 == null) goto L31;
        r1 = R.id.winTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.winTv);
        if (r17 == null) goto L31;
        return new h((YYConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_discover_game, r3, false);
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
