package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final SVGAImageView d;

    @NonNull
    public final AppCompatTextView f;

    private h(@NonNull ConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull TextView r3, @NonNull SVGAImageView r4, @NonNull AppCompatTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.backIcon;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.backIcon);
        if (r4 == null) goto L13;
        r0 = R.id.closeTips;
        TextView r5 = (TextView) androidx.viewbinding.b.a(r8, R.id.closeTips);
        if (r5 == null) goto L13;
        r0 = R.id.levelSvga;
        SVGAImageView r6 = (SVGAImageView) androidx.viewbinding.b.a(r8, R.id.levelSvga);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        AppCompatTextView r7 = (AppCompatTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new h((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_result_pk_event_up_down_grade, r3, false);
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
