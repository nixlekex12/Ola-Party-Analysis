package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.duowan.hiyo.dress.innner.business.diy.ui.DiyOperateView;
import com.duowan.hiyo.dress.innner.widget.DressCurrencyLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final DressCurrencyLayout g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final DiyOperateView m;

    @NonNull
    public final YYView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    private w(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull RecycleImageView r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull DressCurrencyLayout r8, @NonNull Guideline r9, @NonNull YYImageView r10, @NonNull RecycleImageView r11, @NonNull YYView r12, @NonNull YYTextView r13, @NonNull DiyOperateView r14, @NonNull YYView r15, @NonNull YYImageView r16, @NonNull YYTextView r17, @NonNull YYTextView r18) {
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
    }

    @NonNull
    public static w a(@NonNull View r20) {
        int r1 = R.id.bgBottom;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r20, R.id.bgBottom);
        if (r5 == null) goto L35;
        r1 = R.id.colorImg;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.colorImg);
        if (r6 == null) goto L35;
        r1 = R.id.colorTouchArea;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r20, R.id.colorTouchArea);
        if (r7 == null) goto L35;
        r1 = R.id.colorTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.colorTv);
        if (r8 == null) goto L35;
        r1 = R.id.currencyLayout;
        DressCurrencyLayout r9 = (DressCurrencyLayout) androidx.viewbinding.b.a(r20, R.id.currencyLayout);
        if (r9 == null) goto L35;
        r1 = R.id.guideLine;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r20, R.id.guideLine);
        if (r10 == null) goto L35;
        r1 = R.id.iconBack;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.iconBack);
        if (r11 == null) goto L35;
        r1 = R.id.materialsImg;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.materialsImg);
        if (r12 == null) goto L35;
        r1 = R.id.materialsTouchArea;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r20, R.id.materialsTouchArea);
        if (r13 == null) goto L35;
        r1 = R.id.materialsTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.materialsTv);
        if (r14 == null) goto L35;
        r1 = R.id.operateView;
        DiyOperateView r15 = (DiyOperateView) androidx.viewbinding.b.a(r20, R.id.operateView);
        if (r15 == null) goto L35;
        r1 = R.id.uploadBg;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r20, R.id.uploadBg);
        if (r16 == null) goto L35;
        r1 = R.id.uploadCrystalImg;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.uploadCrystalImg);
        if (r17 == null) goto L35;
        r1 = R.id.uploadCrystalTv;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.uploadCrystalTv);
        if (r18 == null) goto L35;
        r1 = R.id.uploadTv;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.uploadTv);
        if (r19 == null) goto L35;
        return new w((YYConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_main_page, r3, false);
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
