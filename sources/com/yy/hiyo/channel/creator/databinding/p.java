package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.base.widget.ThemeCropSvgaImageView;
import com.yy.hiyo.channel.creator.widget.StartSeatSelectView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final ThemeCropSvgaImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final Group i;

    @NonNull
    public final Group j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYEditText l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final RecycleImageView p;

    @NonNull
    public final RoundImageView q;

    @NonNull
    public final YYImageView r;

    @NonNull
    public final Guideline s;

    @NonNull
    public final Guideline t;

    @NonNull
    public final YYView u;

    @NonNull
    public final StartSeatSelectView v;

    @NonNull
    public final YYView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYTextView z;

    private p(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYView r5, @NonNull ThemeCropSvgaImageView r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull YYTextView r9, @NonNull Group r10, @NonNull Group r11, @NonNull YYImageView r12, @NonNull YYEditText r13, @NonNull RecycleImageView r14, @NonNull YYImageView r15, @NonNull YYImageView r16, @NonNull RecycleImageView r17, @NonNull RoundImageView r18, @NonNull YYImageView r19, @NonNull Guideline r20, @NonNull Guideline r21, @NonNull YYView r22, @NonNull StartSeatSelectView r23, @NonNull YYView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull YYTextView r27, @NonNull YYTextView r28, @NonNull YYTextView r29) {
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
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
        this.z = r27;
        this.A = r28;
        this.B = r29;
    }

    @NonNull
    public static p a(@NonNull View r31) {
        int r1 = R.id.bg_fixed_color_view;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r31, R.id.bg_fixed_color_view);
        if (r5 == null) goto L57;
        r1 = R.id.bg_gradient_color_view;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r31, R.id.bg_gradient_color_view);
        if (r6 == null) goto L57;
        r1 = R.id.bg_image_view;
        ThemeCropSvgaImageView r7 = (ThemeCropSvgaImageView) androidx.viewbinding.b.a(r31, R.id.bg_image_view);
        if (r7 == null) goto L57;
        r1 = R.id.btn_bg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r31, R.id.btn_bg);
        if (r8 == null) goto L57;
        r1 = R.id.cover_layout_bg;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r31, R.id.cover_layout_bg);
        if (r9 == null) goto L57;
        r1 = R.id.create_btn_bg;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.create_btn_bg);
        if (r10 == null) goto L57;
        r1 = R.id.group_select_cover_status;
        Group r11 = (Group) androidx.viewbinding.b.a(r31, R.id.group_select_cover_status);
        if (r11 == null) goto L57;
        r1 = R.id.group_select_finish_status;
        Group r12 = (Group) androidx.viewbinding.b.a(r31, R.id.group_select_finish_status);
        if (r12 == null) goto L57;
        r1 = R.id.icon_set_secure_screen;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.icon_set_secure_screen);
        if (r13 == null) goto L57;
        r1 = R.id.input_et_room_create;
        YYEditText r14 = (YYEditText) androidx.viewbinding.b.a(r31, R.id.input_et_room_create);
        if (r14 == null) goto L57;
        r1 = R.id.ivChangeSeat;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r31, R.id.ivChangeSeat);
        if (r15 == null) goto L57;
        r1 = R.id.iv_close;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.iv_close);
        if (r16 == null) goto L57;
        r1 = R.id.iv_left_icon;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.iv_left_icon);
        if (r17 == null) goto L57;
        r1 = R.id.ivLockRoom;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r31, R.id.ivLockRoom);
        if (r18 == null) goto L57;
        r1 = R.id.iv_select_cover;
        RoundImageView r19 = (RoundImageView) androidx.viewbinding.b.a(r31, R.id.iv_select_cover);
        if (r19 == null) goto L57;
        r1 = R.id.iv_upload_icon;
        YYImageView r20 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.iv_upload_icon);
        if (r20 == null) goto L57;
        r1 = R.id.line_fifty_percent;
        Guideline r21 = (Guideline) androidx.viewbinding.b.a(r31, R.id.line_fifty_percent);
        if (r21 == null) goto L57;
        r1 = R.id.line_twenty_five_percent;
        Guideline r22 = (Guideline) androidx.viewbinding.b.a(r31, R.id.line_twenty_five_percent);
        if (r22 == null) goto L57;
        r1 = R.id.red_dot_secure_screen;
        YYView r23 = (YYView) androidx.viewbinding.b.a(r31, R.id.red_dot_secure_screen);
        if (r23 == null) goto L57;
        r1 = R.id.seatSelectView;
        StartSeatSelectView r24 = (StartSeatSelectView) androidx.viewbinding.b.a(r31, R.id.seatSelectView);
        if (r24 == null) goto L57;
        r1 = R.id.select_cover_finish_bg;
        YYView r25 = (YYView) androidx.viewbinding.b.a(r31, R.id.select_cover_finish_bg);
        if (r25 == null) goto L57;
        r1 = R.id.tv_change_cover;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tv_change_cover);
        if (r26 == null) goto L57;
        r1 = R.id.tv_change_cover_2;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tv_change_cover_2);
        if (r27 == null) goto L57;
        r1 = R.id.tvChangeSeat;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvChangeSeat);
        if (r28 == null) goto L57;
        r1 = R.id.tvPermission;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvPermission);
        if (r29 == null) goto L57;
        r1 = R.id.tv_upload_cover_tips;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tv_upload_cover_tips);
        if (r30 == null) goto L57;
        return new p((YYConstraintLayout) r31, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30);
    L57:
        throw new NullPointerException("Missing required view with ID: ".concat(r31.getResources().getResourceName(r1)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party_create_page, r3, false);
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
