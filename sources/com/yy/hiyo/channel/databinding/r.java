package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final YYTextView g;

    private r(@NonNull ConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull Guideline r4, @NonNull Guideline r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static r a(@NonNull View r9) {
        int r0 = R.id.avatar;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.avatar);
        if (r4 == null) goto L15;
        r0 = R.id.avatarBg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.avatarBg);
        if (r5 == null) goto L15;
        r0 = R.id.avatar_guide;
        Guideline r6 = (Guideline) androidx.viewbinding.b.a(r9, R.id.avatar_guide);
        if (r6 == null) goto L15;
        r0 = R.id.nick_guide;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r9, R.id.nick_guide);
        if (r7 == null) goto L15;
        r0 = R.id.nick_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.nick_name);
        if (r8 == null) goto L15;
        return new r((ConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_theme_avatar, r3, false);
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
