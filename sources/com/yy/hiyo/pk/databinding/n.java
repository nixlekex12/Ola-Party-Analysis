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
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final Space h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYProgressBar k;

    private n(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYRecyclerView r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYConstraintLayout r6, @NonNull Space r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYProgressBar r10) {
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
    public static n a(@NonNull View r13) {
        int r0 = R.id.pk_award_item_line_v;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r13, R.id.pk_award_item_line_v);
        if (r4 == null) goto L23;
        r0 = R.id.pk_award_item_list_rv;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.pk_award_item_list_rv);
        if (r5 == null) goto L23;
        r0 = R.id.pk_award_item_logo_bg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.pk_award_item_logo_bg);
        if (r6 == null) goto L23;
        r0 = R.id.pk_award_item_logo_iv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.pk_award_item_logo_iv);
        if (r7 == null) goto L23;
        r0 = R.id.pk_award_item_logo_ly;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.pk_award_item_logo_ly);
        if (r8 == null) goto L23;
        r0 = R.id.pk_award_item_logo_sp;
        Space r9 = (Space) androidx.viewbinding.b.a(r13, R.id.pk_award_item_logo_sp);
        if (r9 == null) goto L23;
        r0 = R.id.pk_award_item_logo_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.pk_award_item_logo_tv);
        if (r10 == null) goto L23;
        r0 = R.id.pk_award_item_progress_iv;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.pk_award_item_progress_iv);
        if (r11 == null) goto L23;
        r0 = R.id.pk_award_popular_seekBar;
        YYProgressBar r12 = (YYProgressBar) androidx.viewbinding.b.a(r13, R.id.pk_award_popular_seekBar);
        if (r12 == null) goto L23;
        return new n((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_level_award_item, r3, false);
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
