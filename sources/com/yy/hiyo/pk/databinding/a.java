package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.pk.video.business.level.view.PkSeasonGradientTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final Space c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final PkSeasonGradientTextView n;

    private a(@NonNull YYFrameLayout r1, @NonNull RecycleImageView r2, @NonNull Space r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull PkSeasonGradientTextView r13) {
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
    }

    @NonNull
    public static a a(@NonNull View r17) {
        int r1 = R.id.pk_level_upgrade_bg_iv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_bg_iv);
        if (r5 == null) goto L29;
        r1 = R.id.pk_level_upgrade_bottom_sp;
        Space r6 = (Space) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_bottom_sp);
        if (r6 == null) goto L29;
        r1 = R.id.pk_level_upgrade_close_iv;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_close_iv);
        if (r7 == null) goto L29;
        r1 = R.id.pk_level_upgrade_icon_iv;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_icon_iv);
        if (r8 == null) goto L29;
        r1 = R.id.pk_level_upgrade_icon_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_icon_tv);
        if (r9 == null) goto L29;
        r1 = R.id.pk_level_upgrade_star_ly;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_star_ly);
        if (r10 == null) goto L29;
        r1 = R.id.pk_level_upgrade_start_pk_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_start_pk_tv);
        if (r11 == null) goto L29;
        r1 = R.id.pk_level_upgrade_tips_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_tips_tv);
        if (r12 == null) goto L29;
        r1 = R.id.pk_level_upgrade_title_iv;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_title_iv);
        if (r13 == null) goto L29;
        r1 = R.id.pk_level_upgrade_title_tips_tv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_title_tips_tv);
        if (r14 == null) goto L29;
        r1 = R.id.pk_level_upgrade_title_tv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_title_tv);
        if (r15 == null) goto L29;
        r1 = R.id.pk_level_upgrade_top_tv;
        PkSeasonGradientTextView r16 = (PkSeasonGradientTextView) androidx.viewbinding.b.a(r17, R.id.pk_level_upgrade_top_tv);
        if (r16 == null) goto L29;
        return new a((YYFrameLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_pk_level_season_settlement, r3, false);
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
