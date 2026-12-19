package com.yy.hiyo.plugintools.databinding;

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
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final Guideline l;

    @NonNull
    public final Guideline m;

    @NonNull
    public final Guideline n;

    @NonNull
    public final YYConstraintLayout o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final RecycleImageView s;

    @NonNull
    public final YYRecyclerView t;

    @NonNull
    public final YYConstraintLayout u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final RecycleImageView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYTextView z;

    private a(@NonNull YYConstraintLayout r3, @NonNull YYConstraintLayout r4, @NonNull RecycleImageView r5, @NonNull YYView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull RecycleImageView r9, @NonNull YYTextView r10, @NonNull RecycleImageView r11, @NonNull YYTextView r12, @NonNull Guideline r13, @NonNull Guideline r14, @NonNull Guideline r15, @NonNull YYConstraintLayout r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull RecycleImageView r20, @NonNull YYRecyclerView r21, @NonNull YYConstraintLayout r22, @NonNull YYTextView r23, @NonNull RecycleImageView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull YYTextView r27) {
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
    public static a a(@NonNull View r29) {
        int r1 = R.id.audiencePanel;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.audiencePanel);
        if (r5 == null) goto L53;
        r1 = R.id.backIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.backIv);
        if (r6 == null) goto L53;
        r1 = R.id.bgPanelBottom;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r29, R.id.bgPanelBottom);
        if (r7 == null) goto L53;
        r1 = R.id.bigBg;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.bigBg);
        if (r8 == null) goto L53;
        r1 = R.id.bombTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.bombTv);
        if (r9 == null) goto L53;
        r1 = R.id.endBg;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.endBg);
        if (r10 == null) goto L53;
        r1 = R.id.endBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.endBtn);
        if (r11 == null) goto L53;
        r1 = R.id.endIcon;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.endIcon);
        if (r12 == null) goto L53;
        r1 = R.id.groupTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.groupTv);
        if (r13 == null) goto L53;
        r1 = R.id.guideline;
        Guideline r14 = (Guideline) androidx.viewbinding.b.a(r29, R.id.guideline);
        if (r14 == null) goto L53;
        r1 = R.id.guideline1;
        Guideline r15 = (Guideline) androidx.viewbinding.b.a(r29, R.id.guideline1);
        if (r15 == null) goto L53;
        r1 = R.id.horizontalLine;
        Guideline r16 = (Guideline) androidx.viewbinding.b.a(r29, R.id.horizontalLine);
        if (r16 == null) goto L53;
        r1 = R.id.managerPanel;
        YYConstraintLayout r17 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.managerPanel);
        if (r17 == null) goto L53;
        r1 = R.id.openSelectBtn;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.openSelectBtn);
        if (r18 == null) goto L53;
        r1 = R.id.publishTv;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.publishTv);
        if (r19 == null) goto L53;
        r1 = R.id.rangeTv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.rangeTv);
        if (r20 == null) goto L53;
        r1 = R.id.rankBtn;
        RecycleImageView r21 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.rankBtn);
        if (r21 == null) goto L53;
        r1 = R.id.seatListRv;
        YYRecyclerView r22 = (YYRecyclerView) androidx.viewbinding.b.a(r29, R.id.seatListRv);
        if (r22 == null) goto L53;
        r1 = R.id.selectSeatPanel;
        YYConstraintLayout r23 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.selectSeatPanel);
        if (r23 == null) goto L53;
        r1 = R.id.skipTv;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.skipTv);
        if (r24 == null) goto L53;
        r1 = R.id.smallBg;
        RecycleImageView r25 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.smallBg);
        if (r25 == null) goto L53;
        r1 = R.id.subTitleTv;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.subTitleTv);
        if (r26 == null) goto L53;
        r1 = R.id.titleTv;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.titleTv);
        if (r27 == null) goto L53;
        r1 = R.id.wordTitleTv;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.wordTitleTv);
        if (r28 == null) goto L53;
        return new a((YYConstraintLayout) r29, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    L53:
        throw new NullPointerException("Missing required view with ID: ".concat(r29.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bomb_playing_panel, r3, false);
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
