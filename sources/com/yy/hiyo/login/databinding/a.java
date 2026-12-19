package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYEditText i;

    @NonNull
    public final YYEditText j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final YYLinearLayout m;

    private a(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYEditText r8, @NonNull YYEditText r9, @NonNull YYImageView r10, @NonNull YYLinearLayout r11, @NonNull YYLinearLayout r12) {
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
    public static a a(@NonNull View r15) {
        int r0 = R.id.avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.avatar);
        if (r4 == null) goto L27;
        r0 = R.id.btnConfirm;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.btnConfirm);
        if (r5 == null) goto L27;
        r0 = R.id.error_tips_avatar;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.error_tips_avatar);
        if (r6 == null) goto L27;
        r0 = R.id.error_tips_birthday;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.error_tips_birthday);
        if (r7 == null) goto L27;
        r0 = R.id.error_tips_gender;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.error_tips_gender);
        if (r8 == null) goto L27;
        r0 = R.id.error_tips_name;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.error_tips_name);
        if (r9 == null) goto L27;
        r0 = R.id.et_birthday;
        YYEditText r10 = (YYEditText) androidx.viewbinding.b.a(r15, R.id.et_birthday);
        if (r10 == null) goto L27;
        r0 = R.id.et_nickname;
        YYEditText r11 = (YYEditText) androidx.viewbinding.b.a(r15, R.id.et_nickname);
        if (r11 == null) goto L27;
        r0 = R.id.iv_avatar_corner;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_avatar_corner);
        if (r12 == null) goto L27;
        r0 = R.id.ll_female;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.ll_female);
        if (r13 == null) goto L27;
        r0 = R.id.ll_male;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.ll_male);
        if (r14 == null) goto L27;
        return new a((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_basic_profile, r3, false);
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
