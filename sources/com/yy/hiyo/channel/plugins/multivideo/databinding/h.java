package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final d g;

    @NonNull
    public final YYFrameLayout h;

    @NonNull
    public final CommonStatusLayout i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYView l;

    private h(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull RecycleImageView r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull d r6, @NonNull YYFrameLayout r7, @NonNull CommonStatusLayout r8, @NonNull YYSvgaImageView r9, @NonNull YYTextView r10, @NonNull YYView r11) {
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
    }

    @NonNull
    public static h a(@NonNull View r14) {
        int r0 = R.id.cl_list_page;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.cl_list_page);
        if (r4 == null) goto L25;
        r0 = R.id.ivEnterMyMultiVideoRoom;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivEnterMyMultiVideoRoom);
        if (r5 == null) goto L25;
        r0 = R.id.ivLoadingBg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.ivLoadingBg);
        if (r6 == null) goto L25;
        r0 = R.id.ivMainPageBack;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivMainPageBack);
        if (r7 == null) goto L25;
        r0 = R.id.layout_multi_video_main_avatar_bg;
        View r1 = androidx.viewbinding.b.a(r14, R.id.layout_multi_video_main_avatar_bg);
        if (r1 == null) goto L25;
        d r8 = d.a(r1);
        r0 = R.id.mVideoPreviewView;
        YYFrameLayout r9 = (YYFrameLayout) androidx.viewbinding.b.a(r14, R.id.mVideoPreviewView);
        if (r9 == null) goto L25;
        r0 = R.id.main_csl_status;
        CommonStatusLayout r10 = (CommonStatusLayout) androidx.viewbinding.b.a(r14, R.id.main_csl_status);
        if (r10 == null) goto L25;
        r0 = R.id.svgaLoading;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.svgaLoading);
        if (r11 == null) goto L25;
        r0 = R.id.tv_enter_room_btn;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_enter_room_btn);
        if (r12 == null) goto L25;
        r0 = R.id.v_shade_bg;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r14, R.id.v_shade_bg);
        if (r13 == null) goto L25;
        return new h((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_multi_video_room_main_page, r3, false);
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
