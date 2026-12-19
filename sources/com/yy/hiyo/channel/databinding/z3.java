package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class z3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final FlowLayout f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final UserTagsLayout q;

    private z3(@NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull CircleImageView r5, @NonNull YYView r6, @NonNull FlowLayout r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull RecycleImageView r10, @NonNull RecycleImageView r11, @NonNull YYLinearLayout r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull UserTagsLayout r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
    }

    @NonNull
    public static z3 a(@NonNull View r20) {
        int r1 = R.id.action_btn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.action_btn);
        if (r5 == null) goto L35;
        r1 = R.id.avatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r20, R.id.avatar);
        if (r6 == null) goto L35;
        r1 = R.id.bottom_line;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r20, R.id.bottom_line);
        if (r7 == null) goto L35;
        r1 = R.id.fl_medals;
        FlowLayout r8 = (FlowLayout) androidx.viewbinding.b.a(r20, R.id.fl_medals);
        if (r8 == null) goto L35;
        r1 = R.id.iv_gender;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.iv_gender);
        if (r9 == null) goto L35;
        r1 = R.id.iv_nation_flag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.iv_nation_flag);
        if (r10 == null) goto L35;
        r1 = R.id.iv_role;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.iv_role);
        if (r11 == null) goto L35;
        r1 = R.id.iv_status_badge;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.iv_status_badge);
        if (r12 == null) goto L35;
        r1 = R.id.ll_gender_and_age;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r20, R.id.ll_gender_and_age);
        if (r13 == null) goto L35;
        r1 = R.id.nick_name;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.nick_name);
        if (r14 == null) goto L35;
        r1 = R.id.seat_index;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.seat_index);
        if (r15 == null) goto L35;
        r1 = R.id.tv_age;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_age);
        if (r16 == null) goto L35;
        r1 = R.id.tv_contribution;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_contribution);
        if (r17 == null) goto L35;
        r1 = R.id.tv_location;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_location);
        if (r18 == null) goto L35;
        r1 = R.id.userTagLayout;
        UserTagsLayout r19 = (UserTagsLayout) androidx.viewbinding.b.a(r20, R.id.userTagLayout);
        if (r19 == null) goto L35;
        return new z3((YYConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static z3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_online_potential_item, r3, false);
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
