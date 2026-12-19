package com.yy.hiyo.plugintools.databinding;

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
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final FlowLayout b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYTextView l;

    private h0(@NonNull YYConstraintLayout r1, @NonNull FlowLayout r2, @NonNull RoundImageView r3, @NonNull RecycleImageView r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYImageView r10, @NonNull YYTextView r11) {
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
    }

    @NonNull
    public static h0 a(@NonNull View r14) {
        int r0 = R.id.fl_medals;
        FlowLayout r4 = (FlowLayout) androidx.viewbinding.b.a(r14, R.id.fl_medals);
        if (r4 == null) goto L25;
        r0 = R.id.headerIcon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r14, R.id.headerIcon);
        if (r5 == null) goto L25;
        r0 = R.id.iv_gender;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.iv_gender);
        if (r6 == null) goto L25;
        r0 = R.id.ll_gender_and_age;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.ll_gender_and_age);
        if (r7 == null) goto L25;
        r0 = R.id.ll_id_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.ll_id_tv);
        if (r8 == null) goto L25;
        r0 = R.id.ll_id_tv_line;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r14, R.id.ll_id_tv_line);
        if (r9 == null) goto L25;
        r0 = R.id.ll_mic_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.ll_mic_tv);
        if (r10 == null) goto L25;
        r0 = R.id.nickname;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.nickname);
        if (r11 == null) goto L25;
        r0 = R.id.selectStatusIv;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.selectStatusIv);
        if (r12 == null) goto L25;
        r0 = R.id.tv_age;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_age);
        if (r13 == null) goto L25;
        return new h0((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_vote_intro_item_online, r3, false);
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
