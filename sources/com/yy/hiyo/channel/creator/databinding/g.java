package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.bubble.BubbleRelativeLayout;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final YYTextView E;

    @NonNull
    public final YYTextView F;

    @NonNull
    public final YYTextView G;

    @NonNull
    public final YYTextView H;

    @NonNull
    public final YYTextView I;

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final Group g;

    @NonNull
    public final Group h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYEditText k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final RoundConerImageView n;

    @NonNull
    public final RoundConerImageView o;

    @NonNull
    public final RoundImageView p;

    @NonNull
    public final YYImageView q;

    @NonNull
    public final BubbleRelativeLayout r;

    @NonNull
    public final YYView s;

    @NonNull
    public final Group t;

    @NonNull
    public final YYView u;

    @NonNull
    public final YYRecyclerView v;

    @NonNull
    public final YYRecyclerView w;

    @NonNull
    public final YYLinearLayout x;

    @NonNull
    public final YYView y;

    @NonNull
    public final YYTextView z;

    private g(@NonNull ConstraintLayout r3, @NonNull YYImageView r4, @NonNull YYView r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull Group r8, @NonNull Group r9, @NonNull YYImageView r10, @NonNull YYImageView r11, @NonNull YYEditText r12, @NonNull YYImageView r13, @NonNull YYImageView r14, @NonNull RoundConerImageView r15, @NonNull RoundConerImageView r16, @NonNull RoundImageView r17, @NonNull YYImageView r18, @NonNull BubbleRelativeLayout r19, @NonNull YYView r20, @NonNull Group r21, @NonNull YYView r22, @NonNull YYRecyclerView r23, @NonNull YYRecyclerView r24, @NonNull YYLinearLayout r25, @NonNull YYView r26, @NonNull YYTextView r27, @NonNull YYTextView r28, @NonNull YYTextView r29, @NonNull YYTextView r30, @NonNull YYTextView r31, @NonNull YYTextView r32, @NonNull YYTextView r33, @NonNull YYTextView r34, @NonNull YYTextView r35, @NonNull YYTextView r36) {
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
        this.C = r30;
        this.D = r31;
        this.E = r32;
        this.F = r33;
        this.G = r34;
        this.H = r35;
        this.I = r36;
    }

    @NonNull
    public static g a(@NonNull View r38) {
        int r1 = R.id.bg_image_view;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r38, R.id.bg_image_view);
        if (r5 == null) goto L71;
        r1 = R.id.btn_bg;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r38, R.id.btn_bg);
        if (r6 == null) goto L71;
        r1 = R.id.cover_layout_bg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r38, R.id.cover_layout_bg);
        if (r7 == null) goto L71;
        r1 = R.id.create_btn_bg;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.create_btn_bg);
        if (r8 == null) goto L71;
        r1 = R.id.group_select_cover_status;
        Group r9 = (Group) androidx.viewbinding.b.a(r38, R.id.group_select_cover_status);
        if (r9 == null) goto L71;
        r1 = R.id.group_select_finish_status;
        Group r10 = (Group) androidx.viewbinding.b.a(r38, R.id.group_select_finish_status);
        if (r10 == null) goto L71;
        r1 = R.id.icon_select_status;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r38, R.id.icon_select_status);
        if (r11 == null) goto L71;
        r1 = R.id.icon_set_secure_screen;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r38, R.id.icon_set_secure_screen);
        if (r12 == null) goto L71;
        r1 = R.id.input_et_room_create;
        YYEditText r13 = (YYEditText) androidx.viewbinding.b.a(r38, R.id.input_et_room_create);
        if (r13 == null) goto L71;
        r1 = R.id.iv_close;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r38, R.id.iv_close);
        if (r14 == null) goto L71;
        r1 = R.id.iv_left_icon;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r38, R.id.iv_left_icon);
        if (r15 == null) goto L71;
        r1 = R.id.iv_rec_scene;
        RoundConerImageView r16 = (RoundConerImageView) androidx.viewbinding.b.a(r38, R.id.iv_rec_scene);
        if (r16 == null) goto L71;
        r1 = R.id.iv_rec_scene_cover;
        RoundConerImageView r17 = (RoundConerImageView) androidx.viewbinding.b.a(r38, R.id.iv_rec_scene_cover);
        if (r17 == null) goto L71;
        r1 = R.id.iv_select_cover;
        RoundImageView r18 = (RoundImageView) androidx.viewbinding.b.a(r38, R.id.iv_select_cover);
        if (r18 == null) goto L71;
        r1 = R.id.iv_upload_icon;
        YYImageView r19 = (YYImageView) androidx.viewbinding.b.a(r38, R.id.iv_upload_icon);
        if (r19 == null) goto L71;
        r1 = R.id.ktv_3d_guide_v;
        BubbleRelativeLayout r20 = (BubbleRelativeLayout) androidx.viewbinding.b.a(r38, R.id.ktv_3d_guide_v);
        if (r20 == null) goto L71;
        r1 = R.id.rec_scene_bg_select;
        YYView r21 = (YYView) androidx.viewbinding.b.a(r38, R.id.rec_scene_bg_select);
        if (r21 == null) goto L71;
        r1 = R.id.rec_scene_group;
        Group r22 = (Group) androidx.viewbinding.b.a(r38, R.id.rec_scene_group);
        if (r22 == null) goto L71;
        r1 = R.id.red_dot_secure_screen;
        YYView r23 = (YYView) androidx.viewbinding.b.a(r38, R.id.red_dot_secure_screen);
        if (r23 == null) goto L71;
        r1 = R.id.rv_scene_labels;
        YYRecyclerView r24 = (YYRecyclerView) androidx.viewbinding.b.a(r38, R.id.rv_scene_labels);
        if (r24 == null) goto L71;
        r1 = R.id.scene_list;
        YYRecyclerView r25 = (YYRecyclerView) androidx.viewbinding.b.a(r38, R.id.scene_list);
        if (r25 == null) goto L71;
        r1 = R.id.scene_select_entrance_layout;
        YYLinearLayout r26 = (YYLinearLayout) androidx.viewbinding.b.a(r38, R.id.scene_select_entrance_layout);
        if (r26 == null) goto L71;
        r1 = R.id.select_cover_finish_bg;
        YYView r27 = (YYView) androidx.viewbinding.b.a(r38, R.id.select_cover_finish_bg);
        if (r27 == null) goto L71;
        r1 = R.id.tv_change_cover;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_change_cover);
        if (r28 == null) goto L71;
        r1 = R.id.tv_change_cover_2;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_change_cover_2);
        if (r29 == null) goto L71;
        r1 = R.id.tv_promoting_tips;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_promoting_tips);
        if (r30 == null) goto L71;
        r1 = R.id.tv_rec_buy;
        YYTextView r31 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_rec_buy);
        if (r31 == null) goto L71;
        r1 = R.id.tv_rec_preview;
        YYTextView r32 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_rec_preview);
        if (r32 == null) goto L71;
        r1 = R.id.tv_rec_scene;
        YYTextView r33 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_rec_scene);
        if (r33 == null) goto L71;
        r1 = R.id.tv_rec_scene_describe;
        YYTextView r34 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_rec_scene_describe);
        if (r34 == null) goto L71;
        r1 = R.id.tv_rec_scene_status;
        YYTextView r35 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_rec_scene_status);
        if (r35 == null) goto L71;
        r1 = R.id.tv_scene_name;
        YYTextView r36 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_scene_name);
        if (r36 == null) goto L71;
        r1 = R.id.tv_upload_cover_tips;
        YYTextView r37 = (YYTextView) androidx.viewbinding.b.a(r38, R.id.tv_upload_cover_tips);
        if (r37 == null) goto L71;
        return new g((ConstraintLayout) r38, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37);
    L71:
        throw new NullPointerException("Missing required view with ID: ".concat(r38.getResources().getResourceName(r1)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_3dparty_create_page, r3, false);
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
