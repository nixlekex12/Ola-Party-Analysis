package com.duowan.hiyo.furniture.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYProgressBar g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private e(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYLinearLayout r5, @NonNull YYProgressBar r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static e a(@NonNull View r13) {
        int r0 = R.id.cl_progress_container;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.cl_progress_container);
        if (r4 == null) goto L23;
        r0 = R.id.iv_back;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iv_back);
        if (r5 == null) goto L23;
        r0 = R.id.ll_exp;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_exp);
        if (r6 == null) goto L23;
        r0 = R.id.ll_furniture_ticket;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_furniture_ticket);
        if (r7 == null) goto L23;
        r0 = R.id.pb_progress;
        YYProgressBar r8 = (YYProgressBar) androidx.viewbinding.b.a(r13, R.id.pb_progress);
        if (r8 == null) goto L23;
        r0 = R.id.tv_exp;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_exp);
        if (r9 == null) goto L23;
        r0 = R.id.tv_furniture_ticket;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_furniture_ticket);
        if (r10 == null) goto L23;
        r0 = R.id.tv_progress;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_progress);
        if (r11 == null) goto L23;
        r0 = R.id.tv_progress_title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_progress_title);
        if (r12 == null) goto L23;
        return new e(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.page_scene_upgrade, r2);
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
