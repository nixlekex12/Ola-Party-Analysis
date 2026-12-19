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
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements androidx.viewbinding.a {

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
    public final YYImageView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final RecycleImageView q;

    @NonNull
    public final YYFrameLayout r;

    @NonNull
    public final YYView s;

    @NonNull
    public final YYConstraintLayout t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYView x;

    @NonNull
    public final YYView y;

    @NonNull
    public final YYView z;

    private o(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull YYEditText r9, @NonNull YYImageView r10, @NonNull RoundImageView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull RecycleImageView r18, @NonNull YYFrameLayout r19, @NonNull YYView r20, @NonNull YYConstraintLayout r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYView r25, @NonNull YYView r26, @NonNull YYView r27) {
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
    }

    @NonNull
    public static o a(@NonNull View r29) {
        int r1 = R.id.cover_layout_bg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r29, R.id.cover_layout_bg);
        if (r5 == null) goto L51;
        r1 = R.id.create_btn_room_create;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.create_btn_room_create);
        if (r6 == null) goto L51;
        r1 = R.id.icon_back_iv_room_create;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.icon_back_iv_room_create);
        if (r7 == null) goto L51;
        r1 = R.id.icon_set_secure_screen;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.icon_set_secure_screen);
        if (r8 == null) goto L51;
        r1 = R.id.input_bottom_view_room_create;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r29, R.id.input_bottom_view_room_create);
        if (r9 == null) goto L51;
        r1 = R.id.input_et_room_create;
        YYEditText r10 = (YYEditText) androidx.viewbinding.b.a(r29, R.id.input_et_room_create);
        if (r10 == null) goto L51;
        r1 = R.id.iv_audience_more;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.iv_audience_more);
        if (r11 == null) goto L51;
        r1 = R.id.iv_avatar;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r29, R.id.iv_avatar);
        if (r12 == null) goto L51;
        r1 = R.id.ivMask;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.ivMask);
        if (r13 == null) goto L51;
        r1 = R.id.iv_price_more;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.iv_price_more);
        if (r14 == null) goto L51;
        r1 = R.id.ivThinFace;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.ivThinFace);
        if (r15 == null) goto L51;
        r1 = R.id.iv_upload_icon;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.iv_upload_icon);
        if (r16 == null) goto L51;
        r1 = R.id.label_audience;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.label_audience);
        if (r17 == null) goto L51;
        r1 = R.id.label_price;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.label_price);
        if (r18 == null) goto L51;
        r1 = R.id.mShowSnapshot;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.mShowSnapshot);
        if (r19 == null) goto L51;
        r1 = R.id.mVideoPreviewView;
        YYFrameLayout r20 = (YYFrameLayout) androidx.viewbinding.b.a(r29, R.id.mVideoPreviewView);
        if (r20 == null) goto L51;
        r1 = R.id.red_dot_secure_screen;
        YYView r21 = (YYView) androidx.viewbinding.b.a(r29, R.id.red_dot_secure_screen);
        if (r21 == null) goto L51;
        YYConstraintLayout r22 = (YYConstraintLayout) r29;
        r1 = R.id.tv_audience;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tv_audience);
        if (r23 == null) goto L51;
        r1 = R.id.tvCoverBottom;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tvCoverBottom);
        if (r24 == null) goto L51;
        r1 = R.id.tv_price;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tv_price);
        if (r25 == null) goto L51;
        r1 = R.id.vBottomShade;
        YYView r26 = (YYView) androidx.viewbinding.b.a(r29, R.id.vBottomShade);
        if (r26 == null) goto L51;
        r1 = R.id.vPreviewBg;
        YYView r27 = (YYView) androidx.viewbinding.b.a(r29, R.id.vPreviewBg);
        if (r27 == null) goto L51;
        r1 = R.id.vTopShade;
        YYView r28 = (YYView) androidx.viewbinding.b.a(r29, R.id.vTopShade);
        if (r28 == null) goto L51;
        return new o(r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r29.getResources().getResourceName(r1)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_paid_radio_show_create, r3, false);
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
