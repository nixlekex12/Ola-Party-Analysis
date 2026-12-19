package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.rclayout.RoundedRelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundConerImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final i0 g;

    @NonNull
    public final RoundedRelativeLayout h;

    @NonNull
    public final YYRecyclerView i;

    @NonNull
    public final CommonStatusLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYView m;

    private j0(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RoundConerImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull i0 r6, @NonNull RoundedRelativeLayout r7, @NonNull YYRecyclerView r8, @NonNull CommonStatusLayout r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYView r12) {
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
    }

    @NonNull
    public static j0 a(@NonNull View r15) {
        int r0 = R.id.iconPlayStatus;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iconPlayStatus);
        if (r4 == null) goto L27;
        r0 = R.id.imgPreview;
        RoundConerImageView r5 = (RoundConerImageView) androidx.viewbinding.b.a(r15, R.id.imgPreview);
        if (r5 == null) goto L27;
        r0 = R.id.ivBack;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivBack);
        if (r6 == null) goto L27;
        r0 = R.id.ivPost;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivPost);
        if (r7 == null) goto L27;
        r0 = R.id.layoutLoading;
        View r1 = androidx.viewbinding.b.a(r15, R.id.layoutLoading);
        if (r1 == null) goto L27;
        i0 r8 = i0.a(r1);
        r0 = R.id.previewContiner;
        RoundedRelativeLayout r9 = (RoundedRelativeLayout) androidx.viewbinding.b.a(r15, R.id.previewContiner);
        if (r9 == null) goto L27;
        r0 = R.id.rvShareChannels;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r15, R.id.rvShareChannels);
        if (r10 == null) goto L27;
        r0 = R.id.shareStatusLayout;
        CommonStatusLayout r11 = (CommonStatusLayout) androidx.viewbinding.b.a(r15, R.id.shareStatusLayout);
        if (r11 == null) goto L27;
        r0 = R.id.tvPost;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvPost);
        if (r12 == null) goto L27;
        r0 = R.id.tvTips;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvTips);
        if (r13 == null) goto L27;
        r0 = R.id.viewPost;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewPost);
        if (r14 == null) goto L27;
        return new j0((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_game_video_share, r3, false);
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
