package com.yy.socialplatform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes10.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final FrameLayout b;

    @NonNull
    public final ConstraintLayout c;

    @NonNull
    public final AppCompatButton d;

    @NonNull
    public final ImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    private j(@NonNull ConstraintLayout r1, @NonNull FrameLayout r2, @NonNull ConstraintLayout r3, @NonNull AppCompatButton r4, @NonNull ImageView r5, @NonNull RoundImageView r6, @NonNull TextView r7, @NonNull TextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static j a(@NonNull View r11) {
        int r0 = R.id.ad_notification_view;
        FrameLayout r4 = (FrameLayout) androidx.viewbinding.b.a(r11, R.id.ad_notification_view);
        if (r4 == null) goto L19;
        r0 = R.id.background;
        ConstraintLayout r5 = (ConstraintLayout) androidx.viewbinding.b.a(r11, R.id.background);
        if (r5 == null) goto L19;
        r0 = R.id.cta;
        AppCompatButton r6 = (AppCompatButton) androidx.viewbinding.b.a(r11, R.id.cta);
        if (r6 == null) goto L19;
        r0 = R.id.dislike;
        ImageView r7 = (ImageView) androidx.viewbinding.b.a(r11, R.id.dislike);
        if (r7 == null) goto L19;
        r0 = R.id.icon;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.icon);
        if (r8 == null) goto L19;
        r0 = R.id.primary;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r11, R.id.primary);
        if (r9 == null) goto L19;
        r0 = R.id.secondary;
        TextView r10 = (TextView) androidx.viewbinding.b.a(r11, R.id.secondary);
        if (r10 == null) goto L19;
        return new j((ConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pangle_native_ad_game_loading_banner_template_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
