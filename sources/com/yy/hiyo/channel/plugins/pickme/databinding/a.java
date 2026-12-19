package com.yy.hiyo.channel.plugins.pickme.databinding;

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

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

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
    public final HeadFrameImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final YYTextView m;

    private a(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull HeadFrameImageView r9, @NonNull YYTextView r10, @NonNull RoundImageView r11, @NonNull YYTextView r12) {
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
        int r0 = R.id.queue_tips_close_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.queue_tips_close_iv);
        if (r4 == null) goto L27;
        r0 = R.id.queue_tips_gift_value_content_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_gift_value_content_tv);
        if (r5 == null) goto L27;
        r0 = R.id.queue_tips_ok_btn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_ok_btn);
        if (r6 == null) goto L27;
        r0 = R.id.queue_tips_rule_value1_iv;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.queue_tips_rule_value1_iv);
        if (r7 == null) goto L27;
        r0 = R.id.queue_tips_rule_value1_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_rule_value1_tv);
        if (r8 == null) goto L27;
        r0 = R.id.queue_tips_rule_value2_iv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.queue_tips_rule_value2_iv);
        if (r9 == null) goto L27;
        r0 = R.id.queue_tips_rule_value2_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_rule_value2_tv);
        if (r10 == null) goto L27;
        r0 = R.id.queue_tips_top_avatar_iv;
        HeadFrameImageView r11 = (HeadFrameImageView) androidx.viewbinding.b.a(r15, R.id.queue_tips_top_avatar_iv);
        if (r11 == null) goto L27;
        r0 = R.id.queue_tips_top_avatar_name_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_top_avatar_name_tv);
        if (r12 == null) goto L27;
        r0 = R.id.queue_tips_top_bg_iv;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.queue_tips_top_bg_iv);
        if (r13 == null) goto L27;
        r0 = R.id.queue_tips_top_title_tv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_top_title_tv);
        if (r14 == null) goto L27;
        return new a((ConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_pick_vip_seat_tips, r3, false);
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
