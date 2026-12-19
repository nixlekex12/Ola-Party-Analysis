package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class m2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private m2(@NonNull View r1, @NonNull Guideline r2, @NonNull Guideline r3, @NonNull Guideline r4, @NonNull CircleImageView r5, @NonNull YYSvgaImageView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull YYLinearLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
    public static m2 a(@NonNull View r16) {
        int r0 = R.id.horizontal_guide_line;
        Guideline r2 = (Guideline) androidx.viewbinding.b.a(r16, R.id.horizontal_guide_line);
        if (r2 == null) goto L31;
        r0 = R.id.horizontal_guide_line_2;
        Guideline r3 = (Guideline) androidx.viewbinding.b.a(r16, R.id.horizontal_guide_line_2);
        if (r3 == null) goto L31;
        r0 = R.id.horizontal_guide_line_3;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r16, R.id.horizontal_guide_line_3);
        if (r4 == null) goto L31;
        r0 = R.id.ivAnchorAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r16, R.id.ivAnchorAvatar);
        if (r5 == null) goto L31;
        r0 = R.id.ivAnim;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r16, R.id.ivAnim);
        if (r6 == null) goto L31;
        r0 = R.id.ivCover;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r16, R.id.ivCover);
        if (r7 == null) goto L31;
        r0 = R.id.ivLabel;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r16, R.id.ivLabel);
        if (r8 == null) goto L31;
        r0 = R.id.ivRing;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r16, R.id.ivRing);
        if (r9 == null) goto L31;
        r0 = R.id.topRightLabelContainer;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r16, R.id.topRightLabelContainer);
        if (r10 == null) goto L31;
        r0 = R.id.tvChannelName;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.tvChannelName);
        if (r11 == null) goto L31;
        r0 = R.id.tvChannelTypeView;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.tvChannelTypeView);
        if (r12 == null) goto L31;
        r0 = R.id.tvLabel;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.tvLabel);
        if (r13 == null) goto L31;
        r0 = R.id.tvNum;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.tvNum);
        if (r14 == null) goto L31;
        return new m2(r16, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r16.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_official_remommend_big_card, r2);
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
