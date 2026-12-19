package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final HeadFrameImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final RoundImageView n;

    @NonNull
    public final YYTextView o;

    private b(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYTextView r10, @NonNull HeadFrameImageView r11, @NonNull YYTextView r12, @NonNull RoundImageView r13, @NonNull YYTextView r14) {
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
    public static b a(@NonNull View r18) {
        int r1 = R.id.queue_tips_close_iv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.queue_tips_close_iv);
        if (r5 == null) goto L31;
        r1 = R.id.queue_tips_gift_value_content_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_gift_value_content_tv);
        if (r6 == null) goto L31;
        r1 = R.id.queue_tips_ok_btn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_ok_btn);
        if (r7 == null) goto L31;
        r1 = R.id.queue_tips_rule_value1_iv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.queue_tips_rule_value1_iv);
        if (r8 == null) goto L31;
        r1 = R.id.queue_tips_rule_value1_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_rule_value1_tv);
        if (r9 == null) goto L31;
        r1 = R.id.queue_tips_rule_value2_iv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.queue_tips_rule_value2_iv);
        if (r10 == null) goto L31;
        r1 = R.id.queue_tips_rule_value2_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_rule_value2_tv);
        if (r11 == null) goto L31;
        r1 = R.id.queue_tips_rule_value3_iv;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.queue_tips_rule_value3_iv);
        if (r12 == null) goto L31;
        r1 = R.id.queue_tips_rule_value3_tv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_rule_value3_tv);
        if (r13 == null) goto L31;
        r1 = R.id.queue_tips_top_avatar_iv;
        HeadFrameImageView r14 = (HeadFrameImageView) androidx.viewbinding.b.a(r18, R.id.queue_tips_top_avatar_iv);
        if (r14 == null) goto L31;
        r1 = R.id.queue_tips_top_avatar_name_tv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_top_avatar_name_tv);
        if (r15 == null) goto L31;
        r1 = R.id.queue_tips_top_bg_iv;
        RoundImageView r16 = (RoundImageView) androidx.viewbinding.b.a(r18, R.id.queue_tips_top_bg_iv);
        if (r16 == null) goto L31;
        r1 = R.id.queue_tips_top_title_tv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.queue_tips_top_title_tv);
        if (r17 == null) goto L31;
        return new b((ConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_pick_me_jump_queue_tips, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
