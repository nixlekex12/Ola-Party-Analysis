package com.yy.hiyo.pk.databinding;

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
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final YYLinearLayout n;

    @NonNull
    public final RecycleImageView o;

    private j(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull CircleImageView r8, @NonNull YYTextView r9, @NonNull CircleImageView r10, @NonNull YYTextView r11, @NonNull YYLinearLayout r12, @NonNull YYLinearLayout r13, @NonNull RecycleImageView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static j a(@NonNull View r18) {
        int r1 = R.id.video_pk_record_state_iv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.video_pk_record_state_iv);
        if (r5 == null) goto L31;
        r1 = R.id.video_pk_record_type_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.video_pk_record_type_tv);
        if (r6 == null) goto L31;
        r1 = R.id.video_pk_result_extra_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.video_pk_result_extra_tv);
        if (r7 == null) goto L31;
        r1 = R.id.video_pk_result_logo;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.video_pk_result_logo);
        if (r8 == null) goto L31;
        r1 = R.id.video_pk_result_score_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.video_pk_result_score_tv);
        if (r9 == null) goto L31;
        r1 = R.id.video_pk_result_tips_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.video_pk_result_tips_tv);
        if (r10 == null) goto L31;
        r1 = R.id.video_pk_user_1_iv;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.video_pk_user_1_iv);
        if (r11 == null) goto L31;
        r1 = R.id.video_pk_user_1_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.video_pk_user_1_tv);
        if (r12 == null) goto L31;
        r1 = R.id.video_pk_user_2_iv;
        CircleImageView r13 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.video_pk_user_2_iv);
        if (r13 == null) goto L31;
        r1 = R.id.video_pk_user_2_tv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.video_pk_user_2_tv);
        if (r14 == null) goto L31;
        r1 = R.id.video_pk_user_end_ly;
        YYLinearLayout r15 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.video_pk_user_end_ly);
        if (r15 == null) goto L31;
        r1 = R.id.video_pk_user_start_ly;
        YYLinearLayout r16 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.video_pk_user_start_ly);
        if (r16 == null) goto L31;
        r1 = R.id.video_pk_user_vs_iv;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.video_pk_user_vs_iv);
        if (r17 == null) goto L31;
        return new j((YYConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_history_record_item, r3, false);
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
