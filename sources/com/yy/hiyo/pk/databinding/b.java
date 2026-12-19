package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.pk.video.business.level.view.PkStageGradientTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final Space d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final PkStageGradientTextView l;

    private b(@NonNull YYFrameLayout r1, @NonNull YYRecyclerView r2, @NonNull RecycleImageView r3, @NonNull Space r4, @NonNull YYImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull PkStageGradientTextView r11) {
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
    public static b a(@NonNull View r14) {
        int r0 = R.id.pk_level_upgrade_award_rv;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_award_rv);
        if (r4 == null) goto L25;
        r0 = R.id.pk_level_upgrade_bg_iv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_bg_iv);
        if (r5 == null) goto L25;
        r0 = R.id.pk_level_upgrade_bottom_sp;
        Space r6 = (Space) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_bottom_sp);
        if (r6 == null) goto L25;
        r0 = R.id.pk_level_upgrade_close_iv;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_close_iv);
        if (r7 == null) goto L25;
        r0 = R.id.pk_level_upgrade_icon_iv;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_icon_iv);
        if (r8 == null) goto L25;
        r0 = R.id.pk_level_upgrade_icon_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_icon_tv);
        if (r9 == null) goto L25;
        r0 = R.id.pk_level_upgrade_more_btn;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_more_btn);
        if (r10 == null) goto L25;
        r0 = R.id.pk_level_upgrade_more_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_more_tv);
        if (r11 == null) goto L25;
        r0 = R.id.pk_level_upgrade_tips_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_tips_tv);
        if (r12 == null) goto L25;
        r0 = R.id.pk_level_upgrade_title_tv;
        PkStageGradientTextView r13 = (PkStageGradientTextView) androidx.viewbinding.b.a(r14, R.id.pk_level_upgrade_title_tv);
        if (r13 == null) goto L25;
        return new b((YYFrameLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_pk_level_stage_upgrade, r3, false);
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
