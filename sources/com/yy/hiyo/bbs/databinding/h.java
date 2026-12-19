package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.publish.cover.widget.CoverSelectBar;
import com.yy.hiyo.bbs.bussiness.publish.cover.widget.VideoCoverPreviewImageView;
import com.yy.weight.LoadingView;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final CoverSelectBar d;

    @NonNull
    public final LoadingView f;

    @NonNull
    public final VideoCoverPreviewImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYTextView j;

    private h(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull CoverSelectBar r4, @NonNull LoadingView r5, @NonNull VideoCoverPreviewImageView r6, @NonNull YYTextView r7, @NonNull YYView r8, @NonNull YYTextView r9) {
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
    public static h a(@NonNull View r12) {
        int r0 = R.id.btnClosed;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.btnClosed);
        if (r4 == null) goto L21;
        r0 = R.id.btnOk;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.btnOk);
        if (r5 == null) goto L21;
        r0 = R.id.coverSelectBar;
        CoverSelectBar r6 = (CoverSelectBar) androidx.viewbinding.b.a(r12, R.id.coverSelectBar);
        if (r6 == null) goto L21;
        r0 = R.id.loading_view;
        LoadingView r7 = (LoadingView) androidx.viewbinding.b.a(r12, R.id.loading_view);
        if (r7 == null) goto L21;
        r0 = R.id.previewCover;
        VideoCoverPreviewImageView r8 = (VideoCoverPreviewImageView) androidx.viewbinding.b.a(r12, R.id.previewCover);
        if (r8 == null) goto L21;
        r0 = R.id.slide_tips;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.slide_tips);
        if (r9 == null) goto L21;
        r0 = R.id.statusBar;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.statusBar);
        if (r10 == null) goto L21;
        r0 = R.id.title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title);
        if (r11 == null) goto L21;
        return new h((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_select_video_cover, r3, false);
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
