package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.pk.video.business.invite.ui.view.PkLevelInfoView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYConstraintLayout m;

    @NonNull
    public final PkLevelInfoView n;

    private l(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYConstraintLayout r10, @NonNull YYTextView r11, @NonNull YYConstraintLayout r12, @NonNull PkLevelInfoView r13) {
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
    public static l a(@NonNull View r17) {
        int r1 = R.id.level_award_center_line;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.level_award_center_line);
        if (r5 == null) goto L29;
        r1 = R.id.level_award_list_rv;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.level_award_list_rv);
        if (r6 == null) goto L29;
        r1 = R.id.level_award_no_tips_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.level_award_no_tips_tv);
        if (r7 == null) goto L29;
        r1 = R.id.level_award_no_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.level_award_no_tv);
        if (r8 == null) goto L29;
        r1 = R.id.level_award_tips_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.level_award_tips_tv);
        if (r9 == null) goto L29;
        r1 = R.id.level_progress_countdown_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.level_progress_countdown_tv);
        if (r10 == null) goto L29;
        r1 = R.id.level_rewards_title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.level_rewards_title);
        if (r11 == null) goto L29;
        r1 = R.id.level_rewards_title_icon;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.level_rewards_title_icon);
        if (r12 == null) goto L29;
        r1 = R.id.level_rewards_title_ly;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.level_rewards_title_ly);
        if (r13 == null) goto L29;
        r1 = R.id.level_title;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.level_title);
        if (r14 == null) goto L29;
        r1 = R.id.level_title_ly;
        YYConstraintLayout r15 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.level_title_ly);
        if (r15 == null) goto L29;
        r1 = R.id.level_user_info_v;
        PkLevelInfoView r16 = (PkLevelInfoView) androidx.viewbinding.b.a(r17, R.id.level_user_info_v);
        if (r16 == null) goto L29;
        return new l((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_invite_level, r3, false);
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
