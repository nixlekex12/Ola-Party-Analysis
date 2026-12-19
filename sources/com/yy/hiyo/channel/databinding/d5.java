package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d5 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYProgressBar c;

    @NonNull
    public final YYTextView d;

    private d5(@NonNull ConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYProgressBar r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d5 a(@NonNull View r4) {
        int r0 = R.id.giftIcon;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.giftIcon);
        if (r1 == null) goto L11;
        r0 = R.id.progressBar;
        YYProgressBar r2 = (YYProgressBar) androidx.viewbinding.b.a(r4, R.id.progressBar);
        if (r2 == null) goto L11;
        r0 = R.id.tvWishContent;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvWishContent);
        if (r3 == null) goto L11;
        return new d5((ConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_wish_progress_view, r3, false);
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
