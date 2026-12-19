package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.camera.album.gestures.GestureImageView;
import com.yy.hiyo.camera.album.subscaleview.SubsamplingScaleImageView;
import com.yy.hiyo.camera.album.views.InstantItemSwitch;
import com.yy.hiyo.camera.album.views.MediaSideScroll;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final GestureImageView b;

    @NonNull
    public final InstantItemSwitch c;

    @NonNull
    public final InstantItemSwitch d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final MediaSideScroll g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final SubsamplingScaleImageView j;

    private s(@NonNull YYRelativeLayout r1, @NonNull GestureImageView r2, @NonNull InstantItemSwitch r3, @NonNull InstantItemSwitch r4, @NonNull YYImageView r5, @NonNull MediaSideScroll r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull SubsamplingScaleImageView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static s a(@NonNull View r12) {
        int r0 = R.id.gestures_view;
        GestureImageView r4 = (GestureImageView) androidx.viewbinding.b.a(r12, R.id.gestures_view);
        if (r4 == null) goto L21;
        r0 = R.id.instant_next_item;
        InstantItemSwitch r5 = (InstantItemSwitch) androidx.viewbinding.b.a(r12, R.id.instant_next_item);
        if (r5 == null) goto L21;
        r0 = R.id.instant_prev_item;
        InstantItemSwitch r6 = (InstantItemSwitch) androidx.viewbinding.b.a(r12, R.id.instant_prev_item);
        if (r6 == null) goto L21;
        r0 = R.id.panorama_outline;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.panorama_outline);
        if (r7 == null) goto L21;
        r0 = R.id.photo_brightness_controller;
        MediaSideScroll r8 = (MediaSideScroll) androidx.viewbinding.b.a(r12, R.id.photo_brightness_controller);
        if (r8 == null) goto L21;
        r0 = R.id.photo_details;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.photo_details);
        if (r9 == null) goto L21;
        r0 = R.id.slide_info;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.slide_info);
        if (r10 == null) goto L21;
        r0 = R.id.subsampling_view;
        SubsamplingScaleImageView r11 = (SubsamplingScaleImageView) androidx.viewbinding.b.a(r12, R.id.subsampling_view);
        if (r11 == null) goto L21;
        return new s((YYRelativeLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pager_photo_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
