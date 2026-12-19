package com.yy.hiyo.channel.module.recommend.databinding;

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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.module.recommend.v6.widget.PartialCircleImageView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final Group g;

    @NonNull
    public final Group h;

    @NonNull
    public final Group i;

    @NonNull
    public final Group j;

    @NonNull
    public final Guideline k;

    @NonNull
    public final Guideline l;

    @NonNull
    public final Guideline m;

    @NonNull
    public final NiceImageView n;

    @NonNull
    public final NiceImageView o;

    @NonNull
    public final NiceImageView p;

    @NonNull
    public final RecycleImageView q;

    @NonNull
    public final YYView r;

    @NonNull
    public final NiceImageView s;

    @NonNull
    public final NiceImageView t;

    @NonNull
    public final NiceImageView u;

    @NonNull
    public final PartialCircleImageView v;

    @NonNull
    public final PartialCircleImageView w;

    @NonNull
    public final PartialCircleImageView x;

    @NonNull
    public final YYView y;

    @NonNull
    public final YYView z;

    private n0(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull CircleImageView r7, @NonNull Group r8, @NonNull Group r9, @NonNull Group r10, @NonNull Group r11, @NonNull Guideline r12, @NonNull Guideline r13, @NonNull Guideline r14, @NonNull NiceImageView r15, @NonNull NiceImageView r16, @NonNull NiceImageView r17, @NonNull RecycleImageView r18, @NonNull YYView r19, @NonNull NiceImageView r20, @NonNull NiceImageView r21, @NonNull NiceImageView r22, @NonNull PartialCircleImageView r23, @NonNull PartialCircleImageView r24, @NonNull PartialCircleImageView r25, @NonNull YYView r26, @NonNull YYView r27, @NonNull YYTextView r28, @NonNull YYTextView r29) {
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
    public static n0 a(@NonNull View r31) {
        int r1 = R.id.bubbleArrow;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r31, R.id.bubbleArrow);
        if (r5 == null) goto L57;
        r1 = R.id.civAvatar1;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r31, R.id.civAvatar1);
        if (r6 == null) goto L57;
        r1 = R.id.civAvatar2;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r31, R.id.civAvatar2);
        if (r7 == null) goto L57;
        r1 = R.id.civAvatar3;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r31, R.id.civAvatar3);
        if (r8 == null) goto L57;
        r1 = R.id.groupChatAvatar;
        Group r9 = (Group) androidx.viewbinding.b.a(r31, R.id.groupChatAvatar);
        if (r9 == null) goto L57;
        r1 = R.id.groupCircleAvatar;
        Group r10 = (Group) androidx.viewbinding.b.a(r31, R.id.groupCircleAvatar);
        if (r10 == null) goto L57;
        r1 = R.id.groupMultiVideo;
        Group r11 = (Group) androidx.viewbinding.b.a(r31, R.id.groupMultiVideo);
        if (r11 == null) goto L57;
        r1 = R.id.groupRoundAvatar;
        Group r12 = (Group) androidx.viewbinding.b.a(r31, R.id.groupRoundAvatar);
        if (r12 == null) goto L57;
        r1 = R.id.horizontal_guide_line;
        Guideline r13 = (Guideline) androidx.viewbinding.b.a(r31, R.id.horizontal_guide_line);
        if (r13 == null) goto L57;
        r1 = R.id.horizontal_guide_line_1;
        Guideline r14 = (Guideline) androidx.viewbinding.b.a(r31, R.id.horizontal_guide_line_1);
        if (r14 == null) goto L57;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r15 = (Guideline) androidx.viewbinding.b.a(r31, R.id.horizontal_guide_line_2);
        if (r15 == null) goto L57;
        r1 = R.id.ivAvatar1;
        NiceImageView r16 = (NiceImageView) androidx.viewbinding.b.a(r31, R.id.ivAvatar1);
        if (r16 == null) goto L57;
        r1 = R.id.ivAvatar2;
        NiceImageView r17 = (NiceImageView) androidx.viewbinding.b.a(r31, R.id.ivAvatar2);
        if (r17 == null) goto L57;
        r1 = R.id.ivAvatar3;
        NiceImageView r18 = (NiceImageView) androidx.viewbinding.b.a(r31, R.id.ivAvatar3);
        if (r18 == null) goto L57;
        r1 = R.id.ivBackground;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r31, R.id.ivBackground);
        if (r19 == null) goto L57;
        r1 = R.id.multivideoTray;
        YYView r20 = (YYView) androidx.viewbinding.b.a(r31, R.id.multivideoTray);
        if (r20 == null) goto L57;
        r1 = R.id.nivAvatar1;
        NiceImageView r21 = (NiceImageView) androidx.viewbinding.b.a(r31, R.id.nivAvatar1);
        if (r21 == null) goto L57;
        r1 = R.id.nivAvatar2;
        NiceImageView r22 = (NiceImageView) androidx.viewbinding.b.a(r31, R.id.nivAvatar2);
        if (r22 == null) goto L57;
        r1 = R.id.nivAvatar3;
        NiceImageView r23 = (NiceImageView) androidx.viewbinding.b.a(r31, R.id.nivAvatar3);
        if (r23 == null) goto L57;
        r1 = R.id.pivAvatar1;
        PartialCircleImageView r24 = (PartialCircleImageView) androidx.viewbinding.b.a(r31, R.id.pivAvatar1);
        if (r24 == null) goto L57;
        r1 = R.id.pivAvatar2;
        PartialCircleImageView r25 = (PartialCircleImageView) androidx.viewbinding.b.a(r31, R.id.pivAvatar2);
        if (r25 == null) goto L57;
        r1 = R.id.pivAvatar3;
        PartialCircleImageView r26 = (PartialCircleImageView) androidx.viewbinding.b.a(r31, R.id.pivAvatar3);
        if (r26 == null) goto L57;
        r1 = R.id.red_dot;
        YYView r27 = (YYView) androidx.viewbinding.b.a(r31, R.id.red_dot);
        if (r27 == null) goto L57;
        r1 = R.id.textBackground;
        YYView r28 = (YYView) androidx.viewbinding.b.a(r31, R.id.textBackground);
        if (r28 == null) goto L57;
        r1 = R.id.tvDesc;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvDesc);
        if (r29 == null) goto L57;
        r1 = R.id.tvTitle;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r31, R.id.tvTitle);
        if (r30 == null) goto L57;
        return new n0((YYConstraintLayout) r31, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30);
    L57:
        throw new NullPointerException("Missing required view with ID: ".concat(r31.getResources().getResourceName(r1)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_guide, r3, false);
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
