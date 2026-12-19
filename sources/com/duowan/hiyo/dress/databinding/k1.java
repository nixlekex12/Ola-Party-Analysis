package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.duowan.hiyo.dress.innner.business.mall.panels.DressMallLayout;
import com.duowan.hiyo.dress.innner.business.mall.widget.FixBuyBtn;
import com.duowan.hiyo.dress.innner.business.page.toolbar.DressOperateLayout;
import com.duowan.hiyo.dress.innner.business.page.toolbar.DressProductDetailLayout;
import com.duowan.hiyo.dress.innner.widget.DressCurrencyLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes2.dex */
public final class k1 implements androidx.viewbinding.a {

    @NonNull
    public final Guideline A;

    @NonNull
    public final YYView B;

    @NonNull
    public final YYImageView C;

    @NonNull
    public final YYImageView D;

    @NonNull
    public final YYTextView E;

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final FixBuyBtn c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYSvgaImageView m;

    @NonNull
    public final DressCurrencyLayout n;

    @NonNull
    public final YYPlaceHolderView o;

    @NonNull
    public final YYConstraintLayout p;

    @NonNull
    public final YYConstraintLayout q;

    @NonNull
    public final YYConstraintLayout r;

    @NonNull
    public final YYConstraintLayout s;

    @NonNull
    public final YYConstraintLayout t;

    @NonNull
    public final YYImageView u;

    @NonNull
    public final DressMallLayout v;

    @NonNull
    public final YYProgressBar w;

    @NonNull
    public final YYLinearLayout x;

    @NonNull
    public final DressOperateLayout y;

    @NonNull
    public final DressProductDetailLayout z;

    private k1(@NonNull View r3, @NonNull YYPlaceHolderView r4, @NonNull FixBuyBtn r5, @NonNull YYTextView r6, @NonNull YYView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYImageView r10, @NonNull YYView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull YYSvgaImageView r14, @NonNull DressCurrencyLayout r15, @NonNull YYPlaceHolderView r16, @NonNull YYConstraintLayout r17, @NonNull YYConstraintLayout r18, @NonNull YYConstraintLayout r19, @NonNull YYConstraintLayout r20, @NonNull YYConstraintLayout r21, @NonNull YYImageView r22, @NonNull DressMallLayout r23, @NonNull YYProgressBar r24, @NonNull YYLinearLayout r25, @NonNull DressOperateLayout r26, @NonNull DressProductDetailLayout r27, @NonNull Guideline r28, @NonNull YYView r29, @NonNull YYImageView r30, @NonNull YYImageView r31, @NonNull YYTextView r32) {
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
        this.A = r28;
        this.B = r29;
        this.C = r30;
        this.D = r31;
        this.E = r32;
    }

