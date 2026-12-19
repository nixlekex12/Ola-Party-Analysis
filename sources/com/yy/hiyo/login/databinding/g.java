package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final LinearLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final View c;

    @NonNull
    public final FrameLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final TextView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final SimpleTitleBar l;

    @NonNull
    public final ConstraintLayout m;

    private g(@NonNull LinearLayout r1, @NonNull View r2, @NonNull View r3, @NonNull FrameLayout r4, @NonNull RecycleImageView r5, @NonNull TextView r6, @NonNull RecycleImageView r7, @NonNull TextView r8, @NonNull RecycleImageView r9, @NonNull TextView r10, @NonNull SimpleTitleBar r11, @NonNull ConstraintLayout r12) {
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
    public static g a(@NonNull View r14) {
        int r0 = R.id.lineA;
        View r3 = androidx.viewbinding.b.a(r14, R.id.lineA);
        if (r3 == null) goto L27;
        r0 = R.id.lineB;
        View r4 = androidx.viewbinding.b.a(r14, R.id.lineB);
        if (r4 == null) goto L27;
        r0 = R.id.pageContainer;
        FrameLayout r5 = (FrameLayout) androidx.viewbinding.b.a(r14, R.id.pageContainer);
        if (r5 == null) goto L27;
        r0 = R.id.stepOneIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.stepOneIcon);
        if (r6 == null) goto L27;
        r0 = R.id.stepOneText;
        TextView r7 = (TextView) androidx.viewbinding.b.a(r14, R.id.stepOneText);
        if (r7 == null) goto L27;
        r0 = R.id.stepThreeIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.stepThreeIcon);
        if (r8 == null) goto L27;
        r0 = R.id.stepThreeText;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r14, R.id.stepThreeText);
        if (r9 == null) goto L27;
        r0 = R.id.stepTwoIcon;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.stepTwoIcon);
        if (r10 == null) goto L27;
        r0 = R.id.stepTwoText;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r14, R.id.stepTwoText);
        if (r11 == null) goto L27;
        r0 = R.id.titleBar;
        SimpleTitleBar r12 = (SimpleTitleBar) androidx.viewbinding.b.a(r14, R.id.titleBar);
        if (r12 == null) goto L27;
        r0 = R.id.top_steps;
        ConstraintLayout r13 = (ConstraintLayout) androidx.viewbinding.b.a(r14, R.id.top_steps);
        if (r13 == null) goto L27;
        return new g((LinearLayout) r14, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_phone_others, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public LinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
