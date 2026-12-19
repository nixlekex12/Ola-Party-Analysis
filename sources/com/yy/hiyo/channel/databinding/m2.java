package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class m2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYFrameLayout m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYFrameLayout o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    private m2(@NonNull View r3, @NonNull YYImageView r4, @NonNull YYView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull YYView r9, @NonNull RecycleImageView r10, @NonNull YYView r11, @NonNull YYView r12, @NonNull YYTextView r13, @NonNull YYFrameLayout r14, @NonNull RecycleImageView r15, @NonNull YYFrameLayout r16, @NonNull YYTextView r17, @NonNull YYTextView r18) {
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
    public static m2 a(@NonNull View r18) {
        int r0 = R.id.backIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.backIv);
        if (r2 == null) goto L35;
        r0 = R.id.furnitureRedDot;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r18, R.id.furnitureRedDot);
        if (r3 == null) goto L35;
        r0 = R.id.icon_level;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.icon_level);
        if (r4 == null) goto L35;
        r0 = R.id.icon_level_bg;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.icon_level_bg);
        if (r5 == null) goto L35;
        r0 = R.id.iv_level_border;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r18, R.id.iv_level_border);
        if (r6 == null) goto L35;
        r0 = R.id.iv_level_profile_bg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r18, R.id.iv_level_profile_bg);
        if (r7 == null) goto L35;
        r0 = R.id.iv_online;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.iv_online);
        if (r8 == null) goto L35;
        r0 = R.id.red_dot;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r18, R.id.red_dot);
        if (r9 == null) goto L35;
        r0 = R.id.redPointView;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r18, R.id.redPointView);
        if (r10 == null) goto L35;
        r0 = R.id.roomNameTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.roomNameTv);
        if (r11 == null) goto L35;
        r0 = R.id.settingIv;
        YYFrameLayout r12 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.settingIv);
        if (r12 == null) goto L35;
        r0 = R.id.shareIv;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.shareIv);
        if (r13 == null) goto L35;
        r0 = R.id.shareIvContainer;
        YYFrameLayout r14 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.shareIvContainer);
        if (r14 == null) goto L35;
        r0 = R.id.tv_level;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_level);
        if (r15 == null) goto L35;
        r0 = R.id.tv_member_num;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_member_num);
        if (r16 == null) goto L35;
        return new m2(r18, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_top_virtual, r2);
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
