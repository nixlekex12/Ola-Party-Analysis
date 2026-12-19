package com.yy.hiyo.channel.plugins.pickme.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private f(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull CircleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
        int r0 = R.id.cpUserCenterFlagIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.cpUserCenterFlagIv);
        if (r4 == null) goto L21;
        r0 = R.id.cpUserEndAvatarIv;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.cpUserEndAvatarIv);
        if (r5 == null) goto L21;
        r0 = R.id.cpUserEndNickTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cpUserEndNickTv);
        if (r6 == null) goto L21;
        r0 = R.id.cpUserEndSeatIndexTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cpUserEndSeatIndexTv);
        if (r7 == null) goto L21;
        r0 = R.id.cpUserStartAvatarIv;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.cpUserStartAvatarIv);
        if (r8 == null) goto L21;
        r0 = R.id.cpUserStartNickTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cpUserStartNickTv);
        if (r9 == null) goto L21;
        r0 = R.id.cpUserStartSeatIndexTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cpUserStartSeatIndexTv);
        if (r10 == null) goto L21;
        r0 = R.id.cpUserTotalValue;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cpUserTotalValue);
        if (r11 == null) goto L21;
        return new f((ConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_pick_me_cp_user_item, r3, false);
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
