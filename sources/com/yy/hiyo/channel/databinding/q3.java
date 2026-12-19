package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.FansBadgeView;
import com.yy.weight.edit.FixEditTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class q3 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final FansBadgeView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final FixEditTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYFrameLayout i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final s3 m;

    @NonNull
    public final YYRecyclerView n;

    @NonNull
    public final YYView o;

    private q3(@NonNull YYFrameLayout r1, @NonNull YYSvgaImageView r2, @NonNull YYTextView r3, @NonNull FansBadgeView r4, @NonNull YYLinearLayout r5, @NonNull FixEditTextView r6, @NonNull RecycleImageView r7, @NonNull YYFrameLayout r8, @NonNull YYImageView r9, @NonNull YYImageView r10, @NonNull YYLinearLayout r11, @NonNull s3 r12, @NonNull YYRecyclerView r13, @NonNull YYView r14) {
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
    }

    @NonNull
    public static q3 a(@NonNull View r18) {
        int r1 = R.id.barrageSwitch;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r18, R.id.barrageSwitch);
        if (r5 == null) goto L31;
        r1 = R.id.curFanBadgeTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.curFanBadgeTv);
        if (r6 == null) goto L31;
        r1 = R.id.curFanBadgeView;
        FansBadgeView r7 = (FansBadgeView) androidx.viewbinding.b.a(r18, R.id.curFanBadgeView);
        if (r7 == null) goto L31;
        r1 = R.id.curFansBadgeContainer;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.curFansBadgeContainer);
        if (r8 == null) goto L31;
        r1 = R.id.et_msg;
        FixEditTextView r9 = (FixEditTextView) androidx.viewbinding.b.a(r18, R.id.et_msg);
        if (r9 == null) goto L31;
        r1 = R.id.fansBadgeArrowIv;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.fansBadgeArrowIv);
        if (r10 == null) goto L31;
        r1 = R.id.fl_ext;
        YYFrameLayout r11 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.fl_ext);
        if (r11 == null) goto L31;
        r1 = R.id.iv_emoji;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.iv_emoji);
        if (r12 == null) goto L31;
        r1 = R.id.iv_send_btn;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.iv_send_btn);
        if (r13 == null) goto L31;
        r1 = R.id.layout_inputting;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.layout_inputting);
        if (r14 == null) goto L31;
        r1 = R.id.layout_quote;
        View r2 = androidx.viewbinding.b.a(r18, R.id.layout_quote);
        if (r2 == null) goto L31;
        s3 r15 = s3.a(r2);
        r1 = R.id.rv_quick_msg;
        YYRecyclerView r16 = (YYRecyclerView) androidx.viewbinding.b.a(r18, R.id.rv_quick_msg);
        if (r16 == null) goto L31;
        r1 = R.id.view_else;
        YYView r17 = (YYView) androidx.viewbinding.b.a(r18, R.id.view_else);
        if (r17 == null) goto L31;
        return new q3((YYFrameLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static q3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static q3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_input_dialog_channel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
