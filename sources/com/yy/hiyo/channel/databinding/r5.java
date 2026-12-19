package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.spaceroomprofile.SpaceRoomProfileLevelView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class r5 implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYRelativeLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYRelativeLayout h;

    @NonNull
    public final YYRelativeLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final View l;

    @NonNull
    public final View m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final SpaceRoomProfileLevelView o;

    @NonNull
    public final YYRelativeLayout p;

    @NonNull
    public final RoundImageView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final View s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final RoundImageView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    private r5(@NonNull YYScrollView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYRelativeLayout r7, @NonNull YYTextView r8, @NonNull YYRelativeLayout r9, @NonNull YYRelativeLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull View r13, @NonNull View r14, @NonNull YYTextView r15, @NonNull SpaceRoomProfileLevelView r16, @NonNull YYRelativeLayout r17, @NonNull RoundImageView r18, @NonNull YYTextView r19, @NonNull View r20, @NonNull YYTextView r21, @NonNull RoundImageView r22, @NonNull YYTextView r23, @NonNull YYTextView r24) {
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
    }

    @NonNull
    public static r5 a(@NonNull View r26) {
        int r1 = R.id.icon_arrow4;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r26, R.id.icon_arrow4);
        if (r5 == null) goto L47;
        r1 = R.id.icon_arrow5;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r26, R.id.icon_arrow5);
        if (r6 == null) goto L47;
        r1 = R.id.icon_arrow6;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r26, R.id.icon_arrow6);
        if (r7 == null) goto L47;
        r1 = R.id.masterRl;
        YYRelativeLayout r8 = (YYRelativeLayout) androidx.viewbinding.b.a(r26, R.id.masterRl);
        if (r8 == null) goto L47;
        r1 = R.id.seat_num_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.seat_num_tv);
        if (r9 == null) goto L47;
        r1 = R.id.setMicLimitRl;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r26, R.id.setMicLimitRl);
        if (r10 == null) goto L47;
        r1 = R.id.speak_mode_rl;
        YYRelativeLayout r11 = (YYRelativeLayout) androidx.viewbinding.b.a(r26, R.id.speak_mode_rl);
        if (r11 == null) goto L47;
        r1 = R.id.speak_mode_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.speak_mode_tv);
        if (r12 == null) goto L47;
        r1 = R.id.vsrpi_change_cover;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.vsrpi_change_cover);
        if (r13 == null) goto L47;
        r1 = R.id.vsrpi_copy;
        View r14 = androidx.viewbinding.b.a(r26, R.id.vsrpi_copy);
        if (r14 == null) goto L47;
        r1 = R.id.vsrpi_edit;
        View r15 = androidx.viewbinding.b.a(r26, R.id.vsrpi_edit);
        if (r15 == null) goto L47;
        r1 = R.id.vsrpi_follow;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.vsrpi_follow);
        if (r16 == null) goto L47;
        r1 = R.id.vsrpi_level;
        SpaceRoomProfileLevelView r17 = (SpaceRoomProfileLevelView) androidx.viewbinding.b.a(r26, R.id.vsrpi_level);
        if (r17 == null) goto L47;
        r1 = R.id.vsrpi_owner_layout;
        YYRelativeLayout r18 = (YYRelativeLayout) androidx.viewbinding.b.a(r26, R.id.vsrpi_owner_layout);
        if (r18 == null) goto L47;
        r1 = R.id.vsrpi_owner_logo;
        RoundImageView r19 = (RoundImageView) androidx.viewbinding.b.a(r26, R.id.vsrpi_owner_logo);
        if (r19 == null) goto L47;
        r1 = R.id.vsrpi_owner_name;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.vsrpi_owner_name);
        if (r20 == null) goto L47;
        r1 = R.id.vsrpi_report;
        View r21 = androidx.viewbinding.b.a(r26, R.id.vsrpi_report);
        if (r21 == null) goto L47;
        r1 = R.id.vsrpi_room_id;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.vsrpi_room_id);
        if (r22 == null) goto L47;
        r1 = R.id.vsrpi_room_logo;
        RoundImageView r23 = (RoundImageView) androidx.viewbinding.b.a(r26, R.id.vsrpi_room_logo);
        if (r23 == null) goto L47;
        r1 = R.id.vsrpi_room_name;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.vsrpi_room_name);
        if (r24 == null) goto L47;
        r1 = R.id.vsrpi_scene_decoration;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.vsrpi_scene_decoration);
        if (r25 == null) goto L47;
        return new r5((YYScrollView) r26, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r26.getResources().getResourceName(r1)));
    }

    @NonNull
    public static r5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_profile_info, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYScrollView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