    @NonNull
    public static k1 a(@NonNull View r32) {
        int r0 = R.id.activityHolder;
        YYPlaceHolderView r2 = (YYPlaceHolderView) androidx.viewbinding.b.a(r32, R.id.activityHolder);
        if (r2 == null) goto L63;
        r0 = R.id.btnSave;
        FixBuyBtn r3 = (FixBuyBtn) androidx.viewbinding.b.a(r32, R.id.btnSave);
        if (r3 == null) goto L63;
        r0 = R.id.buyRed;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r32, R.id.buyRed);
        if (r4 == null) goto L63;
        r0 = R.id.categoryBg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r32, R.id.categoryBg);
        if (r5 == null) goto L63;
        r0 = R.id.categoryCloth;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.categoryCloth);
        if (r6 == null) goto L63;
        r0 = R.id.categoryFaceEdit;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.categoryFaceEdit);
        if (r7 == null) goto L63;
        r0 = R.id.categoryFaceEditGuide;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.categoryFaceEditGuide);
        if (r8 == null) goto L63;
        r0 = R.id.categoryFaceEditLine;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r32, R.id.categoryFaceEditLine);
        if (r9 == null) goto L63;
        r0 = R.id.categoryMakeup;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.categoryMakeup);
        if (r10 == null) goto L63;
        r0 = R.id.categoryMount;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.categoryMount);
        if (r11 == null) goto L63;
        r0 = R.id.collect_success;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r32, R.id.collect_success);
        if (r12 == null) goto L63;
        r0 = R.id.currencyLayout;
        DressCurrencyLayout r13 = (DressCurrencyLayout) androidx.viewbinding.b.a(r32, R.id.currencyLayout);
        if (r13 == null) goto L63;
        r0 = R.id.dressFaceContainer;
        YYPlaceHolderView r14 = (YYPlaceHolderView) androidx.viewbinding.b.a(r32, R.id.dressFaceContainer);
        if (r14 == null) goto L63;
        r0 = R.id.dressMallBottomContainer;
        YYConstraintLayout r15 = (YYConstraintLayout) androidx.viewbinding.b.a(r32, R.id.dressMallBottomContainer);
        if (r15 == null) goto L63;
        r0 = R.id.dressMallContainer;
        YYConstraintLayout r16 = (YYConstraintLayout) androidx.viewbinding.b.a(r32, R.id.dressMallContainer);
        if (r16 == null) goto L63;
        r0 = R.id.dressMallEndContainer;
        YYConstraintLayout r17 = (YYConstraintLayout) androidx.viewbinding.b.a(r32, R.id.dressMallEndContainer);
        if (r17 == null) goto L63;
        r0 = R.id.dressMallStartContainer;
        YYConstraintLayout r18 = (YYConstraintLayout) androidx.viewbinding.b.a(r32, R.id.dressMallStartContainer);
        if (r18 == null) goto L63;
        r0 = R.id.dressMallTopContainer;
        YYConstraintLayout r19 = (YYConstraintLayout) androidx.viewbinding.b.a(r32, R.id.dressMallTopContainer);
        if (r19 == null) goto L63;
        r0 = R.id.iconBack;
        YYImageView r20 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.iconBack);
        if (r20 == null) goto L63;
        r0 = R.id.layoutDressMall;
        DressMallLayout r21 = (DressMallLayout) androidx.viewbinding.b.a(r32, R.id.layoutDressMall);
        if (r21 == null) goto L63;
        r0 = R.id.loadingProgress;
        YYProgressBar r22 = (YYProgressBar) androidx.viewbinding.b.a(r32, R.id.loadingProgress);
        if (r22 == null) goto L63;
        r0 = R.id.lySuccessToast;
        YYLinearLayout r23 = (YYLinearLayout) androidx.viewbinding.b.a(r32, R.id.lySuccessToast);
        if (r23 == null) goto L63;
        r0 = R.id.operateLayout;
        DressOperateLayout r24 = (DressOperateLayout) androidx.viewbinding.b.a(r32, R.id.operateLayout);
        if (r24 == null) goto L63;
        r0 = R.id.productDetailLayout;
        DressProductDetailLayout r25 = (DressProductDetailLayout) androidx.viewbinding.b.a(r32, R.id.productDetailLayout);
        if (r25 == null) goto L63;
        r0 = R.id.redPointLine;
        Guideline r26 = (Guideline) androidx.viewbinding.b.a(r32, R.id.redPointLine);
        if (r26 == null) goto L63;
        r0 = R.id.redPointView;
        YYView r27 = (YYView) androidx.viewbinding.b.a(r32, R.id.redPointView);
        if (r27 == null) goto L63;
        r0 = R.id.settingIv;
        YYImageView r28 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.settingIv);
        if (r28 == null) goto L63;
        r0 = R.id.toastIcon;
        YYImageView r29 = (YYImageView) androidx.viewbinding.b.a(r32, R.id.toastIcon);
        if (r29 == null) goto L63;
        r0 = R.id.toastMsg;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r32, R.id.toastMsg);
        if (r30 == null) goto L63;
        return new k1(r32, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30);
    L63:
        throw new NullPointerException("Missing required view with ID: ".concat(r32.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_page, r2);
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
