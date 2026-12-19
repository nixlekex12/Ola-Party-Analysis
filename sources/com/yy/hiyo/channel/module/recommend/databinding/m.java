package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final Group g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final Guideline i;

    @NonNull
    public final Guideline j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull Group r6, @NonNull Guideline r7, @NonNull Guideline r8, @NonNull Guideline r9, @NonNull RecycleImageView r10, @NonNull YYView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static m a(@NonNull View r17) {
        int r1 = R.id.bubbleArrow;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.bubbleArrow);
        if (r5 == null) goto L29;
        r1 = R.id.civAvatar1;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar1);
        if (r6 == null) goto L29;
        r1 = R.id.civAvatar2;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar2);
        if (r7 == null) goto L29;
        r1 = R.id.civAvatar3;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar3);
        if (r8 == null) goto L29;
        r1 = R.id.groupCircleAvatar;
        Group r9 = (Group) androidx.viewbinding.b.a(r17, R.id.groupCircleAvatar);
        if (r9 == null) goto L29;
        r1 = R.id.horizontal_guide_line;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line);
        if (r10 == null) goto L29;
        r1 = R.id.horizontal_guide_line_1;
        Guideline r11 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line_1);
        if (r11 == null) goto L29;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r12 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line_2);
        if (r12 == null) goto L29;
        r1 = R.id.ivBackground;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivBackground);
        if (r13 == null) goto L29;
        r1 = R.id.textBackground;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r17, R.id.textBackground);
        if (r14 == null) goto L29;
        r1 = R.id.tvDesc;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvDesc);
        if (r15 == null) goto L29;
        r1 = R.id.tvTitle;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvTitle);
        if (r16 == null) goto L29;
        return new m((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_group_social_match, r3, false);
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
