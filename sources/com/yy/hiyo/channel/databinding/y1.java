package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class y1 implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYRelativeLayout C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final YYTextView E;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYRelativeLayout m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final RecycleImageView p;

    @NonNull
    public final YYRelativeLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYRelativeLayout s;

    @NonNull
    public final YYImageView t;

    @NonNull
    public final YYRelativeLayout u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYRelativeLayout w;

    @NonNull
    public final YYRelativeLayout x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final SimpleTitleBar z;

    private y1(@NonNull YYConstraintLayout r3, @NonNull YYRelativeLayout r4, @NonNull YYRecyclerView r5, @NonNull YYRelativeLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYImageView r10, @NonNull YYImageView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull YYRelativeLayout r14, @NonNull YYImageView r15, @NonNull YYImageView r16, @NonNull RecycleImageView r17, @NonNull YYRelativeLayout r18, @NonNull YYTextView r19, @NonNull YYRelativeLayout r20, @NonNull YYImageView r21, @NonNull YYRelativeLayout r22, @NonNull YYTextView r23, @NonNull YYRelativeLayout r24, @NonNull YYRelativeLayout r25, @NonNull YYTextView r26, @NonNull SimpleTitleBar r27, @NonNull YYTextView r28, @NonNull YYTextView r29, @NonNull YYRelativeLayout r30, @NonNull YYTextView r31, @NonNull YYTextView r32) {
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
    }

    @NonNull
    public static y1 a(@NonNull View r34) {
        int r1 = R.id.administrator_manage_rl;
        YYRelativeLayout r5 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.administrator_manage_rl);
        if (r5 == null) goto L63;
        r1 = R.id.administrator_recycler;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r34, R.id.administrator_recycler);
        if (r6 == null) goto L63;
        r1 = R.id.deleteRoomRl;
        YYRelativeLayout r7 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.deleteRoomRl);
        if (r7 == null) goto L63;
        r1 = R.id.deleteRoomTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.deleteRoomTv);
        if (r8 == null) goto L63;
        r1 = R.id.guestSpeakTipsLayout;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.guestSpeakTipsLayout);
        if (r9 == null) goto L63;
        r1 = R.id.icon_arrow4;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.icon_arrow4);
        if (r10 == null) goto L63;
        r1 = R.id.icon_arrow5;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.icon_arrow5);
        if (r11 == null) goto L63;
        r1 = R.id.icon_arrow8;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.icon_arrow8);
        if (r12 == null) goto L63;
        r1 = R.id.initiated_voice_switch;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.initiated_voice_switch);
        if (r13 == null) goto L63;
        r1 = R.id.ivMemberLabel;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.ivMemberLabel);
        if (r14 == null) goto L63;
        r1 = R.id.joinApproveRl;
        YYRelativeLayout r15 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.joinApproveRl);
        if (r15 == null) goto L63;
        r1 = R.id.join_need_apply_switch;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.join_need_apply_switch);
        if (r16 == null) goto L63;
        r1 = R.id.lbsIv;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.lbsIv);
        if (r17 == null) goto L63;
        r1 = R.id.lbsNoticeIv;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r34, R.id.lbsNoticeIv);
        if (r18 == null) goto L63;
        r1 = R.id.lbsRl;
        YYRelativeLayout r19 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.lbsRl);
        if (r19 == null) goto L63;
        r1 = R.id.lbsTitleTv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.lbsTitleTv);
        if (r20 == null) goto L63;
        r1 = R.id.managerPlayBgm;
        YYRelativeLayout r21 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.managerPlayBgm);
        if (r21 == null) goto L63;
        r1 = R.id.managerPlayBgmSwitch;
        YYImageView r22 = (YYImageView) androidx.viewbinding.b.a(r34, R.id.managerPlayBgmSwitch);
        if (r22 == null) goto L63;
        r1 = R.id.member_initiated_voice_rl;
        YYRelativeLayout r23 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.member_initiated_voice_rl);
        if (r23 == null) goto L63;
        r1 = R.id.memberLvSetting;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.memberLvSetting);
        if (r24 == null) goto L63;
        r1 = R.id.memberLvSettingRl;
        YYRelativeLayout r25 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.memberLvSettingRl);
        if (r25 == null) goto L63;
        r1 = R.id.speak_mode_rl;
        YYRelativeLayout r26 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.speak_mode_rl);
        if (r26 == null) goto L63;
        r1 = R.id.speak_mode_tv;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.speak_mode_tv);
        if (r27 == null) goto L63;
        r1 = R.id.title_bar;
        SimpleTitleBar r28 = (SimpleTitleBar) androidx.viewbinding.b.a(r34, R.id.title_bar);
        if (r28 == null) goto L63;
        r1 = R.id.tvMemberLabel;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.tvMemberLabel);
        if (r29 == null) goto L63;
        r1 = R.id.tvMemberLabelDesc;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.tvMemberLabelDesc);
        if (r30 == null) goto L63;
        r1 = R.id.voiceEnterModeLayout;
        YYRelativeLayout r31 = (YYRelativeLayout) androidx.viewbinding.b.a(r34, R.id.voiceEnterModeLayout);
        if (r31 == null) goto L63;
        r1 = R.id.voice_enter_mode_tv;
        YYTextView r32 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.voice_enter_mode_tv);
        if (r32 == null) goto L63;
        r1 = R.id.voiceTipsLayout;
        YYTextView r33 = (YYTextView) androidx.viewbinding.b.a(r34, R.id.voiceTipsLayout);
        if (r33 == null) goto L63;
        return new y1((YYConstraintLayout) r34, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
    L63:
        throw new NullPointerException("Missing required view with ID: ".concat(r34.getResources().getResourceName(r1)));
    }

    @NonNull
    public static y1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_manage, r3, false);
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
