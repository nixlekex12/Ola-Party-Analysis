package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final HorizontalScrollView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final HorizontalScrollView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RoundImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private d0(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull HorizontalScrollView r3, @NonNull YYLinearLayout r4, @NonNull HorizontalScrollView r5, @NonNull YYLinearLayout r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull RoundImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static d0 a(@NonNull View r17) {
        int r1 = R.id.vgi_back;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.vgi_back);
        if (r5 == null) goto L29;
        r1 = R.id.vgi_gift_list_container;
        HorizontalScrollView r6 = (HorizontalScrollView) androidx.viewbinding.b.a(r17, R.id.vgi_gift_list_container);
        if (r6 == null) goto L29;
        r1 = R.id.vgi_gift_list_container_layout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.vgi_gift_list_container_layout);
        if (r7 == null) goto L29;
        r1 = R.id.vgi_image_container;
        HorizontalScrollView r8 = (HorizontalScrollView) androidx.viewbinding.b.a(r17, R.id.vgi_image_container);
        if (r8 == null) goto L29;
        r1 = R.id.vgi_image_container_layout;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.vgi_image_container_layout);
        if (r9 == null) goto L29;
        r1 = R.id.vgi_income_container;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.vgi_income_container);
        if (r10 == null) goto L29;
        r1 = R.id.vgi_income_ratio_content;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vgi_income_ratio_content);
        if (r11 == null) goto L29;
        r1 = R.id.vgi_intro_content;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vgi_intro_content);
        if (r12 == null) goto L29;
        r1 = R.id.vgi_logo;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.vgi_logo);
        if (r13 == null) goto L29;
        r1 = R.id.vgi_start;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vgi_start);
        if (r14 == null) goto L29;
        r1 = R.id.vgi_title;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vgi_title);
        if (r15 == null) goto L29;
        r1 = R.id.vgi_title_two;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vgi_title_two);
        if (r16 == null) goto L29;
        return new d0((YYLinearLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_game_intro, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
