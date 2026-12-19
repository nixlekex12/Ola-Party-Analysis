package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class n1 implements androidx.viewbinding.a {

    @NonNull
    private final CardView a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYImageView i;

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

    private n1(@NonNull CardView r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull RoundImageView r5, @NonNull RoundImageView r6, @NonNull RecycleImageView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static n1 a(@NonNull View r17) {
        int r1 = R.id.bg_brief;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.bg_brief);
        if (r5 == null) goto L29;
        r1 = R.id.btn_join;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.btn_join);
        if (r6 == null) goto L29;
        r1 = R.id.iv_avatar;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.iv_avatar);
        if (r7 == null) goto L29;
        r1 = R.id.iv_bg;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.iv_bg);
        if (r8 == null) goto L29;
        r1 = R.id.iv_gradient;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.iv_gradient);
        if (r9 == null) goto L29;
        r1 = R.id.iv_tag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.iv_tag);
        if (r10 == null) goto L29;
        r1 = R.id.member_icon;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.member_icon);
        if (r11 == null) goto L29;
        r1 = R.id.tv_brief;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_brief);
        if (r12 == null) goto L29;
        r1 = R.id.tv_category;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_category);
        if (r13 == null) goto L29;
        r1 = R.id.tv_divider;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_divider);
        if (r14 == null) goto L29;
        r1 = R.id.tv_member_count;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_member_count);
        if (r15 == null) goto L29;
        r1 = R.id.tv_title;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_title);
        if (r16 == null) goto L29;
        return new n1((CardView) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static n1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_discovery_recommend_group, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CardView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
