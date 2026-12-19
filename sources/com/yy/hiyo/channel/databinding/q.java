package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final View f;

    @NonNull
    public final View g;

    @NonNull
    public final TextView h;

    @NonNull
    public final View i;

    @NonNull
    public final TextView j;

    private q(@NonNull ConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull Guideline r4, @NonNull View r5, @NonNull View r6, @NonNull TextView r7, @NonNull View r8, @NonNull TextView r9) {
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
    public static q a(@NonNull View r12) {
        int r0 = R.id.avatar;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.avatar);
        if (r4 == null) goto L21;
        r0 = R.id.avatarBg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.avatarBg);
        if (r5 == null) goto L21;
        r0 = R.id.avatar_guide;
        Guideline r6 = (Guideline) androidx.viewbinding.b.a(r12, R.id.avatar_guide);
        if (r6 == null) goto L21;
        r0 = R.id.avatar_top;
        View r7 = androidx.viewbinding.b.a(r12, R.id.avatar_top);
        if (r7 == null) goto L21;
        r0 = R.id.guide_top;
        View r8 = androidx.viewbinding.b.a(r12, R.id.guide_top);
        if (r8 == null) goto L21;
        r0 = R.id.markText;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r12, R.id.markText);
        if (r9 == null) goto L21;
        r0 = R.id.nick_center;
        View r10 = androidx.viewbinding.b.a(r12, R.id.nick_center);
        if (r10 == null) goto L21;
        r0 = R.id.nick_name;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r12, R.id.nick_name);
        if (r11 == null) goto L21;
        return new q((ConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_theme_avatar_2, r3, false);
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
