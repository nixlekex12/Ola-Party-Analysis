package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class v1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final Group d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    private v1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull Group r4, @NonNull YYImageView r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    }

    @NonNull
    public static v1 a(@NonNull View r15) {
        int r0 = R.id.civAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.civAvatar);
        if (r4 == null) goto L27;
        r0 = R.id.civPlugin;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.civPlugin);
        if (r5 == null) goto L27;
        r0 = R.id.groupExtra;
        Group r6 = (Group) androidx.viewbinding.b.a(r15, R.id.groupExtra);
        if (r6 == null) goto L27;
        r0 = R.id.ivGender;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivGender);
        if (r7 == null) goto L27;
        r0 = R.id.llGenderAge;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.llGenderAge);
        if (r8 == null) goto L27;
        r0 = R.id.tvAge;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvAge);
        if (r9 == null) goto L27;
        r0 = R.id.tvDivider;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvDivider);
        if (r10 == null) goto L27;
        r0 = R.id.tvLeftExtra;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvLeftExtra);
        if (r11 == null) goto L27;
        r0 = R.id.tvName;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvName);
        if (r12 == null) goto L27;
        r0 = R.id.tvRightExtra;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvRightExtra);
        if (r13 == null) goto L27;
        r0 = R.id.tvSingleExtra;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvSingleExtra);
        if (r14 == null) goto L27;
        return new v1((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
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
