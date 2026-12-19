package com.yy.hiyo.login.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final LinearLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final ConstraintLayout i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final h l;

    @NonNull
    public final TextView m;

    @NonNull
    public final AppCompatTextView n;

    @NonNull
    public final RoundImageView o;

    @NonNull
    public final AppCompatTextView p;

    private n(@NonNull LinearLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull RecycleImageView r5, @NonNull RoundImageView r6, @NonNull RecycleImageView r7, @NonNull ConstraintLayout r8, @NonNull TextView r9, @NonNull TextView r10, @NonNull h r11, @NonNull TextView r12, @NonNull AppCompatTextView r13, @NonNull RoundImageView r14, @NonNull AppCompatTextView r15) {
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
        this.p = r15;
    }

    @NonNull
    public static n a(@NonNull View r19) {
        int r1 = R.id.demoImage;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r19, R.id.demoImage);
        if (r5 == null) goto L33;
        r1 = R.id.demoTips;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.demoTips);
        if (r6 == null) goto L33;
        r1 = R.id.imageA;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r19, R.id.imageA);
        if (r7 == null) goto L33;
        r1 = R.id.imageADelete;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.imageADelete);
        if (r8 == null) goto L33;
        r1 = R.id.imageB;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r19, R.id.imageB);
        if (r9 == null) goto L33;
        r1 = R.id.imageBDelete;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.imageBDelete);
        if (r10 == null) goto L33;
        r1 = R.id.imageLayout;
        ConstraintLayout r11 = (ConstraintLayout) androidx.viewbinding.b.a(r19, R.id.imageLayout);
        if (r11 == null) goto L33;
        r1 = R.id.imageTips;
        TextView r12 = (TextView) androidx.viewbinding.b.a(r19, R.id.imageTips);
        if (r12 == null) goto L33;
        r1 = R.id.imageTitle;
        TextView r13 = (TextView) androidx.viewbinding.b.a(r19, R.id.imageTitle);
        if (r13 == null) goto L33;
        r1 = R.id.orderLayout;
        View r2 = androidx.viewbinding.b.a(r19, R.id.orderLayout);
        if (r2 == null) goto L33;
        h r14 = h.a(r2);
        r1 = R.id.platformTitle;
        TextView r15 = (TextView) androidx.viewbinding.b.a(r19, R.id.platformTitle);
        if (r15 == null) goto L33;
        r1 = R.id.platforms_select;
        AppCompatTextView r16 = (AppCompatTextView) androidx.viewbinding.b.a(r19, R.id.platforms_select);
        if (r16 == null) goto L33;
        r1 = R.id.uploadImage;
        RoundImageView r17 = (RoundImageView) androidx.viewbinding.b.a(r19, R.id.uploadImage);
        if (r17 == null) goto L33;
        r1 = R.id.uploadText;
        AppCompatTextView r18 = (AppCompatTextView) androidx.viewbinding.b.a(r19, R.id.uploadText);
        if (r18 == null) goto L33;
        return new n((LinearLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public LinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
