package com.yy.hiyo.channel.plugins.innerpk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final CommonPickerListView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    private a(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYFrameLayout r6, @NonNull YYTextView r7, @NonNull YYLinearLayout r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYView r12, @NonNull YYView r13, @NonNull CommonPickerListView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19) {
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
    }

    @NonNull
    public static a a(@NonNull View r21) {
        int r1 = R.id.iconHelp;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.iconHelp);
        if (r5 == null) goto L37;
        r1 = R.id.iconPunish;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.iconPunish);
        if (r6 == null) goto L37;
        r1 = R.id.pickerContainer;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r21, R.id.pickerContainer);
        if (r7 == null) goto L37;
        r1 = R.id.punishLabel;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.punishLabel);
        if (r8 == null) goto L37;
        r1 = R.id.punishLy;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r21, R.id.punishLy);
        if (r9 == null) goto L37;
        r1 = R.id.punishValue;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.punishValue);
        if (r10 == null) goto L37;
        r1 = R.id.selectUserBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.selectUserBtn);
        if (r11 == null) goto L37;
        r1 = R.id.timeLabel;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.timeLabel);
        if (r12 == null) goto L37;
        r1 = R.id.timeLine;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r21, R.id.timeLine);
        if (r13 == null) goto L37;
        r1 = R.id.timeLine0;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r21, R.id.timeLine0);
        if (r14 == null) goto L37;
        r1 = R.id.timeListView;
        CommonPickerListView r15 = (CommonPickerListView) androidx.viewbinding.b.a(r21, R.id.timeListView);
        if (r15 == null) goto L37;
        r1 = R.id.timePickCancelTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.timePickCancelTv);
        if (r16 == null) goto L37;
        r1 = R.id.timePickOkTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.timePickOkTv);
        if (r17 == null) goto L37;
        r1 = R.id.timePickTitleTv;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.timePickTitleTv);
        if (r18 == null) goto L37;
        r1 = R.id.timeValue;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.timeValue);
        if (r19 == null) goto L37;
        r1 = R.id.title;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.title);
        if (r20 == null) goto L37;
        return new a((YYConstraintLayout) r21, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_inner_pk_invite_panel, r3, false);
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
