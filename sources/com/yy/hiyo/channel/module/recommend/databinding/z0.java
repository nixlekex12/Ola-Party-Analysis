package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final NiceImageView c;

    @NonNull
    public final NiceImageView d;

    @NonNull
    public final NiceImageView f;

    @NonNull
    public final NiceImageView g;

    @NonNull
    public final NiceImageView h;

    @NonNull
    public final NiceImageView i;

    @NonNull
    public final NiceImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final Guideline n;

    private z0(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull NiceImageView r3, @NonNull NiceImageView r4, @NonNull NiceImageView r5, @NonNull NiceImageView r6, @NonNull NiceImageView r7, @NonNull NiceImageView r8, @NonNull NiceImageView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull Guideline r13) {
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
    public static z0 a(@NonNull View r17) {
        int r1 = R.id.horizontal_guide_line_2;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r17, R.id.horizontal_guide_line_2);
        if (r5 == null) goto L29;
        r1 = R.id.iv_header_big;
        NiceImageView r6 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_big);
        if (r6 == null) goto L29;
        r1 = R.id.iv_header_big_one;
        NiceImageView r7 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_big_one);
        if (r7 == null) goto L29;
        r1 = R.id.iv_header_big_two;
        NiceImageView r8 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_big_two);
        if (r8 == null) goto L29;
        r1 = R.id.iv_header_small_four;
        NiceImageView r9 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_small_four);
        if (r9 == null) goto L29;
        r1 = R.id.iv_header_small_one;
        NiceImageView r10 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_small_one);
        if (r10 == null) goto L29;
        r1 = R.id.iv_header_small_three;
        NiceImageView r11 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_small_three);
        if (r11 == null) goto L29;
        r1 = R.id.iv_header_small_two;
        NiceImageView r12 = (NiceImageView) androidx.viewbinding.b.a(r17, R.id.iv_header_small_two);
        if (r12 == null) goto L29;
        r1 = R.id.multi_video_tag;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.multi_video_tag);
        if (r13 == null) goto L29;
        r1 = R.id.tvName;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvName);
        if (r14 == null) goto L29;
        r1 = R.id.tvOnlineCount;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvOnlineCount);
        if (r15 == null) goto L29;
        r1 = R.id.vertical_guide_line;
        Guideline r16 = (Guideline) androidx.viewbinding.b.a(r17, R.id.vertical_guide_line);
        if (r16 == null) goto L29;
        return new z0((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static z0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_multivideo_for_live, r3, false);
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
