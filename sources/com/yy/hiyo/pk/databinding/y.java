package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private y(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RoundImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static y a(@NonNull View r13) {
        int r0 = R.id.flag;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.flag);
        if (r4 == null) goto L23;
        r0 = R.id.headerIcon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.headerIcon);
        if (r5 == null) goto L23;
        r0 = R.id.nickBottomLy;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.nickBottomLy);
        if (r6 == null) goto L23;
        r0 = R.id.nickname;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.nickname);
        if (r7 == null) goto L23;
        r0 = R.id.pkStageLevelIv;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.pkStageLevelIv);
        if (r8 == null) goto L23;
        r0 = R.id.pkStageLevelLy;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.pkStageLevelLy);
        if (r9 == null) goto L23;
        r0 = R.id.pkStageLevelTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.pkStageLevelTv);
        if (r10 == null) goto L23;
        r0 = R.id.statusTxt;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.statusTxt);
        if (r11 == null) goto L23;
        r0 = R.id.userVid;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.userVid);
        if (r12 == null) goto L23;
        return new y((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_search_list_item, r3, false);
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
