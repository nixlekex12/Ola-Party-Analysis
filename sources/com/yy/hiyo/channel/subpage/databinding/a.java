package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    private a(@NonNull View r1, @NonNull YYRelativeLayout r2, @NonNull YYView r3, @NonNull YYView r4, @NonNull YYConstraintLayout r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static a a(@NonNull View r17) {
        int r0 = R.id.layoutLiveDataTitle;
        YYRelativeLayout r2 = (YYRelativeLayout) androidx.viewbinding.b.a(r17, R.id.layoutLiveDataTitle);
        if (r2 == null) goto L33;
        r0 = R.id.liveTimeDivider0;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r17, R.id.liveTimeDivider0);
        if (r3 == null) goto L33;
        r0 = R.id.liveTimeDivider1;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r17, R.id.liveTimeDivider1);
        if (r4 == null) goto L33;
        r0 = R.id.liveTimeLayout;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.liveTimeLayout);
        if (r5 == null) goto L33;
        r0 = R.id.liveTimeLine;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r17, R.id.liveTimeLine);
        if (r6 == null) goto L33;
        r0 = R.id.tvBeanLabel;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvBeanLabel);
        if (r7 == null) goto L33;
        r0 = R.id.tvBeanNum;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvBeanNum);
        if (r8 == null) goto L33;
        r0 = R.id.tvCharismaLabel;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvCharismaLabel);
        if (r9 == null) goto L33;
        r0 = R.id.tvCharismaNum;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvCharismaNum);
        if (r10 == null) goto L33;
        r0 = R.id.tvLiveDataTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvLiveDataTitle);
        if (r11 == null) goto L33;
        r0 = R.id.tvLiveTime;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvLiveTime);
        if (r12 == null) goto L33;
        r0 = R.id.tvLiveTimeLabel;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvLiveTimeLabel);
        if (r13 == null) goto L33;
        r0 = R.id.tvTodayBeanLabel;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvTodayBeanLabel);
        if (r14 == null) goto L33;
        r0 = R.id.tvTodayBeanNum;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvTodayBeanNum);
        if (r15 == null) goto L33;
        return new a(r17, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_drawer_live_data_layout, r2);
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
