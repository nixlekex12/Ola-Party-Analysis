package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.module.endpage.view.StarRewardInfoView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final StarRewardInfoView h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    private b(@NonNull View r3, @NonNull YYImageView r4, @NonNull YYLinearLayout r5, @NonNull YYImageView r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull StarRewardInfoView r9, @NonNull YYLinearLayout r10, @NonNull YYTextView r11, @NonNull YYView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYView r16, @NonNull YYTextView r17, @NonNull YYTextView r18) {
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
    }

    @NonNull
    public static b a(@NonNull View r18) {
        int r0 = R.id.arrowImg;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.arrowImg);
        if (r2 == null) goto L35;
        r0 = R.id.beanContainer;
        YYLinearLayout r3 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.beanContainer);
        if (r3 == null) goto L35;
        r0 = R.id.beanQuestionImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.beanQuestionImg);
        if (r4 == null) goto L35;
        r0 = R.id.divider;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r18, R.id.divider);
        if (r5 == null) goto L35;
        r0 = R.id.divider1;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r18, R.id.divider1);
        if (r6 == null) goto L35;
        r0 = R.id.starInfoView;
        StarRewardInfoView r7 = (StarRewardInfoView) androidx.viewbinding.b.a(r18, R.id.starInfoView);
        if (r7 == null) goto L35;
        r0 = R.id.taskContainer;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.taskContainer);
        if (r8 == null) goto L35;
        r0 = R.id.todayBeanText;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.todayBeanText);
        if (r9 == null) goto L35;
        r0 = R.id.todayFansClubLine;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r18, R.id.todayFansClubLine);
        if (r10 == null) goto L35;
        r0 = R.id.todayFansClubText;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.todayFansClubText);
        if (r11 == null) goto L35;
        r0 = R.id.todayFansClubValueText;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.todayFansClubValueText);
        if (r12 == null) goto L35;
        r0 = R.id.todayValueText;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.todayValueText);
        if (r13 == null) goto L35;
        r0 = R.id.top_bg;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r18, R.id.top_bg);
        if (r14 == null) goto L35;
        r0 = R.id.tvLiveDataTitle;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvLiveDataTitle);
        if (r15 == null) goto L35;
        r0 = R.id.tv_start_live_time;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_start_live_time);
        if (r16 == null) goto L35;
        return new b(r18, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_drawer_live_data_layout_v2, r2);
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
