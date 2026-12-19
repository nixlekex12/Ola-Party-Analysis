package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private i1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYImageView r3, @NonNull RecycleImageView r4, @NonNull YYSvgaImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static i1 a(@NonNull View r13) {
        int r0 = R.id.avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.avatar);
        if (r4 == null) goto L23;
        r0 = R.id.iv_online;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iv_online);
        if (r5 == null) goto L23;
        r0 = R.id.iv_sex;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iv_sex);
        if (r6 == null) goto L23;
        r0 = R.id.onlineSvga;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.onlineSvga);
        if (r7 == null) goto L23;
        r0 = R.id.right_arrow;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.right_arrow);
        if (r8 == null) goto L23;
        r0 = R.id.tv_city_zodiac;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_city_zodiac);
        if (r9 == null) goto L23;
        r0 = R.id.tv_from;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_from);
        if (r10 == null) goto L23;
        r0 = R.id.tv_name;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_name);
        if (r11 == null) goto L23;
        r0 = R.id.tv_time;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_time);
        if (r12 == null) goto L23;
        return new i1((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_who_has_seen_me_list_item2, r3, false);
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
