package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final Space c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYView g;

    @NonNull
    public final Group h;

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

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private i0(@NonNull YYFrameLayout r1, @NonNull YYFrameLayout r2, @NonNull Space r3, @NonNull CircleImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYView r6, @NonNull Group r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
    public static i0 a(@NonNull View r18) {
        int r1 = R.id.from_content_layout;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.from_content_layout);
        if (r5 == null) goto L31;
        r1 = R.id.guide_space;
        Space r6 = (Space) androidx.viewbinding.b.a(r18, R.id.guide_space);
        if (r6 == null) goto L31;
        r1 = R.id.iv_avatar;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.iv_avatar);
        if (r7 == null) goto L31;
        r1 = R.id.layout_channel_notice;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.layout_channel_notice);
        if (r8 == null) goto L31;
        r1 = R.id.line_view;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r18, R.id.line_view);
        if (r9 == null) goto L31;
        r1 = R.id.operate_btn_group;
        Group r10 = (Group) androidx.viewbinding.b.a(r18, R.id.operate_btn_group);
        if (r10 == null) goto L31;
        r1 = R.id.tv_channel_notice_agree;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_channel_notice_agree);
        if (r11 == null) goto L31;
        r1 = R.id.tv_channel_notice_refuse;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_channel_notice_refuse);
        if (r12 == null) goto L31;
        r1 = R.id.tv_form;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_form);
        if (r13 == null) goto L31;
        r1 = R.id.tv_notice_content;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_notice_content);
        if (r14 == null) goto L31;
        r1 = R.id.tv_notice_status;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_notice_status);
        if (r15 == null) goto L31;
        r1 = R.id.tv_notice_title;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_notice_title);
        if (r16 == null) goto L31;
        r1 = R.id.tv_time;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_time);
        if (r17 == null) goto L31;
        return new i0((YYFrameLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_channel_notice_request_item_holder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
