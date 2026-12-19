package com.yy.socialplatform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final FrameLayout b;

    @NonNull
    public final ConstraintLayout c;

    @NonNull
    public final ConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final ImageView g;

    @NonNull
    public final LinearLayout h;

    @NonNull
    public final ImageView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final LinearLayout k;

    @NonNull
    public final TextView l;

    private h(@NonNull FrameLayout r1, @NonNull FrameLayout r2, @NonNull ConstraintLayout r3, @NonNull ConstraintLayout r4, @NonNull YYTextView r5, @NonNull ImageView r6, @NonNull LinearLayout r7, @NonNull ImageView r8, @NonNull TextView r9, @NonNull LinearLayout r10, @NonNull TextView r11) {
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
    public static h a(@NonNull View r14) {
        int r0 = R.id.ad_notification_view;
        FrameLayout r4 = (FrameLayout) androidx.viewbinding.b.a(r14, R.id.ad_notification_view);
        if (r4 == null) goto L25;
        r0 = R.id.background;
        ConstraintLayout r5 = (ConstraintLayout) androidx.viewbinding.b.a(r14, R.id.background);
        if (r5 == null) goto L25;
        r0 = R.id.content;
        ConstraintLayout r6 = (ConstraintLayout) androidx.viewbinding.b.a(r14, R.id.content);
        if (r6 == null) goto L25;
        r0 = R.id.cta;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.cta);
        if (r7 == null) goto L25;
        r0 = R.id.dislike;
        ImageView r8 = (ImageView) androidx.viewbinding.b.a(r14, R.id.dislike);
        if (r8 == null) goto L25;
        r0 = R.id.headline;
        LinearLayout r9 = (LinearLayout) androidx.viewbinding.b.a(r14, R.id.headline);
        if (r9 == null) goto L25;
        r0 = R.id.icon;
        ImageView r10 = (ImageView) androidx.viewbinding.b.a(r14, R.id.icon);
        if (r10 == null) goto L25;
        r0 = R.id.primary;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r14, R.id.primary);
        if (r11 == null) goto L25;
        r0 = R.id.row_two;
        LinearLayout r12 = (LinearLayout) androidx.viewbinding.b.a(r14, R.id.row_two);
        if (r12 == null) goto L25;
        r0 = R.id.secondary;
        TextView r13 = (TextView) androidx.viewbinding.b.a(r14, R.id.secondary);
        if (r13 == null) goto L25;
        return new h((FrameLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pangle_native_ad_banner_medium_template_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public FrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
