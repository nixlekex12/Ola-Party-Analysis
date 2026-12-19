package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private e(@NonNull ConstraintLayout r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull YYView r4, @NonNull CircleImageView r5, @NonNull YYImageView r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static e a(@NonNull View r17) {
        int r1 = R.id.bgView;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.bgView);
        if (r5 == null) goto L29;
        r1 = R.id.closeBtn;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.closeBtn);
        if (r6 == null) goto L29;
        r1 = R.id.labelBg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r17, R.id.labelBg);
        if (r7 == null) goto L29;
        r1 = R.id.leftAvatar;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.leftAvatar);
        if (r8 == null) goto L29;
        r1 = R.id.leftLabelImg;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.leftLabelImg);
        if (r9 == null) goto L29;
        r1 = R.id.point1;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r17, R.id.point1);
        if (r10 == null) goto L29;
        r1 = R.id.point2;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r17, R.id.point2);
        if (r11 == null) goto L29;
        r1 = R.id.tvContent1;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvContent1);
        if (r12 == null) goto L29;
        r1 = R.id.tvContent2;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvContent2);
        if (r13 == null) goto L29;
        r1 = R.id.tvLabel;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvLabel);
        if (r14 == null) goto L29;
        r1 = R.id.tvName;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvName);
        if (r15 == null) goto L29;
        r1 = R.id.tvTime;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvTime);
        if (r16 == null) goto L29;
        return new e((ConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ai_cim_detail_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
