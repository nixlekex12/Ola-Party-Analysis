package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    public final YYView A;

    @NonNull
    public final YYView B;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYEditText h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYFrameLayout p;

    @NonNull
    public final YYView q;

    @NonNull
    public final YYConstraintLayout r;

    @NonNull
    public final SharePlatformView s;

    @NonNull
    public final YYSvgaImageView t;

    @NonNull
    public final YYSvgaImageView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYView z;

    private s(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull YYEditText r9, @NonNull RoundImageView r10, @NonNull YYImageView r11, @NonNull RecycleImageView r12, @NonNull YYImageView r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull RecycleImageView r16, @NonNull YYFrameLayout r17, @NonNull YYView r18, @NonNull YYConstraintLayout r19, @NonNull SharePlatformView r20, @NonNull YYSvgaImageView r21, @NonNull YYSvgaImageView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull YYView r27, @NonNull YYView r28, @NonNull YYView r29) {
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
    public static s a(@NonNull View r31) {
        int r1 = R.id.cover_layout_bg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r31, R.id.cover_layout_bg);
        if (r5 == null) goto L55;
        r1 = R.id.create_btn_room_create;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.create_btn_room_create);
        if (r6 == null) goto L55;
        r1 = R.id.icon_back_iv_room_create;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.icon_back_iv_room_create);
        if (r7 == null) goto L55;
        r1 = R.id.icon_set_secure_screen;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.icon_set_secure_screen);
        if (r8 == null) goto L55;
        r1 = R.id.input_bottom_view_room_create;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r31, R.id.input_bottom_view_room_create);
        if (r9 == null) goto L55;
        r1 = R.id.input_et_room_create;
        YYEditText r10 = (YYEditText) androidx.viewbinding.b.a(r31, R.id.input_et_room_create);
        if (r10 == null) goto L55;
        r1 = R.id.iv_avatar;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r31, R.id.iv_avatar);
        if (r11 == null) goto L55;
        r1 = R.id.ivFansClubCreateMore;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.ivFansClubCreateMore);
        if (r12 == null) goto L55;
        r1 = R.id.ivLockRoom;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r31, R.id.ivLockRoom);
        if (r13 == null) goto L55;
        r1 = R.id.ivMask;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.ivMask);
        if (r14 == null) goto L55;
        r1 = R.id.ivThinFace;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.ivThinFace);
        if (r15 == null) goto L55;
        r1 = R.id.iv_upload_icon;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r31, R.id.iv_upload_icon);
        if (r16 == null) goto L55;
        r1 = R.id.mShowSnapshot;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r31, R.id.mShowSnapshot);
        if (r17 == null) goto L55;
        r1 = R.id.mVideoPreviewView;
        YYFrameLayout r18 = (YYFrameLayout) androidx.viewbinding.b.a(r31, R.id.mVideoPreviewView);
        if (r18 == null) goto L55;
        r1 = R.id.red_dot_secure_screen;
        YYView r19 = (YYView) androidx.viewbinding.b.a(r31, R.id.red_dot_secure_screen);
        if (r19 == null) goto L55;
        YYConstraintLayout r20 = (YYConstraintLayout) r31;
        r1 = R.id.share_view;
        SharePlatformView r21 = (SharePlatformView) androidx.viewbinding.b.a(r31, R.id.share_view);
        if (r21 == null) goto L55;
        r1 = R.id.svgaBottomBg;
        YYSvgaImageView r22 = (YYSvgaImageView) androidx.viewbinding.b.a(r31, R.id.svgaBottomBg);
        if (r22 == null) goto L55;
        r1 = R.id.svgaTopBg;
        YYSvgaImageView r23 = (YYSvgaImageView) androidx.viewbinding.b.a(r31, R.id.svgaTopBg);
        if (r23 == null) goto L55;
        r1 = R.id.tvCoverBottom;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvCoverBottom);
        if (r24 == null) goto L55;
        r1 = R.id.tvFansClubCreate;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvFansClubCreate);
        if (r25 == null) goto L55;
        r1 = R.id.tvPermission;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvPermission);
        if (r26 == null) goto L55;
        r1 = R.id.tvRadioChange;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvRadioChange);
        if (r27 == null) goto L55;
        r1 = R.id.vBottomShade;
        YYView r28 = (YYView) androidx.viewbinding.b.a(r31, R.id.vBottomShade);
        if (r28 == null) goto L55;
        r1 = R.id.vPreviewBg;
        YYView r29 = (YYView) androidx.viewbinding.b.a(r31, R.id.vPreviewBg);
        if (r29 == null) goto L55;
        r1 = R.id.vTopShade;
        YYView r30 = (YYView) androidx.viewbinding.b.a(r31, R.id.vTopShade);
        if (r30 == null) goto L55;
        return new s(r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30);
    L55:
        throw new NullPointerException("Missing required view with ID: ".concat(r31.getResources().getResourceName(r1)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_radio_show_create, r3, false);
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
