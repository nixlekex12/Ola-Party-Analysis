package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final Space c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final Space f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private t(@NonNull View r1, @NonNull CircleImageView r2, @NonNull Space r3, @NonNull CircleImageView r4, @NonNull Space r5, @NonNull CircleImageView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static t a(@NonNull View r12) {
        int r0 = R.id.secUserAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.secUserAvatar);
        if (r4 == null) goto L21;
        r0 = R.id.secUserAvatarSpace;
        Space r5 = (Space) androidx.viewbinding.b.a(r12, R.id.secUserAvatarSpace);
        if (r5 == null) goto L21;
        r0 = R.id.thrUserAvatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.thrUserAvatar);
        if (r6 == null) goto L21;
        r0 = R.id.thrUserAvatarSpace;
        Space r7 = (Space) androidx.viewbinding.b.a(r12, R.id.thrUserAvatarSpace);
        if (r7 == null) goto L21;
        r0 = R.id.topUserAvatar;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.topUserAvatar);
        if (r8 == null) goto L21;
        r0 = R.id.topUserAvatarBg;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.topUserAvatarBg);
        if (r9 == null) goto L21;
        r0 = R.id.tvCharisma;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvCharisma);
        if (r10 == null) goto L21;
        r0 = R.id.tvCountDown;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvCountDown);
        if (r11 == null) goto L21;
        return new t(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_result_top3, r2);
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
