package com.yy.hiyo.linkmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final FlowLayout b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private a(@NonNull YYConstraintLayout r1, @NonNull FlowLayout r2, @NonNull RoundImageView r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static a a(@NonNull View r12) {
        int r0 = R.id.fl_medals;
        FlowLayout r4 = (FlowLayout) androidx.viewbinding.b.a(r12, R.id.fl_medals);
        if (r4 == null) goto L21;
        r0 = R.id.headerIcon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.headerIcon);
        if (r5 == null) goto L21;
        r0 = R.id.iconDel;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.iconDel);
        if (r6 == null) goto L21;
        r0 = R.id.iv_gender;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.iv_gender);
        if (r7 == null) goto L21;
        r0 = R.id.ll_gender_and_age;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.ll_gender_and_age);
        if (r8 == null) goto L21;
        r0 = R.id.nickname;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.nickname);
        if (r9 == null) goto L21;
        r0 = R.id.statusTxt;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.statusTxt);
        if (r10 == null) goto L21;
        r0 = R.id.tv_age;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_age);
        if (r11 == null) goto L21;
        return new a((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_mic_link_invite, r3, false);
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
