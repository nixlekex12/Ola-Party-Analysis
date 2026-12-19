package com.yy.hiyo.tools.revenue.databinding;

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
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.tools.revenue.point.ui.PkPointGiftResultView;
import com.yy.hiyo.tools.revenue.point.ui.PkPointRingView;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final PkPointRingView h;

    @NonNull
    public final PkPointGiftResultView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYSvgaImageView k;

    private d0(@NonNull YYConstraintLayout r1, @NonNull YYSvgaImageView r2, @NonNull Guideline r3, @NonNull YYSvgaImageView r4, @NonNull RecycleImageView r5, @NonNull YYSvgaImageView r6, @NonNull PkPointRingView r7, @NonNull PkPointGiftResultView r8, @NonNull YYTextView r9, @NonNull YYSvgaImageView r10) {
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
    }

    @NonNull
    public static d0 a(@NonNull View r13) {
        int r0 = R.id.boxGuideSvga;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.boxGuideSvga);
        if (r4 == null) goto L23;
        r0 = R.id.boxGuideline;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r13, R.id.boxGuideline);
        if (r5 == null) goto L23;
        r0 = R.id.boxSvga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.boxSvga);
        if (r6 == null) goto L23;
        r0 = R.id.closeBtn;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.closeBtn);
        if (r7 == null) goto L23;
        r0 = R.id.grabBtn;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.grabBtn);
        if (r8 == null) goto L23;
        r0 = R.id.ringView;
        PkPointRingView r9 = (PkPointRingView) androidx.viewbinding.b.a(r13, R.id.ringView);
        if (r9 == null) goto L23;
        r0 = R.id.spoilGiftContainer;
        PkPointGiftResultView r10 = (PkPointGiftResultView) androidx.viewbinding.b.a(r13, R.id.spoilGiftContainer);
        if (r10 == null) goto L23;
        r0 = R.id.vipName;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.vipName);
        if (r11 == null) goto L23;
        r0 = R.id.vipSvga;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.vipSvga);
        if (r12 == null) goto L23;
        return new d0((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pk_point_spoil, r3, false);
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
