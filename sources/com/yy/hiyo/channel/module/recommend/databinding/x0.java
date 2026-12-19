package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class x0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final Guideline n;

    private x0(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull Guideline r3, @NonNull Guideline r4, @NonNull CircleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull YYImageView r9, @NonNull YYView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull Guideline r13) {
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
    public static x0 a(@NonNull View r17) {
        int r1 = R.id.horizontal_guide_line;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line);
        if (r5 == null) goto L29;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r6 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line_2);
        if (r6 == null) goto L29;
        r1 = R.id.horizontal_guide_line_3;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line_3);
        if (r7 == null) goto L29;
        r1 = R.id.ivAvatar;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.ivAvatar);
        if (r8 == null) goto L29;
        r1 = R.id.ivBackground;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivBackground);
        if (r9 == null) goto L29;
        r1 = R.id.ivCover;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivCover);
        if (r10 == null) goto L29;
        r1 = R.id.ivDecorate;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivDecorate);
        if (r11 == null) goto L29;
        r1 = R.id.ivOnlineIcon;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.ivOnlineIcon);
        if (r12 == null) goto L29;
        r1 = R.id.red_dot;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r17, R.id.red_dot);
        if (r13 == null) goto L29;
        r1 = R.id.tvDesc;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvDesc);
        if (r14 == null) goto L29;
        r1 = R.id.tvOnlineCount;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvOnlineCount);
        if (r15 == null) goto L29;
        r1 = R.id.vertical_guide_line;
        Guideline r16 = (Guideline) androidx.viewbinding.b.a(r17, R.id.vertical_guide_line);
        if (r16 == null) goto L29;
        return new x0((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static x0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_multivideo_anchor, r3, false);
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
