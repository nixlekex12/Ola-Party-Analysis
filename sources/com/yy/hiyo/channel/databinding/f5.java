package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f5 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final Barrier c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private f5(@NonNull ConstraintLayout r1, @NonNull CircleImageView r2, @NonNull Barrier r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static f5 a(@NonNull View r9) {
        int r0 = R.id.avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.avatar);
        if (r4 == null) goto L15;
        r0 = R.id.barrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r9, R.id.barrier);
        if (r5 == null) goto L15;
        r0 = R.id.giftIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.giftIcon);
        if (r6 == null) goto L15;
        r0 = R.id.tvWishContent;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvWishContent);
        if (r7 == null) goto L15;
        r0 = R.id.tvWishTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvWishTitle);
        if (r8 == null) goto L15;
        return new f5((ConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_wish_user_view, r3, false);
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
