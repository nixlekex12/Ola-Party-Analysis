package com.yy.hiyo.pk.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private c0(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYView r3, @NonNull CircleImageView r4, @NonNull YYView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static c0 a(@NonNull View r10) {
        int r0 = R.id.avatarClickArea;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r10, R.id.avatarClickArea);
        if (r4 == null) goto L17;
        r0 = R.id.bgFollow;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r10, R.id.bgFollow);
        if (r5 == null) goto L17;
        r0 = R.id.ivAvatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.ivAvatar);
        if (r6 == null) goto L17;
        r0 = R.id.nickClickArea;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r10, R.id.nickClickArea);
        if (r7 == null) goto L17;
        r0 = R.id.tvFollow;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvFollow);
        if (r8 == null) goto L17;
        r0 = R.id.tvNick;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvNick);
        if (r9 == null) goto L17;
        return new c0((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
