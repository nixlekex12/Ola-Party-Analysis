package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYRecyclerView d;

    private y(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYView r3, @NonNull YYRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static y a(@NonNull View r4) {
        int r0 = R.id.avatarImg;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.avatarImg);
        if (r1 == null) goto L11;
        r0 = R.id.bgView;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r4, R.id.bgView);
        if (r2 == null) goto L11;
        r0 = R.id.recy;
        YYRecyclerView r3 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.recy);
        if (r3 == null) goto L11;
        return new y((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_expiration_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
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
