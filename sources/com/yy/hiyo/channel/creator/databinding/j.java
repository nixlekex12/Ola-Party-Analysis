package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYTextView g;

    private j(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYPlaceHolderView r4, @NonNull CommonStatusLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static j a(@NonNull View r9) {
        int r0 = R.id.bg_image_view;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.bg_image_view);
        if (r4 == null) goto L15;
        r0 = R.id.iv_close;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_close);
        if (r5 == null) goto L15;
        r0 = R.id.listPlaceHolder;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r9, R.id.listPlaceHolder);
        if (r6 == null) goto L15;
        r0 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.statusLayout);
        if (r7 == null) goto L15;
        r0 = R.id.tv_page_title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_page_title);
        if (r8 == null) goto L15;
        return new j((YYFrameLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_3d_scene_select, r3, false);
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
