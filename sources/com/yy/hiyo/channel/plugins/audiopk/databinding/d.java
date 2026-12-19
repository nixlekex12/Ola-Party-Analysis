package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Space b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYRelativeLayout h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYImageView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYView v;

    @NonNull
    public final YYView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYTextView z;

    private d(@NonNull YYConstraintLayout r3, @NonNull Space r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYRelativeLayout r9, @NonNull RoundImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYImageView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYLinearLayout r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYImageView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull YYView r23, @NonNull YYView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull YYTextView r27) {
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
    public static d a(@NonNull View r29) {
        int r1 = R.id.bottomBtnSpace;
        Space r5 = (Space) androidx.viewbinding.b.a(r29, R.id.bottomBtnSpace);
        if (r5 == null) goto L53;
        r1 = R.id.iconHelp;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.iconHelp);
        if (r6 == null) goto L53;
        r1 = R.id.iconPunish;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r29, R.id.iconPunish);
        if (r7 == null) goto L53;
        r1 = R.id.matchBtn;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r29, R.id.matchBtn);
        if (r8 == null) goto L53;
        r1 = R.id.ownerActivityDetails;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.ownerActivityDetails);
        if (r9 == null) goto L53;
        r1 = R.id.ownerActivityLy;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r29, R.id.ownerActivityLy);
        if (r10 == null) goto L53;
        r1 = R.id.ownerIcon;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r29, R.id.ownerIcon);
        if (r11 == null) goto L53;
        r1 = R.id.ownerName;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.ownerName);
        if (r12 == null) goto L53;
        r1 = R.id.ownerValues;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.ownerValues);
        if (r13 == null) goto L53;
        r1 = R.id.ownerValuesIcon;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.ownerValuesIcon);
        if (r14 == null) goto L53;
        r1 = R.id.ownerValuesTips;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.ownerValuesTips);
        if (r15 == null) goto L53;
        r1 = R.id.punishLabel;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.punishLabel);
        if (r16 == null) goto L53;
        r1 = R.id.punishLy;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r29, R.id.punishLy);
        if (r17 == null) goto L53;
        r1 = R.id.punishValue;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.punishValue);
        if (r18 == null) goto L53;
        r1 = R.id.randomMatch;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.randomMatch);
        if (r19 == null) goto L53;
        r1 = R.id.selectUserBtn;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.selectUserBtn);
        if (r20 == null) goto L53;
        r1 = R.id.switchNoticeBtn;
        YYImageView r21 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.switchNoticeBtn);
        if (r21 == null) goto L53;
        r1 = R.id.switchNoticeLabel;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.switchNoticeLabel);
        if (r22 == null) goto L53;
        r1 = R.id.timeLabel;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.timeLabel);
        if (r23 == null) goto L53;
        r1 = R.id.timeLine;
        YYView r24 = (YYView) androidx.viewbinding.b.a(r29, R.id.timeLine);
        if (r24 == null) goto L53;
        r1 = R.id.timeLine0;
        YYView r25 = (YYView) androidx.viewbinding.b.a(r29, R.id.timeLine0);
        if (r25 == null) goto L53;
        r1 = R.id.timeRange;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.timeRange);
        if (r26 == null) goto L53;
        r1 = R.id.timeValue;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.timeValue);
        if (r27 == null) goto L53;
        r1 = R.id.title;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.title);
        if (r28 == null) goto L53;
        return new d((YYConstraintLayout) r29, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    L53:
        throw new NullPointerException("Missing required view with ID: ".concat(r29.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_audio_pk_invite_header_item, r3, false);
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
