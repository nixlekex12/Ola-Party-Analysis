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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCRelativeLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final RCRelativeLayout b;

    @NonNull
    public final ConstraintLayout c;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final AppCompatTextView f;

    @NonNull
    public final ImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    private f(@NonNull FrameLayout r1, @NonNull RCRelativeLayout r2, @NonNull ConstraintLayout r3, @NonNull LinearLayout r4, @NonNull AppCompatTextView r5, @NonNull ImageView r6, @NonNull RoundImageView r7, @NonNull TextView r8, @NonNull TextView r9) {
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
    public static f a(@NonNull View r12) {
        int r0 = R.id.ad_notification_view;
        RCRelativeLayout r4 = (RCRelativeLayout) androidx.viewbinding.b.a(r12, R.id.ad_notification_view);
        if (r4 == null) goto L21;
        r0 = R.id.background;
        ConstraintLayout r5 = (ConstraintLayout) androidx.viewbinding.b.a(r12, R.id.background);
        if (r5 == null) goto L21;
        r0 = R.id.content;
        LinearLayout r6 = (LinearLayout) androidx.viewbinding.b.a(r12, R.id.content);
        if (r6 == null) goto L21;
        r0 = R.id.cta;
        AppCompatTextView r7 = (AppCompatTextView) androidx.viewbinding.b.a(r12, R.id.cta);
        if (r7 == null) goto L21;
        r0 = R.id.dislike;
        ImageView r8 = (ImageView) androidx.viewbinding.b.a(r12, R.id.dislike);
        if (r8 == null) goto L21;
        r0 = R.id.icon;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.icon);
        if (r9 == null) goto L21;
        r0 = R.id.primary;
        TextView r10 = (TextView) androidx.viewbinding.b.a(r12, R.id.primary);
        if (r10 == null) goto L21;
        r0 = R.id.secondary;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r12, R.id.secondary);
        if (r11 == null) goto L21;
        return new f((FrameLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pangle_game_list_grid_card_template_view, r3, false);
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
