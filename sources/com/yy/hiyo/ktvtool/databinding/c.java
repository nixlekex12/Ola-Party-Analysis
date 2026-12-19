package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYProgressBar d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private c(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull CircleImageView r3, @NonNull YYProgressBar r4, @NonNull YYLinearLayout r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static c a(@NonNull View r13) {
        int r0 = R.id.bottom_container;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.bottom_container);
        if (r4 == null) goto L23;
        r0 = R.id.iv_avatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.iv_avatar);
        if (r5 == null) goto L23;
        r0 = R.id.ktv_progress_bar;
        YYProgressBar r6 = (YYProgressBar) androidx.viewbinding.b.a(r13, R.id.ktv_progress_bar);
        if (r6 == null) goto L23;
        r0 = R.id.ll_ktv_progress;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_ktv_progress);
        if (r7 == null) goto L23;
        r0 = R.id.song_info_container;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.song_info_container);
        if (r8 == null) goto L23;
        r0 = R.id.tv_ktv_progress;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_ktv_progress);
        if (r9 == null) goto L23;
        r0 = R.id.tv_singer_name;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_singer_name);
        if (r10 == null) goto L23;
        r0 = R.id.tv_song_name;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_song_name);
        if (r11 == null) goto L23;
        r0 = R.id.tv_start;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_start);
        if (r12 == null) goto L23;
        return new c(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_3d_get_ready_view, r2);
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
