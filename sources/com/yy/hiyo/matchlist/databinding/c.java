package com.yy.hiyo.matchlist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RoundImageView k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYSvgaImageView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYConstraintLayout t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYConstraintLayout x;

    @NonNull
    public final YYConstraintLayout y;

    @NonNull
    public final YYView z;

    private c(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull Guideline r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11, @NonNull RoundImageView r12, @NonNull YYConstraintLayout r13, @NonNull YYTextView r14, @NonNull YYSvgaImageView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYConstraintLayout r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYConstraintLayout r25, @NonNull YYConstraintLayout r26, @NonNull YYView r27) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
        this.z = r27;
    }

    @NonNull
    public static c a(@NonNull View r29) {
        int r1 = R.id.backIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.backIv);
        if (r5 == null) goto L51;
        r1 = R.id.beMatchAvatarIv;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r29, R.id.beMatchAvatarIv);
        if (r6 == null) goto L51;
        r1 = R.id.beMatchNickTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.beMatchNickTv);
        if (r7 == null) goto L51;
        r1 = R.id.freeContent;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.freeContent);
        if (r8 == null) goto L51;
        r1 = R.id.freeCount;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.freeCount);
        if (r9 == null) goto L51;
        r1 = R.id.guideline;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r29, R.id.guideline);
        if (r10 == null) goto L51;
        r1 = R.id.ivFilterBtn;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.ivFilterBtn);
        if (r11 == null) goto L51;
        r1 = R.id.matchAndTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.matchAndTv);
        if (r12 == null) goto L51;
        r1 = R.id.matchAvatarIv;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r29, R.id.matchAvatarIv);
        if (r13 == null) goto L51;
        r1 = R.id.matchInfoLy;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.matchInfoLy);
        if (r14 == null) goto L51;
        r1 = R.id.matchNickTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.matchNickTv);
        if (r15 == null) goto L51;
        r1 = R.id.matchSvga;
        YYSvgaImageView r16 = (YYSvgaImageView) androidx.viewbinding.b.a(r29, R.id.matchSvga);
        if (r16 == null) goto L51;
        r1 = R.id.matchTip;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.matchTip);
        if (r17 == null) goto L51;
        r1 = R.id.matchTitle;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.matchTitle);
        if (r18 == null) goto L51;
        r1 = R.id.midV;
        YYView r19 = (YYView) androidx.viewbinding.b.a(r29, R.id.midV);
        if (r19 == null) goto L51;
        r1 = R.id.nearByPacksContent;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.nearByPacksContent);
        if (r20 == null) goto L51;
        r1 = R.id.nearByPacksCount;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.nearByPacksCount);
        if (r21 == null) goto L51;
        r1 = R.id.nearbyTipLy;
        YYConstraintLayout r22 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.nearbyTipLy);
        if (r22 == null) goto L51;
        r1 = R.id.newMatchInfoTv;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.newMatchInfoTv);
        if (r23 == null) goto L51;
        r1 = R.id.packsContent;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.packsContent);
        if (r24 == null) goto L51;
        r1 = R.id.packsCount;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.packsCount);
        if (r25 == null) goto L51;
        YYConstraintLayout r26 = (YYConstraintLayout) r29;
        r1 = R.id.soulTipLy;
        YYConstraintLayout r27 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.soulTipLy);
        if (r27 == null) goto L51;
        r1 = R.id.tipBg;
        YYView r28 = (YYView) androidx.viewbinding.b.a(r29, R.id.tipBg);
        if (r28 == null) goto L51;
        return new c(r26, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r29.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_match_list_window, r3, false);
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
