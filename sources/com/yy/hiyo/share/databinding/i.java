package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final Barrier c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final RoundConerImageView f;

    @NonNull
    public final YYTextView g;

    private i(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull Barrier r3, @NonNull CircleImageView r4, @NonNull RoundConerImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static i a(@NonNull View r9) {
        int r0 = R.id.arrowView;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.arrowView);
        if (r4 == null) goto L15;
        r0 = R.id.avatarBarrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r9, R.id.avatarBarrier);
        if (r5 == null) goto L15;
        r0 = R.id.circleView;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.circleView);
        if (r6 == null) goto L15;
        r0 = R.id.roundView;
        RoundConerImageView r7 = (RoundConerImageView) androidx.viewbinding.b.a(r9, R.id.roundView);
        if (r7 == null) goto L15;
        r0 = R.id.textView;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.textView);
        if (r8 == null) goto L15;
        return new i(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_select_item, r2);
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
