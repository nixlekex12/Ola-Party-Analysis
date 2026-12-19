package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYConstraintLayout h;

    private i0(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYFrameLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYConstraintLayout r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static i0 a(@NonNull View r10) {
        int r0 = R.id.img_selected;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.img_selected);
        if (r4 == null) goto L17;
        r0 = R.id.img_unselected;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.img_unselected);
        if (r5 == null) goto L17;
        r0 = R.id.selected_view;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r10, R.id.selected_view);
        if (r6 == null) goto L17;
        r0 = R.id.tv_selected;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_selected);
        if (r7 == null) goto L17;
        r0 = R.id.tv_unselected;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_unselected);
        if (r8 == null) goto L17;
        r0 = R.id.unselected_view;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.unselected_view);
        if (r9 == null) goto L17;
        return new i0(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_multi_video_match_tab, r2);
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
