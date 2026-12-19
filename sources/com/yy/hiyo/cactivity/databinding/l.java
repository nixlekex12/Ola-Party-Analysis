package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYConstraintLayout B;

    @NonNull
    public final YYConstraintLayout C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final YYTextView E;

    @NonNull
    public final CommonStatusLayout F;

    @NonNull
    public final YYRecyclerView G;

    @NonNull
    public final SimpleTitleBar H;

    @NonNull
    public final YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYTextView f916J;

    @NonNull
    public final YYTextView K;

    @NonNull
    public final YYTextView L;

    @NonNull
    public final YYTextView M;

    @NonNull
    public final YYTextView N;

    @NonNull
    public final YYTextView O;

    @NonNull
    public final YYTextView P;

    @NonNull
    public final YYTextView Q;

    @NonNull
    public final YYTextView R;

    @NonNull
    public final YYTextView S;

    @NonNull
    public final Switch T;

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final Switch d;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final View h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYScrollView m;

    @NonNull
    public final YYView n;

    @NonNull
    public final YYView o;

    @NonNull
    public final YYConstraintLayout p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYEditText s;

    @NonNull
    public final YYEditText t;

    @NonNull
    public final YYFrameLayout u;

    @NonNull
    public final YYImageView v;

    @NonNull
    public final YYImageView w;

    @NonNull
    public final RoundImageView x;

    @NonNull
    public final YYImageView y;

    @NonNull
    public final YYLinearLayout z;

    private l(@NonNull YYLinearLayout r3, @NonNull TextView r4, @NonNull YYConstraintLayout r5, @NonNull Switch r6, @NonNull LinearLayout r7, @NonNull RoundImageView r8, @NonNull View r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYScrollView r14, @NonNull YYView r15, @NonNull YYView r16, @NonNull YYConstraintLayout r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYEditText r20, @NonNull YYEditText r21, @NonNull YYFrameLayout r22, @NonNull YYImageView r23, @NonNull YYImageView r24, @NonNull RoundImageView r25, @NonNull YYImageView r26, @NonNull YYLinearLayout r27, @NonNull YYTextView r28, @NonNull YYConstraintLayout r29, @NonNull YYConstraintLayout r30, @NonNull YYTextView r31, @NonNull YYTextView r32, @NonNull CommonStatusLayout r33, @NonNull YYRecyclerView r34, @NonNull SimpleTitleBar r35, @NonNull YYTextView r36, @NonNull YYTextView r37, @NonNull YYTextView r38, @NonNull YYTextView r39, @NonNull YYTextView r40, @NonNull YYTextView r41, @NonNull YYTextView r42, @NonNull YYTextView r43, @NonNull YYTextView r44, @NonNull YYTextView r45, @NonNull YYTextView r46, @NonNull Switch r47) {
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
        this.f916J = r37;
        this.K = r38;
        this.L = r39;
        this.M = r40;
        this.N = r41;
        this.O = r42;
        this.P = r43;
        this.Q = r44;
        this.R = r45;
        this.S = r46;
        this.T = r47;
    }

    @NonNull
    public static l a(@NonNull View r49) {
        int r1 = R.id.add_award_btn;
        TextView r5 = (TextView) androidx.viewbinding.b.a(r49, R.id.add_award_btn);
        if (r5 == null) goto L93;
        r1 = R.id.award_container;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r49, R.id.award_container);
        if (r6 == null) goto L93;
        r1 = R.id.award_switch;
        Switch r7 = (Switch) androidx.viewbinding.b.a(r49, R.id.award_switch);
        if (r7 == null) goto L93;
        r1 = R.id.awards_layout;
        LinearLayout r8 = (LinearLayout) androidx.viewbinding.b.a(r49, R.id.awards_layout);
        if (r8 == null) goto L93;
        r1 = R.id.bg_cover;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r49, R.id.bg_cover);
        if (r9 == null) goto L93;
        r1 = R.id.bottom_line;
        View r10 = androidx.viewbinding.b.a(r49, R.id.bottom_line);
        if (r10 == null) goto L93;
        r1 = R.id.btn_create;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.btn_create);
        if (r11 == null) goto L93;
        r1 = R.id.btn_upload_img;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.btn_upload_img);
        if (r12 == null) goto L93;
        r1 = R.id.ca_tv_award_desc;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.ca_tv_award_desc);
        if (r13 == null) goto L93;
        r1 = R.id.ca_tv_award_title;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.ca_tv_award_title);
        if (r14 == null) goto L93;
        r1 = R.id.content_layout;
        YYScrollView r15 = (YYScrollView) androidx.viewbinding.b.a(r49, R.id.content_layout);
        if (r15 == null) goto L93;
        r1 = R.id.divider1;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r49, R.id.divider1);
        if (r16 == null) goto L93;
        r1 = R.id.divider2;
        YYView r17 = (YYView) androidx.viewbinding.b.a(r49, R.id.divider2);
        if (r17 == null) goto L93;
        r1 = R.id.endTimeContainer;
        YYConstraintLayout r18 = (YYConstraintLayout) androidx.viewbinding.b.a(r49, R.id.endTimeContainer);
        if (r18 == null) goto L93;
        r1 = R.id.endTimeTitle;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.endTimeTitle);
        if (r19 == null) goto L93;
        r1 = R.id.endTimeValue;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.endTimeValue);
        if (r20 == null) goto L93;
        r1 = R.id.et_activity_detail;
        YYEditText r21 = (YYEditText) androidx.viewbinding.b.a(r49, R.id.et_activity_detail);
        if (r21 == null) goto L93;
        r1 = R.id.et_activity_name;
        YYEditText r22 = (YYEditText) androidx.viewbinding.b.a(r49, R.id.et_activity_name);
        if (r22 == null) goto L93;
        r1 = R.id.iv_change_cover;
        YYFrameLayout r23 = (YYFrameLayout) androidx.viewbinding.b.a(r49, R.id.iv_change_cover);
        if (r23 == null) goto L93;
        r1 = R.id.iv_copy_id;
        YYImageView r24 = (YYImageView) androidx.viewbinding.b.a(r49, R.id.iv_copy_id);
        if (r24 == null) goto L93;
        r1 = R.id.iv_help;
        YYImageView r25 = (YYImageView) androidx.viewbinding.b.a(r49, R.id.iv_help);
        if (r25 == null) goto L93;
        r1 = R.id.iv_room_cover;
        RoundImageView r26 = (RoundImageView) androidx.viewbinding.b.a(r49, R.id.iv_room_cover);
        if (r26 == null) goto L93;
        r1 = R.id.iv_upload_img;
        YYImageView r27 = (YYImageView) androidx.viewbinding.b.a(r49, R.id.iv_upload_img);
        if (r27 == null) goto L93;
        r1 = R.id.minDescLayout;
        YYLinearLayout r28 = (YYLinearLayout) androidx.viewbinding.b.a(r49, R.id.minDescLayout);
        if (r28 == null) goto L93;
        r1 = R.id.minDescTv;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.minDescTv);
        if (r29 == null) goto L93;
        r1 = R.id.permissionContainer;
        YYConstraintLayout r30 = (YYConstraintLayout) androidx.viewbinding.b.a(r49, R.id.permissionContainer);
        if (r30 == null) goto L93;
        r1 = R.id.startTimeContainer;
        YYConstraintLayout r31 = (YYConstraintLayout) androidx.viewbinding.b.a(r49, R.id.startTimeContainer);
        if (r31 == null) goto L93;
        r1 = R.id.startTimeTitle;
        YYTextView r32 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.startTimeTitle);
        if (r32 == null) goto L93;
        r1 = R.id.startTimeValue;
        YYTextView r33 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.startTimeValue);
        if (r33 == null) goto L93;
        r1 = R.id.status_layout;
        CommonStatusLayout r34 = (CommonStatusLayout) androidx.viewbinding.b.a(r49, R.id.status_layout);
        if (r34 == null) goto L93;
        r1 = R.id.theme_list;
        YYRecyclerView r35 = (YYRecyclerView) androidx.viewbinding.b.a(r49, R.id.theme_list);
        if (r35 == null) goto L93;
        r1 = R.id.title_bar;
        SimpleTitleBar r36 = (SimpleTitleBar) androidx.viewbinding.b.a(r49, R.id.title_bar);
        if (r36 == null) goto L93;
        r1 = R.id.tv_activity_detail;
        YYTextView r37 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_activity_detail);
        if (r37 == null) goto L93;
        r1 = R.id.tv_activity_name;
        YYTextView r38 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_activity_name);
        if (r38 == null) goto L93;
        r1 = R.id.tv_activity_time;
        YYTextView r39 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_activity_time);
        if (r39 == null) goto L93;
        r1 = R.id.tvCoverTip;
        YYTextView r40 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tvCoverTip);
        if (r40 == null) goto L93;
        r1 = R.id.tvEndDate;
        YYTextView r41 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tvEndDate);
        if (r41 == null) goto L93;
        r1 = R.id.tv_permission_desc;
        YYTextView r42 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_permission_desc);
        if (r42 == null) goto L93;
        r1 = R.id.tv_permission_title;
        YYTextView r43 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_permission_title);
        if (r43 == null) goto L93;
        r1 = R.id.tv_room_id;
        YYTextView r44 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_room_id);
        if (r44 == null) goto L93;
        r1 = R.id.tv_room_name;
        YYTextView r45 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_room_name);
        if (r45 == null) goto L93;
        r1 = R.id.tvStartDate;
        YYTextView r46 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tvStartDate);
        if (r46 == null) goto L93;
        r1 = R.id.tv_theme_title;
        YYTextView r47 = (YYTextView) androidx.viewbinding.b.a(r49, R.id.tv_theme_title);
        if (r47 == null) goto L93;
        r1 = R.id.visitorSwitch;
        Switch r48 = (Switch) androidx.viewbinding.b.a(r49, R.id.visitorSwitch);
        if (r48 == null) goto L93;
        return new l((YYLinearLayout) r49, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48);
    L93:
        throw new NullPointerException("Missing required view with ID: ".concat(r49.getResources().getResourceName(r1)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_activity_create_window, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
