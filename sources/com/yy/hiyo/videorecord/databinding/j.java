package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.record.imagecrop.view.DoubleFakeSeekBar;
import com.yy.hiyo.record.imagecrop.view.ScaleCropImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final RadioGroup c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final ScaleCropImageView f;

    @NonNull
    public final RadioButton g;

    @NonNull
    public final RadioButton h;

    @NonNull
    public final RadioButton i;

    @NonNull
    public final RadioButton j;

    @NonNull
    public final RadioButton k;

    @NonNull
    public final RadioButton l;

    @NonNull
    public final YYRelativeLayout m;

    @NonNull
    public final DoubleFakeSeekBar n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final YYImageView q;

    private j(@NonNull YYConstraintLayout r3, @NonNull YYConstraintLayout r4, @NonNull RadioGroup r5, @NonNull YYTextView r6, @NonNull ScaleCropImageView r7, @NonNull RadioButton r8, @NonNull RadioButton r9, @NonNull RadioButton r10, @NonNull RadioButton r11, @NonNull RadioButton r12, @NonNull RadioButton r13, @NonNull YYRelativeLayout r14, @NonNull DoubleFakeSeekBar r15, @NonNull YYTextView r16, @NonNull YYImageView r17, @NonNull YYImageView r18) {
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
    public static j a(@NonNull View r20) {
        int r1 = R.id.bottom_layout;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r20, R.id.bottom_layout);
        if (r5 == null) goto L35;
        r1 = R.id.clip_radiogroup;
        RadioGroup r6 = (RadioGroup) androidx.viewbinding.b.a(r20, R.id.clip_radiogroup);
        if (r6 == null) goto L35;
        r1 = R.id.corp_size_tip;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.corp_size_tip);
        if (r7 == null) goto L35;
        r1 = R.id.cropView;
        ScaleCropImageView r8 = (ScaleCropImageView) androidx.viewbinding.b.a(r20, R.id.cropView);
        if (r8 == null) goto L35;
        r1 = R.id.radio_ratio_11;
        RadioButton r9 = (RadioButton) androidx.viewbinding.b.a(r20, R.id.radio_ratio_11);
        if (r9 == null) goto L35;
        r1 = R.id.radio_ratio_16_9;
        RadioButton r10 = (RadioButton) androidx.viewbinding.b.a(r20, R.id.radio_ratio_16_9);
        if (r10 == null) goto L35;
        r1 = R.id.radio_ratio_2_1;
        RadioButton r11 = (RadioButton) androidx.viewbinding.b.a(r20, R.id.radio_ratio_2_1);
        if (r11 == null) goto L35;
        r1 = R.id.radio_ratio_43;
        RadioButton r12 = (RadioButton) androidx.viewbinding.b.a(r20, R.id.radio_ratio_43);
        if (r12 == null) goto L35;
        r1 = R.id.radio_ratio_45;
        RadioButton r13 = (RadioButton) androidx.viewbinding.b.a(r20, R.id.radio_ratio_45);
        if (r13 == null) goto L35;
        r1 = R.id.radio_ratio_ori;
        RadioButton r14 = (RadioButton) androidx.viewbinding.b.a(r20, R.id.radio_ratio_ori);
        if (r14 == null) goto L35;
        r1 = R.id.rl_top;
        YYRelativeLayout r15 = (YYRelativeLayout) androidx.viewbinding.b.a(r20, R.id.rl_top);
        if (r15 == null) goto L35;
        r1 = R.id.rotaSeekBar;
        DoubleFakeSeekBar r16 = (DoubleFakeSeekBar) androidx.viewbinding.b.a(r20, R.id.rotaSeekBar);
        if (r16 == null) goto L35;
        r1 = R.id.simple_title_center_text;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.simple_title_center_text);
        if (r17 == null) goto L35;
        r1 = R.id.simple_title_left_image;
        YYImageView r18 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.simple_title_left_image);
        if (r18 == null) goto L35;
        r1 = R.id.simple_title_right_image;
        YYImageView r19 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.simple_title_right_image);
        if (r19 == null) goto L35;
        return new j((YYConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_new_image_crop, r3, false);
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
