package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull YYView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYLinearLayout r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    public static b a(@NonNull View r15) {
        int r0 = R.id.btnConfirm;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.btnConfirm);
        if (r4 == null) goto L27;
        r0 = R.id.divider1;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r15, R.id.divider1);
        if (r5 == null) goto L27;
        r0 = R.id.divider2;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r15, R.id.divider2);
        if (r6 == null) goto L27;
        r0 = R.id.ivAvatar1;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.ivAvatar1);
        if (r7 == null) goto L27;
        r0 = R.id.ivAvatar2;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.ivAvatar2);
        if (r8 == null) goto L27;
        r0 = R.id.ivClose;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivClose);
        if (r9 == null) goto L27;
        r0 = R.id.ivSymbol;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivSymbol);
        if (r10 == null) goto L27;
        r0 = R.id.rewardContainer;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.rewardContainer);
        if (r11 == null) goto L27;
        r0 = R.id.tvReward;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvReward);
        if (r12 == null) goto L27;
        r0 = R.id.tvSubTitle;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvSubTitle);
        if (r13 == null) goto L27;
        r0 = R.id.tvTitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvTitle);
        if (r14 == null) goto L27;
        return new b((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.friend_symbol_upgrade_guide_dialog, r3, false);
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
