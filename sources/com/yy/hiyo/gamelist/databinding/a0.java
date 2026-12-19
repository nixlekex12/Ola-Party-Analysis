package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final NewGameDownloadingLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    private a0(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull RoundImageView r3, @NonNull NewGameDownloadingLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYView r9) {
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
    public static a0 a(@NonNull View r12) {
        int r0 = R.id.game_download_view_holder;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.game_download_view_holder);
        if (r4 == null) goto L21;
        r0 = R.id.ivGameIcon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.ivGameIcon);
        if (r5 == null) goto L21;
        r0 = R.id.layoutGameDownloading;
        NewGameDownloadingLayout r6 = (NewGameDownloadingLayout) androidx.viewbinding.b.a(r12, R.id.layoutGameDownloading);
        if (r6 == null) goto L21;
        r0 = R.id.tvBtnPlay;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvBtnPlay);
        if (r7 == null) goto L21;
        r0 = R.id.tvDateTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvDateTitle);
        if (r8 == null) goto L21;
        r0 = R.id.tvGameDesc;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvGameDesc);
        if (r9 == null) goto L21;
        r0 = R.id.tvGameName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvGameName);
        if (r10 == null) goto L21;
        r0 = R.id.vBigTypeBg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.vBigTypeBg);
        if (r11 == null) goto L21;
        return new a0((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_home_top_chart_latesd_big_tiem, r3, false);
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
