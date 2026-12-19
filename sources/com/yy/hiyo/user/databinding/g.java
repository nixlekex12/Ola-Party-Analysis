package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.widget.MultiAvatarView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final MultiAvatarView i;

    @NonNull
    public final HagoOfficialLabel j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYConstraintLayout m;

    @NonNull
    public final YYLinearLayout n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYLinearLayout p;

    @NonNull
    public final YYLinearLayout q;

    @NonNull
    public final YYLinearLayout r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYLinearLayout u;

    @NonNull
    public final HeadFrameImageView v;

    @NonNull
    public final o w;

    @NonNull
    public final YYSvgaImageView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYTextView z;

    private g(@NonNull View r3, @NonNull YYImageView r4, @NonNull YYFrameLayout r5, @NonNull YYLinearLayout r6, @NonNull YYView r7, @NonNull CircleImageView r8, @NonNull RecycleImageView r9, @NonNull MultiAvatarView r10, @NonNull HagoOfficialLabel r11, @NonNull YYLinearLayout r12, @NonNull YYImageView r13, @NonNull YYConstraintLayout r14, @NonNull YYLinearLayout r15, @NonNull YYLinearLayout r16, @NonNull YYLinearLayout r17, @NonNull YYLinearLayout r18, @NonNull YYLinearLayout r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYLinearLayout r22, @NonNull HeadFrameImageView r23, @NonNull o r24, @NonNull YYSvgaImageView r25, @NonNull YYTextView r26, @NonNull YYTextView r27, @NonNull YYTextView r28, @NonNull YYTextView r29, @NonNull YYTextView r30) {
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
    }

    @NonNull
    public static g a(@NonNull View r30) {
        int r0 = R.id.certiIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r30, R.id.certiIv);
        if (r2 == null) goto L59;
        r0 = R.id.certiLayout;
        YYFrameLayout r3 = (YYFrameLayout) androidx.viewbinding.b.a(r30, R.id.certiLayout);
        if (r3 == null) goto L59;
        r0 = R.id.commonFollowLayout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.commonFollowLayout);
        if (r4 == null) goto L59;
        r0 = R.id.contentLayout;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r30, R.id.contentLayout);
        if (r5 == null) goto L59;
        r0 = R.id.defaultAvatarShade;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r30, R.id.defaultAvatarShade);
        if (r6 == null) goto L59;
        r0 = R.id.default_head_icon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r30, R.id.default_head_icon);
        if (r7 == null) goto L59;
        r0 = R.id.followAvatars;
        MultiAvatarView r8 = (MultiAvatarView) androidx.viewbinding.b.a(r30, R.id.followAvatars);
        if (r8 == null) goto L59;
        r0 = R.id.hagoOfficialIv;
        HagoOfficialLabel r9 = (HagoOfficialLabel) androidx.viewbinding.b.a(r30, R.id.hagoOfficialIv);
        if (r9 == null) goto L59;
        r0 = R.id.inRoomLayout;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.inRoomLayout);
        if (r10 == null) goto L59;
        r0 = R.id.ivSex;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r30, R.id.ivSex);
        if (r11 == null) goto L59;
        r0 = R.id.layoutAge;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r30, R.id.layoutAge);
        if (r12 == null) goto L59;
        r0 = R.id.layoutLocation;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.layoutLocation);
        if (r13 == null) goto L59;
        r0 = R.id.lnpp_no_location;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.lnpp_no_location);
        if (r14 == null) goto L59;
        r0 = R.id.lnpp_whole_location;
        YYLinearLayout r15 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.lnpp_whole_location);
        if (r15 == null) goto L59;
        r0 = R.id.newOnlineLayout;
        YYLinearLayout r16 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.newOnlineLayout);
        if (r16 == null) goto L59;
        r0 = R.id.new_online_online;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.new_online_online);
        if (r17 == null) goto L59;
        r0 = R.id.new_online_time;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.new_online_time);
        if (r18 == null) goto L59;
        r0 = R.id.onlineTv;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.onlineTv);
        if (r19 == null) goto L59;
        r0 = R.id.personLayout;
        YYLinearLayout r20 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.personLayout);
        if (r20 == null) goto L59;
        r0 = R.id.profileAvatar;
        HeadFrameImageView r21 = (HeadFrameImageView) androidx.viewbinding.b.a(r30, R.id.profileAvatar);
        if (r21 == null) goto L59;
        r0 = R.id.relationLayout;
        View r22 = androidx.viewbinding.b.a(r30, R.id.relationLayout);
        if (r22 == null) goto L59;
        o r23 = o.a(r22);
        r0 = R.id.svgaParty;
        YYSvgaImageView r24 = (YYSvgaImageView) androidx.viewbinding.b.a(r30, R.id.svgaParty);
        if (r24 == null) goto L59;
        r0 = R.id.tvAge;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tvAge);
        if (r25 == null) goto L59;
        r0 = R.id.tvCommonFollow;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tvCommonFollow);
        if (r26 == null) goto L59;
        r0 = R.id.tvLocation;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tvLocation);
        if (r27 == null) goto L59;
        r0 = R.id.tvName;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tvName);
        if (r28 == null) goto L59;
        r0 = R.id.tvVid;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tvVid);
        if (r29 == null) goto L59;
        return new g(r30, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29);
    L59:
        throw new NullPointerException("Missing required view with ID: ".concat(r30.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_new_profile_personal_v2, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
