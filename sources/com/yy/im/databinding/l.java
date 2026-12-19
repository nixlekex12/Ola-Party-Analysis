package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.FlowLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final FlowLayout h;

    @NonNull
    public final HeadFrameImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYView p;

    @NonNull
    public final YYView q;

    @NonNull
    public final YYView r;

    @NonNull
    public final YYView s;

    @NonNull
    public final YYImageView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYImageView z;

    private l(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull FlowLayout r9, @NonNull HeadFrameImageView r10, @NonNull YYView r11, @NonNull YYImageView r12, @NonNull YYTextView r13, @NonNull RecycleImageView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYView r17, @NonNull YYView r18, @NonNull YYView r19, @NonNull YYView r20, @NonNull YYImageView r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull YYImageView r27) {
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
    public static l a(@NonNull View r29) {
        int r1 = R.id.appealBg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r29, R.id.appealBg);
        if (r5 == null) goto L53;
        r1 = R.id.appealImg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.appealImg);
        if (r6 == null) goto L53;
        r1 = R.id.appealTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.appealTv);
        if (r7 == null) goto L53;
        r1 = R.id.bgDivideLine;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r29, R.id.bgDivideLine);
        if (r8 == null) goto L53;
        r1 = R.id.bgView;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r29, R.id.bgView);
        if (r9 == null) goto L53;
        r1 = R.id.flowLayoutTv;
        FlowLayout r10 = (FlowLayout) androidx.viewbinding.b.a(r29, R.id.flowLayoutTv);
        if (r10 == null) goto L53;
        r1 = R.id.headImg;
        HeadFrameImageView r11 = (HeadFrameImageView) androidx.viewbinding.b.a(r29, R.id.headImg);
        if (r11 == null) goto L53;
        r1 = R.id.locationBg;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r29, R.id.locationBg);
        if (r12 == null) goto L53;
        r1 = R.id.locationImg;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.locationImg);
        if (r13 == null) goto L53;
        r1 = R.id.locationTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.locationTv);
        if (r14 == null) goto L53;
        r1 = R.id.mangaPlanetIv;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.mangaPlanetIv);
        if (r15 == null) goto L53;
        r1 = R.id.mangaPlanetTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.mangaPlanetTv);
        if (r16 == null) goto L53;
        r1 = R.id.nickTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.nickTv);
        if (r17 == null) goto L53;
        r1 = R.id.pointView;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r29, R.id.pointView);
        if (r18 == null) goto L53;
        r1 = R.id.pointView1;
        YYView r19 = (YYView) androidx.viewbinding.b.a(r29, R.id.pointView1);
        if (r19 == null) goto L53;
        r1 = R.id.pointView2;
        YYView r20 = (YYView) androidx.viewbinding.b.a(r29, R.id.pointView2);
        if (r20 == null) goto L53;
        r1 = R.id.sexBg;
        YYView r21 = (YYView) androidx.viewbinding.b.a(r29, R.id.sexBg);
        if (r21 == null) goto L53;
        r1 = R.id.sexImg;
        YYImageView r22 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.sexImg);
        if (r22 == null) goto L53;
        r1 = R.id.sexTv;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.sexTv);
        if (r23 == null) goto L53;
        r1 = R.id.sourceTv;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.sourceTv);
        if (r24 == null) goto L53;
        r1 = R.id.tagContentTv;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tagContentTv);
        if (r25 == null) goto L53;
        r1 = R.id.tagContentTv1;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tagContentTv1);
        if (r26 == null) goto L53;
        r1 = R.id.tagContentTv2;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tagContentTv2);
        if (r27 == null) goto L53;
        r1 = R.id.tagView;
        YYImageView r28 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.tagView);
        if (r28 == null) goto L53;
        return new l((YYConstraintLayout) r29, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    L53:
        throw new NullPointerException("Missing required view with ID: ".concat(r29.getResources().getResourceName(r1)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_mt_profile_card_item, r3, false);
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
